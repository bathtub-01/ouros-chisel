package ouros

import chisel3._
import chisel3.util._
import chisel3.experimental.BundleLiterals._
import chisel3.experimental.VecLiterals._
import _root_.circt.stage.ChiselStage

import common._
import common.SystemConfig._
import common.Helper._

/**
 * States of the main state-machine
 */
object Stm extends ChiselEnum {
  val IDLE   = Value
  val WHNF   = Value
  val IA     = Value
  val RESUME = Value
}

/**
 * States of the sub state-machine
 */
object StmSub extends ChiselEnum {
  val IDLE = Value
  val WORK = Value
}

/**
 * Conditions for consuming next input
 */
object CONSUMEs extends ChiselEnum {
  val NoInput                  = Value
  val InputIOReady             = Value
  val InputForwardReducer      = Value
  val InputIA                  = Value
  val InputWHNFWithDmder       = Value
  val InputWHNFNoDmderNewFrame = Value
  val InputWHNFNoDmderNoFrame  = Value
}

/**
 * Conditions when main state-machine is in WHNF
 */
object WHNFs extends ChiselEnum {
  val MoreDmders = Value
  val NewFrame   = Value
  val NoNewFrame = Value
}

/**
 * Conditions when main state-machine is in IA (part 1)
 */
object IAs1 extends ChiselEnum {
  val NoExist                = Value
  val ExistWHNF              = Value
  val ExistIAWorkingNormal   = Value
  val ExistIAWorkingNewFrame = Value
  val ExistIAFresh           = Value
}

/**
 * Conditions when main state-machine is in IA (part 2)
 */
object IAs2 extends ChiselEnum {
  val NextStrictArgLocal  = Value
  val NextStrictArgNewStk = Value
  val NoMoreArgsCanEmit   = Value
  val NoMoreArgsNoEmit    = Value
}

/**
 * Conditions when main state-machine is in RESUME
 */
object RESUMEs extends ChiselEnum {
  val TopInWHNF = Value
  val TopInIA   = Value
}

/**
 * Conditions when sub state-machine is in WORK
 */
object WORKs extends ChiselEnum {
  val NotDemanded   = Value
  val DmderFound    = Value
  val DmderNotFound = Value
}

class HeapCell extends Bundle {
  val appLen = UInt(log2Ceil(maxAppLen + 1).W)
  val app    = Vec(maxAppLen, new Atom)
}

class StkCell extends Bundle {
  val frame = Bool()
  val addr  = Addr
}

/**
 * Dereference heap block
 */
class DrfHeap extends Module {
  val io = IO(new Bundle {
    val in_main     = Flipped(Decoupled(new ActiveApp))
    val in_sub      = Flipped(Decoupled(new FrozenApp))
    val out_main    = Decoupled(new ActiveApp)
    val out_sub     = Decoupled(new ActiveApp)
    val out_io      = Decoupled(new ActiveApp)
    val out_big_drf = Decoupled(new FrozenApp)
    val search      = Output(Addr)
    val found       = Input(Bool())
    // ============ gc signals =============
    val free_addr          = Flipped(Decoupled(Addr))
    val dealloc_addr       = Decoupled(Addr)
    val forward_redex      = Output(Bool())
    val free_addr_feedback = Output(Addr)
    val gc_heap_read_addr  = Flipped(Valid(Addr))
    val gc_heap_read       = Valid(AppV)
    // ============ non-essential ports ===================
    val inject      = Flipped(Valid(Vec(maxAppLen, new Atom)))
    val inject_addr = Input(Addr)
    val start        = Input(Bool())
    val done         = Output(Bool())
  })
  val busy         = RegInit(false.B)
  val stmMain      = RegInit(Stm.IDLE)
  val stmSub       = RegInit(StmSub.IDLE)
  val regInMain    = RegInit(0.U.asTypeOf(new ActiveApp))
  val regInSub     = RegInit(0.U.asTypeOf(new FrozenApp))
  val regTgtLen    = RegInit(0.U(log2Ceil(maxAppLen + 1).W))
  val regAddr      = RegInit(0.U.asTypeOf(Addr))
  val regIAddr     = RegInit(0.U.asTypeOf(Addr))
  val regNoExist   = RegNext(io.found, false.B)
  val regFreeAddr  = RegInit(0.U.asTypeOf(new BitsWithValid(Addr)))
  val regGCGranted = RegInit(false.B)
  val threadStacks = Wire(
    Vec(maxThreads, new StackPort(threadStkDepth, new StkCell))
  )
  val _threadStacks =
    Seq.fill(maxThreads)(Module(new RegStack(threadStkDepth, new StkCell)))
  val frameStacks =
    Wire(Vec(maxThreads, new StackPort(frameStkDepth, Vec(maxThreads, Addr))))
  val _frameStacks =
    Seq.fill(maxThreads)(
      Module(new RegStack(frameStkDepth, Vec(maxThreads, Addr)))
    )
  val mainHeap = Module(
    new DualPortBlkBoxMem(heapSize, new HeapCell, use_bram = false)
  )
  val workingHeap = Module(
    new DualPortBlkBoxMem(heapSize, Bool(), use_bram = true)
  )
  val regArgId   = RegInit(0.U(3.W)) // hardcode this should be fine
  val regSubMask = RegInit(false.B)
  val needSplit  = WireInit(false.B)
  val bBorrowed  = WireInit(false.B)
  // some shorthands
  def currentStk     = threadStacks(regInMain.stack_idx)
  def currentFrmStk  = frameStacks(regInMain.stack_idx)
  def incomingStk    = threadStacks(io.in_main.bits.stack_idx)
  def incomingFrmStk = frameStacks(io.in_main.bits.stack_idx)

  // connect Vec of ports to underlying moduels
  threadStacks.zip(_threadStacks).foreach { case (p, m) => p :<>= m.io }
  frameStacks.zip(_frameStacks).foreach { case (p, m) => p :<>= m.io }
  def mkHeapCell(app: Vec[Atom]) = {
    val wire = Wire(new HeapCell)
    wire.app    := app
    wire.appLen := Helper.appLen(app)
    wire
  }

  def mkStkCell(frame: Bool, addr: UInt): StkCell = {
    val wire = Wire(new StkCell)
    wire.frame := frame
    wire.addr  := addr
    wire
  }

  def findMoreDmder(addr: UInt, stk: StackPort[StkCell]): Bool =
    stk.elms > 1.U && stk.top.addr === addr && !stk.snd.frame
  def findNewFrame(addr: UInt, stk: StackPort[StkCell]): Bool =
    stk.elms > 1.U && stk.top.addr === addr && stk.snd.frame

  def findFreeStk(addr: UInt, stk: StackPort[StkCell]): Bool =
    stk.elms === 0.U || (stk.top.frame && stk.top.addr === addr)
  def select1stArg(app: Vec[Atom]): (UInt, UInt) = {
    val (pos, ptr) = (Wire(UInt(2.W)), Wire(Addr))
    when(app(0).isPtr()) {
      pos := 0.U
      ptr := app(0).toPtr().pointer
    }.elsewhen(app(0).isPrm()) {
      when(app(1).isPtr()) {
        pos := 1.U
        ptr := app(1).toPtr().pointer
      }.otherwise {
        pos := 2.U
        ptr := app(2).toPtr().pointer
      }
    }.elsewhen(app(0).isIO()) {
      val (_, ioPos, ioPtr) = ioNextPtr(app, 1.U)
      pos := ioPos
      ptr := ioPtr
    }.elsewhen(app(0).isSeq()) {
      // Canonical seq only demands its first argument.  Once that argument
      // reaches WHNF, deref() drops it and exposes the second argument.
      pos := 1.U
      ptr := app(1).toPtr().pointer
    }.otherwise {
      pos := 0.U
      ptr := app(0).toPtr().pointer
    }
    (pos, ptr)
  }
  def selectNextArg(app: Vec[Atom]): (UInt, UInt) = {
    val (_, ioPos, ioPtr) = ioNextPtr(app, regArgId + 1.U)
    (Mux(app(0).isIO(), ioPos, 2.U),
      Mux(app(0).isIO(), ioPtr, app(2).toPtr().pointer))
  }

  def findDmdStk(): UInt =
    threadStacks.indexWhere(s =>
      s.elms >= 1.U && s.top.addr === regInSub.heap_addr
    )

  def genFrameRecord(): Vec[UInt] = {
    val wire = WireInit(currentFrmStk.top)
    wire(regInMain.stack_idx) := mainHeap.io.readwritePorts(0).address
    wire
  }
  def isSensitive(): Bool = {
    val sensitive1 = genIAs1 === IAs1.ExistIAWorkingNormal
    val sensitive2 = genIAs1 === IAs1.ExistIAFresh ||
      genIAs1 === IAs1.NoExist
    val same1 = incomingStk.top.addr === regAddr
    val same2 = currentStk.top.addr === incomingStk.top.addr
    (sensitive1 && same1) || (sensitive2 && same2)
  }
  def writeIncoming(): Unit = {
    incomingStk.pop()
    mainHeap.writeA(
      mkHeapCell(dashApp(io.in_main.bits.app)),
      incomingStk.top.addr
    )
    workingHeap.writeA(false.B, incomingStk.top.addr)
  }

  def readTarget(p: UInt): Unit = {
    mainHeap.readA(p)
    workingHeap.readA(p)
    regAddr := p
  }

  def select1stArgRead(app: Vec[Atom]): Unit = {
    val (arg_id, ptr) = select1stArg(app)
    io.search := ptr
    readTarget(ptr)
    regArgId := arg_id
  }
  def selectNextArgRead(app: Vec[Atom]): Unit = {
    val (arg_id, ptr) = selectNextArg(app)
    io.search := ptr
    readTarget(ptr)
    regArgId := arg_id
  }

  def findPopRead(pr: (StackPort[StkCell]) => Bool, pop_frm: Boolean): Unit = {
    val stkId = threadStacks.indexWhere(pr)
    threadStacks(stkId).pop()
    if (pop_frm) {
      frameStacks(stkId).pop()
    }
    mainHeap.readA(threadStacks(stkId).snd.addr)
    regInMain.stack_idx := stkId
  }
  def putOutputMain(stk_idx: UInt, app: Vec[Atom]): Unit = {
    io.out_main.valid := true.B
    io.out_main.bits  := Helper.mkActiveApp(stk_idx, app)
  }

  def writeBack(): Unit = {
    mainHeap.writeB(mkHeapCell(dashApp(regInMain.app)), regAddr)
    workingHeap.writeB(false.B, regAddr)
  }

  def pushTarget(new_frame: Bool): Unit = {
    workingHeap.writeB(true.B, regAddr)
    currentStk.push(mkStkCell(new_frame, regAddr))
  }
  def cancelNewFrame(): Unit = {
    when(
      genIAs1 === IAs1.ExistWHNF ||
        genIAs1 === IAs1.ExistIAWorkingNewFrame
    ) {
      when(currentStk.elms >= 1.U && currentStk.top.frame) {
        currentFrmStk.pop()
      }
    }
  }

  def stepToNext(): Unit = {
    when(isSensitive()) {
      stmMain := Stm.IDLE
    }.otherwise {
      nextMain()
    }
  }
  // generate the CONSUMEs signal under current state
  def genCONSUMEs: CONSUMEs.Type = {
    val wire = Wire(CONSUMEs())
    when(!io.in_main.fire) {
      wire := CONSUMEs.NoInput
    }.otherwise {
      when(ioReady(io.in_main.bits.app)) {
        wire := CONSUMEs.InputIOReady
      }.elsewhen((io.in_main.bits.app(0).isCom() || io.in_main.bits.app(0).isY()) &&
          !isWHNF(io.in_main.bits.app)) {
        wire := CONSUMEs.InputForwardReducer
      }.elsewhen(isWHNF(io.in_main.bits.app)) {
        when(threadStacks.exists(findMoreDmder(incomingStk.top.addr, _))) {
          wire := CONSUMEs.InputWHNFWithDmder
        }.otherwise {
          when(incomingStk.elms > 1.U) {
            wire := CONSUMEs.InputWHNFNoDmderNewFrame
          }.otherwise {
            wire := CONSUMEs.InputWHNFNoDmderNoFrame
          }
        }
      }.otherwise {
        wire := CONSUMEs.InputIA
      }
    }
    wire
  }
  // generate the WHNFs signal under current state
  def genWHNFs: WHNFs.Type = {
    val wire = Wire(WHNFs())
    when(threadStacks.exists(findMoreDmder(regAddr, _))) {
      wire := WHNFs.MoreDmders
    }.otherwise {
      when(threadStacks.exists(findNewFrame(regAddr, _))) {
        wire := WHNFs.NewFrame
      }.otherwise {
        wire := WHNFs.NoNewFrame
      }
    }
    wire
  }
  // generate the RESUMEs signal under current state
  def genRESUMEs: RESUMEs.Type = {
    val wire = Wire(RESUMEs())
    when(isWHNF(mainHeap.readOutA.app)) {
      wire := RESUMEs.TopInWHNF
    }.otherwise {
      wire := RESUMEs.TopInIA
    }
    wire
  }
  // generate the IAs1 signal under current state
  def genIAs1: IAs1.Type = {
    val wire = Wire(IAs1())
    when(regNoExist) {
      wire := IAs1.NoExist
    }.otherwise {
      when(isWHNF(mainHeap.readOutA.app)) {
        wire := IAs1.ExistWHNF
      }.otherwise {
        when(!workingHeap.readOutA) {
          wire := IAs1.ExistIAFresh
        }.otherwise {
          when(currentStk.elms >= 1.U && !currentStk.top.frame) {
            wire := IAs1.ExistIAWorkingNormal
          }.otherwise {
            wire := IAs1.ExistIAWorkingNewFrame
          }
        }
      }
    }
    wire
  }
  // generate the IAs2 signal under current state
  def genIAs2: IAs2.Type = {
    val target_in_whnf: Bool =
      !regNoExist && isWHNF(mainHeap.readOutA.app)
    val idle_stk: Bool = threadStacks
      .zip(currentFrmStk.top)
      .map { case (ts, fr) => findFreeStk(fr, ts) }
      .reduce(_ || _)
    val local_stk: Bool =
      genIAs1 === IAs1.ExistWHNF || genIAs1 === IAs1.ExistIAWorkingNewFrame
    val more_strict_args: Bool =
      (regInMain.app(0).isPrm() && regArgId === 1.U && regInMain.app(2).isPtr()) ||
      (regInMain.app(0).isIO() && ioNextPtr(regInMain.app, regArgId + 1.U)._1)
    val wire = Wire(IAs2())
    // IO strict arguments are forced sequentially: never spawn a second
    // strict-argument thread while the first is still running.
    when(regInMain.app(0).isIO() && more_strict_args &&
        genIAs1 =/= IAs1.ExistWHNF) {
      wire := IAs2.NoMoreArgsNoEmit
    }.elsewhen(more_strict_args && local_stk) {
      wire := IAs2.NextStrictArgLocal
    }.elsewhen(more_strict_args && idle_stk && !regInMain.app(0).isIO()) {
      wire := IAs2.NextStrictArgNewStk
    }.otherwise {
      when(
        (regInMain.app(0).isPtr() ||
          (regInMain.app(0).isPrm() &&
            (regInMain.app(1).isInt() || regInMain.app(2).isInt())) ||
          regInMain.app(0).isSeq() ||
          regInMain.app(0).isIO()) &&
          target_in_whnf
      ) {
        wire := IAs2.NoMoreArgsCanEmit
      }.otherwise {
        wire := IAs2.NoMoreArgsNoEmit
      }
    }
    wire
  }
  def canAvoidUpdate: Bool = {
    val wire = WireInit(false.B)
    switch(mainHeap.readOutA.app(0).atomType) {
      is(AtomType.PTR) {
        wire := mainHeap.readOutA.app(0).isUnique()
      }
      is(AtomType.PRM) {
        when(mainHeap.readOutA.app(1).isPtr()) {
          wire := mainHeap.readOutA.app(1).isUnique()
        }.otherwise {
          when(mainHeap.readOutA.app(2).isPtr()) {
            wire := mainHeap.readOutA.app(2).isUnique()
          }
        }
      }
      is(AtomType.SEQ) {
        when(mainHeap.readOutA.app(1).isPtr()) {
          wire := mainHeap.readOutA.app(1).isUnique()
        }
      }
      is(AtomType.IO) {
        val (_, pos, _) = ioNextPtr(mainHeap.readOutA.app, 1.U)
        wire := mainHeap.readOutA.app(pos).isUnique()
      }
    }
    wire
  }

  /**
   * A fresh target can be forwarded directly when the current active App is
   * nothing but a unique pointer to it. In that case the target cell has no
   * other references, so we can keep evaluating it on the current stack without
   * pushing its address, and return the target address to the GC.
   */
  def canForward: Bool =
    appLen(regInMain.app) === 1.U &&
      regInMain.app(0).isPtr() &&
      regInMain.app(0).isUnique()

  def beingWaited: (Bool, UInt) = {
    val wireB = Wire(Bool())
    val wireI = Wire(UInt(log2Ceil(maxThreads).W))
    val addr  = io.in_sub.bits.heap_addr
    when(stmMain === Stm.IA && genIAs1 === IAs1.NoExist && regAddr === addr) {
      wireB := true.B
      wireI := regInMain.stack_idx
    }.otherwise {
      def isWaiting(stk: StackPort[StkCell]): Bool =
        stk.elms >= 1.U && stk.top.addr === addr
      wireB := threadStacks.exists(isWaiting(_))
      wireI := threadStacks.indexWhere(isWaiting(_))
    }
    (wireB, wireI)
  }
  // consume the next input
  def nextMain(): Unit = {
    io.in_main.ready := io.free_addr.valid &&
      (!io.in_main.valid ||
        (!ioReady(io.in_main.bits.app) || io.out_io.ready))
    regInMain        := io.in_main.bits
    // Provide real decoupled valid independently of ready/backpressure.
    io.out_io.valid := io.in_main.valid && io.free_addr.valid && ioReady(io.in_main.bits.app)
    io.out_io.bits  := io.in_main.bits
    switch(genCONSUMEs) {
      is(CONSUMEs.NoInput) {
        stmMain := Stm.IDLE
      }
      is(CONSUMEs.InputIOReady) {
        // The thread stays live, but its App is now owned by the I/O unit.
        // It must be accepted once and never replayed for a second effect.
        stmMain := Stm.IDLE
      }
      is(CONSUMEs.InputForwardReducer) {
        putOutputMain(io.in_main.bits.stack_idx, io.in_main.bits.app)
        stmMain := Stm.IDLE
      }
      is(CONSUMEs.InputIA) {
        select1stArgRead(io.in_main.bits.app)
        regIAddr := incomingStk.top.addr
        stmMain  := Stm.IA
      }
      is(CONSUMEs.InputWHNFWithDmder) {
        findPopRead(findMoreDmder(incomingStk.top.addr, _), false)
        regAddr   := incomingStk.top.addr
        regTgtLen := appLen(io.in_main.bits.app)
        stmMain   := Stm.WHNF
      }
      is(CONSUMEs.InputWHNFNoDmderNewFrame) {
        incomingStk.pop()
        mainHeap.readA(incomingStk.snd.addr)
        regAddr := incomingStk.top.addr
        incomingFrmStk.pop()
        stmMain := Stm.RESUME
      }
      is(CONSUMEs.InputWHNFNoDmderNoFrame) {
        incomingFrmStk.pop()
        writeIncoming()
        stmMain := Stm.IDLE
      }
    }
  }
  def stepWHNF(): Unit = {
    val dmder  = mainHeap.readOutA.app
    val target = regInMain.app

    when(dmder(0).isIO()) {
      assert(regTgtLen === 1.U && target(0).isInt(),
        "strict IO operand must resolve to a singleton INT")
    }
    val (dres1, dres2, is_big) =
      deref(dmder, select1stArg(dmder)._1, target, regTgtLen, regFreeAddr.bits)

    putOutputMain(regInMain.stack_idx, dres1)
    switch(genWHNFs) {
      is(WHNFs.MoreDmders) {
        findPopRead(findMoreDmder(regAddr, _), false)
      }
      is(WHNFs.NewFrame) {
        findPopRead(findNewFrame(regAddr, _), true)
        stmMain := Stm.RESUME
      }
      is(WHNFs.NoNewFrame) {
        val stkId: UInt =
          firstWhereC(threadStacks) { s =>
            s.elms >= 1.U && s.top.addr === regAddr
          }
        when(stkId =/= maxThreads.U) {
          threadStacks(stkId).pop()
          frameStacks(stkId).pop()
        }
        when(canAvoidUpdate) {
          io.dealloc_addr.valid := true.B
          bBorrowed             := false.B
          workingHeap.writeB(false.B, regAddr)
        }.otherwise {
          bBorrowed := true.B
          writeBack()
        }
        nextMain()
      }
    }
    when(is_big) {
      needSplit                     := true.B
      io.out_big_drf.bits.heap_addr := regFreeAddr.bits
      io.out_big_drf.bits.app       := dres2
    }
  }

  def stepIA(): Unit = {
    val dmder                  = regInMain.app
    val updated_dmder          = WireInit(dmder)
    val target                 = mainHeap.readOutA
    when(dmder(0).isIO() && genIAs1 === IAs1.ExistWHNF) {
      assert(target.appLen === 1.U && target.app(0).isInt(),
        "strict IO operand must resolve to a singleton INT")
    }
    val (dres1, dres2, is_big) =
      deref(dmder, regArgId, target.app, target.appLen, regFreeAddr.bits)
    switch(genIAs1) {
      is(IAs1.NoExist) {
        pushTarget(false.B)
      }
      is(IAs1.ExistWHNF) {
        updated_dmder := dres1
        regInMain.app := updated_dmder
        when(is_big) {
          needSplit                     := true.B
          io.out_big_drf.bits.heap_addr := regFreeAddr.bits
          io.out_big_drf.bits.app       := dres2
        }
      }
      is(IAs1.ExistIAWorkingNormal) {
        pushTarget(true.B) // change this to false.B will disable stk riding
      }
      is(IAs1.ExistIAWorkingNewFrame) { /* do nothing here */ }
      is(IAs1.ExistIAFresh) {
        putOutputMain(
          regInMain.stack_idx, {
            // dash when shared
            val wire = WireInit(mainHeap.readOutA.app)
            when(!dmder(regArgId).isUnique()) {
              wire := dashApp(mainHeap.readOutA.app)
            }
            wire
          }
        )
        when(canForward) {
          // The singleton unique PTR is only an indirection.  Forward the
          // target on the current stack and reclaim its old heap cell.
          io.forward_redex      := true.B
          io.dealloc_addr.valid := true.B
        }.otherwise {
          pushTarget(false.B)
        }
      }
    }
    switch(genIAs2) {
      is(IAs2.NextStrictArgNewStk) {
        selectNextArgRead(updated_dmder)
        val frame_record = currentFrmStk.top
        val stk_idx      = WireInit(0.U(log2Ceil(maxThreads).W))
        for (i <- maxThreads - 1 to 0 by -1) {
          when(findFreeStk(frame_record(i), threadStacks(i))) {
            stk_idx := i.U
          }
        }
        regInMain.stack_idx := stk_idx
        frameStacks(stk_idx).push(genFrameRecord())
      }
      is(IAs2.NextStrictArgLocal) { selectNextArgRead(updated_dmder) }
      is(IAs2.NoMoreArgsNoEmit) {
        bBorrowed := true.B
        cancelNewFrame()
        mainHeap.writeB(mkHeapCell(updated_dmder), regIAddr)
        stepToNext()
      }
      is(IAs2.NoMoreArgsCanEmit) {
        cancelNewFrame()
        putOutputMain(regInMain.stack_idx, updated_dmder)
        stepToNext()
      }
    }
  }
  def stepRESUME(): Unit = {
    bBorrowed := true.B
    writeBack()
    switch(genRESUMEs) {
      is(RESUMEs.TopInWHNF) {
        regInMain.app := mainHeap.readOutA.app
        currentStk.pop()
        mainHeap.readA(currentStk.snd.addr)
        regAddr   := currentStk.top.addr
        regTgtLen := appLen(mainHeap.readOutA.app)
        stmMain   := Stm.WHNF
      }
      is(RESUMEs.TopInIA) {
        nextMain()
      }
    }
  }
  // give default connection
  threadStacks.foreach(s => s.init())
  frameStacks.foreach(s => s.init())
  mainHeap.init()
  workingHeap.init()
  io.in_main.ready      := false.B
  io.in_sub.ready       := false.B
  io.out_main.valid     := false.B
  io.out_main.bits      := DontCare
  io.out_sub.valid      := false.B
  io.out_io.valid       := false.B
  io.out_io.bits        := DontCare
  io.out_sub.bits       := DontCare
  io.out_big_drf.valid  := needSplit
  io.out_big_drf.bits   := DontCare
  io.search             := DontCare
  regSubMask            := false.B
  io.free_addr_feedback := regFreeAddr.bits
  io.free_addr.ready    := needSplit || !regFreeAddr.valid
  io.forward_redex      := false.B
  io.dealloc_addr.valid := false.B
  io.dealloc_addr.bits  := regAddr
  regGCGranted          := false.B
  io.gc_heap_read.valid := regGCGranted
  io.gc_heap_read.bits  := mainHeap.readOutB.app
  // program injection & start/end control
  when(!busy && io.inject.valid) {
    mainHeap.writeB(
      mkHeapCell(io.inject.bits),
      io.inject_addr
    )
  }

  io.done := !busy

  when(io.start && !busy) {
    busy        := true.B
    frameStacks(0).push(0.U.asTypeOf(Vec(maxThreads, Addr)))
    putOutputMain(0.U, appBuilder(8, ptrBuilder(0, false)))
  }
  when(io.in_main.fire) {
    when(
      threadStacks(0).elms === 1.U &&
        io.in_main.bits.stack_idx === 0.U &&
        isWHNF(io.in_main.bits.app)
    ) {
      busy := false.B
    }
  }
  // NOTE assume the output of DrfHeap is never blocked.
  //   This is possible as long as the length of its output buffer
  //   is not smaller than maxThreads.
  when(busy) {
    switch(stmMain) {
      is(Stm.IDLE) { nextMain() }
      is(Stm.WHNF) { stepWHNF() }
      is(Stm.IA) { stepIA() }
      is(Stm.RESUME) { stepRESUME() }
    }
    io.in_sub.ready           := !bBorrowed
    io.out_sub.valid          := io.in_sub.fire && beingWaited._1
    io.out_sub.bits.stack_idx := beingWaited._2
    io.out_sub.bits.app       := dashApp(io.in_sub.bits.app)
    when(io.in_sub.fire) {
      mainHeap.writeB(
        mkHeapCell(io.in_sub.bits.app),
        io.in_sub.bits.heap_addr
      )
    }
    when(needSplit || !regFreeAddr.valid) {
      regFreeAddr.valid := io.free_addr.valid
      regFreeAddr.bits  := io.free_addr.bits
    }
    // when port b is not locally used, grant it to GC usage
    when(io.in_sub.ready && !io.in_sub.valid && io.gc_heap_read_addr.valid) {
      regGCGranted := true.B
      mainHeap.readB(io.gc_heap_read_addr.bits)
    }
  }
}
object DrfHeap extends App {
  ChiselStage.emitSystemVerilogFile(
    new DrfHeap,
    Array("--target-dir", "sv-gen"),
    firtoolOpts = Array("-disable-all-randomization", "-strip-debug-info")
  )
}

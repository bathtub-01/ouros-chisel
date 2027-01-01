package benchmarks
import common.Helper._
import common.Atom
import chisel3.Vec
 
object Uart extends Benchmark {
override def toString() = "Uart"
val combinatorCount = 813
val heap_img: Seq[Vec[Atom]] = Seq.concat(
  heapChunk000,
  heapChunk001,
  heapChunk002,
  heapChunk003,
  heapChunk004,
  heapChunk005,
  heapChunk006,
  heapChunk007,
  heapChunk008,
  heapChunk009,
  heapChunk010,
  heapChunk011,
  heapChunk012,
  heapChunk013
)
val comb_img: Seq[Vec[Atom]] = Seq.concat(
  combChunk000,
  combChunk001,
  combChunk002,
  combChunk003,
  combChunk004,
  combChunk005,
  combChunk006,
  combChunk007,
  combChunk008,
  combChunk009,
  combChunk010,
  combChunk011,
  combChunk012,
  combChunk013,
  combChunk014,
  combChunk015,
  combChunk016,
  combChunk017,
  combChunk018,
  combChunk019,
  combChunk020,
  combChunk021,
  combChunk022,
  combChunk023,
  combChunk024,
  combChunk025,
  combChunk026,
  combChunk027,
  combChunk028,
  combChunk029,
  combChunk030,
  combChunk031,
  combChunk032,
  combChunk033,
  combChunk034,
  combChunk035,
  combChunk036,
  combChunk037,
  combChunk038,
  combChunk039,
  combChunk040,
  combChunk041,
  combChunk042,
  combChunk043,
  combChunk044,
  combChunk045,
  combChunk046,
  combChunk047,
  combChunk048
)

  // Each helper constructs at most 32 Apps.
  private def heapChunk000: Seq[Vec[Atom]] = Seq(
// AExp0
appBuilder( // 0
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(17, false, false),
ptrBuilder(1, false, false),
intBuilder(1993),
),
appBuilder( // 1
ptrBuilder(20, false, false),
comBuilder(2,0),
),
appBuilder( // 2
comBuilder(4,3),
intBuilder(111),
comBuilder(2,0),
),
appBuilder( // 3
comBuilder(4,3),
intBuilder(109),
ptrBuilder(2, false, false),
),
appBuilder( // 4
comBuilder(4,3),
intBuilder(101),
ptrBuilder(3, false, false),
),
appBuilder( // 5
comBuilder(4,3),
intBuilder(100),
ptrBuilder(4, false, false),
),
appBuilder( // 6
comBuilder(4,3),
intBuilder(32),
ptrBuilder(5, false, false),
),
appBuilder( // 7
comBuilder(4,3),
intBuilder(84),
ptrBuilder(6, false, false),
),
appBuilder( // 8
comBuilder(4,3),
intBuilder(82),
ptrBuilder(7, false, false),
),
appBuilder( // 9
comBuilder(4,3),
intBuilder(65),
ptrBuilder(8, false, false),
),
appBuilder( // 10
comBuilder(4,3),
intBuilder(85),
ptrBuilder(9, false, false),
),
appBuilder( // 11
comBuilder(4,3),
intBuilder(32),
ptrBuilder(10, false, false),
),
appBuilder( // 12
comBuilder(4,3),
intBuilder(115),
ptrBuilder(11, false, false),
),
appBuilder( // 13
comBuilder(4,3),
intBuilder(111),
ptrBuilder(12, false, false),
),
appBuilder( // 14
comBuilder(4,3),
intBuilder(114),
ptrBuilder(13, false, false),
),
appBuilder( // 15
comBuilder(4,3),
intBuilder(117),
ptrBuilder(14, false, false),
),
appBuilder( // 16
comBuilder(4,3),
intBuilder(79),
ptrBuilder(15, false, false),
),
appBuilder( // 17
comBuilder(1,17),
ptrBuilder(16, false, false),
),
// AExp1
appBuilder( // 18
comBuilder(4,13),
comBuilder(2,9),
ptrBuilder(19, false, false),
comBuilder(1,11),
),
appBuilder( // 19
comBuilder(3,14),
ptrBuilder(18, false, false),
),
// AExp2
appBuilder( // 20
comBuilder(3,26),
ptrBuilder(36, false, false),
ptrBuilder(30, false, false),
),
appBuilder( // 21
comBuilder(4,3),
intBuilder(33),
comBuilder(2,0),
),
appBuilder( // 22
comBuilder(4,3),
intBuilder(119),
ptrBuilder(21, false, false),
),
appBuilder( // 23
comBuilder(1,55),
ptrBuilder(22, false, false),
),
appBuilder( // 24
comBuilder(1,53),
ptrBuilder(23, false, false),
),
appBuilder( // 25
comBuilder(1,51),
ptrBuilder(24, false, false),
),
appBuilder( // 26
comBuilder(1,49),
ptrBuilder(25, false, false),
),
appBuilder( // 27
comBuilder(1,47),
ptrBuilder(26, false, false),
),
appBuilder( // 28
comBuilder(2,45),
ptrBuilder(27, false, false),
),
appBuilder( // 29
comBuilder(2,44),
ptrBuilder(28, false, false),
),
appBuilder( // 30
comBuilder(2,36),
ptrBuilder(29, false, false),
),
appBuilder( // 31
comBuilder(4,3),
intBuilder(32),
comBuilder(2,0),
),
  )
  private def heapChunk001: Seq[Vec[Atom]] = Seq(
appBuilder( // 32
comBuilder(4,3),
intBuilder(62),
ptrBuilder(31, false, false),
),
appBuilder( // 33
comBuilder(1,34),
ptrBuilder(32, false, false),
),
appBuilder( // 34
comBuilder(1,32),
ptrBuilder(33, false, false),
),
appBuilder( // 35
comBuilder(1,30),
ptrBuilder(34, false, false),
),
appBuilder( // 36
comBuilder(2,28),
ptrBuilder(35, false, false),
),
// AExp3
appBuilder( // 37
comBuilder(3,57),
ptrBuilder(47, false, false),
),
appBuilder( // 38
comBuilder(4,3),
intBuilder(8),
comBuilder(2,0),
),
appBuilder( // 39
comBuilder(4,3),
intBuilder(32),
ptrBuilder(38, false, false),
),
appBuilder( // 40
comBuilder(1,105),
ptrBuilder(39, false, false),
),
appBuilder( // 41
comBuilder(3,103),
ptrBuilder(40, false, false),
),
appBuilder( // 42
comBuilder(4,101),
ptrBuilder(41, false, false),
),
appBuilder( // 43
comBuilder(5,98),
ptrBuilder(42, false, false),
),
appBuilder( // 44
comBuilder(5,84),
ptrBuilder(43, false, false),
),
appBuilder( // 45
comBuilder(4,76),
ptrBuilder(44, false, false),
),
appBuilder( // 46
comBuilder(4,63),
ptrBuilder(45, false, false),
),
appBuilder( // 47
comBuilder(3,60),
ptrBuilder(46, false, false),
),
// AExp4
appBuilder( // 48
comBuilder(1,16),
ptrBuilder(18, false, false),
ptrBuilder(49, false, false),
comBuilder(1,107),
),
appBuilder( // 49
ioBuilder(false),
intBuilder(0),
),
// AExp5
appBuilder( // 50
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(54, false, false),
ptrBuilder(52, false, false),
),
appBuilder( // 51
comBuilder(1,0),
intBuilder(10),
),
appBuilder( // 52
ptrBuilder(55, false, false),
ptrBuilder(51, false, false),
),
appBuilder( // 53
comBuilder(1,0),
intBuilder(13),
),
appBuilder( // 54
ptrBuilder(55, false, false),
ptrBuilder(53, false, false),
),
// AExp6
appBuilder( // 55
ioBuilder(true),
intBuilder(4),
),
// AExp7
appBuilder( // 56
comBuilder(2,147),
ptrBuilder(112, false, false),
ptrBuilder(106, false, false),
),
appBuilder( // 57
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(115, false, false),
ptrBuilder(119, false, false),
),
appBuilder( // 58
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(57, false, false),
comBuilder(1,189),
),
appBuilder( // 59
comBuilder(4,3),
intBuilder(114),
comBuilder(2,0),
),
appBuilder( // 60
comBuilder(4,3),
intBuilder(97),
ptrBuilder(59, false, false),
),
appBuilder( // 61
comBuilder(4,3),
intBuilder(115),
ptrBuilder(60, false, false),
),
appBuilder( // 62
comBuilder(4,3),
intBuilder(101),
ptrBuilder(61, false, false),
),
appBuilder( // 63
comBuilder(4,3),
intBuilder(97),
ptrBuilder(62, false, false),
),
  )
  private def heapChunk002: Seq[Vec[Atom]] = Seq(
appBuilder( // 64
comBuilder(4,3),
intBuilder(99),
ptrBuilder(63, false, false),
),
appBuilder( // 65
comBuilder(1,192),
ptrBuilder(64, false, false),
ptrBuilder(58, false, false),
),
appBuilder( // 66
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(115, false, false),
ptrBuilder(131, false, false),
),
appBuilder( // 67
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(66, false, false),
comBuilder(1,183),
),
appBuilder( // 68
comBuilder(4,3),
intBuilder(115),
comBuilder(2,0),
),
appBuilder( // 69
comBuilder(4,3),
intBuilder(105),
ptrBuilder(68, false, false),
),
appBuilder( // 70
comBuilder(4,3),
intBuilder(100),
ptrBuilder(69, false, false),
),
appBuilder( // 71
comBuilder(4,3),
intBuilder(114),
ptrBuilder(70, false, false),
),
appBuilder( // 72
comBuilder(4,3),
intBuilder(97),
ptrBuilder(71, false, false),
),
appBuilder( // 73
comBuilder(4,3),
intBuilder(116),
ptrBuilder(72, false, false),
),
appBuilder( // 74
comBuilder(1,192),
ptrBuilder(73, false, false),
ptrBuilder(67, false, false),
),
appBuilder( // 75
comBuilder(2,147),
ptrBuilder(74, false, false),
ptrBuilder(65, false, false),
),
appBuilder( // 76
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(115, false, false),
ptrBuilder(119, false, false),
),
appBuilder( // 77
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(76, false, false),
comBuilder(1,178),
),
appBuilder( // 78
comBuilder(4,3),
intBuilder(98),
comBuilder(2,0),
),
appBuilder( // 79
comBuilder(4,3),
intBuilder(105),
ptrBuilder(78, false, false),
),
appBuilder( // 80
comBuilder(4,3),
intBuilder(102),
ptrBuilder(79, false, false),
),
appBuilder( // 81
comBuilder(1,192),
ptrBuilder(80, false, false),
ptrBuilder(77, false, false),
),
appBuilder( // 82
comBuilder(2,147),
ptrBuilder(81, false, false),
ptrBuilder(75, false, false),
),
appBuilder( // 83
comBuilder(4,3),
intBuilder(33),
comBuilder(2,0),
),
appBuilder( // 84
comBuilder(4,3),
intBuilder(111),
ptrBuilder(83, false, false),
),
appBuilder( // 85
comBuilder(4,3),
intBuilder(108),
ptrBuilder(84, false, false),
),
appBuilder( // 86
comBuilder(4,3),
intBuilder(108),
ptrBuilder(85, false, false),
),
appBuilder( // 87
comBuilder(4,3),
intBuilder(101),
ptrBuilder(86, false, false),
),
appBuilder( // 88
comBuilder(4,3),
intBuilder(104),
ptrBuilder(87, false, false),
),
appBuilder( // 89
comBuilder(3,36),
ptrBuilder(88, false, false),
),
appBuilder( // 90
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(89, false, false),
),
appBuilder( // 91
comBuilder(4,3),
intBuilder(105),
comBuilder(2,0),
),
appBuilder( // 92
comBuilder(4,3),
intBuilder(104),
ptrBuilder(91, false, false),
),
appBuilder( // 93
comBuilder(1,192),
ptrBuilder(92, false, false),
ptrBuilder(90, false, false),
),
appBuilder( // 94
comBuilder(2,147),
ptrBuilder(93, false, false),
ptrBuilder(82, false, false),
),
appBuilder( // 95
comBuilder(4,3),
intBuilder(33),
comBuilder(2,0),
),
  )
  private def heapChunk003: Seq[Vec[Atom]] = Seq(
appBuilder( // 96
comBuilder(4,3),
intBuilder(105),
ptrBuilder(95, false, false),
),
appBuilder( // 97
comBuilder(4,3),
intBuilder(104),
ptrBuilder(96, false, false),
),
appBuilder( // 98
comBuilder(3,36),
ptrBuilder(97, false, false),
),
appBuilder( // 99
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(98, false, false),
),
appBuilder( // 100
comBuilder(4,3),
intBuilder(111),
comBuilder(2,0),
),
appBuilder( // 101
comBuilder(4,3),
intBuilder(108),
ptrBuilder(100, false, false),
),
appBuilder( // 102
comBuilder(4,3),
intBuilder(108),
ptrBuilder(101, false, false),
),
appBuilder( // 103
comBuilder(4,3),
intBuilder(101),
ptrBuilder(102, false, false),
),
appBuilder( // 104
comBuilder(4,3),
intBuilder(104),
ptrBuilder(103, false, false),
),
appBuilder( // 105
comBuilder(1,192),
ptrBuilder(104, false, false),
ptrBuilder(99, false, false),
),
appBuilder( // 106
comBuilder(2,147),
ptrBuilder(105, false, false),
ptrBuilder(94, false, false),
),
appBuilder( // 107
comBuilder(1,25),
ptrBuilder(113, false, false),
comBuilder(2,1),
),
appBuilder( // 108
comBuilder(4,3),
intBuilder(101),
comBuilder(2,0),
),
appBuilder( // 109
comBuilder(4,3),
intBuilder(109),
ptrBuilder(108, false, false),
),
appBuilder( // 110
comBuilder(4,3),
intBuilder(97),
ptrBuilder(109, false, false),
),
appBuilder( // 111
comBuilder(4,3),
intBuilder(103),
ptrBuilder(110, false, false),
),
appBuilder( // 112
comBuilder(1,192),
ptrBuilder(111, false, false),
ptrBuilder(107, false, false),
),
// AExp8
appBuilder( // 113
comBuilder(4,13),
comBuilder(2,132),
ptrBuilder(114, false, false),
comBuilder(1,136),
),
appBuilder( // 114
comBuilder(3,14),
ptrBuilder(113, false, false),
),
// AExp9
appBuilder( // 115
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(118, false, false),
ptrBuilder(116, false, false),
),
appBuilder( // 116
comBuilder(1,25),
ptrBuilder(113, false, false),
comBuilder(1,0),
),
appBuilder( // 117
comBuilder(1,162),
comBuilder(1,164),
),
appBuilder( // 118
comBuilder(1,154),
ptrBuilder(117, false, false),
),
// AExp10
appBuilder( // 119
comBuilder(2,147),
ptrBuilder(129, false, false),
ptrBuilder(125, false, false),
),
appBuilder( // 120
comBuilder(1,209),
comBuilder(2,0),
),
appBuilder( // 121
comBuilder(1,209),
comBuilder(2,0),
),
appBuilder( // 122
comBuilder(1,0),
intBuilder(43),
),
appBuilder( // 123
comBuilder(1,205),
ptrBuilder(122, false, false),
),
appBuilder( // 124
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(123, false, false),
ptrBuilder(121, false, false),
),
appBuilder( // 125
comBuilder(2,147),
ptrBuilder(124, false, false),
ptrBuilder(120, false, false),
),
appBuilder( // 126
comBuilder(1,209),
comBuilder(2,1),
),
appBuilder( // 127
comBuilder(1,0),
intBuilder(45),
),
  )
  private def heapChunk004: Seq[Vec[Atom]] = Seq(
appBuilder( // 128
comBuilder(1,205),
ptrBuilder(127, false, false),
),
appBuilder( // 129
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(128, false, false),
ptrBuilder(126, false, false),
),
// AExp11
appBuilder( // 130
comBuilder(1,0),
comBuilder(1,254),
),
// AExp12
appBuilder( // 131
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(148, false, false),
ptrBuilder(145, false, false),
),
appBuilder( // 132
comBuilder(1,0),
intBuilder(93),
),
appBuilder( // 133
comBuilder(1,205),
ptrBuilder(132, false, false),
),
appBuilder( // 134
comBuilder(3,303),
ptrBuilder(133, false, false),
),
appBuilder( // 135
comBuilder(1,0),
intBuilder(44),
),
appBuilder( // 136
comBuilder(1,205),
ptrBuilder(135, false, false),
),
appBuilder( // 137
comBuilder(1,299),
ptrBuilder(136, false, false),
),
appBuilder( // 138
comBuilder(1,297),
ptrBuilder(137, false, false),
),
appBuilder( // 139
comBuilder(3,295),
ptrBuilder(138, false, false),
ptrBuilder(134, false, false),
),
appBuilder( // 140
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(119, false, false),
ptrBuilder(139, false, false),
),
appBuilder( // 141
comBuilder(1,25),
ptrBuilder(113, false, false),
comBuilder(2,0),
),
appBuilder( // 142
comBuilder(1,0),
intBuilder(93),
),
appBuilder( // 143
comBuilder(1,205),
ptrBuilder(142, false, false),
),
appBuilder( // 144
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(143, false, false),
ptrBuilder(141, false, false),
),
appBuilder( // 145
comBuilder(2,147),
ptrBuilder(144, false, false),
ptrBuilder(140, false, false),
),
appBuilder( // 146
comBuilder(1,0),
intBuilder(91),
),
appBuilder( // 147
comBuilder(1,205),
ptrBuilder(146, false, false),
),
appBuilder( // 148
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(147, false, false),
ptrBuilder(149, false, false),
),
// AExp13
appBuilder( // 149
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(152, false, false),
ptrBuilder(150, false, false),
),
appBuilder( // 150
comBuilder(1,25),
ptrBuilder(113, false, false),
comBuilder(1,0),
),
appBuilder( // 151
comBuilder(1,162),
comBuilder(1,164),
),
appBuilder( // 152
comBuilder(1,139),
ptrBuilder(151, false, false),
),
// AExp14
appBuilder( // 153
comBuilder(3,306),
ptrBuilder(199, false, false),
ptrBuilder(176, false, false),
),
appBuilder( // 154
comBuilder(4,3),
intBuilder(10),
comBuilder(2,0),
),
appBuilder( // 155
comBuilder(4,3),
intBuilder(13),
ptrBuilder(154, false, false),
),
appBuilder( // 156
comBuilder(1,394),
ptrBuilder(155, false, false),
),
appBuilder( // 157
comBuilder(1,392),
ptrBuilder(156, false, false),
),
appBuilder( // 158
comBuilder(1,390),
ptrBuilder(157, false, false),
),
appBuilder( // 159
comBuilder(1,388),
ptrBuilder(158, false, false),
),
  )
  private def heapChunk005: Seq[Vec[Atom]] = Seq(
appBuilder( // 160
comBuilder(1,386),
ptrBuilder(159, false, false),
),
appBuilder( // 161
comBuilder(1,384),
ptrBuilder(160, false, false),
),
appBuilder( // 162
comBuilder(1,382),
ptrBuilder(161, false, false),
),
appBuilder( // 163
comBuilder(1,380),
ptrBuilder(162, false, false),
),
appBuilder( // 164
comBuilder(1,378),
ptrBuilder(163, false, false),
),
appBuilder( // 165
comBuilder(1,376),
ptrBuilder(164, false, false),
),
appBuilder( // 166
comBuilder(1,374),
ptrBuilder(165, false, false),
),
appBuilder( // 167
comBuilder(1,372),
ptrBuilder(166, false, false),
),
appBuilder( // 168
comBuilder(1,370),
ptrBuilder(167, false, false),
),
appBuilder( // 169
comBuilder(1,368),
ptrBuilder(168, false, false),
),
appBuilder( // 170
comBuilder(1,366),
ptrBuilder(169, false, false),
),
appBuilder( // 171
comBuilder(1,364),
ptrBuilder(170, false, false),
),
appBuilder( // 172
comBuilder(1,362),
ptrBuilder(171, false, false),
),
appBuilder( // 173
comBuilder(1,360),
ptrBuilder(172, false, false),
),
appBuilder( // 174
comBuilder(1,358),
ptrBuilder(173, false, false),
),
appBuilder( // 175
comBuilder(1,356),
ptrBuilder(174, false, false),
),
appBuilder( // 176
comBuilder(2,354),
ptrBuilder(175, false, false),
),
appBuilder( // 177
comBuilder(4,3),
intBuilder(46),
comBuilder(2,0),
),
appBuilder( // 178
comBuilder(4,3),
intBuilder(41),
ptrBuilder(177, false, false),
),
appBuilder( // 179
comBuilder(1,347),
ptrBuilder(178, false, false),
),
appBuilder( // 180
comBuilder(1,345),
ptrBuilder(179, false, false),
),
appBuilder( // 181
comBuilder(1,343),
ptrBuilder(180, false, false),
),
appBuilder( // 182
comBuilder(1,341),
ptrBuilder(181, false, false),
),
appBuilder( // 183
comBuilder(1,339),
ptrBuilder(182, false, false),
),
appBuilder( // 184
comBuilder(1,337),
ptrBuilder(183, false, false),
),
appBuilder( // 185
comBuilder(1,335),
ptrBuilder(184, false, false),
),
appBuilder( // 186
comBuilder(1,333),
ptrBuilder(185, false, false),
),
appBuilder( // 187
comBuilder(1,331),
ptrBuilder(186, false, false),
),
appBuilder( // 188
comBuilder(1,329),
ptrBuilder(187, false, false),
),
appBuilder( // 189
comBuilder(1,327),
ptrBuilder(188, false, false),
),
appBuilder( // 190
comBuilder(1,325),
ptrBuilder(189, false, false),
),
appBuilder( // 191
comBuilder(1,323),
ptrBuilder(190, false, false),
),
  )
  private def heapChunk006: Seq[Vec[Atom]] = Seq(
appBuilder( // 192
comBuilder(1,321),
ptrBuilder(191, false, false),
),
appBuilder( // 193
comBuilder(1,319),
ptrBuilder(192, false, false),
),
appBuilder( // 194
comBuilder(1,317),
ptrBuilder(193, false, false),
),
appBuilder( // 195
comBuilder(1,315),
ptrBuilder(194, false, false),
),
appBuilder( // 196
comBuilder(1,313),
ptrBuilder(195, false, false),
),
appBuilder( // 197
comBuilder(1,311),
ptrBuilder(196, false, false),
),
appBuilder( // 198
comBuilder(1,309),
ptrBuilder(197, false, false),
),
appBuilder( // 199
comBuilder(2,308),
ptrBuilder(198, false, false),
),
// AExp15
appBuilder( // 200
comBuilder(2,401),
ptrBuilder(205, false, false),
),
appBuilder( // 201
comBuilder(4,3),
intBuilder(10),
comBuilder(2,0),
),
appBuilder( // 202
comBuilder(4,3),
intBuilder(13),
ptrBuilder(201, false, false),
),
appBuilder( // 203
comBuilder(2,408),
ptrBuilder(202, false, false),
),
appBuilder( // 204
comBuilder(3,405),
ptrBuilder(203, false, false),
),
appBuilder( // 205
comBuilder(3,403),
ptrBuilder(204, false, false),
),
// AExp16
appBuilder( // 206
comBuilder(2,36),
ptrBuilder(219, false, false),
),
appBuilder( // 207
comBuilder(4,3),
intBuilder(32),
comBuilder(2,0),
),
appBuilder( // 208
comBuilder(4,3),
intBuilder(62),
ptrBuilder(207, false, false),
),
appBuilder( // 209
comBuilder(1,428),
ptrBuilder(208, false, false),
),
appBuilder( // 210
comBuilder(2,425),
ptrBuilder(209, false, false),
),
appBuilder( // 211
comBuilder(3,422),
ptrBuilder(210, false, false),
),
appBuilder( // 212
comBuilder(4,3),
intBuilder(32),
comBuilder(2,0),
),
appBuilder( // 213
comBuilder(4,3),
intBuilder(45),
ptrBuilder(212, false, false),
),
appBuilder( // 214
comBuilder(1,420),
ptrBuilder(213, false, false),
),
appBuilder( // 215
comBuilder(4,417),
ptrBuilder(214, false, false),
ptrBuilder(211, false, false),
),
appBuilder( // 216
comBuilder(4,414),
ptrBuilder(215, false, false),
),
appBuilder( // 217
comBuilder(4,3),
intBuilder(32),
comBuilder(2,0),
),
appBuilder( // 218
comBuilder(4,3),
intBuilder(32),
ptrBuilder(217, false, false),
),
appBuilder( // 219
comBuilder(5,411),
ptrBuilder(218, false, false),
ptrBuilder(216, false, false),
),
// AExp17
appBuilder( // 220
comBuilder(2,430),
ptrBuilder(222, false, false),
),
appBuilder( // 221
comBuilder(4,3),
intBuilder(45),
comBuilder(2,0),
),
appBuilder( // 222
comBuilder(4,3),
intBuilder(45),
ptrBuilder(221, false, false),
),
// AExp18
appBuilder( // 223
comBuilder(2,431),
ptrBuilder(232, false, false),
),
  )
  private def heapChunk007: Seq[Vec[Atom]] = Seq(
appBuilder( // 224
comBuilder(4,3),
intBuilder(45),
comBuilder(2,0),
),
appBuilder( // 225
comBuilder(1,0),
ptrBuilder(224, false, false),
),
appBuilder( // 226
comBuilder(3,456),
ptrBuilder(225, false, false),
),
appBuilder( // 227
comBuilder(4,3),
intBuilder(45),
comBuilder(2,0),
),
appBuilder( // 228
comBuilder(1,0),
ptrBuilder(227, false, false),
),
appBuilder( // 229
comBuilder(3,449),
ptrBuilder(228, false, false),
),
appBuilder( // 230
comBuilder(4,439),
ptrBuilder(229, false, false),
ptrBuilder(226, false, false),
),
appBuilder( // 231
comBuilder(3,255),
ptrBuilder(230, false, false),
),
appBuilder( // 232
comBuilder(2,437),
ptrBuilder(231, false, false),
),
// AExp19
appBuilder( // 233
comBuilder(1,154),
ptrBuilder(234, false, false),
),
appBuilder( // 234
comBuilder(1,162),
comBuilder(1,579),
),
// AExp20
appBuilder( // 235
comBuilder(4,761),
ptrBuilder(243, false, false),
ptrBuilder(237, false, false),
),
appBuilder( // 236
comBuilder(4,3),
intBuilder(72),
comBuilder(2,0),
),
appBuilder( // 237
comBuilder(1,759),
ptrBuilder(236, false, false),
),
appBuilder( // 238
comBuilder(4,3),
intBuilder(59),
comBuilder(2,0),
),
appBuilder( // 239
comBuilder(1,759),
ptrBuilder(238, false, false),
),
appBuilder( // 240
comBuilder(4,3),
intBuilder(91),
comBuilder(2,0),
),
appBuilder( // 241
comBuilder(4,3),
intBuilder(27),
ptrBuilder(240, false, false),
),
appBuilder( // 242
comBuilder(2,772),
ptrBuilder(241, false, false),
),
appBuilder( // 243
comBuilder(3,768),
ptrBuilder(242, false, false),
ptrBuilder(239, false, false),
),
// AExp21
appBuilder( // 244
comBuilder(6,789),
ptrBuilder(255, false, false),
ptrBuilder(248, false, false),
),
appBuilder( // 245
comBuilder(4,3),
intBuilder(109),
comBuilder(2,0),
),
appBuilder( // 246
comBuilder(4,3),
intBuilder(48),
ptrBuilder(245, false, false),
),
appBuilder( // 247
comBuilder(1,810),
ptrBuilder(246, false, false),
),
appBuilder( // 248
comBuilder(2,809),
ptrBuilder(247, false, false),
),
appBuilder( // 249
comBuilder(4,3),
intBuilder(109),
comBuilder(2,0),
),
appBuilder( // 250
comBuilder(4,3),
intBuilder(55),
ptrBuilder(249, false, false),
),
appBuilder( // 251
comBuilder(1,807),
ptrBuilder(250, false, false),
),
appBuilder( // 252
comBuilder(2,806),
ptrBuilder(251, false, false),
),
appBuilder( // 253
comBuilder(4,803),
ptrBuilder(252, false, false),
),
appBuilder( // 254
comBuilder(5,796),
ptrBuilder(253, false, false),
),
appBuilder( // 255
comBuilder(4,794),
ptrBuilder(254, false, false),
),
  )
  private def heapChunk008: Seq[Vec[Atom]] = Seq(
// AExp22
appBuilder( // 256
comBuilder(4,645),
ptrBuilder(318, false, false),
ptrBuilder(293, false, false),
),
appBuilder( // 257
comBuilder(4,3),
intBuilder(116),
comBuilder(2,0),
),
appBuilder( // 258
comBuilder(4,3),
intBuilder(105),
ptrBuilder(257, false, false),
),
appBuilder( // 259
comBuilder(1,754),
ptrBuilder(258, false, false),
),
appBuilder( // 260
comBuilder(1,752),
ptrBuilder(259, false, false),
),
appBuilder( // 261
comBuilder(1,750),
ptrBuilder(260, false, false),
),
appBuilder( // 262
comBuilder(1,748),
ptrBuilder(261, false, false),
),
appBuilder( // 263
comBuilder(1,746),
ptrBuilder(262, false, false),
),
appBuilder( // 264
comBuilder(1,744),
ptrBuilder(263, false, false),
),
appBuilder( // 265
comBuilder(1,742),
ptrBuilder(264, false, false),
),
appBuilder( // 266
comBuilder(1,740),
ptrBuilder(265, false, false),
),
appBuilder( // 267
comBuilder(1,738),
ptrBuilder(266, false, false),
),
appBuilder( // 268
comBuilder(1,736),
ptrBuilder(267, false, false),
),
appBuilder( // 269
comBuilder(1,734),
ptrBuilder(268, false, false),
),
appBuilder( // 270
comBuilder(1,732),
ptrBuilder(269, false, false),
),
appBuilder( // 271
comBuilder(1,730),
ptrBuilder(270, false, false),
),
appBuilder( // 272
comBuilder(1,728),
ptrBuilder(271, false, false),
),
appBuilder( // 273
comBuilder(1,726),
ptrBuilder(272, false, false),
),
appBuilder( // 274
comBuilder(1,724),
ptrBuilder(273, false, false),
),
appBuilder( // 275
comBuilder(1,722),
ptrBuilder(274, false, false),
),
appBuilder( // 276
comBuilder(1,720),
ptrBuilder(275, false, false),
),
appBuilder( // 277
comBuilder(1,718),
ptrBuilder(276, false, false),
),
appBuilder( // 278
comBuilder(1,716),
ptrBuilder(277, false, false),
),
appBuilder( // 279
comBuilder(1,714),
ptrBuilder(278, false, false),
),
appBuilder( // 280
comBuilder(1,712),
ptrBuilder(279, false, false),
),
appBuilder( // 281
comBuilder(1,710),
ptrBuilder(280, false, false),
),
appBuilder( // 282
comBuilder(1,708),
ptrBuilder(281, false, false),
),
appBuilder( // 283
comBuilder(1,706),
ptrBuilder(282, false, false),
),
appBuilder( // 284
comBuilder(1,704),
ptrBuilder(283, false, false),
),
appBuilder( // 285
comBuilder(1,702),
ptrBuilder(284, false, false),
),
appBuilder( // 286
comBuilder(1,700),
ptrBuilder(285, false, false),
),
appBuilder( // 287
comBuilder(1,698),
ptrBuilder(286, false, false),
),
  )
  private def heapChunk009: Seq[Vec[Atom]] = Seq(
appBuilder( // 288
comBuilder(1,696),
ptrBuilder(287, false, false),
),
appBuilder( // 289
comBuilder(1,694),
ptrBuilder(288, false, false),
),
appBuilder( // 290
comBuilder(1,692),
ptrBuilder(289, false, false),
),
appBuilder( // 291
comBuilder(1,690),
ptrBuilder(290, false, false),
),
appBuilder( // 292
comBuilder(1,688),
ptrBuilder(291, false, false),
),
appBuilder( // 293
comBuilder(1,686),
ptrBuilder(292, false, false),
),
appBuilder( // 294
comBuilder(4,3),
intBuilder(32),
comBuilder(2,0),
),
appBuilder( // 295
comBuilder(4,3),
intBuilder(58),
ptrBuilder(294, false, false),
),
appBuilder( // 296
comBuilder(1,684),
ptrBuilder(295, false, false),
),
appBuilder( // 297
comBuilder(1,682),
ptrBuilder(296, false, false),
),
appBuilder( // 298
comBuilder(1,680),
ptrBuilder(297, false, false),
),
appBuilder( // 299
comBuilder(1,678),
ptrBuilder(298, false, false),
),
appBuilder( // 300
comBuilder(1,676),
ptrBuilder(299, false, false),
),
appBuilder( // 301
comBuilder(1,674),
ptrBuilder(300, false, false),
),
appBuilder( // 302
comBuilder(4,3),
intBuilder(71),
comBuilder(2,0),
),
appBuilder( // 303
comBuilder(4,3),
intBuilder(78),
ptrBuilder(302, false, false),
),
appBuilder( // 304
comBuilder(1,672),
ptrBuilder(303, false, false),
),
appBuilder( // 305
comBuilder(1,670),
ptrBuilder(304, false, false),
),
appBuilder( // 306
comBuilder(4,3),
intBuilder(32),
comBuilder(2,0),
),
appBuilder( // 307
comBuilder(4,3),
intBuilder(68),
ptrBuilder(306, false, false),
),
appBuilder( // 308
comBuilder(1,668),
ptrBuilder(307, false, false),
),
appBuilder( // 309
comBuilder(1,666),
ptrBuilder(308, false, false),
),
appBuilder( // 310
comBuilder(3,663),
ptrBuilder(309, false, false),
ptrBuilder(305, false, false),
),
appBuilder( // 311
comBuilder(4,3),
intBuilder(75),
comBuilder(2,0),
),
appBuilder( // 312
comBuilder(4,3),
intBuilder(50),
ptrBuilder(311, false, false),
),
appBuilder( // 313
comBuilder(1,661),
ptrBuilder(312, false, false),
),
appBuilder( // 314
comBuilder(1,658),
ptrBuilder(313, false, false),
),
appBuilder( // 315
comBuilder(2,656),
ptrBuilder(314, false, false),
),
appBuilder( // 316
comBuilder(3,286),
ptrBuilder(315, false, false),
ptrBuilder(310, false, false),
),
appBuilder( // 317
comBuilder(3,653),
ptrBuilder(316, false, false),
ptrBuilder(301, false, false),
),
appBuilder( // 318
comBuilder(3,650),
ptrBuilder(317, false, false),
),
// AExp23
appBuilder( // 319
comBuilder(1,16),
ptrBuilder(18, false, false),
ptrBuilder(320, false, false),
comBuilder(1,985),
),
  )
  private def heapChunk010: Seq[Vec[Atom]] = Seq(
appBuilder( // 320
ioBuilder(false),
intBuilder(8),
),
// AExp24
appBuilder( // 321
comBuilder(1,987),
comBuilder(3,994),
),
// AExp25
appBuilder( // 322
comBuilder(3,1131),
ptrBuilder(324, false, false),
),
appBuilder( // 323
comBuilder(1,1373),
comBuilder(1,0),
comBuilder(1,1420),
),
appBuilder( // 324
comBuilder(3,1136),
ptrBuilder(323, false, false),
),
// AExp26
appBuilder( // 325
comBuilder(2,642),
intBuilder(80),
comBuilder(1,644),
),
// AExp27
appBuilder( // 326
comBuilder(1,759),
ptrBuilder(344, false, false),
),
appBuilder( // 327
comBuilder(4,3),
intBuilder(108),
comBuilder(2,0),
),
appBuilder( // 328
comBuilder(4,3),
intBuilder(57),
ptrBuilder(327, false, false),
),
appBuilder( // 329
comBuilder(4,3),
intBuilder(52),
ptrBuilder(328, false, false),
),
appBuilder( // 330
comBuilder(4,3),
intBuilder(48),
ptrBuilder(329, false, false),
),
appBuilder( // 331
comBuilder(4,3),
intBuilder(49),
ptrBuilder(330, false, false),
),
appBuilder( // 332
comBuilder(4,3),
intBuilder(63),
ptrBuilder(331, false, false),
),
appBuilder( // 333
comBuilder(4,3),
intBuilder(91),
ptrBuilder(332, false, false),
),
appBuilder( // 334
comBuilder(4,3),
intBuilder(27),
ptrBuilder(333, false, false),
),
appBuilder( // 335
comBuilder(4,3),
intBuilder(104),
ptrBuilder(334, false, false),
),
appBuilder( // 336
comBuilder(4,3),
intBuilder(53),
ptrBuilder(335, false, false),
),
appBuilder( // 337
comBuilder(4,3),
intBuilder(50),
ptrBuilder(336, false, false),
),
appBuilder( // 338
comBuilder(4,3),
intBuilder(63),
ptrBuilder(337, false, false),
),
appBuilder( // 339
comBuilder(4,3),
intBuilder(91),
ptrBuilder(338, false, false),
),
appBuilder( // 340
comBuilder(4,3),
intBuilder(27),
ptrBuilder(339, false, false),
),
appBuilder( // 341
comBuilder(4,3),
intBuilder(109),
ptrBuilder(340, false, false),
),
appBuilder( // 342
comBuilder(4,3),
intBuilder(48),
ptrBuilder(341, false, false),
),
appBuilder( // 343
comBuilder(4,3),
intBuilder(91),
ptrBuilder(342, false, false),
),
appBuilder( // 344
comBuilder(4,3),
intBuilder(27),
ptrBuilder(343, false, false),
),
// AExp28
appBuilder( // 345
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(408, false, false),
ptrBuilder(386, false, false),
),
appBuilder( // 346
comBuilder(4,3),
intBuilder(41),
comBuilder(2,0),
),
appBuilder( // 347
comBuilder(4,3),
intBuilder(48),
ptrBuilder(346, false, false),
),
appBuilder( // 348
comBuilder(4,3),
intBuilder(56),
ptrBuilder(347, false, false),
),
appBuilder( // 349
comBuilder(4,3),
intBuilder(32),
ptrBuilder(348, false, false),
),
appBuilder( // 350
comBuilder(4,3),
intBuilder(120),
ptrBuilder(349, false, false),
),
appBuilder( // 351
comBuilder(4,3),
intBuilder(32),
ptrBuilder(350, false, false),
),
  )
  private def heapChunk011: Seq[Vec[Atom]] = Seq(
appBuilder( // 352
comBuilder(4,3),
intBuilder(48),
ptrBuilder(351, false, false),
),
appBuilder( // 353
comBuilder(4,3),
intBuilder(48),
ptrBuilder(352, false, false),
),
appBuilder( // 354
comBuilder(4,3),
intBuilder(49),
ptrBuilder(353, false, false),
),
appBuilder( // 355
comBuilder(4,3),
intBuilder(40),
ptrBuilder(354, false, false),
),
appBuilder( // 356
comBuilder(4,3),
intBuilder(32),
ptrBuilder(355, false, false),
),
appBuilder( // 357
comBuilder(4,3),
intBuilder(101),
ptrBuilder(356, false, false),
),
appBuilder( // 358
comBuilder(4,3),
intBuilder(102),
ptrBuilder(357, false, false),
),
appBuilder( // 359
comBuilder(4,3),
intBuilder(105),
ptrBuilder(358, false, false),
),
appBuilder( // 360
comBuilder(4,3),
intBuilder(76),
ptrBuilder(359, false, false),
),
appBuilder( // 361
comBuilder(4,3),
intBuilder(32),
ptrBuilder(360, false, false),
),
appBuilder( // 362
comBuilder(4,3),
intBuilder(102),
ptrBuilder(361, false, false),
),
appBuilder( // 363
comBuilder(4,3),
intBuilder(111),
ptrBuilder(362, false, false),
),
appBuilder( // 364
comBuilder(4,3),
intBuilder(32),
ptrBuilder(363, false, false),
),
appBuilder( // 365
comBuilder(4,3),
intBuilder(101),
ptrBuilder(364, false, false),
),
appBuilder( // 366
comBuilder(4,3),
intBuilder(109),
ptrBuilder(365, false, false),
),
appBuilder( // 367
comBuilder(4,3),
intBuilder(97),
ptrBuilder(366, false, false),
),
appBuilder( // 368
comBuilder(4,3),
intBuilder(71),
ptrBuilder(367, false, false),
),
appBuilder( // 369
comBuilder(4,3),
intBuilder(32),
ptrBuilder(368, false, false),
),
appBuilder( // 370
comBuilder(4,3),
intBuilder(115),
ptrBuilder(369, false, false),
),
appBuilder( // 371
comBuilder(4,3),
intBuilder(39),
ptrBuilder(370, false, false),
),
appBuilder( // 372
comBuilder(4,3),
intBuilder(121),
ptrBuilder(371, false, false),
),
appBuilder( // 373
comBuilder(4,3),
intBuilder(97),
ptrBuilder(372, false, false),
),
appBuilder( // 374
comBuilder(4,3),
intBuilder(119),
ptrBuilder(373, false, false),
),
appBuilder( // 375
comBuilder(4,3),
intBuilder(110),
ptrBuilder(374, false, false),
),
appBuilder( // 376
comBuilder(4,3),
intBuilder(111),
ptrBuilder(375, false, false),
),
appBuilder( // 377
comBuilder(4,3),
intBuilder(67),
ptrBuilder(376, false, false),
),
appBuilder( // 378
comBuilder(4,3),
intBuilder(32),
ptrBuilder(377, false, false),
),
appBuilder( // 379
comBuilder(4,3),
intBuilder(47),
ptrBuilder(378, false, false),
),
appBuilder( // 380
comBuilder(4,3),
intBuilder(32),
ptrBuilder(379, false, false),
),
appBuilder( // 381
comBuilder(4,3),
intBuilder(115),
ptrBuilder(380, false, false),
),
appBuilder( // 382
comBuilder(4,3),
intBuilder(111),
ptrBuilder(381, false, false),
),
appBuilder( // 383
comBuilder(4,3),
intBuilder(114),
ptrBuilder(382, false, false),
),
  )
  private def heapChunk012: Seq[Vec[Atom]] = Seq(
appBuilder( // 384
comBuilder(4,3),
intBuilder(117),
ptrBuilder(383, false, false),
),
appBuilder( // 385
comBuilder(4,3),
intBuilder(79),
ptrBuilder(384, false, false),
),
appBuilder( // 386
comBuilder(3,864),
intBuilder(1),
intBuilder(1),
ptrBuilder(385, false, false),
),
appBuilder( // 387
comBuilder(4,3),
intBuilder(72),
comBuilder(2,0),
),
appBuilder( // 388
comBuilder(4,3),
intBuilder(91),
ptrBuilder(387, false, false),
),
appBuilder( // 389
comBuilder(4,3),
intBuilder(27),
ptrBuilder(388, false, false),
),
appBuilder( // 390
comBuilder(4,3),
intBuilder(74),
ptrBuilder(389, false, false),
),
appBuilder( // 391
comBuilder(4,3),
intBuilder(50),
ptrBuilder(390, false, false),
),
appBuilder( // 392
comBuilder(4,3),
intBuilder(91),
ptrBuilder(391, false, false),
),
appBuilder( // 393
comBuilder(4,3),
intBuilder(27),
ptrBuilder(392, false, false),
),
appBuilder( // 394
comBuilder(4,3),
intBuilder(108),
ptrBuilder(393, false, false),
),
appBuilder( // 395
comBuilder(4,3),
intBuilder(53),
ptrBuilder(394, false, false),
),
appBuilder( // 396
comBuilder(4,3),
intBuilder(50),
ptrBuilder(395, false, false),
),
appBuilder( // 397
comBuilder(4,3),
intBuilder(63),
ptrBuilder(396, false, false),
),
appBuilder( // 398
comBuilder(4,3),
intBuilder(91),
ptrBuilder(397, false, false),
),
appBuilder( // 399
comBuilder(4,3),
intBuilder(27),
ptrBuilder(398, false, false),
),
appBuilder( // 400
comBuilder(4,3),
intBuilder(104),
ptrBuilder(399, false, false),
),
appBuilder( // 401
comBuilder(4,3),
intBuilder(57),
ptrBuilder(400, false, false),
),
appBuilder( // 402
comBuilder(4,3),
intBuilder(52),
ptrBuilder(401, false, false),
),
appBuilder( // 403
comBuilder(4,3),
intBuilder(48),
ptrBuilder(402, false, false),
),
appBuilder( // 404
comBuilder(4,3),
intBuilder(49),
ptrBuilder(403, false, false),
),
appBuilder( // 405
comBuilder(4,3),
intBuilder(63),
ptrBuilder(404, false, false),
),
appBuilder( // 406
comBuilder(4,3),
intBuilder(91),
ptrBuilder(405, false, false),
),
appBuilder( // 407
comBuilder(4,3),
intBuilder(27),
ptrBuilder(406, false, false),
),
appBuilder( // 408
comBuilder(1,759),
ptrBuilder(407, false, false),
),
// AExp29
appBuilder( // 409
comBuilder(1,0),
comBuilder(1,169),
),
// AExp30
appBuilder( // 410
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(411, false, false),
comBuilder(1,215),
),
appBuilder( // 411
comBuilder(1,162),
comBuilder(1,212),
),
// AExp31
appBuilder( // 412
comBuilder(2,217),
ptrBuilder(415, false, false),
),
appBuilder( // 413
comBuilder(1,0),
comBuilder(5,234),
comBuilder(5,239),
comBuilder(1,242),
comBuilder(2,246),
comBuilder(3,251),
comBuilder(4,253),
),
appBuilder( // 414
comBuilder(4,221),
ptrBuilder(413, false, false),
),
appBuilder( // 415
comBuilder(5,220),
ptrBuilder(414, false, false),
),
  )
  private def heapChunk013: Seq[Vec[Atom]] = Seq(
// AExp32
appBuilder( // 416
comBuilder(4,13),
comBuilder(2,549),
ptrBuilder(417, false, false),
comBuilder(1,551),
),
appBuilder( // 417
comBuilder(3,14),
ptrBuilder(416, false, false),
),
// AExp33
appBuilder( // 418
comBuilder(1,0),
comBuilder(1,555),
),
// AExp34
appBuilder( // 419
comBuilder(1,0),
comBuilder(1,558),
),
  )
  private def combChunk000: Seq[Vec[Atom]] = Seq(
// AExp0
appBuilder( // 0
argBuilder(0, true),
),
// AExp1
appBuilder( // 1
argBuilder(1, true),
),
// AExp2
appBuilder( // 2
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp3
appBuilder( // 3
argBuilder(3, true),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp4
appBuilder( // 4
argBuilder(0, true),
comBuilder(3,1),
),
// AExp5
appBuilder( // 5
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 6
argBuilder(0, true),
argBuilder(1, true),
),
// AExp6
appBuilder( // 7
argBuilder(0, true),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 8
comBuilder(2,5),
argBuilder(1, true),
),
// AExp7
appBuilder( // 9
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 10
comBuilder(3,7),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp8
appBuilder( // 11
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 12
comBuilder(3,2),
argBuilder(0, true),
),
// AExp9
appBuilder( // 13
argBuilder(3, true),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp10
appBuilder( // 14
comBuilder(1,16),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 15
comBuilder(2,0),
argBuilder(2, true),
),
// AExp11
appBuilder( // 16
argBuilder(0, true),
comBuilder(3,0),
),
// AExp12
appBuilder( // 17
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
ptrBuilder(50, false, false),
),
appBuilder( // 18
comBuilder(1,22),
argBuilder(0, true),
),
// AExp13
appBuilder( // 19
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 20
comBuilder(1,22),
argBuilder(1, true),
),
appBuilder( // 21
ptrBuilder(55, false, false),
argBuilder(0, true),
),
// AExp14
appBuilder( // 22
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(2,19),
),
appBuilder( // 23
comBuilder(1,25),
ptrBuilder(18, false, false),
comBuilder(1,0),
),
// AExp15
appBuilder( // 24
argBuilder(2, true),
),
// AExp16
appBuilder( // 25
argBuilder(0, true),
comBuilder(3,24),
),
// AExp17
appBuilder( // 26
comBuilder(1,16),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 27
argBuilder(0, true),
argBuilder(2, true),
),
// AExp18
appBuilder( // 28
comBuilder(1,4),
ptrBuilder(18, false, false),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 29
ptrBuilder(37, false, false),
argBuilder(1, true),
comBuilder(2,0),
),
// AExp19
appBuilder( // 30
comBuilder(1,22),
ptrBuilder(0, true, true),
),
appBuilder( // 31
comBuilder(4,3),
intBuilder(111),
argBuilder(0, true),
),
  )
  private def combChunk001: Seq[Vec[Atom]] = Seq(
// AExp20
appBuilder( // 32
comBuilder(4,3),
intBuilder(117),
ptrBuilder(0, true, true),
),
appBuilder( // 33
comBuilder(4,3),
intBuilder(114),
argBuilder(0, true),
),
// AExp21
appBuilder( // 34
comBuilder(4,3),
intBuilder(111),
ptrBuilder(0, true, true),
),
appBuilder( // 35
comBuilder(4,3),
intBuilder(115),
argBuilder(0, true),
),
// AExp22
appBuilder( // 36
argBuilder(1, true),
argBuilder(0, true),
),
// AExp23
appBuilder( // 37
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 38
ptrBuilder(20, false, false),
argBuilder(1, true),
),
appBuilder( // 39
comBuilder(1,17),
argBuilder(0, true),
),
// AExp24
appBuilder( // 40
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 41
ptrBuilder(20, false, false),
comBuilder(2,0),
),
appBuilder( // 42
comBuilder(1,634),
argBuilder(0, true),
),
// AExp25
appBuilder( // 43
argBuilder(0, true),
comBuilder(2,37),
comBuilder(1,40),
),
// AExp26
appBuilder( // 44
comBuilder(2,124),
ptrBuilder(56, false, false),
argBuilder(1, true),
argBuilder(0, true),
comBuilder(1,43),
),
// AExp27
appBuilder( // 45
comBuilder(1,4),
ptrBuilder(18, false, false),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 46
ptrBuilder(20, false, false),
argBuilder(1, true),
),
// AExp28
appBuilder( // 47
comBuilder(1,17),
ptrBuilder(0, true, true),
),
appBuilder( // 48
comBuilder(4,3),
intBuilder(100),
argBuilder(0, true),
),
// AExp29
appBuilder( // 49
comBuilder(4,3),
intBuilder(111),
ptrBuilder(0, true, true),
),
appBuilder( // 50
comBuilder(4,3),
intBuilder(110),
argBuilder(0, true),
),
// AExp30
appBuilder( // 51
comBuilder(4,3),
intBuilder(39),
ptrBuilder(0, true, true),
),
appBuilder( // 52
comBuilder(4,3),
intBuilder(116),
argBuilder(0, true),
),
// AExp31
appBuilder( // 53
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 54
comBuilder(4,3),
intBuilder(107),
argBuilder(0, true),
),
// AExp32
appBuilder( // 55
comBuilder(4,3),
intBuilder(110),
ptrBuilder(0, true, true),
),
appBuilder( // 56
comBuilder(4,3),
intBuilder(111),
argBuilder(0, true),
),
// AExp33
appBuilder( // 57
comBuilder(1,16),
ptrBuilder(18, false, false),
ptrBuilder(48, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 58
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp34
appBuilder( // 59
argBuilder(0, true),
argBuilder(2, true),
argBuilder(1, true),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
),
// AExp35
appBuilder( // 60
comBuilder(3,59),
ptrBuilder(0, true, true),
ptrBuilder(18, false, false),
),
appBuilder( // 61
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp36
appBuilder( // 62
ptrBuilder(37, false, false),
comBuilder(2,0),
argBuilder(0, true),
),
// AExp37
appBuilder( // 63
comBuilder(1,110),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(0, true),
comBuilder(7,62),
argBuilder(2, true),
argBuilder(3, false),
ptrBuilder(18, false, false),
),
  )
  private def combChunk002: Seq[Vec[Atom]] = Seq(
appBuilder( // 64
prmBuilder("=="),
argBuilder(3, false),
intBuilder(10),
),
// AExp38
appBuilder( // 65
argBuilder(0, true),
argBuilder(2, true),
argBuilder(1, true),
),
// AExp39
appBuilder( // 66
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(5, false),
),
appBuilder( // 67
argBuilder(1, true),
argBuilder(4, true),
argBuilder(5, false),
argBuilder(6, true),
),
// AExp40
appBuilder( // 68
prmBuilder("=="),
argBuilder(4, true),
intBuilder(13),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(5, true),
argBuilder(6, true),
argBuilder(3, true),
),
appBuilder( // 69
comBuilder(7,66),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp41
appBuilder( // 70
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(50, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 71
comBuilder(1,25),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp42
appBuilder( // 72
argBuilder(1, true),
ptrBuilder(0, true, true),
comBuilder(2,1),
),
appBuilder( // 73
comBuilder(1,116),
argBuilder(0, true),
),
// AExp43
appBuilder( // 74
comBuilder(7,70),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 75
comBuilder(2,72),
argBuilder(2, true),
),
// AExp44
appBuilder( // 76
comBuilder(3,65),
ptrBuilder(0, true, true),
argBuilder(2, false),
),
appBuilder( // 77
comBuilder(7,68),
comBuilder(3,65),
argBuilder(0, true),
comBuilder(3,74),
argBuilder(1, true),
argBuilder(2, false),
argBuilder(3, true),
),
// AExp45
appBuilder( // 78
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(50, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 79
comBuilder(1,25),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp46
appBuilder( // 80
argBuilder(1, true),
ptrBuilder(0, true, true),
comBuilder(2,0),
),
appBuilder( // 81
comBuilder(1,116),
argBuilder(0, true),
),
// AExp47
appBuilder( // 82
comBuilder(5,78),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 83
comBuilder(2,80),
argBuilder(2, true),
),
// AExp48
appBuilder( // 84
prmBuilder("=="),
argBuilder(2, true),
intBuilder(10),
argBuilder(0, true),
comBuilder(3,82),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(1, true),
),
// AExp49
appBuilder( // 85
ptrBuilder(37, false, false),
comBuilder(2,0),
),
// AExp50
appBuilder( // 86
ptrBuilder(55, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 87
comBuilder(1,0),
argBuilder(0, true),
),
// AExp51
appBuilder( // 88
comBuilder(4,3),
ptrBuilder(0, true, true),
),
appBuilder( // 89
comBuilder(1,0),
argBuilder(0, true),
),
// AExp52
appBuilder( // 90
ptrBuilder(37, false, false),
comBuilder(2,0),
ptrBuilder(0, true, true),
),
appBuilder( // 91
comBuilder(1,88),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp53
appBuilder( // 92
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 93
comBuilder(2,90),
argBuilder(1, false),
argBuilder(2, true),
),
appBuilder( // 94
comBuilder(1,86),
argBuilder(1, false),
),
// AExp54
appBuilder( // 95
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
comBuilder(2,85),
comBuilder(3,92),
argBuilder(2, true),
argBuilder(1, false),
argBuilder(0, true),
),
  )
  private def combChunk003: Seq[Vec[Atom]] = Seq(
appBuilder( // 96
prmBuilder("<="),
argBuilder(1, false),
intBuilder(126),
),
appBuilder( // 97
prmBuilder(">="),
argBuilder(1, false),
intBuilder(32),
),
// AExp55
appBuilder( // 98
comBuilder(1,112),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
comBuilder(3,95),
argBuilder(0, true),
argBuilder(3, true),
argBuilder(4, false),
),
appBuilder( // 99
prmBuilder("=="),
argBuilder(4, false),
intBuilder(127),
),
appBuilder( // 100
prmBuilder("=="),
argBuilder(4, false),
intBuilder(8),
),
// AExp56
appBuilder( // 101
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 102
ptrBuilder(37, false, false),
comBuilder(2,0),
comBuilder(2,0),
),
// AExp57
appBuilder( // 103
comBuilder(1,4),
ptrBuilder(18, false, false),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 104
ptrBuilder(37, false, false),
comBuilder(2,0),
argBuilder(2, true),
),
// AExp58
appBuilder( // 105
comBuilder(1,22),
ptrBuilder(0, true, true),
),
appBuilder( // 106
comBuilder(4,3),
intBuilder(8),
argBuilder(0, true),
),
// AExp59
appBuilder( // 107
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 108
comBuilder(1,0),
argBuilder(0, true),
),
// AExp60
appBuilder( // 109
comBuilder(2,0),
),
// AExp61
appBuilder( // 110
argBuilder(0, true),
comBuilder(1,109),
comBuilder(1,0),
),
// AExp62
appBuilder( // 111
comBuilder(2,1),
),
// AExp63
appBuilder( // 112
argBuilder(0, true),
comBuilder(1,0),
comBuilder(1,111),
),
// AExp64
appBuilder( // 113
argBuilder(3, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 114
comBuilder(4,3),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp65
appBuilder( // 115
argBuilder(1, true),
comBuilder(2,0),
comBuilder(4,113),
argBuilder(2, true),
argBuilder(0, true),
),
// AExp66
appBuilder( // 116
yBuilder(),
comBuilder(3,115),
argBuilder(0, true),
comBuilder(2,0),
),
// AExp67
appBuilder( // 117
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 118
comBuilder(1,25),
ptrBuilder(113, false, false),
argBuilder(0, true),
),
appBuilder( // 119
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(149, false, false),
ptrBuilder(409, false, false),
),
// AExp68
appBuilder( // 120
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
comBuilder(1,117),
),
appBuilder( // 121
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(149, false, false),
argBuilder(0, true),
),
// AExp69
appBuilder( // 122
comBuilder(3,138),
argBuilder(0, true),
),
// AExp70
appBuilder( // 123
argBuilder(0, true),
comBuilder(2,122),
),
// AExp71
appBuilder( // 124
comBuilder(1,0),
ptrBuilder(0, true, true),
argBuilder(1, true),
comBuilder(2,0),
comBuilder(1,123),
),
appBuilder( // 125
comBuilder(1,120),
argBuilder(0, true),
),
// AExp72
appBuilder( // 126
comBuilder(2,0),
),
// AExp73
appBuilder( // 127
comBuilder(1,0),
ptrBuilder(0, true, true),
),
  )
  private def combChunk004: Seq[Vec[Atom]] = Seq(
appBuilder( // 128
argBuilder(0, true),
argBuilder(1, true),
),
// AExp74
appBuilder( // 129
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 130
comBuilder(2,127),
argBuilder(1, true),
),
// AExp75
appBuilder( // 131
argBuilder(0, true),
argBuilder(2, true),
comBuilder(1,126),
comBuilder(2,129),
argBuilder(1, true),
),
// AExp76
appBuilder( // 132
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 133
comBuilder(3,131),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp77
appBuilder( // 134
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 135
comBuilder(3,2),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp78
appBuilder( // 136
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 137
comBuilder(2,134),
argBuilder(0, true),
),
// AExp79
appBuilder( // 138
argBuilder(2, true),
argBuilder(0, true),
),
// AExp80
appBuilder( // 139
comBuilder(2,147),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 140
comBuilder(1,25),
ptrBuilder(113, false, false),
comBuilder(2,0),
),
appBuilder( // 141
comBuilder(1,154),
argBuilder(0, true),
),
// AExp81
appBuilder( // 142
argBuilder(0, true),
argBuilder(1, true),
),
// AExp82
appBuilder( // 143
argBuilder(3, true),
),
// AExp83
appBuilder( // 144
argBuilder(2, false),
comBuilder(3,142),
comBuilder(4,143),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, false),
),
// AExp84
appBuilder( // 145
comBuilder(3,144),
argBuilder(1, true),
argBuilder(2, false),
ptrBuilder(0, true, true),
),
appBuilder( // 146
argBuilder(0, true),
argBuilder(2, false),
),
// AExp85
appBuilder( // 147
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 148
comBuilder(3,145),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp86
appBuilder( // 149
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 150
comBuilder(4,3),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp87
appBuilder( // 151
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 152
comBuilder(2,149),
argBuilder(1, true),
),
appBuilder( // 153
comBuilder(1,139),
argBuilder(0, true),
),
// AExp88
appBuilder( // 154
comBuilder(1,16),
ptrBuilder(113, false, false),
argBuilder(0, false),
ptrBuilder(0, true, true),
),
appBuilder( // 155
comBuilder(2,151),
argBuilder(0, false),
),
// AExp89
appBuilder( // 156
comBuilder(2,0),
),
// AExp90
appBuilder( // 157
comBuilder(2,0),
),
// AExp91
appBuilder( // 158
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 159
comBuilder(3,2),
argBuilder(0, true),
argBuilder(1, true),
),
  )
  private def combChunk005: Seq[Vec[Atom]] = Seq(
// AExp92
appBuilder( // 160
argBuilder(2, true),
argBuilder(0, false),
comBuilder(2,157),
comBuilder(2,158),
argBuilder(0, false),
argBuilder(1, true),
),
// AExp93
appBuilder( // 161
argBuilder(1, true),
comBuilder(1,156),
comBuilder(3,160),
argBuilder(0, true),
),
// AExp94
appBuilder( // 162
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 163
comBuilder(2,161),
argBuilder(0, true),
),
// AExp95
appBuilder( // 164
comBuilder(1,112),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 165
prmBuilder("=="),
argBuilder(0, false),
intBuilder(9),
),
appBuilder( // 166
prmBuilder("=="),
argBuilder(0, false),
intBuilder(32),
),
// AExp96
appBuilder( // 167
argBuilder(0, true),
comBuilder(1,0),
comBuilder(2,0),
),
// AExp97
appBuilder( // 168
comBuilder(2,0),
),
// AExp98
appBuilder( // 169
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(2,168),
),
appBuilder( // 170
comBuilder(3,138),
comBuilder(1,167),
),
// AExp99
appBuilder( // 171
ptrBuilder(130, false, false),
),
// AExp100
appBuilder( // 172
comBuilder(1,270),
ptrBuilder(0, true, true),
),
appBuilder( // 173
comBuilder(1,294),
argBuilder(0, true),
),
// AExp101
appBuilder( // 174
comBuilder(3,36),
ptrBuilder(0, true, true),
),
appBuilder( // 175
comBuilder(1,172),
argBuilder(0, true),
),
// AExp102
appBuilder( // 176
comBuilder(1,25),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 177
comBuilder(1,174),
argBuilder(1, true),
),
// AExp103
appBuilder( // 178
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
comBuilder(2,171),
comBuilder(2,176),
ptrBuilder(113, false, false),
argBuilder(0, false),
),
appBuilder( // 179
prmBuilder("<="),
argBuilder(0, false),
intBuilder(40),
),
appBuilder( // 180
prmBuilder(">="),
argBuilder(0, false),
intBuilder(0),
),
// AExp104
appBuilder( // 181
comBuilder(3,36),
ptrBuilder(0, true, true),
),
appBuilder( // 182
ptrBuilder(153, false, false),
argBuilder(0, true),
),
// AExp105
appBuilder( // 183
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 184
comBuilder(1,181),
argBuilder(0, true),
),
// AExp106
appBuilder( // 185
comBuilder(3,36),
ptrBuilder(0, true, true),
),
appBuilder( // 186
comBuilder(1,582),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp107
appBuilder( // 187
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 188
comBuilder(2,185),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp108
appBuilder( // 189
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 190
comBuilder(2,187),
argBuilder(0, true),
),
appBuilder( // 191
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(115, false, false),
ptrBuilder(233, false, false),
),
  )
  private def combChunk006: Seq[Vec[Atom]] = Seq(
// AExp109
appBuilder( // 192
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 193
comBuilder(1,202),
argBuilder(0, true),
),
// AExp110
appBuilder( // 194
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 195
comBuilder(1,202),
argBuilder(1, true),
),
appBuilder( // 196
comBuilder(1,205),
argBuilder(0, true),
),
// AExp111
appBuilder( // 197
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 198
comBuilder(4,3),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp112
appBuilder( // 199
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 200
comBuilder(2,197),
argBuilder(0, false),
argBuilder(1, false),
),
appBuilder( // 201
comBuilder(2,194),
argBuilder(0, false),
argBuilder(1, false),
),
// AExp113
appBuilder( // 202
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(2,199),
),
appBuilder( // 203
comBuilder(1,25),
ptrBuilder(113, false, false),
comBuilder(2,0),
),
// AExp114
appBuilder( // 204
prmBuilder("=="),
argBuilder(1, true),
argBuilder(0, true),
),
// AExp115
appBuilder( // 205
comBuilder(1,162),
ptrBuilder(0, true, true),
),
appBuilder( // 206
comBuilder(2,204),
argBuilder(0, true),
),
// AExp116
appBuilder( // 207
ptrBuilder(412, false, false),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(130, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 208
comBuilder(1,25),
ptrBuilder(113, false, false),
),
// AExp117
appBuilder( // 209
comBuilder(1,16),
ptrBuilder(113, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 210
comBuilder(2,207),
argBuilder(0, true),
),
appBuilder( // 211
comBuilder(1,154),
ptrBuilder(410, false, false),
),
// AExp118
appBuilder( // 212
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 213
prmBuilder("<="),
argBuilder(0, false),
intBuilder(57),
),
appBuilder( // 214
prmBuilder(">="),
argBuilder(0, false),
intBuilder(48),
),
// AExp119
appBuilder( // 215
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 216
prmBuilder("-"),
argBuilder(0, true),
intBuilder(48),
),
// AExp120
appBuilder( // 217
yBuilder(),
ptrBuilder(0, true, true),
intBuilder(0),
),
appBuilder( // 218
argBuilder(0, true),
argBuilder(1, true),
),
// AExp121
appBuilder( // 219
comBuilder(3,138),
argBuilder(0, true),
),
// AExp122
appBuilder( // 220
argBuilder(4, true),
comBuilder(3,219),
argBuilder(0, true),
argBuilder(3, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp123
appBuilder( // 221
argBuilder(0, true),
argBuilder(3, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp124
appBuilder( // 222
argBuilder(5, true),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(6, true),
argBuilder(4, true),
),
// AExp125
appBuilder( // 223
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
  )
  private def combChunk007: Seq[Vec[Atom]] = Seq(
appBuilder( // 224
prmBuilder(">"),
argBuilder(1, true),
intBuilder(5),
),
appBuilder( // 225
prmBuilder("=="),
argBuilder(0, true),
intBuilder(26843545),
),
// AExp126
appBuilder( // 226
prmBuilder("+"),
ptrBuilder(0, true, true),
),
appBuilder( // 227
prmBuilder("*"),
argBuilder(0, true),
intBuilder(10),
),
// AExp127
appBuilder( // 228
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 229
comBuilder(1,226),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp128
appBuilder( // 230
comBuilder(2,0),
),
// AExp129
appBuilder( // 231
comBuilder(1,112),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
comBuilder(3,228),
comBuilder(4,230),
argBuilder(2, true),
argBuilder(0, false),
argBuilder(1, false),
),
appBuilder( // 232
comBuilder(2,223),
argBuilder(0, false),
argBuilder(1, false),
),
appBuilder( // 233
prmBuilder(">"),
argBuilder(0, false),
intBuilder(26843545),
),
// AExp130
appBuilder( // 234
comBuilder(7,222),
comBuilder(3,231),
ptrBuilder(0, true, true),
),
appBuilder( // 235
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
// AExp131
appBuilder( // 236
comBuilder(1,112),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(6, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp132
appBuilder( // 237
comBuilder(7,236),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, false),
),
appBuilder( // 238
argBuilder(1, true),
argBuilder(5, false),
),
// AExp133
appBuilder( // 239
comBuilder(6,237),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, false),
),
appBuilder( // 240
argBuilder(1, true),
argBuilder(4, false),
),
appBuilder( // 241
argBuilder(0, true),
argBuilder(4, false),
),
// AExp134
appBuilder( // 242
prmBuilder("<"),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 243
prmBuilder("-"),
intBuilder(0),
intBuilder(26843545),
),
// AExp135
appBuilder( // 244
prmBuilder("=="),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 245
prmBuilder("-"),
intBuilder(0),
intBuilder(26843545),
),
// AExp136
appBuilder( // 246
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 247
prmBuilder(">"),
argBuilder(1, true),
intBuilder(6),
),
appBuilder( // 248
comBuilder(1,244),
argBuilder(0, true),
),
// AExp137
appBuilder( // 249
prmBuilder("-"),
ptrBuilder(0, true, true),
),
appBuilder( // 250
prmBuilder("*"),
argBuilder(0, true),
intBuilder(10),
),
// AExp138
appBuilder( // 251
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 252
comBuilder(1,249),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp139
appBuilder( // 253
comBuilder(2,0),
),
// AExp140
appBuilder( // 254
comBuilder(2,0),
),
// AExp141
appBuilder( // 255
argBuilder(0, true),
argBuilder(2, false),
ptrBuilder(0, true, true),
),
  )
  private def combChunk008: Seq[Vec[Atom]] = Seq(
appBuilder( // 256
argBuilder(1, true),
argBuilder(2, false),
),
// AExp142
appBuilder( // 257
argBuilder(1, true),
argBuilder(2, true),
argBuilder(0, true),
),
// AExp143
appBuilder( // 258
comBuilder(4,3),
ptrBuilder(0, true, true),
),
appBuilder( // 259
comBuilder(1,0),
argBuilder(0, true),
),
// AExp144
appBuilder( // 260
prmBuilder("+"),
intBuilder(48),
ptrBuilder(0, true, true),
),
appBuilder( // 261
argBuilder(0, true),
comBuilder(2,1),
),
// AExp145
appBuilder( // 262
comBuilder(1,258),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 263
comBuilder(1,260),
argBuilder(1, true),
),
// AExp146
appBuilder( // 264
prmBuilder("=="),
argBuilder(3, false),
intBuilder(0),
comBuilder(3,257),
comBuilder(3,0),
ptrBuilder(0, true, true),
argBuilder(0, true),
argBuilder(3, false),
),
appBuilder( // 265
comBuilder(2,262),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp147
appBuilder( // 266
argBuilder(0, true),
comBuilder(2,0),
),
// AExp148
appBuilder( // 267
comBuilder(3,255),
ptrBuilder(1, true, true),
comBuilder(1,266),
ptrBuilder(0, true, true),
),
appBuilder( // 268
comBuilder(1,284),
argBuilder(1, true),
intBuilder(10),
),
appBuilder( // 269
comBuilder(4,264),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp149
appBuilder( // 270
yBuilder(),
comBuilder(3,267),
argBuilder(0, true),
comBuilder(2,0),
),
// AExp150
appBuilder( // 271
argBuilder(2, true),
intBuilder(0),
argBuilder(0, true),
),
// AExp151
appBuilder( // 272
argBuilder(2, true),
intBuilder(1),
ptrBuilder(0, true, true),
),
appBuilder( // 273
prmBuilder("-"),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp152
appBuilder( // 274
prmBuilder("<="),
argBuilder(2, false),
argBuilder(0, false),
comBuilder(3,271),
comBuilder(3,272),
argBuilder(0, false),
argBuilder(2, false),
),
// AExp153
appBuilder( // 275
argBuilder(3, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 276
prmBuilder("-"),
argBuilder(1, true),
argBuilder(2, true),
),
appBuilder( // 277
prmBuilder("+"),
argBuilder(0, true),
intBuilder(1),
),
// AExp154
appBuilder( // 278
prmBuilder("<="),
argBuilder(0, false),
argBuilder(2, false),
comBuilder(4,3),
comBuilder(4,275),
ptrBuilder(0, true, true),
argBuilder(2, false),
argBuilder(0, false),
),
appBuilder( // 279
prmBuilder("+"),
argBuilder(1, false),
argBuilder(1, false),
),
// AExp155
appBuilder( // 280
comBuilder(1,284),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 281
comBuilder(3,278),
argBuilder(2, true),
),
// AExp156
appBuilder( // 282
prmBuilder("<="),
argBuilder(2, false),
argBuilder(0, false),
comBuilder(3,274),
comBuilder(3,280),
argBuilder(0, false),
argBuilder(2, false),
argBuilder(1, true),
),
// AExp157
appBuilder( // 283
prmBuilder("+"),
argBuilder(0, false),
argBuilder(0, false),
),
// AExp158
appBuilder( // 284
comBuilder(3,255),
ptrBuilder(0, true, true),
comBuilder(1,283),
),
appBuilder( // 285
comBuilder(3,282),
argBuilder(0, true),
),
// AExp159
appBuilder( // 286
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 287
argBuilder(1, true),
argBuilder(2, true),
),
  )
  private def combChunk009: Seq[Vec[Atom]] = Seq(
// AExp160
appBuilder( // 288
argBuilder(1, true),
ptrBuilder(1, true, true),
argBuilder(3, false),
ptrBuilder(0, true, true),
),
appBuilder( // 289
prmBuilder("+"),
argBuilder(0, true),
argBuilder(3, false),
),
appBuilder( // 290
prmBuilder("-"),
argBuilder(2, true),
intBuilder(1),
),
// AExp161
appBuilder( // 291
prmBuilder("=="),
argBuilder(1, false),
intBuilder(0),
comBuilder(4,288),
comBuilder(4,0),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp162
appBuilder( // 292
comBuilder(3,286),
ptrBuilder(0, true, true),
comBuilder(1,0),
),
appBuilder( // 293
comBuilder(3,291),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp163
appBuilder( // 294
yBuilder(),
comBuilder(3,292),
argBuilder(0, true),
intBuilder(0),
intBuilder(1),
),
// AExp164
appBuilder( // 295
comBuilder(1,16),
ptrBuilder(113, false, false),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 296
argBuilder(1, true),
argBuilder(2, true),
),
// AExp165
appBuilder( // 297
comBuilder(1,139),
ptrBuilder(0, true, true),
),
appBuilder( // 298
comBuilder(1,4),
ptrBuilder(113, false, false),
argBuilder(0, true),
ptrBuilder(119, false, false),
),
// AExp166
appBuilder( // 299
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
ptrBuilder(149, false, false),
),
appBuilder( // 300
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(149, false, false),
argBuilder(0, true),
),
// AExp167
appBuilder( // 301
comBuilder(1,25),
ptrBuilder(113, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 302
comBuilder(4,3),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp168
appBuilder( // 303
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 304
comBuilder(2,301),
argBuilder(1, true),
argBuilder(2, true),
),
appBuilder( // 305
comBuilder(1,4),
ptrBuilder(113, false, false),
ptrBuilder(149, false, false),
argBuilder(0, true),
),
// AExp169
appBuilder( // 306
argBuilder(2, false),
argBuilder(0, true),
comBuilder(3,24),
ptrBuilder(0, true, true),
),
appBuilder( // 307
argBuilder(1, true),
argBuilder(2, false),
),
// AExp170
appBuilder( // 308
comBuilder(4,3),
intBuilder(84),
argBuilder(0, true),
),
// AExp171
appBuilder( // 309
comBuilder(4,3),
intBuilder(65),
ptrBuilder(0, true, true),
),
appBuilder( // 310
comBuilder(4,3),
intBuilder(82),
argBuilder(0, true),
),
// AExp172
appBuilder( // 311
comBuilder(4,3),
intBuilder(68),
ptrBuilder(0, true, true),
),
appBuilder( // 312
comBuilder(4,3),
intBuilder(73),
argBuilder(0, true),
),
// AExp173
appBuilder( // 313
comBuilder(4,3),
intBuilder(83),
ptrBuilder(0, true, true),
),
appBuilder( // 314
comBuilder(4,3),
intBuilder(58),
argBuilder(0, true),
),
// AExp174
appBuilder( // 315
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 316
comBuilder(4,3),
intBuilder(97),
argBuilder(0, true),
),
// AExp175
appBuilder( // 317
comBuilder(4,3),
intBuilder(110),
ptrBuilder(0, true, true),
),
appBuilder( // 318
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp176
appBuilder( // 319
comBuilder(4,3),
intBuilder(101),
ptrBuilder(0, true, true),
),
  )
  private def combChunk010: Seq[Vec[Atom]] = Seq(
appBuilder( // 320
comBuilder(4,3),
intBuilder(109),
argBuilder(0, true),
),
// AExp177
appBuilder( // 321
comBuilder(4,3),
intBuilder(112),
ptrBuilder(0, true, true),
),
appBuilder( // 322
comBuilder(4,3),
intBuilder(116),
argBuilder(0, true),
),
// AExp178
appBuilder( // 323
comBuilder(4,3),
intBuilder(121),
ptrBuilder(0, true, true),
),
appBuilder( // 324
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp179
appBuilder( // 325
comBuilder(4,3),
intBuilder(116),
ptrBuilder(0, true, true),
),
appBuilder( // 326
comBuilder(4,3),
intBuilder(105),
argBuilder(0, true),
),
// AExp180
appBuilder( // 327
comBuilder(4,3),
intBuilder(109),
ptrBuilder(0, true, true),
),
appBuilder( // 328
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp181
appBuilder( // 329
comBuilder(4,3),
intBuilder(108),
ptrBuilder(0, true, true),
),
appBuilder( // 330
comBuilder(4,3),
intBuilder(105),
argBuilder(0, true),
),
// AExp182
appBuilder( // 331
comBuilder(4,3),
intBuilder(110),
ptrBuilder(0, true, true),
),
appBuilder( // 332
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp183
appBuilder( // 333
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 334
comBuilder(4,3),
intBuilder(40),
argBuilder(0, true),
),
// AExp184
appBuilder( // 335
comBuilder(4,3),
intBuilder(110),
ptrBuilder(0, true, true),
),
appBuilder( // 336
comBuilder(4,3),
intBuilder(111),
argBuilder(0, true),
),
// AExp185
appBuilder( // 337
comBuilder(4,3),
intBuilder(116),
ptrBuilder(0, true, true),
),
appBuilder( // 338
comBuilder(4,3),
intBuilder(104),
argBuilder(0, true),
),
// AExp186
appBuilder( // 339
comBuilder(4,3),
intBuilder(105),
ptrBuilder(0, true, true),
),
appBuilder( // 340
comBuilder(4,3),
intBuilder(110),
argBuilder(0, true),
),
// AExp187
appBuilder( // 341
comBuilder(4,3),
intBuilder(103),
ptrBuilder(0, true, true),
),
appBuilder( // 342
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp188
appBuilder( // 343
comBuilder(4,3),
intBuilder(116),
ptrBuilder(0, true, true),
),
appBuilder( // 344
comBuilder(4,3),
intBuilder(111),
argBuilder(0, true),
),
// AExp189
appBuilder( // 345
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 346
comBuilder(4,3),
intBuilder(115),
argBuilder(0, true),
),
// AExp190
appBuilder( // 347
comBuilder(4,3),
intBuilder(101),
ptrBuilder(0, true, true),
),
appBuilder( // 348
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp191
appBuilder( // 349
argBuilder(0, true),
comBuilder(2,0),
comBuilder(2,0),
),
// AExp192
appBuilder( // 350
comBuilder(2,471),
ptrBuilder(0, true, true),
comBuilder(1,349),
),
appBuilder( // 351
comBuilder(1,494),
argBuilder(0, true),
),
  )
  private def combChunk011: Seq[Vec[Atom]] = Seq(
// AExp193
appBuilder( // 352
ptrBuilder(200, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 353
comBuilder(1,350),
argBuilder(0, true),
),
// AExp194
appBuilder( // 354
comBuilder(2,399),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 355
comBuilder(1,352),
argBuilder(1, true),
),
// AExp195
appBuilder( // 356
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 357
comBuilder(4,3),
intBuilder(84),
argBuilder(0, true),
),
// AExp196
appBuilder( // 358
comBuilder(4,3),
intBuilder(65),
ptrBuilder(0, true, true),
),
appBuilder( // 359
comBuilder(4,3),
intBuilder(82),
argBuilder(0, true),
),
// AExp197
appBuilder( // 360
comBuilder(4,3),
intBuilder(68),
ptrBuilder(0, true, true),
),
appBuilder( // 361
comBuilder(4,3),
intBuilder(73),
argBuilder(0, true),
),
// AExp198
appBuilder( // 362
comBuilder(4,3),
intBuilder(83),
ptrBuilder(0, true, true),
),
appBuilder( // 363
comBuilder(4,3),
intBuilder(58),
argBuilder(0, true),
),
// AExp199
appBuilder( // 364
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 365
comBuilder(4,3),
intBuilder(112),
argBuilder(0, true),
),
// AExp200
appBuilder( // 366
comBuilder(4,3),
intBuilder(97),
ptrBuilder(0, true, true),
),
appBuilder( // 367
comBuilder(4,3),
intBuilder(115),
argBuilder(0, true),
),
// AExp201
appBuilder( // 368
comBuilder(4,3),
intBuilder(116),
ptrBuilder(0, true, true),
),
appBuilder( // 369
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp202
appBuilder( // 370
comBuilder(4,3),
intBuilder(112),
ptrBuilder(0, true, true),
),
appBuilder( // 371
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp203
appBuilder( // 372
comBuilder(4,3),
intBuilder(97),
ptrBuilder(0, true, true),
),
appBuilder( // 373
comBuilder(4,3),
intBuilder(107),
argBuilder(0, true),
),
// AExp204
appBuilder( // 374
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 375
comBuilder(4,3),
intBuilder(60),
argBuilder(0, true),
),
// AExp205
appBuilder( // 376
comBuilder(4,3),
intBuilder(45),
ptrBuilder(0, true, true),
),
appBuilder( // 377
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp206
appBuilder( // 378
comBuilder(4,3),
intBuilder(110),
ptrBuilder(0, true, true),
),
appBuilder( // 379
comBuilder(4,3),
intBuilder(111),
argBuilder(0, true),
),
// AExp207
appBuilder( // 380
comBuilder(4,3),
intBuilder(119),
ptrBuilder(0, true, true),
),
appBuilder( // 381
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp208
appBuilder( // 382
comBuilder(4,3),
intBuilder(45),
ptrBuilder(0, true, true),
),
appBuilder( // 383
comBuilder(4,3),
intBuilder(62),
argBuilder(0, true),
),
  )
  private def combChunk012: Seq[Vec[Atom]] = Seq(
// AExp209
appBuilder( // 384
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 385
comBuilder(4,3),
intBuilder(102),
argBuilder(0, true),
),
// AExp210
appBuilder( // 386
comBuilder(4,3),
intBuilder(117),
ptrBuilder(0, true, true),
),
appBuilder( // 387
comBuilder(4,3),
intBuilder(116),
argBuilder(0, true),
),
// AExp211
appBuilder( // 388
comBuilder(4,3),
intBuilder(117),
ptrBuilder(0, true, true),
),
appBuilder( // 389
comBuilder(4,3),
intBuilder(114),
argBuilder(0, true),
),
// AExp212
appBuilder( // 390
comBuilder(4,3),
intBuilder(101),
ptrBuilder(0, true, true),
),
appBuilder( // 391
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp213
appBuilder( // 392
comBuilder(4,3),
intBuilder(112),
ptrBuilder(0, true, true),
),
appBuilder( // 393
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp214
appBuilder( // 394
comBuilder(4,3),
intBuilder(97),
ptrBuilder(0, true, true),
),
appBuilder( // 395
comBuilder(4,3),
intBuilder(107),
argBuilder(0, true),
),
// AExp215
appBuilder( // 396
comBuilder(4,3),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 397
argBuilder(3, true),
argBuilder(1, true),
),
// AExp216
appBuilder( // 398
argBuilder(2, true),
comBuilder(2,0),
comBuilder(4,396),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp217
appBuilder( // 399
yBuilder(),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 400
comBuilder(3,398),
argBuilder(1, true),
),
// AExp218
appBuilder( // 401
argBuilder(1, true),
comBuilder(2,0),
argBuilder(0, true),
),
// AExp219
appBuilder( // 402
ptrBuilder(206, false, false),
argBuilder(0, true),
),
// AExp220
appBuilder( // 403
argBuilder(2, false),
comBuilder(2,402),
comBuilder(4,143),
argBuilder(1, false),
ptrBuilder(0, true, true),
),
appBuilder( // 404
argBuilder(0, true),
argBuilder(1, false),
argBuilder(2, false),
),
// AExp221
appBuilder( // 405
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 406
argBuilder(0, true),
argBuilder(2, true),
),
appBuilder( // 407
ptrBuilder(206, false, false),
argBuilder(1, true),
),
// AExp222
appBuilder( // 408
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 409
ptrBuilder(200, false, false),
argBuilder(1, true),
),
appBuilder( // 410
comBuilder(1,0),
argBuilder(0, true),
),
// AExp223
appBuilder( // 411
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 412
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
appBuilder( // 413
comBuilder(1,0),
argBuilder(0, true),
),
// AExp224
appBuilder( // 414
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 415
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
),
  )
  private def combChunk013: Seq[Vec[Atom]] = Seq(
appBuilder( // 416
ptrBuilder(220, false, false),
argBuilder(1, true),
),
// AExp225
appBuilder( // 417
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 418
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 419
comBuilder(1,0),
argBuilder(0, true),
),
// AExp226
appBuilder( // 420
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 421
comBuilder(4,3),
intBuilder(60),
argBuilder(0, true),
),
// AExp227
appBuilder( // 422
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 423
argBuilder(0, true),
argBuilder(2, true),
),
appBuilder( // 424
ptrBuilder(223, false, false),
argBuilder(1, true),
),
// AExp228
appBuilder( // 425
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 426
ptrBuilder(220, false, false),
argBuilder(1, true),
),
appBuilder( // 427
comBuilder(1,0),
argBuilder(0, true),
),
// AExp229
appBuilder( // 428
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 429
comBuilder(4,3),
intBuilder(45),
argBuilder(0, true),
),
// AExp230
appBuilder( // 430
argBuilder(1, true),
argBuilder(0, true),
ptrBuilder(223, false, false),
),
// AExp231
appBuilder( // 431
prmBuilder(">="),
argBuilder(1, false),
intBuilder(0),
argBuilder(0, true),
comBuilder(1,470),
argBuilder(1, false),
),
// AExp232
appBuilder( // 432
argBuilder(0, true),
comBuilder(2,1),
),
// AExp233
appBuilder( // 433
prmBuilder("-"),
intBuilder(0),
ptrBuilder(0, true, true),
),
appBuilder( // 434
prmBuilder("+"),
argBuilder(0, true),
intBuilder(1),
),
// AExp234
appBuilder( // 435
comBuilder(1,284),
ptrBuilder(0, true, true),
intBuilder(10),
),
appBuilder( // 436
comBuilder(1,433),
argBuilder(0, true),
),
// AExp235
appBuilder( // 437
argBuilder(0, true),
comBuilder(1,432),
ptrBuilder(0, true, true),
),
appBuilder( // 438
comBuilder(1,435),
argBuilder(1, true),
),
// AExp236
appBuilder( // 439
prmBuilder("=="),
argBuilder(3, false),
intBuilder(9),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(3, false),
),
appBuilder( // 440
argBuilder(2, true),
comBuilder(2,0),
),
// AExp237
appBuilder( // 441
comBuilder(2,0),
),
// AExp238
appBuilder( // 442
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 443
prmBuilder("+"),
intBuilder(49),
argBuilder(0, true),
),
// AExp239
appBuilder( // 444
comBuilder(4,3),
ptrBuilder(0, true, true),
comBuilder(2,0),
),
appBuilder( // 445
comBuilder(1,442),
argBuilder(0, true),
),
// AExp240
appBuilder( // 446
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 447
comBuilder(1,444),
argBuilder(1, true),
),
  )
  private def combChunk014: Seq[Vec[Atom]] = Seq(
appBuilder( // 448
prmBuilder("=="),
argBuilder(0, false),
intBuilder(0),
comBuilder(1,470),
comBuilder(1,441),
argBuilder(0, false),
),
// AExp241
appBuilder( // 449
comBuilder(2,399),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 450
comBuilder(2,446),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp242
appBuilder( // 451
comBuilder(1,470),
ptrBuilder(0, true, true),
),
appBuilder( // 452
prmBuilder("+"),
argBuilder(0, true),
intBuilder(1),
),
// AExp243
appBuilder( // 453
comBuilder(2,399),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 454
comBuilder(4,3),
intBuilder(48),
comBuilder(2,0),
),
appBuilder( // 455
comBuilder(1,451),
argBuilder(0, true),
),
// AExp244
appBuilder( // 456
comBuilder(2,399),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 457
comBuilder(1,453),
argBuilder(1, true),
),
// AExp245
appBuilder( // 458
comBuilder(4,3),
ptrBuilder(0, true, true),
),
appBuilder( // 459
comBuilder(1,0),
argBuilder(0, true),
),
// AExp246
appBuilder( // 460
prmBuilder("+"),
intBuilder(48),
ptrBuilder(0, true, true),
),
appBuilder( // 461
argBuilder(0, true),
comBuilder(2,1),
),
// AExp247
appBuilder( // 462
comBuilder(1,458),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 463
comBuilder(1,460),
argBuilder(1, true),
),
// AExp248
appBuilder( // 464
prmBuilder("=="),
argBuilder(3, false),
intBuilder(0),
comBuilder(3,257),
comBuilder(3,0),
ptrBuilder(0, true, true),
argBuilder(0, true),
argBuilder(3, false),
),
appBuilder( // 465
comBuilder(2,462),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp249
appBuilder( // 466
argBuilder(0, true),
comBuilder(2,0),
),
// AExp250
appBuilder( // 467
comBuilder(3,255),
ptrBuilder(1, true, true),
comBuilder(1,466),
ptrBuilder(0, true, true),
),
appBuilder( // 468
comBuilder(1,284),
argBuilder(1, true),
intBuilder(10),
),
appBuilder( // 469
comBuilder(4,464),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp251
appBuilder( // 470
yBuilder(),
comBuilder(3,467),
argBuilder(0, true),
comBuilder(2,0),
),
// AExp252
appBuilder( // 471
comBuilder(1,0),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,0),
),
// AExp253
appBuilder( // 472
comBuilder(1,4),
ptrBuilder(416, false, false),
ptrBuilder(0, true, true),
ptrBuilder(419, false, false),
),
appBuilder( // 473
comBuilder(1,4),
ptrBuilder(416, false, false),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp254
appBuilder( // 474
comBuilder(1,565),
ptrBuilder(0, true, true),
),
appBuilder( // 475
comBuilder(2,569),
argBuilder(0, true),
),
// AExp255
appBuilder( // 476
comBuilder(1,577),
ptrBuilder(0, true, true),
),
appBuilder( // 477
comBuilder(2,569),
argBuilder(0, true),
),
// AExp256
appBuilder( // 478
comBuilder(2,472),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 479
comBuilder(1,476),
argBuilder(0, false),
),
  )
  private def combChunk015: Seq[Vec[Atom]] = Seq(
appBuilder( // 480
comBuilder(1,474),
argBuilder(0, false),
),
// AExp257
appBuilder( // 481
comBuilder(1,25),
ptrBuilder(416, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 482
comBuilder(4,3),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp258
appBuilder( // 483
argBuilder(3, true),
argBuilder(1, true),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp259
appBuilder( // 484
comBuilder(2,481),
ptrBuilder(0, true, true),
),
appBuilder( // 485
comBuilder(4,483),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp260
appBuilder( // 486
comBuilder(1,16),
ptrBuilder(416, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 487
comBuilder(3,484),
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 488
comBuilder(1,494),
argBuilder(1, true),
),
// AExp261
appBuilder( // 489
comBuilder(1,16),
ptrBuilder(416, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 490
comBuilder(4,486),
argBuilder(0, false),
argBuilder(1, true),
argBuilder(2, true),
),
appBuilder( // 491
comBuilder(1,478),
argBuilder(0, false),
),
// AExp262
appBuilder( // 492
comBuilder(1,16),
ptrBuilder(416, false, false),
ptrBuilder(418, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 493
comBuilder(3,489),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp263
appBuilder( // 494
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(2,492),
),
appBuilder( // 495
comBuilder(1,25),
ptrBuilder(416, false, false),
comBuilder(2,0),
),
// AExp264
appBuilder( // 496
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 497
comBuilder(3,0),
argBuilder(0, true),
),
// AExp265
appBuilder( // 498
argBuilder(1, true),
comBuilder(2,0),
),
// AExp266
appBuilder( // 499
argBuilder(1, true),
comBuilder(2,1),
),
// AExp267
appBuilder( // 500
argBuilder(2, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 501
argBuilder(1, true),
comBuilder(2,499),
),
appBuilder( // 502
argBuilder(0, true),
comBuilder(5,0),
comBuilder(2,498),
),
// AExp268
appBuilder( // 503
argBuilder(2, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 504
comBuilder(3,500),
argBuilder(0, true),
argBuilder(1, false),
),
appBuilder( // 505
argBuilder(1, false),
comBuilder(2,496),
),
// AExp269
appBuilder( // 506
argBuilder(0, true),
comBuilder(5,24),
),
// AExp270
appBuilder( // 507
comBuilder(3,503),
argBuilder(0, false),
ptrBuilder(0, true, true),
),
appBuilder( // 508
comBuilder(1,506),
argBuilder(0, false),
),
// AExp271
appBuilder( // 509
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, false),
ptrBuilder(0, true, true),
),
appBuilder( // 510
argBuilder(1, true),
argBuilder(4, false),
),
// AExp272
appBuilder( // 511
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(6, false),
),
  )
  private def combChunk016: Seq[Vec[Atom]] = Seq(
appBuilder( // 512
argBuilder(6, false),
argBuilder(2, true),
),
appBuilder( // 513
argBuilder(1, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp273
appBuilder( // 514
argBuilder(0, true),
argBuilder(4, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 515
argBuilder(3, true),
argBuilder(2, true),
),
// AExp274
appBuilder( // 516
argBuilder(6, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
argBuilder(4, true),
),
appBuilder( // 517
argBuilder(5, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 518
argBuilder(0, true),
argBuilder(1, true),
),
// AExp275
appBuilder( // 519
comBuilder(7,516),
argBuilder(0, true),
ptrBuilder(1, true, true),
argBuilder(2, true),
argBuilder(3, true),
ptrBuilder(0, true, true),
argBuilder(6, false),
),
appBuilder( // 520
argBuilder(4, true),
argBuilder(6, false),
),
appBuilder( // 521
argBuilder(1, true),
argBuilder(5, true),
argBuilder(6, false),
),
// AExp276
appBuilder( // 522
argBuilder(2, true),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 523
argBuilder(1, true),
comBuilder(5,1),
),
// AExp277
appBuilder( // 524
argBuilder(1, true),
comBuilder(2,0),
),
// AExp278
appBuilder( // 525
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 526
argBuilder(1, true),
comBuilder(5,143),
),
// AExp279
appBuilder( // 527
argBuilder(4, true),
),
// AExp280
appBuilder( // 528
argBuilder(2, true),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 529
argBuilder(1, true),
comBuilder(5,527),
),
// AExp281
appBuilder( // 530
comBuilder(1,0),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 531
comBuilder(3,528),
argBuilder(1, true),
argBuilder(2, false),
),
appBuilder( // 532
comBuilder(2,525),
argBuilder(0, true),
argBuilder(2, false),
),
// AExp282
appBuilder( // 533
comBuilder(7,519),
argBuilder(0, true),
comBuilder(3,522),
comBuilder(5,24),
comBuilder(2,524),
ptrBuilder(0, true, true),
),
appBuilder( // 534
comBuilder(3,530),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp283
appBuilder( // 535
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 536
comBuilder(3,0),
argBuilder(0, true),
),
// AExp284
appBuilder( // 537
argBuilder(1, true),
comBuilder(2,1),
),
// AExp285
appBuilder( // 538
comBuilder(7,511),
comBuilder(5,514),
ptrBuilder(0, true, true),
comBuilder(2,535),
comBuilder(2,537),
),
appBuilder( // 539
comBuilder(3,533),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp286
appBuilder( // 540
comBuilder(5,509),
ptrBuilder(0, true, true),
),
appBuilder( // 541
comBuilder(3,538),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp287
appBuilder( // 542
argBuilder(0, true),
comBuilder(5,0),
),
// AExp288
appBuilder( // 543
yBuilder(),
ptrBuilder(0, true, true),
),
  )
  private def combChunk017: Seq[Vec[Atom]] = Seq(
appBuilder( // 544
comBuilder(2,540),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(1,542),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp289
appBuilder( // 545
comBuilder(1,507),
ptrBuilder(0, true, true),
),
appBuilder( // 546
comBuilder(4,543),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp290
appBuilder( // 547
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 548
comBuilder(4,545),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp291
appBuilder( // 549
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 550
comBuilder(3,547),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp292
appBuilder( // 551
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 552
comBuilder(3,2),
argBuilder(0, true),
),
// AExp293
appBuilder( // 553
argBuilder(2, true),
argBuilder(1, false),
ptrBuilder(0, true, true),
),
appBuilder( // 554
comBuilder(3,2),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp294
appBuilder( // 555
argBuilder(0, true),
comBuilder(3,553),
),
// AExp295
appBuilder( // 556
argBuilder(2, true),
argBuilder(0, false),
ptrBuilder(0, true, true),
),
appBuilder( // 557
comBuilder(3,2),
argBuilder(0, false),
argBuilder(1, true),
),
// AExp296
appBuilder( // 558
argBuilder(0, true),
comBuilder(3,556),
),
// AExp297
appBuilder( // 559
argBuilder(3, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 560
argBuilder(0, true),
argBuilder(2, true),
),
// AExp298
appBuilder( // 561
argBuilder(3, true),
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 562
comBuilder(4,559),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp299
appBuilder( // 563
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 564
comBuilder(4,561),
argBuilder(0, true),
),
// AExp300
appBuilder( // 565
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 566
comBuilder(2,563),
argBuilder(0, true),
),
// AExp301
appBuilder( // 567
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 568
comBuilder(2,570),
argBuilder(1, true),
argBuilder(0, true),
),
// AExp302
appBuilder( // 569
argBuilder(1, true),
comBuilder(3,138),
comBuilder(2,567),
argBuilder(0, true),
),
// AExp303
appBuilder( // 570
prmBuilder("<="),
argBuilder(0, false),
argBuilder(1, false),
comBuilder(2,1),
comBuilder(2,0),
argBuilder(1, false),
argBuilder(0, false),
),
// AExp304
appBuilder( // 571
argBuilder(3, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 572
argBuilder(0, true),
argBuilder(1, true),
),
// AExp305
appBuilder( // 573
argBuilder(3, true),
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 574
comBuilder(4,571),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp306
appBuilder( // 575
argBuilder(1, true),
ptrBuilder(0, true, true),
),
  )
  private def combChunk018: Seq[Vec[Atom]] = Seq(
appBuilder( // 576
comBuilder(4,573),
argBuilder(0, true),
),
// AExp307
appBuilder( // 577
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 578
comBuilder(2,575),
argBuilder(0, true),
),
// AExp308
appBuilder( // 579
prmBuilder(">"),
argBuilder(0, true),
intBuilder(32),
),
// AExp309
appBuilder( // 580
comBuilder(2,611),
ptrBuilder(0, true, true),
),
appBuilder( // 581
comBuilder(1,623),
argBuilder(0, true),
),
// AExp310
appBuilder( // 582
comBuilder(1,589),
ptrBuilder(0, true, true),
),
appBuilder( // 583
comBuilder(1,580),
argBuilder(0, true),
),
// AExp311
appBuilder( // 584
comBuilder(2,0),
),
// AExp312
appBuilder( // 585
comBuilder(4,3),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 586
argBuilder(3, true),
argBuilder(1, true),
),
appBuilder( // 587
argBuilder(2, true),
argBuilder(0, true),
),
// AExp313
appBuilder( // 588
argBuilder(2, true),
comBuilder(2,584),
comBuilder(4,585),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp314
appBuilder( // 589
yBuilder(),
ptrBuilder(0, true, true),
),
appBuilder( // 590
comBuilder(3,588),
argBuilder(0, true),
),
// AExp315
appBuilder( // 591
prmBuilder("+"),
intBuilder(65),
ptrBuilder(0, true, true),
),
appBuilder( // 592
comBuilder(2,615),
argBuilder(0, true),
intBuilder(26),
),
// AExp316
appBuilder( // 593
prmBuilder("+"),
ptrBuilder(0, true, true),
),
appBuilder( // 594
prmBuilder("-"),
argBuilder(0, true),
intBuilder(65),
),
// AExp317
appBuilder( // 595
comBuilder(1,591),
ptrBuilder(0, true, true),
),
appBuilder( // 596
comBuilder(1,593),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp318
appBuilder( // 597
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 598
comBuilder(2,595),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp319
appBuilder( // 599
prmBuilder("+"),
intBuilder(97),
ptrBuilder(0, true, true),
),
appBuilder( // 600
comBuilder(2,615),
argBuilder(0, true),
intBuilder(26),
),
// AExp320
appBuilder( // 601
prmBuilder("+"),
ptrBuilder(0, true, true),
),
appBuilder( // 602
prmBuilder("-"),
argBuilder(0, true),
intBuilder(97),
),
// AExp321
appBuilder( // 603
comBuilder(1,599),
ptrBuilder(0, true, true),
),
appBuilder( // 604
comBuilder(1,601),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp322
appBuilder( // 605
comBuilder(1,0),
ptrBuilder(0, true, true),
),
appBuilder( // 606
comBuilder(2,603),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp323
appBuilder( // 607
comBuilder(1,110),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
comBuilder(3,24),
comBuilder(3,605),
argBuilder(1, false),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
  )
  private def combChunk019: Seq[Vec[Atom]] = Seq(
appBuilder( // 608
comBuilder(1,0),
argBuilder(1, false),
),
appBuilder( // 609
prmBuilder("<="),
argBuilder(1, false),
intBuilder(122),
),
appBuilder( // 610
prmBuilder(">="),
argBuilder(1, false),
intBuilder(97),
),
// AExp324
appBuilder( // 611
comBuilder(1,110),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
comBuilder(3,24),
comBuilder(3,597),
argBuilder(1, false),
argBuilder(0, false),
ptrBuilder(0, true, true),
),
appBuilder( // 612
comBuilder(2,607),
argBuilder(0, false),
argBuilder(1, false),
),
appBuilder( // 613
prmBuilder("<="),
argBuilder(1, false),
intBuilder(90),
),
appBuilder( // 614
prmBuilder(">="),
argBuilder(1, false),
intBuilder(65),
),
// AExp325
appBuilder( // 615
comBuilder(1,284),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,1),
),
// AExp326
appBuilder( // 616
prmBuilder("-"),
intBuilder(0),
ptrBuilder(0, true, true),
),
appBuilder( // 617
prmBuilder("+"),
argBuilder(0, true),
intBuilder(1),
),
// AExp327
appBuilder( // 618
comBuilder(2,615),
ptrBuilder(0, true, true),
intBuilder(26),
),
appBuilder( // 619
comBuilder(1,616),
argBuilder(0, true),
),
// AExp328
appBuilder( // 620
prmBuilder("-"),
intBuilder(25),
ptrBuilder(0, true, true),
),
appBuilder( // 621
comBuilder(1,618),
argBuilder(0, true),
),
// AExp329
appBuilder( // 622
comBuilder(2,615),
argBuilder(0, true),
intBuilder(26),
),
// AExp330
appBuilder( // 623
prmBuilder(">="),
argBuilder(0, false),
intBuilder(0),
comBuilder(1,620),
comBuilder(1,622),
argBuilder(0, false),
),
// AExp331
appBuilder( // 624
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(345, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 625
comBuilder(2,873),
intBuilder(0),
argBuilder(0, true),
),
// AExp332
appBuilder( // 626
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 627
ptrBuilder(244, false, false),
argBuilder(0, false),
intBuilder(49),
intBuilder(39),
comBuilder(2,1),
),
appBuilder( // 628
comBuilder(1,624),
argBuilder(0, false),
),
// AExp333
appBuilder( // 629
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 630
ptrBuilder(256, false, false),
comBuilder(2,0),
intBuilder(0),
),
appBuilder( // 631
comBuilder(1,626),
argBuilder(0, true),
),
// AExp334
appBuilder( // 632
comBuilder(3,976),
ptrBuilder(0, true, true),
intBuilder(3000),
argBuilder(0, true),
),
appBuilder( // 633
comBuilder(7,1130),
argBuilder(1, true),
intBuilder(49),
intBuilder(39),
comBuilder(2,0),
intBuilder(0),
comBuilder(3,0),
),
// AExp335
appBuilder( // 634
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 635
comBuilder(2,632),
argBuilder(0, true),
ptrBuilder(325, false, false),
),
appBuilder( // 636
comBuilder(1,629),
ptrBuilder(325, false, false),
),
// AExp336
appBuilder( // 637
comBuilder(2,0),
),
// AExp337
appBuilder( // 638
comBuilder(2,642),
ptrBuilder(0, true, true),
),
appBuilder( // 639
prmBuilder("-"),
argBuilder(0, true),
intBuilder(1),
),
  )
  private def combChunk020: Seq[Vec[Atom]] = Seq(
// AExp338
appBuilder( // 640
comBuilder(4,3),
argBuilder(1, false),
ptrBuilder(0, true, true),
),
appBuilder( // 641
comBuilder(1,638),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp339
appBuilder( // 642
prmBuilder("<="),
argBuilder(0, false),
intBuilder(0),
comBuilder(1,0),
comBuilder(1,637),
ptrBuilder(0, true, true),
),
appBuilder( // 643
comBuilder(2,640),
argBuilder(0, false),
argBuilder(1, true),
),
// AExp340
appBuilder( // 644
argBuilder(0, true),
intBuilder(0),
intBuilder(0),
intBuilder(0),
intBuilder(0),
),
// AExp341
appBuilder( // 645
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 646
comBuilder(1,759),
argBuilder(1, true),
),
appBuilder( // 647
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp342
appBuilder( // 648
comBuilder(1,759),
ptrBuilder(0, true, true),
),
appBuilder( // 649
comBuilder(1,787),
argBuilder(0, true),
),
// AExp343
appBuilder( // 650
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 651
comBuilder(1,648),
argBuilder(2, true),
),
appBuilder( // 652
argBuilder(0, true),
argBuilder(1, true),
),
// AExp344
appBuilder( // 653
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 654
comBuilder(1,759),
argBuilder(1, true),
),
appBuilder( // 655
argBuilder(0, true),
argBuilder(2, true),
),
// AExp345
appBuilder( // 656
comBuilder(1,4),
ptrBuilder(18, false, false),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 657
comBuilder(1,759),
argBuilder(1, true),
),
// AExp346
appBuilder( // 658
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 659
comBuilder(1,759),
argBuilder(0, true),
),
appBuilder( // 660
ptrBuilder(235, false, false),
intBuilder(82),
intBuilder(1),
),
// AExp347
appBuilder( // 661
comBuilder(4,3),
intBuilder(27),
ptrBuilder(0, true, true),
),
appBuilder( // 662
comBuilder(4,3),
intBuilder(91),
argBuilder(0, true),
),
// AExp348
appBuilder( // 663
argBuilder(2, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 664
comBuilder(4,3),
intBuilder(82),
argBuilder(1, true),
),
appBuilder( // 665
comBuilder(4,3),
intBuilder(80),
argBuilder(0, true),
),
// AExp349
appBuilder( // 666
comBuilder(4,3),
intBuilder(65),
ptrBuilder(0, true, true),
),
appBuilder( // 667
comBuilder(4,3),
intBuilder(85),
argBuilder(0, true),
),
// AExp350
appBuilder( // 668
comBuilder(4,3),
intBuilder(83),
ptrBuilder(0, true, true),
),
appBuilder( // 669
comBuilder(4,3),
intBuilder(69),
argBuilder(0, true),
),
// AExp351
appBuilder( // 670
comBuilder(4,3),
intBuilder(85),
ptrBuilder(0, true, true),
),
appBuilder( // 671
comBuilder(4,3),
intBuilder(78),
argBuilder(0, true),
),
  )
  private def combChunk021: Seq[Vec[Atom]] = Seq(
// AExp352
appBuilder( // 672
comBuilder(4,3),
intBuilder(78),
ptrBuilder(0, true, true),
),
appBuilder( // 673
comBuilder(4,3),
intBuilder(73),
argBuilder(0, true),
),
// AExp353
appBuilder( // 674
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 675
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp354
appBuilder( // 676
comBuilder(4,3),
intBuilder(71),
ptrBuilder(0, true, true),
),
appBuilder( // 677
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp355
appBuilder( // 678
comBuilder(4,3),
intBuilder(110),
ptrBuilder(0, true, true),
),
appBuilder( // 679
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp356
appBuilder( // 680
comBuilder(4,3),
intBuilder(114),
ptrBuilder(0, true, true),
),
appBuilder( // 681
comBuilder(4,3),
intBuilder(97),
argBuilder(0, true),
),
// AExp357
appBuilder( // 682
comBuilder(4,3),
intBuilder(116),
ptrBuilder(0, true, true),
),
appBuilder( // 683
comBuilder(4,3),
intBuilder(105),
argBuilder(0, true),
),
// AExp358
appBuilder( // 684
comBuilder(4,3),
intBuilder(111),
ptrBuilder(0, true, true),
),
appBuilder( // 685
comBuilder(4,3),
intBuilder(110),
argBuilder(0, true),
),
// AExp359
appBuilder( // 686
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 687
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp360
appBuilder( // 688
comBuilder(4,3),
intBuilder(97),
ptrBuilder(0, true, true),
),
appBuilder( // 689
comBuilder(4,3),
intBuilder(114),
argBuilder(0, true),
),
// AExp361
appBuilder( // 690
comBuilder(4,3),
intBuilder(114),
ptrBuilder(0, true, true),
),
appBuilder( // 691
comBuilder(4,3),
intBuilder(111),
argBuilder(0, true),
),
// AExp362
appBuilder( // 692
comBuilder(4,3),
intBuilder(119),
ptrBuilder(0, true, true),
),
appBuilder( // 693
comBuilder(4,3),
intBuilder(115),
argBuilder(0, true),
),
// AExp363
appBuilder( // 694
comBuilder(4,3),
intBuilder(47),
ptrBuilder(0, true, true),
),
appBuilder( // 695
comBuilder(4,3),
intBuilder(104),
argBuilder(0, true),
),
// AExp364
appBuilder( // 696
comBuilder(4,3),
intBuilder(106),
ptrBuilder(0, true, true),
),
appBuilder( // 697
comBuilder(4,3),
intBuilder(107),
argBuilder(0, true),
),
// AExp365
appBuilder( // 698
comBuilder(4,3),
intBuilder(108),
ptrBuilder(0, true, true),
),
appBuilder( // 699
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp366
appBuilder( // 700
comBuilder(4,3),
intBuilder(109),
ptrBuilder(0, true, true),
),
appBuilder( // 701
comBuilder(4,3),
intBuilder(111),
argBuilder(0, true),
),
// AExp367
appBuilder( // 702
comBuilder(4,3),
intBuilder(118),
ptrBuilder(0, true, true),
),
appBuilder( // 703
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
  )
  private def combChunk022: Seq[Vec[Atom]] = Seq(
// AExp368
appBuilder( // 704
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 705
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp369
appBuilder( // 706
comBuilder(4,3),
intBuilder(111),
ptrBuilder(0, true, true),
),
appBuilder( // 707
comBuilder(4,3),
intBuilder(47),
argBuilder(0, true),
),
// AExp370
appBuilder( // 708
comBuilder(4,3),
intBuilder(45),
ptrBuilder(0, true, true),
),
appBuilder( // 709
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp371
appBuilder( // 710
comBuilder(4,3),
intBuilder(101),
ptrBuilder(0, true, true),
),
appBuilder( // 711
comBuilder(4,3),
intBuilder(100),
argBuilder(0, true),
),
// AExp372
appBuilder( // 712
comBuilder(4,3),
intBuilder(105),
ptrBuilder(0, true, true),
),
appBuilder( // 713
comBuilder(4,3),
intBuilder(116),
argBuilder(0, true),
),
// AExp373
appBuilder( // 714
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 715
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp374
appBuilder( // 716
comBuilder(4,3),
intBuilder(83),
ptrBuilder(0, true, true),
),
appBuilder( // 717
comBuilder(4,3),
intBuilder(80),
argBuilder(0, true),
),
// AExp375
appBuilder( // 718
comBuilder(4,3),
intBuilder(65),
ptrBuilder(0, true, true),
),
appBuilder( // 719
comBuilder(4,3),
intBuilder(67),
argBuilder(0, true),
),
// AExp376
appBuilder( // 720
comBuilder(4,3),
intBuilder(69),
ptrBuilder(0, true, true),
),
appBuilder( // 721
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp377
appBuilder( // 722
comBuilder(4,3),
intBuilder(114),
ptrBuilder(0, true, true),
),
appBuilder( // 723
comBuilder(4,3),
intBuilder(117),
argBuilder(0, true),
),
// AExp378
appBuilder( // 724
comBuilder(4,3),
intBuilder(110),
ptrBuilder(0, true, true),
),
appBuilder( // 725
comBuilder(4,3),
intBuilder(47),
argBuilder(0, true),
),
// AExp379
appBuilder( // 726
comBuilder(4,3),
intBuilder(112),
ptrBuilder(0, true, true),
),
appBuilder( // 727
comBuilder(4,3),
intBuilder(97),
argBuilder(0, true),
),
// AExp380
appBuilder( // 728
comBuilder(4,3),
intBuilder(117),
ptrBuilder(0, true, true),
),
appBuilder( // 729
comBuilder(4,3),
intBuilder(115),
argBuilder(0, true),
),
// AExp381
appBuilder( // 730
comBuilder(4,3),
intBuilder(101),
ptrBuilder(0, true, true),
),
appBuilder( // 731
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp382
appBuilder( // 732
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 733
comBuilder(4,3),
intBuilder(103),
argBuilder(0, true),
),
// AExp383
appBuilder( // 734
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 735
comBuilder(4,3),
intBuilder(103),
argBuilder(0, true),
),
  )
  private def combChunk023: Seq[Vec[Atom]] = Seq(
// AExp384
appBuilder( // 736
comBuilder(4,3),
intBuilder(108),
ptrBuilder(0, true, true),
),
appBuilder( // 737
comBuilder(4,3),
intBuilder(105),
argBuilder(0, true),
),
// AExp385
appBuilder( // 738
comBuilder(4,3),
intBuilder(100),
ptrBuilder(0, true, true),
),
appBuilder( // 739
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp386
appBuilder( // 740
comBuilder(4,3),
intBuilder(114),
ptrBuilder(0, true, true),
),
appBuilder( // 741
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp387
appBuilder( // 742
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 743
comBuilder(4,3),
intBuilder(99),
argBuilder(0, true),
),
// AExp388
appBuilder( // 744
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 745
comBuilder(4,3),
intBuilder(99),
argBuilder(0, true),
),
// AExp389
appBuilder( // 746
comBuilder(4,3),
intBuilder(108),
ptrBuilder(0, true, true),
),
appBuilder( // 747
comBuilder(4,3),
intBuilder(101),
argBuilder(0, true),
),
// AExp390
appBuilder( // 748
comBuilder(4,3),
intBuilder(97),
ptrBuilder(0, true, true),
),
appBuilder( // 749
comBuilder(4,3),
intBuilder(114),
argBuilder(0, true),
),
// AExp391
appBuilder( // 750
comBuilder(4,3),
intBuilder(32),
ptrBuilder(0, true, true),
),
appBuilder( // 751
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp392
appBuilder( // 752
comBuilder(4,3),
intBuilder(113),
ptrBuilder(0, true, true),
),
appBuilder( // 753
comBuilder(4,3),
intBuilder(32),
argBuilder(0, true),
),
// AExp393
appBuilder( // 754
comBuilder(4,3),
intBuilder(113),
ptrBuilder(0, true, true),
),
appBuilder( // 755
comBuilder(4,3),
intBuilder(117),
argBuilder(0, true),
),
// AExp394
appBuilder( // 756
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 757
comBuilder(1,759),
argBuilder(1, true),
),
appBuilder( // 758
ptrBuilder(55, false, false),
argBuilder(0, true),
),
// AExp395
appBuilder( // 759
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(2,756),
),
appBuilder( // 760
comBuilder(1,25),
ptrBuilder(18, false, false),
comBuilder(1,0),
),
// AExp396
appBuilder( // 761
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 762
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp397
appBuilder( // 763
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 764
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 765
comBuilder(1,4),
ptrBuilder(18, false, false),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp398
appBuilder( // 766
comBuilder(1,759),
ptrBuilder(0, true, true),
),
appBuilder( // 767
comBuilder(1,787),
argBuilder(0, true),
),
  )
  private def combChunk024: Seq[Vec[Atom]] = Seq(
// AExp399
appBuilder( // 768
comBuilder(4,763),
ptrBuilder(0, true, true),
argBuilder(1, true),
comBuilder(1,766),
),
appBuilder( // 769
argBuilder(0, true),
argBuilder(2, true),
),
// AExp400
appBuilder( // 770
comBuilder(1,759),
ptrBuilder(0, true, true),
),
appBuilder( // 771
comBuilder(1,787),
argBuilder(0, true),
),
// AExp401
appBuilder( // 772
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 773
comBuilder(1,770),
argBuilder(1, true),
),
appBuilder( // 774
comBuilder(1,759),
argBuilder(0, true),
),
// AExp402
appBuilder( // 775
comBuilder(4,3),
ptrBuilder(0, true, true),
),
appBuilder( // 776
comBuilder(1,0),
argBuilder(0, true),
),
// AExp403
appBuilder( // 777
prmBuilder("+"),
intBuilder(48),
ptrBuilder(0, true, true),
),
appBuilder( // 778
argBuilder(0, true),
comBuilder(2,1),
),
// AExp404
appBuilder( // 779
comBuilder(1,775),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 780
comBuilder(1,777),
argBuilder(1, true),
),
// AExp405
appBuilder( // 781
prmBuilder("=="),
argBuilder(3, false),
intBuilder(0),
comBuilder(3,257),
comBuilder(3,0),
ptrBuilder(0, true, true),
argBuilder(0, true),
argBuilder(3, false),
),
appBuilder( // 782
comBuilder(2,779),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp406
appBuilder( // 783
argBuilder(0, true),
comBuilder(2,0),
),
// AExp407
appBuilder( // 784
comBuilder(3,255),
ptrBuilder(1, true, true),
comBuilder(1,783),
ptrBuilder(0, true, true),
),
appBuilder( // 785
comBuilder(1,284),
argBuilder(1, true),
intBuilder(10),
),
appBuilder( // 786
comBuilder(4,781),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp408
appBuilder( // 787
yBuilder(),
comBuilder(3,784),
argBuilder(0, true),
comBuilder(2,0),
),
// AExp409
appBuilder( // 788
comBuilder(1,25),
argBuilder(0, true),
comBuilder(1,0),
),
// AExp410
appBuilder( // 789
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 790
argBuilder(5, false),
comBuilder(1,788),
argBuilder(1, true),
ptrBuilder(18, false, false),
),
appBuilder( // 791
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, false),
),
// AExp411
appBuilder( // 792
comBuilder(1,812),
ptrBuilder(0, true, true),
),
appBuilder( // 793
comBuilder(3,830),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp412
appBuilder( // 794
argBuilder(0, true),
argBuilder(2, false),
argBuilder(3, false),
ptrBuilder(0, true, true),
),
appBuilder( // 795
comBuilder(3,792),
argBuilder(1, true),
argBuilder(2, false),
argBuilder(3, false),
),
// AExp413
appBuilder( // 796
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 797
ptrBuilder(55, false, false),
argBuilder(3, true),
),
appBuilder( // 798
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(4, true),
),
// AExp414
appBuilder( // 799
ptrBuilder(235, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
  )
  private def combChunk025: Seq[Vec[Atom]] = Seq(
appBuilder( // 800
prmBuilder("+"),
argBuilder(0, true),
intBuilder(1),
),
appBuilder( // 801
prmBuilder("+"),
argBuilder(1, true),
intBuilder(2),
),
// AExp415
appBuilder( // 802
comBuilder(1,25),
argBuilder(0, true),
comBuilder(1,0),
),
// AExp416
appBuilder( // 803
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 804
argBuilder(3, true),
comBuilder(1,802),
argBuilder(0, true),
ptrBuilder(18, false, false),
),
appBuilder( // 805
comBuilder(2,799),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp417
appBuilder( // 806
comBuilder(1,759),
argBuilder(0, true),
),
// AExp418
appBuilder( // 807
comBuilder(4,3),
intBuilder(27),
ptrBuilder(0, true, true),
),
appBuilder( // 808
comBuilder(4,3),
intBuilder(91),
argBuilder(0, true),
),
// AExp419
appBuilder( // 809
comBuilder(1,759),
argBuilder(0, true),
),
// AExp420
appBuilder( // 810
comBuilder(4,3),
intBuilder(27),
ptrBuilder(0, true, true),
),
appBuilder( // 811
comBuilder(4,3),
intBuilder(91),
argBuilder(0, true),
),
// AExp421
appBuilder( // 812
prmBuilder("=="),
argBuilder(0, true),
intBuilder(1),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 813
comBuilder(1,0),
intBuilder(111),
),
appBuilder( // 814
comBuilder(1,0),
intBuilder(45),
),
// AExp422
appBuilder( // 815
comBuilder(1,112),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 816
prmBuilder(">="),
argBuilder(0, false),
intBuilder(80),
),
appBuilder( // 817
prmBuilder("<"),
argBuilder(0, false),
intBuilder(0),
),
// AExp423
appBuilder( // 818
comBuilder(1,112),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 819
comBuilder(1,815),
argBuilder(1, true),
),
appBuilder( // 820
prmBuilder(">="),
argBuilder(0, true),
intBuilder(100),
),
// AExp424
appBuilder( // 821
intBuilder(0),
),
// AExp425
appBuilder( // 822
intBuilder(0),
),
// AExp426
appBuilder( // 823
prmBuilder("=="),
intBuilder(0),
argBuilder(5, false),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(6, false),
),
appBuilder( // 824
argBuilder(2, true),
argBuilder(4, true),
argBuilder(5, false),
argBuilder(6, false),
),
// AExp427
appBuilder( // 825
comBuilder(2,850),
),
// AExp428
appBuilder( // 826
comBuilder(3,830),
argBuilder(0, true),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 827
prmBuilder("-"),
argBuilder(1, true),
intBuilder(1),
),
// AExp429
appBuilder( // 828
argBuilder(0, true),
comBuilder(2,822),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(1, true),
),
appBuilder( // 829
comBuilder(7,823),
comBuilder(3,0),
comBuilder(1,825),
comBuilder(3,826),
),
// AExp430
appBuilder( // 830
comBuilder(1,112),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
comBuilder(1,0),
comBuilder(1,821),
ptrBuilder(0, true, true),
),
appBuilder( // 831
comBuilder(3,828),
argBuilder(0, true),
argBuilder(1, false),
argBuilder(2, false),
),
  )
  private def combChunk026: Seq[Vec[Atom]] = Seq(
appBuilder( // 832
comBuilder(2,818),
argBuilder(1, false),
argBuilder(2, false),
),
appBuilder( // 833
prmBuilder("<"),
argBuilder(1, false),
intBuilder(0),
),
// AExp431
appBuilder( // 834
intBuilder(0),
),
// AExp432
appBuilder( // 835
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 836
argBuilder(1, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp433
appBuilder( // 837
comBuilder(2,856),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 838
prmBuilder("-"),
argBuilder(1, true),
intBuilder(75),
),
// AExp434
appBuilder( // 839
comBuilder(2,856),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 840
prmBuilder("-"),
argBuilder(1, true),
intBuilder(50),
),
// AExp435
appBuilder( // 841
prmBuilder("<"),
argBuilder(1, false),
intBuilder(75),
comBuilder(3,837),
comBuilder(3,839),
argBuilder(2, true),
argBuilder(1, false),
),
// AExp436
appBuilder( // 842
comBuilder(2,856),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 843
prmBuilder("-"),
argBuilder(1, true),
intBuilder(25),
),
// AExp437
appBuilder( // 844
prmBuilder("<"),
argBuilder(0, false),
intBuilder(50),
comBuilder(3,841),
comBuilder(4,842),
argBuilder(1, true),
argBuilder(0, false),
),
// AExp438
appBuilder( // 845
comBuilder(2,856),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp439
appBuilder( // 846
prmBuilder("<"),
argBuilder(0, false),
intBuilder(25),
ptrBuilder(0, true, true),
comBuilder(5,845),
argBuilder(1, true),
argBuilder(0, false),
),
appBuilder( // 847
comBuilder(7,835),
comBuilder(3,286),
comBuilder(2,844),
comBuilder(1,0),
),
// AExp440
appBuilder( // 848
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 849
comBuilder(2,846),
argBuilder(1, true),
),
// AExp441
appBuilder( // 850
comBuilder(1,112),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
comBuilder(1,0),
comBuilder(1,834),
ptrBuilder(0, true, true),
),
appBuilder( // 851
comBuilder(2,848),
argBuilder(0, true),
argBuilder(1, false),
),
appBuilder( // 852
prmBuilder(">="),
argBuilder(1, false),
intBuilder(100),
),
appBuilder( // 853
prmBuilder("<"),
argBuilder(1, false),
intBuilder(0),
),
// AExp442
appBuilder( // 854
comBuilder(2,858),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 855
comBuilder(1,863),
argBuilder(1, true),
),
// AExp443
appBuilder( // 856
comBuilder(2,615),
ptrBuilder(0, true, true),
intBuilder(2),
),
appBuilder( // 857
comBuilder(2,854),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp444
appBuilder( // 858
comBuilder(1,284),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,0),
),
// AExp445
appBuilder( // 859
argBuilder(1, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 860
prmBuilder("+"),
argBuilder(0, false),
argBuilder(0, false),
),
appBuilder( // 861
prmBuilder("-"),
argBuilder(2, true),
intBuilder(1),
),
// AExp446
appBuilder( // 862
prmBuilder("=="),
argBuilder(1, false),
intBuilder(0),
comBuilder(3,859),
comBuilder(3,0),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp447
appBuilder( // 863
yBuilder(),
comBuilder(3,862),
argBuilder(0, true),
intBuilder(1),
),
  )
  private def combChunk027: Seq[Vec[Atom]] = Seq(
// AExp448
appBuilder( // 864
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 865
comBuilder(1,759),
argBuilder(2, true),
),
appBuilder( // 866
ptrBuilder(235, false, false),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp449
appBuilder( // 867
comBuilder(1,25),
ptrBuilder(18, false, false),
comBuilder(1,0),
),
// AExp450
appBuilder( // 868
comBuilder(2,873),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 869
prmBuilder("+"),
argBuilder(1, true),
intBuilder(1),
),
// AExp451
appBuilder( // 870
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 871
comBuilder(2,868),
argBuilder(1, true),
argBuilder(2, false),
),
appBuilder( // 872
comBuilder(2,876),
argBuilder(2, false),
argBuilder(0, true),
),
// AExp452
appBuilder( // 873
argBuilder(1, true),
comBuilder(1,867),
comBuilder(3,870),
argBuilder(0, true),
),
// AExp453
appBuilder( // 874
ptrBuilder(235, false, false),
ptrBuilder(0, true, true),
intBuilder(1),
),
appBuilder( // 875
prmBuilder("+"),
argBuilder(0, true),
intBuilder(2),
),
// AExp454
appBuilder( // 876
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 877
comBuilder(1,888),
argBuilder(1, true),
),
appBuilder( // 878
comBuilder(1,874),
argBuilder(0, true),
),
// AExp455
appBuilder( // 879
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 880
comBuilder(2,900),
intBuilder(25),
argBuilder(1, true),
),
appBuilder( // 881
comBuilder(2,900),
intBuilder(25),
argBuilder(0, true),
),
// AExp456
appBuilder( // 882
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 883
comBuilder(2,900),
intBuilder(25),
argBuilder(2, true),
),
appBuilder( // 884
comBuilder(2,879),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp457
appBuilder( // 885
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 886
comBuilder(2,900),
intBuilder(25),
argBuilder(3, true),
),
appBuilder( // 887
comBuilder(3,882),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp458
appBuilder( // 888
argBuilder(0, true),
comBuilder(4,885),
),
// AExp459
appBuilder( // 889
comBuilder(1,25),
ptrBuilder(18, false, false),
comBuilder(1,0),
),
// AExp460
appBuilder( // 890
comBuilder(1,812),
ptrBuilder(0, true, true),
),
appBuilder( // 891
comBuilder(2,615),
argBuilder(0, true),
intBuilder(2),
),
// AExp461
appBuilder( // 892
ptrBuilder(55, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 893
comBuilder(1,890),
argBuilder(0, true),
),
// AExp462
appBuilder( // 894
comBuilder(2,900),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 895
comBuilder(2,858),
argBuilder(1, true),
intBuilder(2),
),
  )
  private def combChunk028: Seq[Vec[Atom]] = Seq(
appBuilder( // 896
prmBuilder("-"),
argBuilder(0, true),
intBuilder(1),
),
// AExp463
appBuilder( // 897
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 898
comBuilder(2,894),
argBuilder(0, true),
argBuilder(1, false),
),
appBuilder( // 899
comBuilder(1,892),
argBuilder(1, false),
),
// AExp464
appBuilder( // 900
prmBuilder("=="),
intBuilder(0),
argBuilder(0, false),
comBuilder(1,0),
comBuilder(1,889),
ptrBuilder(0, true, true),
),
appBuilder( // 901
comBuilder(2,897),
argBuilder(0, false),
argBuilder(1, true),
),
// AExp465
appBuilder( // 902
comBuilder(1,16),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 903
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, false),
argBuilder(5, true),
argBuilder(6, true),
),
appBuilder( // 904
argBuilder(4, false),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(18, false, false),
),
// AExp466
appBuilder( // 905
comBuilder(7,902),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 906
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp467
appBuilder( // 907
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 908
comBuilder(3,138),
argBuilder(0, true),
),
// AExp468
appBuilder( // 909
comBuilder(1,16),
argBuilder(0, true),
ptrBuilder(48, false, false),
comBuilder(1,907),
),
// AExp469
appBuilder( // 910
ptrBuilder(319, false, false),
),
// AExp470
appBuilder( // 911
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 912
argBuilder(1, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp471
appBuilder( // 913
argBuilder(0, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp472
appBuilder( // 914
comBuilder(6,913),
ptrBuilder(0, true, true),
argBuilder(1, true),
argBuilder(2, true),
),
appBuilder( // 915
argBuilder(0, true),
argBuilder(3, true),
),
// AExp473
appBuilder( // 916
argBuilder(0, true),
argBuilder(6, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp474
appBuilder( // 917
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 918
argBuilder(1, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp475
appBuilder( // 919
comBuilder(7,917),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp476
appBuilder( // 920
comBuilder(7,919),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 921
argBuilder(1, true),
argBuilder(5, true),
),
// AExp477
appBuilder( // 922
argBuilder(6, true),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 923
comBuilder(7,920),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp478
appBuilder( // 924
comBuilder(7,916),
ptrBuilder(0, true, true),
argBuilder(5, true),
),
appBuilder( // 925
comBuilder(7,922),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(6, true),
argBuilder(4, true),
),
// AExp479
appBuilder( // 926
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
argBuilder(1, true),
),
// AExp480
appBuilder( // 927
comBuilder(3,976),
argBuilder(5, true),
ptrBuilder(0, true, true),
),
  )
  private def combChunk029: Seq[Vec[Atom]] = Seq(
appBuilder( // 928
prmBuilder("-"),
argBuilder(6, true),
intBuilder(1),
),
// AExp481
appBuilder( // 929
comBuilder(7,927),
),
// AExp482
appBuilder( // 930
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 931
argBuilder(2, true),
argBuilder(3, false),
),
appBuilder( // 932
argBuilder(1, true),
argBuilder(3, false),
),
// AExp483
appBuilder( // 933
comBuilder(7,930),
argBuilder(0, true),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 934
ptrBuilder(321, false, false),
argBuilder(3, true),
),
appBuilder( // 935
argBuilder(2, true),
argBuilder(4, false),
argBuilder(5, false),
argBuilder(6, true),
),
appBuilder( // 936
argBuilder(1, true),
argBuilder(4, false),
argBuilder(5, false),
),
// AExp484
appBuilder( // 937
comBuilder(7,933),
argBuilder(2, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
argBuilder(5, false),
),
appBuilder( // 938
argBuilder(1, true),
argBuilder(6, false),
),
appBuilder( // 939
argBuilder(0, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, false),
argBuilder(6, false),
),
// AExp485
appBuilder( // 940
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 941
argBuilder(2, true),
argBuilder(5, true),
),
appBuilder( // 942
argBuilder(1, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(6, true),
),
// AExp486
appBuilder( // 943
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 944
ptrBuilder(244, false, false),
argBuilder(4, false),
argBuilder(2, true),
argBuilder(3, true),
comBuilder(2,1),
),
appBuilder( // 945
comBuilder(3,1113),
intBuilder(0),
argBuilder(1, true),
argBuilder(4, false),
),
// AExp487
appBuilder( // 946
ptrBuilder(256, false, false),
comBuilder(2,1),
ptrBuilder(0, true, true),
),
appBuilder( // 947
prmBuilder("+"),
argBuilder(0, true),
intBuilder(1),
),
// AExp488
appBuilder( // 948
comBuilder(7,940),
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(1,946),
),
appBuilder( // 949
comBuilder(5,943),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp489
appBuilder( // 950
comBuilder(3,976),
ptrBuilder(0, true, true),
intBuilder(3000),
comBuilder(2,0),
),
appBuilder( // 951
argBuilder(0, true),
argBuilder(1, true),
),
// AExp490
appBuilder( // 952
comBuilder(7,1130),
argBuilder(4, true),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,1),
ptrBuilder(0, true, true),
argBuilder(3, true),
),
appBuilder( // 953
prmBuilder("+"),
argBuilder(2, true),
intBuilder(1),
),
// AExp491
appBuilder( // 954
comBuilder(2,950),
ptrBuilder(0, true, true),
),
appBuilder( // 955
comBuilder(5,952),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp492
appBuilder( // 956
comBuilder(1,110),
argBuilder(0, true),
ptrBuilder(1, true, true),
comBuilder(3,929),
ptrBuilder(0, true, true),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
),
appBuilder( // 957
comBuilder(7,937),
comBuilder(3,948),
comBuilder(4,954),
),
appBuilder( // 958
prmBuilder("<="),
argBuilder(1, true),
intBuilder(0),
),
// AExp493
appBuilder( // 959
comBuilder(3,286),
ptrBuilder(0, true, true),
comBuilder(1,0),
),
  )
  private def combChunk030: Seq[Vec[Atom]] = Seq(
appBuilder( // 960
comBuilder(2,956),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp494
appBuilder( // 961
comBuilder(7,926),
ptrBuilder(0, true, true),
argBuilder(1, false),
),
appBuilder( // 962
comBuilder(2,959),
argBuilder(0, true),
argBuilder(1, false),
argBuilder(2, true),
),
// AExp495
appBuilder( // 963
comBuilder(3,976),
argBuilder(0, true),
intBuilder(3000),
comBuilder(2,0),
),
// AExp496
appBuilder( // 964
argBuilder(0, true),
ptrBuilder(326, false, false),
comBuilder(1,963),
),
// AExp497
appBuilder( // 965
comBuilder(1,16),
argBuilder(2, true),
ptrBuilder(0, true, true),
comBuilder(1,964),
),
appBuilder( // 966
ptrBuilder(322, false, false),
argBuilder(0, true),
argBuilder(3, true),
),
// AExp498
appBuilder( // 967
comBuilder(3,976),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,0),
),
// AExp499
appBuilder( // 968
comBuilder(1,110),
argBuilder(2, true),
ptrBuilder(0, true, true),
comBuilder(4,965),
comBuilder(4,967),
argBuilder(1, true),
argBuilder(0, true),
ptrBuilder(18, false, false),
),
appBuilder( // 969
prmBuilder("=="),
argBuilder(3, true),
intBuilder(10),
),
// AExp500
appBuilder( // 970
comBuilder(4,221),
ptrBuilder(0, true, true),
),
appBuilder( // 971
comBuilder(7,924),
comBuilder(3,961),
comBuilder(3,255),
comBuilder(4,968),
comBuilder(1,0),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp501
appBuilder( // 972
comBuilder(7,911),
comBuilder(4,914),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 973
comBuilder(2,970),
argBuilder(1, true),
),
// AExp502
appBuilder( // 974
comBuilder(7,905),
comBuilder(1,909),
comBuilder(1,910),
ptrBuilder(0, true, true),
),
appBuilder( // 975
comBuilder(2,972),
argBuilder(0, true),
),
// AExp503
appBuilder( // 976
argBuilder(0, false),
ptrBuilder(0, true, true),
),
appBuilder( // 977
comBuilder(1,974),
argBuilder(0, false),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp504
appBuilder( // 978
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 979
comBuilder(1,0),
argBuilder(0, true),
),
// AExp505
appBuilder( // 980
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 981
comBuilder(1,978),
argBuilder(0, true),
),
// AExp506
appBuilder( // 982
comBuilder(1,16),
argBuilder(1, true),
ptrBuilder(0, true, true),
comBuilder(1,980),
),
appBuilder( // 983
ioBuilder(false),
intBuilder(0),
),
// AExp507
appBuilder( // 984
comBuilder(1,25),
argBuilder(0, true),
comBuilder(2,0),
),
// AExp508
appBuilder( // 985
prmBuilder("=="),
ptrBuilder(0, true, true),
intBuilder(0),
comBuilder(2,982),
comBuilder(2,984),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
),
appBuilder( // 986
comBuilder(2,615),
argBuilder(0, true),
intBuilder(2),
),
// AExp509
appBuilder( // 987
yBuilder(),
argBuilder(0, true),
comBuilder(1,644),
),
// AExp510
appBuilder( // 988
comBuilder(2,0),
),
// AExp511
appBuilder( // 989
comBuilder(3,999),
argBuilder(2, true),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 990
argBuilder(1, true),
comBuilder(1,644),
comBuilder(2,0),
),
// AExp512
appBuilder( // 991
comBuilder(4,3),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
  )
  private def combChunk031: Seq[Vec[Atom]] = Seq(
appBuilder( // 992
argBuilder(3, true),
argBuilder(0, false),
argBuilder(1, false),
),
appBuilder( // 993
comBuilder(3,989),
argBuilder(0, false),
argBuilder(1, false),
argBuilder(2, true),
),
// AExp513
appBuilder( // 994
argBuilder(2, true),
comBuilder(2,988),
comBuilder(4,991),
argBuilder(1, true),
argBuilder(0, true),
),
// AExp514
appBuilder( // 995
comBuilder(2,1079),
intBuilder(0),
intBuilder(0),
intBuilder(0),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 996
comBuilder(1,1088),
argBuilder(2, true),
),
appBuilder( // 997
comBuilder(1,1088),
argBuilder(1, true),
),
appBuilder( // 998
comBuilder(1,1088),
argBuilder(0, true),
),
// AExp515
appBuilder( // 999
comBuilder(1,1008),
ptrBuilder(0, true, true),
),
appBuilder( // 1000
comBuilder(3,995),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp516
appBuilder( // 1001
argBuilder(5, true),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp517
appBuilder( // 1002
comBuilder(1,1020),
intBuilder(25),
intBuilder(1),
intBuilder(0),
argBuilder(3, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1003
comBuilder(6,1001),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp518
appBuilder( // 1004
comBuilder(1,1020),
intBuilder(25),
intBuilder(1),
intBuilder(0),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1005
comBuilder(4,1002),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp519
appBuilder( // 1006
comBuilder(1,1020),
intBuilder(25),
intBuilder(1),
intBuilder(0),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1007
comBuilder(3,1004),
argBuilder(0, true),
),
// AExp520
appBuilder( // 1008
comBuilder(1,1020),
intBuilder(25),
intBuilder(1),
intBuilder(0),
argBuilder(0, true),
comBuilder(2,1006),
),
// AExp521
appBuilder( // 1009
prmBuilder("=="),
intBuilder(0),
argBuilder(3, true),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(5, false),
argBuilder(6, false),
),
appBuilder( // 1010
argBuilder(2, true),
argBuilder(4, true),
argBuilder(5, false),
argBuilder(6, false),
),
// AExp522
appBuilder( // 1011
argBuilder(3, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp523
appBuilder( // 1012
argBuilder(3, true),
argBuilder(0, true),
comBuilder(2,0),
),
// AExp524
appBuilder( // 1013
prmBuilder("+"),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1014
prmBuilder("*"),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp525
appBuilder( // 1015
comBuilder(1,1020),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1016
comBuilder(3,1013),
argBuilder(0, true),
argBuilder(2, true),
argBuilder(4, false),
),
appBuilder( // 1017
prmBuilder("+"),
argBuilder(4, false),
argBuilder(4, false),
),
appBuilder( // 1018
prmBuilder("-"),
argBuilder(3, true),
intBuilder(1),
),
// AExp526
appBuilder( // 1019
argBuilder(3, true),
comBuilder(4,1012),
comBuilder(5,1015),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp527
appBuilder( // 1020
comBuilder(7,1009),
comBuilder(3,0),
comBuilder(4,1011),
ptrBuilder(0, true, true),
argBuilder(0, false),
),
appBuilder( // 1021
comBuilder(4,1019),
argBuilder(0, false),
),
// AExp528
appBuilder( // 1022
argBuilder(4, false),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1023
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, false),
argBuilder(5, true),
argBuilder(6, true),
),
  )
  private def combChunk032: Seq[Vec[Atom]] = Seq(
// AExp529
appBuilder( // 1024
comBuilder(2,0),
),
// AExp530
appBuilder( // 1025
argBuilder(5, false),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1026
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, false),
argBuilder(6, true),
),
// AExp531
appBuilder( // 1027
comBuilder(2,0),
),
// AExp532
appBuilder( // 1028
argBuilder(6, false),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1029
argBuilder(2, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, false),
argBuilder(3, true),
),
// AExp533
appBuilder( // 1030
comBuilder(2,0),
),
// AExp534
appBuilder( // 1031
argBuilder(4, true),
argBuilder(0, true),
argBuilder(1, true),
errorBuilder(0),
argBuilder(5, true),
argBuilder(6, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp535
appBuilder( // 1032
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(1, true),
),
// AExp536
appBuilder( // 1033
comBuilder(7,0),
argBuilder(0, true),
),
// AExp537
appBuilder( // 1034
argBuilder(0, true),
argBuilder(2, false),
argBuilder(3, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1035
argBuilder(1, true),
argBuilder(2, false),
argBuilder(3, false),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp538
appBuilder( // 1036
comBuilder(4,3),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1037
argBuilder(1, true),
argBuilder(2, false),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1038
argBuilder(0, true),
argBuilder(2, false),
argBuilder(6, true),
),
// AExp539
appBuilder( // 1039
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1040
prmBuilder("=="),
argBuilder(1, true),
intBuilder(2),
),
appBuilder( // 1041
prmBuilder("=="),
argBuilder(0, true),
intBuilder(1),
),
// AExp540
appBuilder( // 1042
comBuilder(1,112),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
intBuilder(0),
intBuilder(1),
),
appBuilder( // 1043
comBuilder(2,1039),
argBuilder(0, true),
argBuilder(1, false),
),
appBuilder( // 1044
prmBuilder("=="),
argBuilder(1, false),
intBuilder(3),
),
// AExp541
appBuilder( // 1045
comBuilder(7,1034),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1046
argBuilder(1, true),
argBuilder(4, false),
),
appBuilder( // 1047
comBuilder(7,1036),
comBuilder(2,1042),
argBuilder(0, true),
argBuilder(3, true),
argBuilder(4, false),
),
// AExp542
appBuilder( // 1048
comBuilder(2,1079),
argBuilder(3, true),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(1, true),
),
// AExp543
appBuilder( // 1049
prmBuilder("+"),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1050
comBuilder(1,1081),
argBuilder(1, true),
),
appBuilder( // 1051
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp544
appBuilder( // 1052
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1053
argBuilder(1, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp545
appBuilder( // 1054
prmBuilder("+"),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1055
prmBuilder("+"),
argBuilder(0, true),
argBuilder(2, true),
),
  )
  private def combChunk033: Seq[Vec[Atom]] = Seq(
// AExp546
appBuilder( // 1056
prmBuilder("+"),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1057
comBuilder(1,1081),
argBuilder(1, true),
),
appBuilder( // 1058
prmBuilder("+"),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp547
appBuilder( // 1059
prmBuilder("+"),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1060
comBuilder(1,1081),
argBuilder(1, true),
),
appBuilder( // 1061
prmBuilder("+"),
argBuilder(2, true),
argBuilder(0, true),
),
// AExp548
appBuilder( // 1062
comBuilder(3,1056),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1063
comBuilder(3,1059),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(3, true),
),
// AExp549
appBuilder( // 1064
comBuilder(7,1052),
comBuilder(3,1054),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 1065
comBuilder(4,1062),
argBuilder(1, true),
),
// AExp550
appBuilder( // 1066
comBuilder(7,1049),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1067
comBuilder(2,1064),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp551
appBuilder( // 1068
comBuilder(5,1045),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1069
comBuilder(3,1066),
argBuilder(0, false),
argBuilder(1, false),
),
appBuilder( // 1070
comBuilder(6,1048),
argBuilder(0, false),
argBuilder(1, false),
),
// AExp552
appBuilder( // 1071
argBuilder(2, true),
comBuilder(2,1033),
comBuilder(2,1068),
argBuilder(1, true),
argBuilder(0, true),
),
// AExp553
appBuilder( // 1072
comBuilder(5,1032),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1073
comBuilder(3,1071),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp554
appBuilder( // 1074
argBuilder(3, true),
comBuilder(7,0),
comBuilder(3,1072),
argBuilder(2, true),
argBuilder(4, true),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp555
appBuilder( // 1075
comBuilder(7,1028),
comBuilder(1,1030),
comBuilder(3,24),
ptrBuilder(0, true, true),
),
appBuilder( // 1076
comBuilder(7,1031),
comBuilder(6,0),
comBuilder(5,1074),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp556
appBuilder( // 1077
comBuilder(7,1025),
comBuilder(1,1027),
comBuilder(3,24),
ptrBuilder(0, true, true),
),
appBuilder( // 1078
comBuilder(2,1075),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp557
appBuilder( // 1079
comBuilder(7,1022),
comBuilder(1,1024),
comBuilder(3,24),
ptrBuilder(0, true, true),
),
appBuilder( // 1080
comBuilder(2,1077),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp558
appBuilder( // 1081
argBuilder(0, true),
intBuilder(0),
comBuilder(2,0),
),
// AExp559
appBuilder( // 1082
comBuilder(3,1095),
intBuilder(25),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1083
comBuilder(3,1095),
intBuilder(25),
argBuilder(1, true),
comBuilder(2,0),
),
// AExp560
appBuilder( // 1084
comBuilder(3,1095),
intBuilder(25),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1085
comBuilder(2,1082),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp561
appBuilder( // 1086
comBuilder(3,1095),
intBuilder(25),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1087
comBuilder(3,1084),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
  )
  private def combChunk034: Seq[Vec[Atom]] = Seq(
// AExp562
appBuilder( // 1088
argBuilder(0, true),
comBuilder(4,1086),
),
// AExp563
appBuilder( // 1089
comBuilder(3,1095),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1090
comBuilder(2,858),
argBuilder(1, true),
intBuilder(2),
),
appBuilder( // 1091
prmBuilder("-"),
argBuilder(0, true),
intBuilder(1),
),
// AExp564
appBuilder( // 1092
comBuilder(4,3),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1093
comBuilder(2,1089),
argBuilder(0, true),
argBuilder(1, false),
argBuilder(2, true),
),
appBuilder( // 1094
comBuilder(2,615),
argBuilder(1, false),
intBuilder(2),
),
// AExp565
appBuilder( // 1095
prmBuilder("=="),
intBuilder(0),
argBuilder(0, false),
comBuilder(2,0),
comBuilder(2,1),
ptrBuilder(0, true, true),
argBuilder(2, false),
),
appBuilder( // 1096
comBuilder(3,1092),
argBuilder(0, false),
argBuilder(1, true),
argBuilder(2, false),
),
// AExp566
appBuilder( // 1097
comBuilder(1,25),
ptrBuilder(18, false, false),
comBuilder(1,0),
),
// AExp567
appBuilder( // 1098
comBuilder(1,25),
ptrBuilder(18, false, false),
comBuilder(1,0),
),
// AExp568
appBuilder( // 1099
argBuilder(5, true),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(4, true),
argBuilder(2, true),
argBuilder(6, true),
argBuilder(3, true),
),
// AExp569
appBuilder( // 1100
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1101
argBuilder(3, true),
argBuilder(5, false),
argBuilder(6, true),
),
appBuilder( // 1102
comBuilder(2,1128),
argBuilder(4, true),
argBuilder(0, false),
argBuilder(1, true),
argBuilder(2, true),
ptrBuilder(18, false, false),
argBuilder(5, false),
argBuilder(0, false),
),
// AExp570
appBuilder( // 1103
comBuilder(2,876),
),
// AExp571
appBuilder( // 1104
comBuilder(1,25),
argBuilder(0, true),
comBuilder(1,0),
),
// AExp572
appBuilder( // 1105
comBuilder(3,1113),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(0, true),
),
appBuilder( // 1106
prmBuilder("+"),
argBuilder(1, true),
intBuilder(1),
),
// AExp573
appBuilder( // 1107
comBuilder(7,1100),
argBuilder(0, true),
comBuilder(1,1103),
comBuilder(3,1104),
ptrBuilder(0, true, true),
),
appBuilder( // 1108
comBuilder(3,1105),
argBuilder(1, true),
),
// AExp574
appBuilder( // 1109
argBuilder(1, true),
comBuilder(3,0),
ptrBuilder(0, true, true),
errorBuilder(0),
argBuilder(2, true),
argBuilder(0, true),
),
appBuilder( // 1110
comBuilder(7,1099),
comBuilder(4,0),
comBuilder(3,1107),
),
// AExp575
appBuilder( // 1111
argBuilder(2, false),
comBuilder(1,1098),
comBuilder(3,24),
ptrBuilder(0, true, true),
),
appBuilder( // 1112
comBuilder(3,1109),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, false),
),
// AExp576
appBuilder( // 1113
argBuilder(1, false),
comBuilder(1,1097),
comBuilder(3,24),
ptrBuilder(0, true, true),
),
appBuilder( // 1114
comBuilder(3,1111),
argBuilder(0, true),
argBuilder(1, false),
argBuilder(2, true),
),
// AExp577
appBuilder( // 1115
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1116
argBuilder(1, true),
argBuilder(2, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
appBuilder( // 1117
prmBuilder("=="),
argBuilder(0, true),
argBuilder(3, true),
),
// AExp578
appBuilder( // 1118
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1119
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(5, true),
argBuilder(6, true),
),
  )
  private def combChunk035: Seq[Vec[Atom]] = Seq(
appBuilder( // 1120
prmBuilder("=="),
argBuilder(1, true),
argBuilder(4, true),
),
// AExp579
appBuilder( // 1121
comBuilder(1,110),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1122
prmBuilder("=="),
argBuilder(1, true),
argBuilder(3, true),
),
appBuilder( // 1123
prmBuilder("=="),
argBuilder(0, true),
argBuilder(2, true),
),
// AExp580
appBuilder( // 1124
comBuilder(7,1115),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1125
comBuilder(7,1118),
comBuilder(4,1121),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp581
appBuilder( // 1126
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1127
comBuilder(3,1124),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
// AExp582
appBuilder( // 1128
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1129
comBuilder(5,1126),
argBuilder(1, true),
),
// AExp583
appBuilder( // 1130
argBuilder(6, true),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp584
appBuilder( // 1131
argBuilder(1, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1132
argBuilder(0, true),
argBuilder(1, false),
argBuilder(2, true),
),
// AExp585
appBuilder( // 1133
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(6, true),
argBuilder(2, true),
),
appBuilder( // 1134
argBuilder(1, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp586
appBuilder( // 1135
argBuilder(0, true),
argBuilder(4, true),
argBuilder(1, true),
argBuilder(3, true),
argBuilder(2, true),
),
// AExp587
appBuilder( // 1136
comBuilder(7,1133),
comBuilder(5,1135),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1137
argBuilder(0, true),
argBuilder(2, true),
),
// AExp588
appBuilder( // 1138
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1139
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp589
appBuilder( // 1140
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
),
appBuilder( // 1141
prmBuilder("=="),
argBuilder(4, true),
intBuilder(91),
argBuilder(1, true),
argBuilder(2, true),
ptrBuilder(18, false, false),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp590
appBuilder( // 1142
argBuilder(6, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1143
comBuilder(7,1140),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1144
comBuilder(7,1138),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp591
appBuilder( // 1145
argBuilder(0, true),
argBuilder(2, true),
argBuilder(1, true),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
),
// AExp592
appBuilder( // 1146
comBuilder(3,1145),
ptrBuilder(0, true, true),
ptrBuilder(18, false, false),
argBuilder(2, true),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
),
appBuilder( // 1147
argBuilder(0, true),
argBuilder(1, true),
),
// AExp593
appBuilder( // 1148
argBuilder(0, true),
ptrBuilder(0, true, true),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
),
appBuilder( // 1149
argBuilder(1, true),
argBuilder(2, true),
),
// AExp594
appBuilder( // 1150
comBuilder(3,1148),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1151
argBuilder(0, true),
argBuilder(2, true),
),
  )
  private def combChunk036: Seq[Vec[Atom]] = Seq(
// AExp595
appBuilder( // 1152
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(1, true),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
),
// AExp596
appBuilder( // 1153
comBuilder(4,1152),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1154
argBuilder(0, true),
argBuilder(2, true),
),
// AExp597
appBuilder( // 1155
argBuilder(0, true),
argBuilder(5, true),
argBuilder(6, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
// AExp598
appBuilder( // 1156
comBuilder(7,1155),
ptrBuilder(0, true, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
appBuilder( // 1157
argBuilder(0, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp599
appBuilder( // 1158
comBuilder(7,1156),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1159
argBuilder(0, true),
argBuilder(6, true),
),
// AExp600
appBuilder( // 1160
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
argBuilder(2, true),
),
appBuilder( // 1161
argBuilder(1, true),
argBuilder(3, true),
),
// AExp601
appBuilder( // 1162
argBuilder(0, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(1, true),
),
// AExp602
appBuilder( // 1163
comBuilder(7,1052),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(4, true),
),
appBuilder( // 1164
argBuilder(1, true),
argBuilder(5, true),
argBuilder(6, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp603
appBuilder( // 1165
argBuilder(0, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp604
appBuilder( // 1166
comBuilder(7,1165),
ptrBuilder(0, true, true),
),
appBuilder( // 1167
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp605
appBuilder( // 1168
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
),
appBuilder( // 1169
comBuilder(7,1166),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp606
appBuilder( // 1170
comBuilder(7,1163),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(5, true),
),
appBuilder( // 1171
comBuilder(7,1168),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(6, true),
),
// AExp607
appBuilder( // 1172
comBuilder(7,1170),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1173
argBuilder(2, true),
argBuilder(6, true),
),
// AExp608
appBuilder( // 1174
comBuilder(7,1172),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(5, true),
argBuilder(3, true),
argBuilder(4, true),
),
appBuilder( // 1175
argBuilder(2, true),
argBuilder(6, true),
),
// AExp609
appBuilder( // 1176
comBuilder(7,1174),
comBuilder(3,65),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, false),
),
appBuilder( // 1177
argBuilder(1, true),
argBuilder(4, false),
),
// AExp610
appBuilder( // 1178
argBuilder(0, true),
argBuilder(4, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp611
appBuilder( // 1179
comBuilder(5,1178),
ptrBuilder(0, true, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 1180
argBuilder(0, true),
argBuilder(4, true),
),
// AExp612
appBuilder( // 1181
prmBuilder("=="),
argBuilder(5, true),
intBuilder(104),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(6, true),
argBuilder(4, true),
),
appBuilder( // 1182
comBuilder(7,835),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp613
appBuilder( // 1183
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(6, false),
),
  )
  private def combChunk037: Seq[Vec[Atom]] = Seq(
appBuilder( // 1184
comBuilder(7,1181),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, false),
),
// AExp614
appBuilder( // 1185
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(1, true),
),
// AExp615
appBuilder( // 1186
comBuilder(7,1052),
comBuilder(6,1185),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1187
argBuilder(0, true),
argBuilder(2, true),
),
// AExp616
appBuilder( // 1188
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
appBuilder( // 1189
argBuilder(1, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp617
appBuilder( // 1190
comBuilder(7,1188),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
// AExp618
appBuilder( // 1191
comBuilder(5,1178),
ptrBuilder(0, true, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
appBuilder( // 1192
argBuilder(0, true),
argBuilder(4, true),
),
// AExp619
appBuilder( // 1193
comBuilder(1,25),
argBuilder(5, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1194
comBuilder(3,138),
argBuilder(6, true),
),
// AExp620
appBuilder( // 1195
comBuilder(7,1193),
),
// AExp621
appBuilder( // 1196
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1197
argBuilder(2, true),
argBuilder(3, false),
argBuilder(4, true),
ptrBuilder(325, false, false),
),
appBuilder( // 1198
argBuilder(1, true),
argBuilder(3, false),
ptrBuilder(325, false, false),
),
// AExp622
appBuilder( // 1199
comBuilder(1,4),
argBuilder(1, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1200
ptrBuilder(256, false, false),
comBuilder(2,0),
intBuilder(0),
),
appBuilder( // 1201
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp623
appBuilder( // 1202
comBuilder(7,1196),
argBuilder(2, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1203
argBuilder(1, true),
argBuilder(6, false),
),
appBuilder( // 1204
comBuilder(7,1199),
argBuilder(0, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, false),
),
// AExp624
appBuilder( // 1205
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1206
ptrBuilder(244, false, false),
argBuilder(4, false),
argBuilder(2, true),
argBuilder(3, true),
comBuilder(2,1),
),
appBuilder( // 1207
comBuilder(3,1113),
intBuilder(0),
argBuilder(1, true),
argBuilder(4, false),
),
// AExp625
appBuilder( // 1208
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 1209
comBuilder(7,1130),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,0),
intBuilder(0),
comBuilder(3,0),
),
// AExp626
appBuilder( // 1210
comBuilder(1,25),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1211
comBuilder(3,1208),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(3, true),
),
// AExp627
appBuilder( // 1212
prmBuilder("=="),
argBuilder(0, true),
intBuilder(99),
comBuilder(2,1195),
ptrBuilder(0, true, true),
),
appBuilder( // 1213
comBuilder(7,1202),
comBuilder(5,1205),
comBuilder(4,1210),
),
// AExp628
appBuilder( // 1214
comBuilder(7,1190),
comBuilder(5,1191),
comBuilder(1,1212),
),
// AExp629
appBuilder( // 1215
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
  )
  private def combChunk038: Seq[Vec[Atom]] = Seq(
appBuilder( // 1216
argBuilder(2, true),
argBuilder(3, false),
),
appBuilder( // 1217
argBuilder(1, true),
argBuilder(3, false),
),
// AExp630
appBuilder( // 1218
comBuilder(7,1215),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1219
comBuilder(3,1478),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp631
appBuilder( // 1220
comBuilder(7,1218),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp632
appBuilder( // 1221
comBuilder(7,1220),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp633
appBuilder( // 1222
comBuilder(7,1221),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp634
appBuilder( // 1223
comBuilder(7,1222),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1224
argBuilder(2, true),
argBuilder(6, true),
),
// AExp635
appBuilder( // 1225
comBuilder(7,1223),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1226
argBuilder(2, true),
argBuilder(6, false),
),
appBuilder( // 1227
argBuilder(1, true),
argBuilder(6, false),
),
// AExp636
appBuilder( // 1228
comBuilder(7,1225),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
argBuilder(4, false),
argBuilder(5, false),
argBuilder(6, false),
),
appBuilder( // 1229
argBuilder(2, true),
argBuilder(5, false),
argBuilder(6, false),
),
appBuilder( // 1230
argBuilder(1, true),
argBuilder(3, true),
argBuilder(4, false),
argBuilder(5, false),
argBuilder(6, false),
),
// AExp637
appBuilder( // 1231
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1232
ptrBuilder(256, false, false),
comBuilder(2,0),
argBuilder(5, true),
),
appBuilder( // 1233
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(6, true),
),
// AExp638
appBuilder( // 1234
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1235
ptrBuilder(244, false, false),
argBuilder(4, false),
argBuilder(2, true),
argBuilder(3, true),
comBuilder(2,1),
),
appBuilder( // 1236
comBuilder(3,1113),
intBuilder(0),
argBuilder(1, true),
argBuilder(4, false),
),
// AExp639
appBuilder( // 1237
comBuilder(7,1231),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1238
comBuilder(5,1234),
argBuilder(1, true),
),
// AExp640
appBuilder( // 1239
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 1240
comBuilder(7,1130),
argBuilder(3, true),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,0),
argBuilder(2, true),
comBuilder(3,0),
),
// AExp641
appBuilder( // 1241
comBuilder(1,25),
argBuilder(3, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1242
comBuilder(4,1239),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(4, true),
),
// AExp642
appBuilder( // 1243
comBuilder(7,1228),
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(5,1241),
),
appBuilder( // 1244
comBuilder(2,1237),
argBuilder(1, true),
),
// AExp643
appBuilder( // 1245
prmBuilder("=="),
argBuilder(0, true),
intBuilder(103),
comBuilder(3,1214),
comBuilder(2,1243),
),
// AExp644
appBuilder( // 1246
comBuilder(3,286),
ptrBuilder(0, true, true),
comBuilder(1,0),
),
appBuilder( // 1247
comBuilder(1,1245),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
  )
  private def combChunk039: Seq[Vec[Atom]] = Seq(
// AExp645
appBuilder( // 1248
comBuilder(7,926),
ptrBuilder(0, true, true),
argBuilder(0, false),
),
appBuilder( // 1249
comBuilder(4,1246),
argBuilder(0, false),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp646
appBuilder( // 1250
comBuilder(7,1052),
comBuilder(3,1186),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1251
comBuilder(4,1248),
argBuilder(2, true),
),
// AExp647
appBuilder( // 1252
comBuilder(1,16),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1253
comBuilder(3,1448),
argBuilder(1, true),
intBuilder(1),
intBuilder(0),
),
// AExp648
appBuilder( // 1254
comBuilder(7,1252),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp649
appBuilder( // 1255
comBuilder(7,1254),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp650
appBuilder( // 1256
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1257
comBuilder(3,138),
argBuilder(0, true),
),
// AExp651
appBuilder( // 1258
comBuilder(7,1255),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(1,1256),
),
// AExp652
appBuilder( // 1259
prmBuilder("=="),
argBuilder(1, false),
intBuilder(108),
comBuilder(3,1250),
comBuilder(4,1258),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp653
appBuilder( // 1260
comBuilder(1,16),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp654
appBuilder( // 1261
comBuilder(7,1260),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp655
appBuilder( // 1262
comBuilder(7,1261),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp656
appBuilder( // 1263
comBuilder(7,1262),
argBuilder(2, true),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1264
argBuilder(0, true),
argBuilder(3, true),
),
// AExp657
appBuilder( // 1265
comBuilder(3,1448),
argBuilder(0, true),
intBuilder(0),
ptrBuilder(0, true, true),
),
appBuilder( // 1266
prmBuilder("-"),
intBuilder(0),
intBuilder(1),
),
// AExp658
appBuilder( // 1267
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1268
comBuilder(3,138),
argBuilder(0, true),
),
// AExp659
appBuilder( // 1269
prmBuilder("=="),
argBuilder(0, true),
intBuilder(107),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1270
comBuilder(7,1263),
comBuilder(1,1265),
comBuilder(1,1267),
),
appBuilder( // 1271
comBuilder(7,835),
comBuilder(3,286),
comBuilder(3,1259),
comBuilder(1,0),
),
// AExp660
appBuilder( // 1272
comBuilder(1,1269),
argBuilder(1, false),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp661
appBuilder( // 1273
comBuilder(3,1272),
),
// AExp662
appBuilder( // 1274
comBuilder(1,16),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1275
comBuilder(3,1448),
argBuilder(1, true),
intBuilder(0),
intBuilder(1),
),
// AExp663
appBuilder( // 1276
comBuilder(7,1274),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp664
appBuilder( // 1277
comBuilder(7,1276),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp665
appBuilder( // 1278
comBuilder(7,1277),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(0, true),
),
// AExp666
appBuilder( // 1279
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
  )
  private def combChunk040: Seq[Vec[Atom]] = Seq(
appBuilder( // 1280
comBuilder(3,138),
argBuilder(0, true),
),
// AExp667
appBuilder( // 1281
prmBuilder("=="),
argBuilder(1, false),
intBuilder(106),
comBuilder(1,1273),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, false),
),
appBuilder( // 1282
comBuilder(7,1278),
comBuilder(1,1279),
),
// AExp668
appBuilder( // 1283
comBuilder(1,16),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp669
appBuilder( // 1284
comBuilder(7,1283),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp670
appBuilder( // 1285
comBuilder(7,1284),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp671
appBuilder( // 1286
comBuilder(7,1285),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp672
appBuilder( // 1287
comBuilder(3,1448),
argBuilder(0, true),
ptrBuilder(0, true, true),
intBuilder(0),
),
appBuilder( // 1288
prmBuilder("-"),
intBuilder(0),
intBuilder(1),
),
// AExp673
appBuilder( // 1289
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1290
comBuilder(3,138),
argBuilder(0, true),
),
// AExp674
appBuilder( // 1291
comBuilder(7,1286),
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(1,1289),
),
appBuilder( // 1292
comBuilder(1,1287),
argBuilder(1, true),
),
// AExp675
appBuilder( // 1293
comBuilder(7,1183),
comBuilder(3,65),
comBuilder(3,286),
comBuilder(3,1281),
comBuilder(1,0),
comBuilder(3,1291),
),
// AExp676
appBuilder( // 1294
comBuilder(1,16),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1295
comBuilder(2,1540),
argBuilder(1, true),
intBuilder(0),
),
// AExp677
appBuilder( // 1296
comBuilder(7,1294),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp678
appBuilder( // 1297
comBuilder(7,1296),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp679
appBuilder( // 1298
comBuilder(7,1297),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp680
appBuilder( // 1299
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1300
comBuilder(3,138),
argBuilder(0, true),
),
// AExp681
appBuilder( // 1301
comBuilder(7,1298),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(1,1299),
),
// AExp682
appBuilder( // 1302
prmBuilder("=="),
argBuilder(1, false),
intBuilder(45),
comBuilder(1,1293),
comBuilder(4,1301),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp683
appBuilder( // 1303
comBuilder(1,16),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1304
comBuilder(2,1540),
argBuilder(1, true),
intBuilder(1),
),
// AExp684
appBuilder( // 1305
comBuilder(7,1303),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp685
appBuilder( // 1306
comBuilder(7,1305),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp686
appBuilder( // 1307
comBuilder(7,1306),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp687
appBuilder( // 1308
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1309
comBuilder(3,138),
argBuilder(0, true),
),
// AExp688
appBuilder( // 1310
comBuilder(7,1307),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(1,1308),
),
// AExp689
appBuilder( // 1311
prmBuilder("=="),
argBuilder(0, true),
intBuilder(111),
ptrBuilder(0, true, true),
comBuilder(5,1310),
),
  )
  private def combChunk041: Seq[Vec[Atom]] = Seq(
appBuilder( // 1312
comBuilder(7,835),
comBuilder(3,286),
comBuilder(3,1302),
comBuilder(1,0),
),
// AExp690
appBuilder( // 1313
comBuilder(7,911),
comBuilder(4,221),
ptrBuilder(0, true, true),
),
appBuilder( // 1314
comBuilder(5,1176),
comBuilder(5,1179),
comBuilder(1,1311),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp691
appBuilder( // 1315
comBuilder(7,1162),
comBuilder(2,1313),
),
// AExp692
appBuilder( // 1316
comBuilder(1,4),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1317
argBuilder(2, true),
argBuilder(3, false),
),
appBuilder( // 1318
ptrBuilder(256, false, false),
argBuilder(3, false),
argBuilder(1, true),
),
// AExp693
appBuilder( // 1319
comBuilder(7,1316),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1320
comBuilder(1,1542),
argBuilder(3, true),
),
// AExp694
appBuilder( // 1321
comBuilder(7,1319),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp695
appBuilder( // 1322
comBuilder(7,1321),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp696
appBuilder( // 1323
comBuilder(7,1322),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp697
appBuilder( // 1324
comBuilder(7,1323),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(4, true),
),
appBuilder( // 1325
argBuilder(2, true),
argBuilder(3, true),
),
// AExp698
appBuilder( // 1326
comBuilder(1,25),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1327
argBuilder(0, true),
argBuilder(1, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp699
appBuilder( // 1328
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 1329
comBuilder(7,1130),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(0, true),
comBuilder(3,0),
),
// AExp700
appBuilder( // 1330
comBuilder(7,1324),
argBuilder(0, true),
argBuilder(1, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1331
comBuilder(7,1326),
comBuilder(5,1328),
argBuilder(1, false),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
// AExp701
appBuilder( // 1332
comBuilder(7,1160),
ptrBuilder(0, true, true),
comBuilder(1,0),
),
appBuilder( // 1333
prmBuilder("=="),
argBuilder(0, true),
intBuilder(32),
comBuilder(1,1315),
comBuilder(5,1330),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp702
appBuilder( // 1334
comBuilder(3,65),
ptrBuilder(0, true, true),
argBuilder(1, false),
),
appBuilder( // 1335
comBuilder(4,1332),
argBuilder(1, false),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp703
appBuilder( // 1336
comBuilder(1,25),
argBuilder(0, true),
comBuilder(2,0),
),
// AExp704
appBuilder( // 1337
comBuilder(7,1336),
argBuilder(0, true),
),
// AExp705
appBuilder( // 1338
comBuilder(7,1337),
argBuilder(0, true),
),
// AExp706
appBuilder( // 1339
comBuilder(7,1338),
argBuilder(0, true),
),
// AExp707
appBuilder( // 1340
prmBuilder("=="),
argBuilder(0, false),
intBuilder(113),
comBuilder(4,1334),
comBuilder(7,1339),
argBuilder(1, true),
argBuilder(0, false),
),
// AExp708
appBuilder( // 1341
comBuilder(3,65),
ptrBuilder(0, true, true),
argBuilder(0, true),
),
appBuilder( // 1342
comBuilder(2,1340),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp709
appBuilder( // 1343
comBuilder(1,25),
argBuilder(0, true),
argBuilder(1, true),
),
  )
  private def combChunk042: Seq[Vec[Atom]] = Seq(
// AExp710
appBuilder( // 1344
comBuilder(7,1343),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp711
appBuilder( // 1345
comBuilder(7,1344),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp712
appBuilder( // 1346
comBuilder(7,1345),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp713
appBuilder( // 1347
comBuilder(7,1346),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1348
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp714
appBuilder( // 1349
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 1350
comBuilder(7,1130),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
comBuilder(3,1),
),
// AExp715
appBuilder( // 1351
prmBuilder("=="),
argBuilder(0, true),
intBuilder(27),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
ptrBuilder(18, false, false),
),
appBuilder( // 1352
comBuilder(7,1347),
comBuilder(5,1349),
),
appBuilder( // 1353
comBuilder(7,1158),
comBuilder(3,1341),
),
// AExp716
appBuilder( // 1354
comBuilder(3,286),
ptrBuilder(0, true, true),
comBuilder(1,0),
),
appBuilder( // 1355
comBuilder(1,1351),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp717
appBuilder( // 1356
comBuilder(3,1153),
ptrBuilder(0, true, true),
argBuilder(0, false),
),
appBuilder( // 1357
comBuilder(3,1354),
argBuilder(0, false),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp718
appBuilder( // 1358
comBuilder(7,1052),
comBuilder(3,1150),
ptrBuilder(0, true, true),
comBuilder(1,0),
),
appBuilder( // 1359
comBuilder(3,1356),
argBuilder(0, true),
),
// AExp719
appBuilder( // 1360
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(4, true),
ptrBuilder(18, false, false),
),
appBuilder( // 1361
argBuilder(1, true),
argBuilder(2, true),
),
// AExp720
appBuilder( // 1362
comBuilder(1,25),
argBuilder(6, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1363
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp721
appBuilder( // 1364
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 1365
comBuilder(7,1130),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
comBuilder(3,0),
),
// AExp722
appBuilder( // 1366
comBuilder(7,1362),
comBuilder(5,1364),
),
// AExp723
appBuilder( // 1367
comBuilder(1,25),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1368
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp724
appBuilder( // 1369
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 1370
comBuilder(7,1130),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
comBuilder(3,24),
),
// AExp725
appBuilder( // 1371
comBuilder(7,1367),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1372
comBuilder(5,1369),
argBuilder(1, true),
),
// AExp726
appBuilder( // 1373
comBuilder(7,916),
ptrBuilder(0, true, true),
),
appBuilder( // 1374
comBuilder(7,1142),
comBuilder(3,1146),
comBuilder(1,1358),
comBuilder(6,1360),
comBuilder(1,1366),
comBuilder(2,1371),
argBuilder(0, true),
),
// AExp727
appBuilder( // 1375
argBuilder(0, true),
ptrBuilder(18, false, false),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(6, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
  )
  private def combChunk043: Seq[Vec[Atom]] = Seq(
// AExp728
appBuilder( // 1376
argBuilder(0, true),
argBuilder(4, true),
argBuilder(1, true),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
ptrBuilder(18, false, false),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp729
appBuilder( // 1377
comBuilder(5,1376),
ptrBuilder(0, true, true),
),
appBuilder( // 1378
argBuilder(0, true),
argBuilder(1, true),
),
// AExp730
appBuilder( // 1379
prmBuilder("=="),
argBuilder(5, true),
intBuilder(66),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(6, true),
argBuilder(4, true),
),
appBuilder( // 1380
comBuilder(7,835),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp731
appBuilder( // 1381
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(6, false),
),
appBuilder( // 1382
comBuilder(7,1379),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, false),
),
// AExp732
appBuilder( // 1383
comBuilder(1,25),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1384
argBuilder(0, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(6, true),
),
// AExp733
appBuilder( // 1385
comBuilder(3,138),
ptrBuilder(0, true, true),
),
appBuilder( // 1386
comBuilder(7,1130),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
comBuilder(3,0),
),
// AExp734
appBuilder( // 1387
comBuilder(7,1383),
comBuilder(5,1385),
),
// AExp735
appBuilder( // 1388
comBuilder(1,16),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp736
appBuilder( // 1389
comBuilder(3,1448),
argBuilder(0, true),
ptrBuilder(0, true, true),
intBuilder(0),
),
appBuilder( // 1390
prmBuilder("-"),
intBuilder(0),
intBuilder(1),
),
// AExp737
appBuilder( // 1391
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1392
comBuilder(3,138),
argBuilder(0, true),
),
// AExp738
appBuilder( // 1393
comBuilder(7,1388),
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(1,1391),
),
appBuilder( // 1394
comBuilder(1,1389),
argBuilder(1, true),
),
// AExp739
appBuilder( // 1395
prmBuilder("=="),
argBuilder(1, true),
intBuilder(68),
comBuilder(2,1387),
comBuilder(4,1393),
argBuilder(2, true),
argBuilder(0, true),
),
// AExp740
appBuilder( // 1396
comBuilder(7,1052),
comBuilder(3,286),
comBuilder(3,1395),
comBuilder(1,0),
),
// AExp741
appBuilder( // 1397
comBuilder(1,16),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1398
comBuilder(3,1448),
argBuilder(1, true),
intBuilder(1),
intBuilder(0),
),
// AExp742
appBuilder( // 1399
comBuilder(7,1397),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(0, true),
),
// AExp743
appBuilder( // 1400
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1401
comBuilder(3,138),
argBuilder(0, true),
),
// AExp744
appBuilder( // 1402
prmBuilder("=="),
argBuilder(1, false),
intBuilder(67),
comBuilder(1,1396),
ptrBuilder(0, true, true),
argBuilder(2, true),
argBuilder(0, true),
argBuilder(1, false),
),
appBuilder( // 1403
comBuilder(7,1399),
comBuilder(1,1400),
),
// AExp745
appBuilder( // 1404
comBuilder(1,16),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(2, true),
),
appBuilder( // 1405
comBuilder(3,1448),
argBuilder(1, true),
intBuilder(0),
intBuilder(1),
),
// AExp746
appBuilder( // 1406
comBuilder(7,1404),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp747
appBuilder( // 1407
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
  )
  private def combChunk044: Seq[Vec[Atom]] = Seq(
appBuilder( // 1408
comBuilder(3,138),
argBuilder(0, true),
),
// AExp748
appBuilder( // 1409
comBuilder(7,1406),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(1,1407),
),
// AExp749
appBuilder( // 1410
comBuilder(7,1381),
comBuilder(3,65),
comBuilder(3,286),
comBuilder(3,1402),
comBuilder(1,0),
comBuilder(3,1409),
),
// AExp750
appBuilder( // 1411
comBuilder(1,16),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp751
appBuilder( // 1412
comBuilder(7,1411),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp752
appBuilder( // 1413
comBuilder(3,1448),
argBuilder(0, true),
intBuilder(0),
ptrBuilder(0, true, true),
),
appBuilder( // 1414
prmBuilder("-"),
intBuilder(0),
intBuilder(1),
),
// AExp753
appBuilder( // 1415
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1416
comBuilder(3,138),
argBuilder(0, true),
),
// AExp754
appBuilder( // 1417
comBuilder(7,1412),
argBuilder(0, true),
ptrBuilder(0, true, true),
comBuilder(1,1415),
),
appBuilder( // 1418
comBuilder(1,1413),
argBuilder(1, true),
),
// AExp755
appBuilder( // 1419
prmBuilder("=="),
argBuilder(0, false),
intBuilder(65),
comBuilder(1,1410),
comBuilder(4,1417),
ptrBuilder(18, false, false),
argBuilder(1, true),
argBuilder(0, false),
),
// AExp756
appBuilder( // 1420
comBuilder(7,1375),
ptrBuilder(0, true, true),
),
appBuilder( // 1421
comBuilder(2,1377),
comBuilder(2,1419),
argBuilder(0, true),
),
// AExp757
appBuilder( // 1422
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1423
argBuilder(1, true),
argBuilder(4, true),
argBuilder(5, true),
argBuilder(3, false),
argBuilder(2, false),
),
appBuilder( // 1424
argBuilder(0, true),
argBuilder(3, false),
argBuilder(2, false),
),
// AExp758
appBuilder( // 1425
comBuilder(7,1422),
ptrBuilder(3, true, true),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1426
argBuilder(5, true),
argBuilder(6, false),
),
appBuilder( // 1427
comBuilder(2,570),
intBuilder(0),
argBuilder(4, true),
),
appBuilder( // 1428
argBuilder(1, true),
argBuilder(2, false),
),
appBuilder( // 1429
argBuilder(0, true),
argBuilder(2, false),
argBuilder(3, true),
argBuilder(6, false),
),
// AExp759
appBuilder( // 1430
comBuilder(7,1425),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(5, true),
argBuilder(6, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1431
argBuilder(3, true),
argBuilder(4, true),
),
appBuilder( // 1432
argBuilder(2, true),
argBuilder(6, false),
),
// AExp760
appBuilder( // 1433
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1434
ptrBuilder(244, false, false),
argBuilder(0, false),
argBuilder(4, true),
argBuilder(3, true),
comBuilder(2,1),
),
appBuilder( // 1435
ptrBuilder(244, false, false),
argBuilder(0, false),
argBuilder(1, true),
argBuilder(2, true),
comBuilder(2,0),
),
// AExp761
appBuilder( // 1436
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1437
comBuilder(7,1130),
argBuilder(0, true),
argBuilder(4, true),
argBuilder(3, true),
argBuilder(1, true),
argBuilder(2, true),
comBuilder(3,0),
),
// AExp762
appBuilder( // 1438
comBuilder(2,1450),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1439
prmBuilder("+"),
argBuilder(1, true),
argBuilder(0, true),
),
  )
  private def combChunk045: Seq[Vec[Atom]] = Seq(
appBuilder( // 1440
prmBuilder("-"),
intBuilder(100),
intBuilder(1),
),
// AExp763
appBuilder( // 1441
comBuilder(2,1450),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1442
prmBuilder("+"),
argBuilder(1, true),
argBuilder(0, true),
),
appBuilder( // 1443
prmBuilder("-"),
intBuilder(80),
intBuilder(1),
),
// AExp764
appBuilder( // 1444
comBuilder(2,570),
intBuilder(0),
ptrBuilder(0, true, true),
),
appBuilder( // 1445
comBuilder(2,1441),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp765
appBuilder( // 1446
comBuilder(7,1430),
comBuilder(5,1433),
comBuilder(5,1436),
ptrBuilder(0, true, true),
comBuilder(2,1444),
),
appBuilder( // 1447
comBuilder(2,1438),
argBuilder(0, true),
),
// AExp766
appBuilder( // 1448
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1449
comBuilder(1,1446),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp767
appBuilder( // 1450
prmBuilder("<="),
argBuilder(0, false),
argBuilder(1, false),
comBuilder(2,1),
comBuilder(2,0),
argBuilder(0, false),
argBuilder(1, false),
),
// AExp768
appBuilder( // 1451
comBuilder(3,1491),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
intBuilder(1),
),
appBuilder( // 1452
prmBuilder("+"),
argBuilder(1, true),
intBuilder(2),
),
appBuilder( // 1453
prmBuilder("+"),
argBuilder(2, false),
intBuilder(1),
),
appBuilder( // 1454
argBuilder(0, true),
argBuilder(2, false),
),
// AExp769
appBuilder( // 1455
comBuilder(3,1491),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
intBuilder(1),
),
appBuilder( // 1456
prmBuilder("+"),
argBuilder(1, true),
intBuilder(1),
),
appBuilder( // 1457
prmBuilder("+"),
argBuilder(2, false),
intBuilder(2),
),
appBuilder( // 1458
argBuilder(0, true),
argBuilder(2, false),
),
// AExp770
appBuilder( // 1459
comBuilder(3,1491),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(1, true),
intBuilder(1),
),
appBuilder( // 1460
prmBuilder("+"),
argBuilder(2, true),
intBuilder(1),
),
// AExp771
appBuilder( // 1461
comBuilder(3,1455),
ptrBuilder(0, true, true),
argBuilder(1, false),
),
appBuilder( // 1462
comBuilder(3,1459),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp772
appBuilder( // 1463
comBuilder(3,1491),
ptrBuilder(1, true, true),
argBuilder(2, false),
ptrBuilder(0, true, true),
intBuilder(1),
),
appBuilder( // 1464
prmBuilder("+"),
argBuilder(1, false),
intBuilder(2),
),
appBuilder( // 1465
comBuilder(2,1461),
argBuilder(0, true),
argBuilder(1, false),
argBuilder(2, false),
),
// AExp773
appBuilder( // 1466
comBuilder(3,1451),
ptrBuilder(0, true, true),
argBuilder(1, false),
),
appBuilder( // 1467
comBuilder(3,1463),
argBuilder(0, true),
argBuilder(1, false),
),
// AExp774
appBuilder( // 1468
comBuilder(3,1491),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
intBuilder(1),
),
appBuilder( // 1469
prmBuilder("+"),
argBuilder(2, false),
intBuilder(2),
),
appBuilder( // 1470
prmBuilder("+"),
argBuilder(1, false),
intBuilder(2),
),
appBuilder( // 1471
comBuilder(2,1466),
argBuilder(0, true),
argBuilder(2, false),
argBuilder(1, false),
),
  )
  private def combChunk046: Seq[Vec[Atom]] = Seq(
// AExp775
appBuilder( // 1472
prmBuilder("-"),
intBuilder(100),
intBuilder(3),
),
// AExp776
appBuilder( // 1473
prmBuilder(">"),
argBuilder(0, false),
ptrBuilder(0, true, true),
comBuilder(1,0),
comBuilder(1,1472),
argBuilder(0, false),
),
appBuilder( // 1474
prmBuilder("-"),
intBuilder(100),
intBuilder(3),
),
// AExp777
appBuilder( // 1475
prmBuilder("-"),
intBuilder(80),
intBuilder(3),
),
// AExp778
appBuilder( // 1476
prmBuilder(">"),
argBuilder(0, false),
ptrBuilder(0, true, true),
comBuilder(1,0),
comBuilder(1,1475),
argBuilder(0, false),
),
appBuilder( // 1477
prmBuilder("-"),
intBuilder(80),
intBuilder(3),
),
// AExp779
appBuilder( // 1478
comBuilder(3,1468),
argBuilder(0, true),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1479
comBuilder(1,1476),
argBuilder(2, true),
),
appBuilder( // 1480
comBuilder(1,1473),
argBuilder(1, true),
),
// AExp780
appBuilder( // 1481
comBuilder(2,0),
),
// AExp781
appBuilder( // 1482
comBuilder(3,1491),
argBuilder(2, true),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1483
prmBuilder("-"),
argBuilder(3, true),
intBuilder(1),
),
// AExp782
appBuilder( // 1484
comBuilder(4,3),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1485
comBuilder(4,1482),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
// AExp783
appBuilder( // 1486
comBuilder(4,3),
ptrBuilder(0, true, true),
argBuilder(3, true),
),
appBuilder( // 1487
comBuilder(3,1521),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp784
appBuilder( // 1488
prmBuilder("=="),
argBuilder(1, true),
intBuilder(0),
comBuilder(5,1484),
comBuilder(5,1486),
argBuilder(0, true),
),
// AExp785
appBuilder( // 1489
comBuilder(4,221),
ptrBuilder(0, true, true),
argBuilder(1, true),
argBuilder(2, false),
),
appBuilder( // 1490
comBuilder(2,1488),
argBuilder(0, true),
argBuilder(2, false),
argBuilder(3, true),
),
// AExp786
appBuilder( // 1491
argBuilder(0, true),
comBuilder(3,1481),
comBuilder(4,1489),
argBuilder(2, true),
argBuilder(1, true),
),
// AExp787
appBuilder( // 1492
argBuilder(6, true),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1493
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
// AExp788
appBuilder( // 1494
comBuilder(3,1524),
argBuilder(2, true),
ptrBuilder(0, true, true),
argBuilder(1, true),
),
appBuilder( // 1495
prmBuilder("-"),
argBuilder(0, true),
intBuilder(75),
),
// AExp789
appBuilder( // 1496
comBuilder(7,1492),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1497
comBuilder(3,1494),
argBuilder(3, true),
),
// AExp790
appBuilder( // 1498
argBuilder(6, true),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
argBuilder(5, true),
),
appBuilder( // 1499
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
),
// AExp791
appBuilder( // 1500
comBuilder(3,1524),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1501
prmBuilder("-"),
argBuilder(1, true),
intBuilder(50),
),
// AExp792
appBuilder( // 1502
comBuilder(7,1498),
argBuilder(0, true),
argBuilder(1, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1503
comBuilder(2,1500),
argBuilder(2, true),
),
  )
  private def combChunk047: Seq[Vec[Atom]] = Seq(
// AExp793
appBuilder( // 1504
prmBuilder("<"),
argBuilder(2, true),
intBuilder(75),
comBuilder(4,1496),
comBuilder(3,1502),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp794
appBuilder( // 1505
comBuilder(4,221),
ptrBuilder(0, true, true),
argBuilder(2, false),
),
appBuilder( // 1506
comBuilder(3,1504),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, false),
),
// AExp795
appBuilder( // 1507
argBuilder(6, true),
argBuilder(0, true),
ptrBuilder(0, true, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1508
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
),
// AExp796
appBuilder( // 1509
comBuilder(3,1524),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1510
prmBuilder("-"),
argBuilder(1, true),
intBuilder(25),
),
// AExp797
appBuilder( // 1511
comBuilder(7,1507),
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1512
comBuilder(2,1509),
argBuilder(1, true),
),
// AExp798
appBuilder( // 1513
prmBuilder("<"),
argBuilder(1, false),
intBuilder(50),
comBuilder(3,1505),
comBuilder(2,1511),
argBuilder(0, true),
argBuilder(2, true),
argBuilder(1, false),
),
// AExp799
appBuilder( // 1514
comBuilder(3,65),
ptrBuilder(0, true, true),
),
appBuilder( // 1515
comBuilder(3,1513),
argBuilder(0, true),
argBuilder(1, true),
),
// AExp800
appBuilder( // 1516
argBuilder(6, true),
ptrBuilder(0, true, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, true),
),
appBuilder( // 1517
comBuilder(3,1524),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp801
appBuilder( // 1518
prmBuilder("<"),
argBuilder(0, false),
intBuilder(25),
comBuilder(2,1514),
comBuilder(7,1516),
argBuilder(2, true),
argBuilder(0, false),
argBuilder(1, true),
),
// AExp802
appBuilder( // 1519
comBuilder(3,286),
ptrBuilder(0, true, true),
comBuilder(1,0),
),
appBuilder( // 1520
comBuilder(3,1518),
argBuilder(0, true),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp803
appBuilder( // 1521
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1522
comBuilder(3,1519),
argBuilder(1, true),
argBuilder(2, true),
),
// AExp804
appBuilder( // 1523
prmBuilder("=="),
argBuilder(1, true),
intBuilder(1),
prmBuilder("-"),
prmBuilder("+"),
argBuilder(0, true),
),
// AExp805
appBuilder( // 1524
prmBuilder("=="),
ptrBuilder(1, true, true),
argBuilder(2, false),
comBuilder(2,1523),
comBuilder(3,0),
argBuilder(0, false),
argBuilder(2, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1525
comBuilder(1,863),
argBuilder(1, false),
),
appBuilder( // 1526
comBuilder(2,856),
argBuilder(0, false),
argBuilder(1, false),
),
// AExp806
appBuilder( // 1527
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1528
argBuilder(1, true),
argBuilder(2, false),
argBuilder(5, false),
argBuilder(3, false),
),
appBuilder( // 1529
argBuilder(0, true),
argBuilder(2, false),
argBuilder(5, false),
argBuilder(3, false),
),
// AExp807
appBuilder( // 1530
comBuilder(7,1527),
ptrBuilder(2, true, true),
ptrBuilder(1, true, true),
argBuilder(6, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1531
argBuilder(2, true),
argBuilder(3, true),
argBuilder(4, true),
argBuilder(5, false),
argBuilder(6, false),
),
appBuilder( // 1532
argBuilder(1, true),
argBuilder(5, false),
),
appBuilder( // 1533
argBuilder(0, true),
argBuilder(5, false),
),
// AExp808
appBuilder( // 1534
comBuilder(1,4),
ptrBuilder(18, false, false),
ptrBuilder(1, true, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1535
ptrBuilder(256, false, false),
comBuilder(2,0),
argBuilder(2, true),
),
  )
  private def combChunk048: Seq[Vec[Atom]] = Seq(
appBuilder( // 1536
ptrBuilder(244, false, false),
argBuilder(3, true),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,1),
),
// AExp809
appBuilder( // 1537
comBuilder(1,25),
ptrBuilder(18, false, false),
ptrBuilder(0, true, true),
),
appBuilder( // 1538
comBuilder(7,1130),
argBuilder(3, true),
argBuilder(0, true),
argBuilder(1, true),
comBuilder(2,0),
argBuilder(2, true),
comBuilder(3,0),
),
// AExp810
appBuilder( // 1539
comBuilder(3,1491),
argBuilder(1, true),
argBuilder(2, true),
argBuilder(3, true),
argBuilder(0, true),
),
// AExp811
appBuilder( // 1540
argBuilder(0, true),
ptrBuilder(0, true, true),
),
appBuilder( // 1541
comBuilder(7,1530),
comBuilder(4,1534),
comBuilder(4,1537),
comBuilder(4,1539),
argBuilder(1, true),
),
// AExp812
appBuilder( // 1542
argBuilder(0, true),
comBuilder(2,1),
comBuilder(2,0),
),
  )
}

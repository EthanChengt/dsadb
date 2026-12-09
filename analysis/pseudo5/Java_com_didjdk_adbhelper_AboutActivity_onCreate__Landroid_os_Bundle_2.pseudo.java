// Java_com_didjdk_adbhelper_AboutActivity_onCreate__Landroid_os_Bundle_2  500 insns, 92 blocks, 1 个异常处理块
// [cov] 64c9c..64d14 insns=31 stmt=0
// [cov] 64d18..64d40 insns=11 stmt=0
// [cov] 64d44..64d44 insns=1 stmt=0
// [cov] 64d48..64d80 insns=15 stmt=1
CallNonvirtualVoidMethodA(this, l48)
// [cov] 64d84..64d88 insns=2 stmt=0
// [cov] 64d8c..64db4 insns=11 stmt=0
// [cov] 64db8..64db8 insns=1 stmt=0
// [cov] 64dbc..64dbc insns=1 stmt=0
// [cov] 64dc0..64df8 insns=15 stmt=1
L_64dc0:
this.setContentView(2131492892)
// [cov] 64dfc..64e00 insns=2 stmt=0
// [cov] 64e04..64e2c insns=11 stmt=0
// [cov] 64e30..64e30 insns=1 stmt=0
// [cov] 64e34..64e34 insns=1 stmt=0
// [cov] 64e38..64e68 insns=13 stmt=1
L_64e38:
Object v1b0 = this.r()
// [cov] 64e6c..64e6c insns=1 stmt=1
if (? == 0) goto L_64e84
// [cov] 64e70..64e80 insns=5 stmt=0
// [cov] 64e84..64e84 insns=1 stmt=1
L_64e84:
if (v1b0 == 0) goto L_64efc
// [cov] 64e88..64e8c insns=2 stmt=0
// [cov] 64e90..64eb8 insns=11 stmt=0
// [cov] 64ebc..64ebc insns=1 stmt=0
// [cov] 64ec0..64ec0 insns=1 stmt=0
// [cov] 64ec4..64ef8 insns=14 stmt=1
L_64ec4:
v1b0.m()
// [cov] 64efc..64f00 insns=2 stmt=0
L_64efc:
// [cov] 64f04..64f2c insns=11 stmt=0
// [cov] 64f30..64f30 insns=1 stmt=0
// [cov] 64f34..64f34 insns=1 stmt=0
// [cov] 64f38..64f78 insns=17 stmt=1
L_64f38:
Object v2c0 = this.findViewById(2131296273)
// [cov] 64f7c..64f7c insns=1 stmt=1
if (v1b0 == 0) goto L_64f94
// [cov] 64f80..64f90 insns=5 stmt=0
// [cov] 64f94..64f98 insns=2 stmt=0
L_64f94:
// [cov] 64f9c..64fac insns=5 stmt=0
// [cov] 64fb0..64fb0 insns=1 stmt=0
// [cov] 64fb4..64fb4 insns=1 stmt=0
// [cov] 64fb8..64fc8 insns=5 stmt=1
L_64fb8:
v2c0 = (android.widget.TextView) v2c0
// [cov] 64fcc..64fcc insns=1 stmt=0
// [cov] 64fd0..64fe4 insns=6 stmt=0
// [cov] 64fe8..65004 insns=8 stmt=2
String v360 = "1.2.9"
if (v2c0 == 0) goto L_65424
// [cov] 65008..6500c insns=2 stmt=0
// [cov] 65010..65038 insns=11 stmt=0
// [cov] 6503c..6503c insns=1 stmt=0
// [cov] 65040..65040 insns=1 stmt=0
// [cov] 65044..65074 insns=13 stmt=1
L_65044:
v2c0.setText(v360)
// [cov] 65078..6507c insns=2 stmt=0
// [cov] 65080..650a8 insns=11 stmt=0
// [cov] 650ac..650ac insns=1 stmt=0
// [cov] 650b0..650b0 insns=1 stmt=0
// [cov] 650b4..650ec insns=15 stmt=1
L_650b4:
Object v434 = this.findViewById(2131296272)
// [cov] 650f0..65104 insns=6 stmt=1
if (v360 == 0) goto L_6511c
// [cov] 65108..65118 insns=5 stmt=0
// [cov] 6511c..65120 insns=2 stmt=0
L_6511c:
// [cov] 65124..65134 insns=5 stmt=0
// [cov] 65138..65138 insns=1 stmt=0
// [cov] 6513c..6513c insns=1 stmt=0
// [cov] 65140..65168 insns=11 stmt=1
L_65140:
Object v4b0 = new com.didjdk.adbhelper.AboutActivity$a
// [cov] 6516c..6516c insns=1 stmt=1
if (v4b0 == 0) goto L_65424
// [cov] 65170..65174 insns=2 stmt=0
// [cov] 65178..651a0 insns=11 stmt=0
// [cov] 651a4..651a4 insns=1 stmt=0
// [cov] 651a8..651a8 insns=1 stmt=0
// [cov] 651ac..651dc insns=13 stmt=1
L_651ac:
v4b0.<init>(this)
// [cov] 651e0..651e0 insns=1 stmt=1
if (v434 == 0) goto L_65424
// [cov] 651e4..651e8 insns=2 stmt=0
// [cov] 651ec..65214 insns=11 stmt=0
// [cov] 65218..65218 insns=1 stmt=0
// [cov] 6521c..6521c insns=1 stmt=0
// [cov] 65220..65250 insns=13 stmt=1
L_65220:
v434.setOnClickListener(v4b0)
// [cov] 65254..65258 insns=2 stmt=0
// [cov] 6525c..65284 insns=11 stmt=0
// [cov] 65288..65288 insns=1 stmt=0
// [cov] 6528c..6528c insns=1 stmt=0
// [cov] 65290..652c4 insns=14 stmt=1
L_65290:
Object v60c = this.findViewById(2131296271)
// [cov] 652c8..652f4 insns=12 stmt=0
// [cov] 652f8..65308 insns=5 stmt=0
// [cov] 6530c..6530c insns=1 stmt=0
// [cov] 65310..65310 insns=1 stmt=0
// [cov] 65314..6533c insns=11 stmt=1
L_65314:
Object v684 = new c.c.a.a
// [cov] 65340..65340 insns=1 stmt=1
if (v684 == 0) goto L_65424
// [cov] 65344..65348 insns=2 stmt=0
// [cov] 6534c..65374 insns=11 stmt=0
// [cov] 65378..65378 insns=1 stmt=0
// [cov] 6537c..6537c insns=1 stmt=0
// [cov] 65380..653b0 insns=13 stmt=1
L_65380:
v684.<init>(this)
// [cov] 653b4..653b4 insns=1 stmt=1
if (v60c == 0) goto L_65424
// [cov] 653b8..653bc insns=2 stmt=0
// [cov] 653c0..653e8 insns=11 stmt=0
// [cov] 653ec..653ec insns=1 stmt=0
// [cov] 653f0..653f0 insns=1 stmt=0
// [cov] 653f4..65420 insns=12 stmt=2
L_653f4:
v60c.setOnClickListener(v684)
goto L_6543c
// [cov] 65424..65438 insns=6 stmt=1
L_65424:
throw new NullPointerException()
// [cov] 6543c..6544c insns=5 stmt=0
L_6543c:
// [cov] 65450..65464 insns=6 stmt=1
return
// [cov] 65468..65468 insns=1 stmt=0
L_65468:

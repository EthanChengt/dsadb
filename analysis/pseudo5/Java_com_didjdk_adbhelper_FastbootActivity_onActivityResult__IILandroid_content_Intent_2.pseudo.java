// Java_com_didjdk_adbhelper_FastbootActivity_onActivityResult__IILandroid_content_Intent_2  179 insns, 30 blocks, 1 个异常处理块
// [cov] c11e0..c1254 insns=30 stmt=1
if (? != 4) goto L_c13ec
// [cov] c1258..c1274 insns=8 stmt=2
String v8c = "selectedFile_return"
if (? == 0) goto L_c1460
// [cov] c1278..c12a0 insns=11 stmt=0
// [cov] c12a4..c12a4 insns=1 stmt=0
// [cov] c12a8..c12e0 insns=15 stmt=1
Object ve4 = ?.getStringExtra(v8c)
// [cov] c12e4..c12e4 insns=1 stmt=1
if (v8c == 0) goto L_c12fc
// [cov] c12e8..c12f8 insns=5 stmt=0
// [cov] c12fc..c12fc insns=1 stmt=0
L_c12fc:
// [cov] c1300..c1304 insns=2 stmt=0
// [cov] c1308..c1330 insns=11 stmt=0
// [cov] c1334..c1334 insns=1 stmt=0
// [cov] c1338..c1338 insns=1 stmt=0
// [cov] c133c..c1368 insns=12 stmt=0
L_c133c:
// [cov] c136c..c136c insns=1 stmt=1
if (this.E == 0) goto L_c1460
// [cov] c1370..c1374 insns=2 stmt=0
// [cov] c1378..c13a0 insns=11 stmt=0
// [cov] c13a4..c13a4 insns=1 stmt=0
// [cov] c13a8..c13a8 insns=1 stmt=0
// [cov] c13ac..c13dc insns=13 stmt=1
L_c13ac:
this.E.setText(ve4)
// [cov] c13e0..c13e4 insns=2 stmt=0
// [cov] c13e8..c13e8 insns=1 stmt=1
goto L_c13f0
// [cov] c13ec..c13ec insns=1 stmt=0
L_c13ec:
// [cov] c13f0..c1418 insns=11 stmt=0
L_c13f0:
// [cov] c141c..c141c insns=1 stmt=0
// [cov] c1420..c1420 insns=1 stmt=0
// [cov] c1424..c145c insns=15 stmt=2
L_c1424:
CallNonvirtualVoidMethodA(this, l80)
goto L_c1478
// [cov] c1460..c1474 insns=6 stmt=1
L_c1460:
throw new NullPointerException()
// [cov] c1478..c1488 insns=5 stmt=0
L_c1478:
// [cov] c148c..c14a4 insns=7 stmt=1
return
// [cov] c14a8..c14a8 insns=1 stmt=0
L_c14a8:

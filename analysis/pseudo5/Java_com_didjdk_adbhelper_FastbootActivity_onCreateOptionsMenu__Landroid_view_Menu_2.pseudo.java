// Java_com_didjdk_adbhelper_FastbootActivity_onCreateOptionsMenu__Landroid_view_Menu_2  229 insns, 36 blocks, 1 个异常处理块
// [cov] d0fc8..d1030 insns=27 stmt=0
// [cov] d1034..d105c insns=11 stmt=0
// [cov] d1060..d1068 insns=3 stmt=0
// [cov] d106c..d10a0 insns=14 stmt=1
Object vbc = this.getMenuInflater()
// [cov] d10a4..d10a4 insns=1 stmt=1
if (vbc == 0) goto L_d1314
// [cov] d10a8..d10ac insns=2 stmt=0
// [cov] d10b0..d10d8 insns=11 stmt=0
// [cov] d10dc..d10e4 insns=3 stmt=0
// [cov] d10e8..d10e8 insns=1 stmt=0
// [cov] d10ec..d1128 insns=16 stmt=1
L_d10ec:
vbc.inflate(2131558407, ?)
// [cov] d112c..d1130 insns=2 stmt=0
// [cov] d1134..d115c insns=11 stmt=0
// [cov] d1160..d1160 insns=1 stmt=0
// [cov] d1164..d1164 insns=1 stmt=0
// [cov] d1168..d119c insns=14 stmt=1
L_d1168:
boolean v1b8 = l50.J(this)
// [cov] d11a0..d11a4 insns=2 stmt=0
// [cov] d11a8..d11a8 insns=1 stmt=1
if (? == 0) goto L_d1314
// [cov] d11ac..d11b0 insns=2 stmt=0
// [cov] d11b4..d11dc insns=11 stmt=0
// [cov] d11e0..d11e8 insns=3 stmt=0
// [cov] d11ec..d11ec insns=1 stmt=0
// [cov] d11f0..d122c insns=16 stmt=1
L_d11f0:
Object v248 = ?.findItem(2131296616)
// [cov] d1230..d1274 insns=18 stmt=2
String v2a4 = "使用ROOT运行"
if (v248 == 0) goto L_d1314
// [cov] d1278..d127c insns=2 stmt=0
// [cov] d1280..d12a8 insns=11 stmt=0
// [cov] d12ac..d12b4 insns=3 stmt=0
// [cov] d12b8..d12b8 insns=1 stmt=0
// [cov] d12bc..d12f0 insns=14 stmt=1
L_d12bc:
Object v30c = v248.setTitle(v2a4)
// [cov] d12f4..d12f4 insns=1 stmt=1
if (v30c == 0) goto L_d130c
// [cov] d12f8..d1308 insns=5 stmt=0
// [cov] d130c..d1310 insns=2 stmt=1
L_d130c:
goto L_d1330
// [cov] d1314..d1328 insns=6 stmt=1
L_d1314:
throw new NullPointerException()
// [cov] d132c..d132c insns=1 stmt=0
L_d132c:
// [cov] d1330..d1340 insns=5 stmt=0
L_d1330:
// [cov] d1344..d1354 insns=5 stmt=1
return
// [cov] d1358..d1358 insns=1 stmt=0
L_d1358:

// Java_com_didjdk_adbhelper_FastbootActivity_C__  407 insns, 74 blocks, 1 个异常处理块
// [cov] b9288..b92e0 insns=23 stmt=0
// [cov] b92e4..b930c insns=11 stmt=0
// [cov] b9310..b9310 insns=1 stmt=0
// [cov] b9314..b9344 insns=13 stmt=1
this.t = 0
// [cov] b9348..b934c insns=2 stmt=0
// [cov] b9350..b9378 insns=11 stmt=0
// [cov] b937c..b937c insns=1 stmt=0
// [cov] b9380..b9380 insns=1 stmt=0
// [cov] b9384..b93b0 insns=12 stmt=1
L_b9384:
this.u = 1
// [cov] b93b4..b93b8 insns=2 stmt=0
// [cov] b93bc..b93e4 insns=11 stmt=0
// [cov] b93e8..b93e8 insns=1 stmt=0
// [cov] b93ec..b93ec insns=1 stmt=0
// [cov] b93f0..b941c insns=12 stmt=1
L_b93f0:
this.v = 0
// [cov] b9420..b9424 insns=2 stmt=0
// [cov] b9428..b9450 insns=11 stmt=0
// [cov] b9454..b9454 insns=1 stmt=0
// [cov] b9458..b9458 insns=1 stmt=0
// [cov] b945c..b9488 insns=12 stmt=1
L_b945c:
this.s = 0
// [cov] b948c..b9490 insns=2 stmt=0
// [cov] b9494..b94bc insns=11 stmt=0
// [cov] b94c0..b94c0 insns=1 stmt=0
// [cov] b94c4..b94c4 insns=1 stmt=0
// [cov] b94c8..b94f4 insns=12 stmt=0
L_b94c8:
// [cov] b94f8..b94f8 insns=1 stmt=1
if (this.c0 == 0) goto L_b989c
// [cov] b94fc..b9500 insns=2 stmt=0
// [cov] b9504..b952c insns=11 stmt=0
// [cov] b9530..b9530 insns=1 stmt=0
// [cov] b9534..b9534 insns=1 stmt=0
// [cov] b9538..b9568 insns=13 stmt=1
L_b9538:
boolean v2c8 = this.c0.sendEmptyMessage()
// [cov] b956c..b9570 insns=2 stmt=0
// [cov] b9574..b959c insns=11 stmt=0
// [cov] b95a0..b95a0 insns=1 stmt=0
// [cov] b95a4..b95a4 insns=1 stmt=0
// [cov] b95a8..b95d4 insns=12 stmt=0
L_b95a8:
// [cov] b95d8..b9608 insns=13 stmt=2
String v378 = "su"
if (this.R == 0) goto L_b989c
// [cov] b960c..b9610 insns=2 stmt=0
// [cov] b9614..b963c insns=11 stmt=0
// [cov] b9640..b9640 insns=1 stmt=0
// [cov] b9644..b9644 insns=1 stmt=0
// [cov] b9648..b9678 insns=13 stmt=1
L_b9648:
this.R.c(v378)
// [cov] b967c..b9694 insns=7 stmt=0
// [cov] b9698..b96a8 insns=5 stmt=0
// [cov] b96ac..b96ac insns=1 stmt=0
// [cov] b96b0..b96b0 insns=1 stmt=0
// [cov] b96b4..b96dc insns=11 stmt=1
L_b96b4:
Object v438 = new android.os.Handler
// [cov] b96e0..b96e0 insns=1 stmt=1
if (v438 == 0) goto L_b989c
// [cov] b96e4..b96e8 insns=2 stmt=0
// [cov] b96ec..b9714 insns=11 stmt=0
// [cov] b9718..b9718 insns=1 stmt=0
// [cov] b971c..b971c insns=1 stmt=0
// [cov] b9720..b974c insns=12 stmt=1
L_b9720:
v438.<init>()
// [cov] b9750..b9750 insns=1 stmt=1
if (v378 == 0) goto L_b9768
// [cov] b9754..b9764 insns=5 stmt=0
// [cov] b9768..b976c insns=2 stmt=0
L_b9768:
// [cov] b9770..b9780 insns=5 stmt=0
// [cov] b9784..b9784 insns=1 stmt=0
// [cov] b9788..b9788 insns=1 stmt=0
// [cov] b978c..b97b4 insns=11 stmt=1
L_b978c:
Object v510 = new com.didjdk.adbhelper.FastbootActivity$c
// [cov] b97b8..b97b8 insns=1 stmt=1
if (v510 == 0) goto L_b989c
// [cov] b97bc..b97c0 insns=2 stmt=0
// [cov] b97c4..b97ec insns=11 stmt=0
// [cov] b97f0..b97f0 insns=1 stmt=0
// [cov] b97f4..b97f4 insns=1 stmt=0
// [cov] b97f8..b9828 insns=13 stmt=1
L_b97f8:
v510.<init>(this)
// [cov] b982c..b9830 insns=2 stmt=0
// [cov] b9834..b985c insns=11 stmt=0
// [cov] b9860..b9860 insns=1 stmt=0
// [cov] b9864..b9864 insns=1 stmt=0
// [cov] b9868..b9898 insns=13 stmt=2
L_b9868:
boolean v5fc = v438.postDelayed(v510, 200)
goto L_b98b4
// [cov] b989c..b98b0 insns=6 stmt=1
L_b989c:
throw new NullPointerException()
// [cov] b98b4..b98c4 insns=5 stmt=0
L_b98b4:
// [cov] b98c8..b98dc insns=6 stmt=1
return
// [cov] b98e0..b98e0 insns=1 stmt=0
L_b98e0:

// Java_com_didjdk_adbhelper_ConnectActivity_onBackPressed__  360 insns, 70 blocks, 1 个异常处理块
// [cov] 7f158..7f1ac insns=22 stmt=0
// [cov] 7f1b0..7f1d8 insns=11 stmt=0
// [cov] 7f1dc..7f1dc insns=1 stmt=0
// [cov] 7f1e0..7f210 insns=13 stmt=0
// [cov] 7f214..7f218 insns=2 stmt=0
// [cov] 7f21c..7f220 insns=2 stmt=0
// [cov] 7f224..7f24c insns=11 stmt=0
// [cov] 7f250..7f250 insns=1 stmt=0
// [cov] 7f254..7f254 insns=1 stmt=0
// [cov] 7f258..7f284 insns=12 stmt=1
L_7f258:
this.B()
// [cov] 7f288..7f28c insns=2 stmt=0
// [cov] 7f290..7f2b8 insns=11 stmt=0
// [cov] 7f2bc..7f2bc insns=1 stmt=0
// [cov] 7f2c0..7f2c0 insns=1 stmt=0
// [cov] 7f2c4..7f2f0 insns=12 stmt=0
L_7f2c4:
// [cov] 7f2f4..7f2f4 insns=1 stmt=1
if (this.f == 0) goto L_7f6b4
// [cov] 7f2f8..7f2fc insns=2 stmt=0
// [cov] 7f300..7f328 insns=11 stmt=0
// [cov] 7f32c..7f32c insns=1 stmt=0
// [cov] 7f330..7f330 insns=1 stmt=0
// [cov] 7f334..7f348 insns=6 stmt=1
L_7f334:
this.f.a()
// [cov] 7f34c..7f35c insns=5 stmt=1
L_7f34c:
goto L_7f6cc
// [cov] 7f360..7f364 insns=2 stmt=0
L_7f360:
// [cov] 7f368..7f390 insns=11 stmt=0
// [cov] 7f394..7f394 insns=1 stmt=0
// [cov] 7f398..7f398 insns=1 stmt=0
// [cov] 7f39c..7f3c8 insns=12 stmt=1
L_7f39c:
this.A = 1
// [cov] 7f3cc..7f3d0 insns=2 stmt=0
// [cov] 7f3d4..7f3fc insns=11 stmt=0
// [cov] 7f400..7f400 insns=1 stmt=0
// [cov] 7f404..7f404 insns=1 stmt=0
// [cov] 7f408..7f444 insns=16 stmt=1
L_7f408:
Object v2d0 = this.getString(2131820635)
// [cov] 7f448..7f44c insns=2 stmt=0
// [cov] 7f450..7f478 insns=11 stmt=0
// [cov] 7f47c..7f47c insns=1 stmt=0
// [cov] 7f480..7f480 insns=1 stmt=0
// [cov] 7f484..7f4b4 insns=13 stmt=1
L_7f484:
l60.H(this, v2d0)
// [cov] 7f4b8..7f4b8 insns=1 stmt=1
if (v2d0 == 0) goto L_7f4d0
// [cov] 7f4bc..7f4cc insns=5 stmt=0
// [cov] 7f4d0..7f4d4 insns=2 stmt=0
L_7f4d0:
// [cov] 7f4d8..7f4e8 insns=5 stmt=0
// [cov] 7f4ec..7f4ec insns=1 stmt=0
// [cov] 7f4f0..7f4f0 insns=1 stmt=0
// [cov] 7f4f4..7f51c insns=11 stmt=1
L_7f4f4:
Object v3a8 = new android.os.Handler
// [cov] 7f520..7f520 insns=1 stmt=1
if (v3a8 == 0) goto L_7f6b4
// [cov] 7f524..7f528 insns=2 stmt=0
// [cov] 7f52c..7f554 insns=11 stmt=0
// [cov] 7f558..7f558 insns=1 stmt=0
// [cov] 7f55c..7f55c insns=1 stmt=0
// [cov] 7f560..7f58c insns=12 stmt=1
L_7f560:
v3a8.<init>()
// [cov] 7f590..7f594 insns=2 stmt=0
// [cov] 7f598..7f5a8 insns=5 stmt=0
// [cov] 7f5ac..7f5ac insns=1 stmt=0
// [cov] 7f5b0..7f5b0 insns=1 stmt=0
// [cov] 7f5b4..7f5dc insns=11 stmt=1
L_7f5b4:
Object v468 = new c.c.a.n
// [cov] 7f5e0..7f5e0 insns=1 stmt=1
if (v468 == 0) goto L_7f6b4
// [cov] 7f5e4..7f5e8 insns=2 stmt=0
// [cov] 7f5ec..7f614 insns=11 stmt=0
// [cov] 7f618..7f618 insns=1 stmt=0
// [cov] 7f61c..7f61c insns=1 stmt=0
// [cov] 7f620..7f650 insns=13 stmt=1
L_7f620:
v468.<init>(this)
// [cov] 7f654..7f658 insns=2 stmt=0
// [cov] 7f65c..7f684 insns=11 stmt=0
// [cov] 7f688..7f688 insns=1 stmt=0
// [cov] 7f68c..7f68c insns=1 stmt=0
// [cov] 7f690..7f6b0 insns=9 stmt=2
L_7f690:
boolean v554 = v3a8.postDelayed(v468, 2000)
goto L_7f34c
// [cov] 7f6b4..7f6c8 insns=6 stmt=1
L_7f6b4:
throw new NullPointerException()
// [cov] 7f6cc..7f6dc insns=5 stmt=0
L_7f6cc:
// [cov] 7f6e0..7f6f0 insns=5 stmt=1
return
// [cov] 7f6f4..7f6f4 insns=1 stmt=0
L_7f6f4:

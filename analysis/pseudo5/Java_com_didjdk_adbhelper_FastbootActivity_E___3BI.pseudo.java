// Java_com_didjdk_adbhelper_FastbootActivity_E___3BI  423 insns, 75 blocks, 2 个异常处理块
// [cov] bf03c..bf0c4 insns=35 stmt=0
// [cov] bf0c8..bf0c8 insns=1 stmt=0
// [cov] bf0cc..bf0f8 insns=12 stmt=1
Object va0 = new java.lang.String
// [cov] bf0fc..bf10c insns=5 stmt=0
L_bf0fc:
// [cov] bf110..bf124 insns=6 stmt=1
return
// [cov] bf128..bf128 insns=1 stmt=1
L_bf128:
if (x23 == 0) goto L_bf6b8
// [cov] bf12c..bf130 insns=2 stmt=0
// [cov] bf134..bf15c insns=11 stmt=0
// [cov] bf160..bf160 insns=1 stmt=0
// [cov] bf164..bf164 insns=1 stmt=0
// [cov] bf168..bf1a0 insns=15 stmt=1
L_bf168:
x23.<init>(?)
// [cov] bf1a4..bf1a8 insns=2 stmt=0
// [cov] bf1ac..bf1d4 insns=11 stmt=0
// [cov] bf1d8..bf1d8 insns=1 stmt=0
// [cov] bf1dc..bf1dc insns=1 stmt=0
// [cov] bf1e0..bf228 insns=19 stmt=1
L_bf1e0:
Object v1d0 = l60.allocate(489257264)
// [cov] bf22c..bf244 insns=7 stmt=0
// [cov] bf248..bf270 insns=11 stmt=0
// [cov] bf274..bf274 insns=1 stmt=0
// [cov] bf278..bf278 insns=1 stmt=0
// [cov] bf27c..bf2a8 insns=12 stmt=0
L_bf27c:
// [cov] bf2ac..bf2ac insns=1 stmt=1
if (v1d0 == 0) goto L_bf6b8
// [cov] bf2b0..bf2b4 insns=2 stmt=0
// [cov] bf2b8..bf2e0 insns=11 stmt=0
// [cov] bf2e4..bf2e4 insns=1 stmt=0
// [cov] bf2e8..bf2e8 insns=1 stmt=0
// [cov] bf2ec..bf320 insns=14 stmt=1
L_bf2ec:
Object v2c8 = v1d0.order(l68.BIG_ENDIAN)
// [cov] bf324..bf338 insns=6 stmt=1
if (v2c8 == 0) goto L_bf6b8
// [cov] bf33c..bf340 insns=2 stmt=0
// [cov] bf344..bf36c insns=11 stmt=0
// [cov] bf370..bf370 insns=1 stmt=0
// [cov] bf374..bf374 insns=1 stmt=0
// [cov] bf378..bf3b0 insns=15 stmt=1
L_bf378:
Object v358 = v2c8.putLong(489257264)
// [cov] bf3b4..bf3b4 insns=1 stmt=1
if (v358 == 0) goto L_bf3cc
// [cov] bf3b8..bf3c8 insns=5 stmt=0
// [cov] bf3cc..bf3d0 insns=2 stmt=0
L_bf3cc:
// [cov] bf3d4..bf3fc insns=11 stmt=0
// [cov] bf400..bf400 insns=1 stmt=0
// [cov] bf404..bf404 insns=1 stmt=0
// [cov] bf408..bf444 insns=16 stmt=1
L_bf408:
Object v3ec = v2c8.put(?)
// [cov] bf448..bf448 insns=1 stmt=1
if (v3ec == 0) goto L_bf460
// [cov] bf44c..bf45c insns=5 stmt=0
// [cov] bf460..bf460 insns=1 stmt=1
L_bf460:
if (x20 == 0) goto L_bf6b8
// [cov] bf464..bf468 insns=2 stmt=0
// [cov] bf46c..bf494 insns=11 stmt=0
// [cov] bf498..bf498 insns=1 stmt=0
// [cov] bf49c..bf49c insns=1 stmt=0
// [cov] bf4a0..bf4cc insns=12 stmt=0
L_bf4a0:
// [cov] bf4d0..bf4d0 insns=1 stmt=1
if (? == 0) goto L_bf4e8
// [cov] bf4d4..bf4e4 insns=5 stmt=0
// [cov] bf4e8..bf4ec insns=2 stmt=0
L_bf4e8:
// [cov] bf4f0..bf518 insns=11 stmt=0
// [cov] bf51c..bf51c insns=1 stmt=0
// [cov] bf520..bf520 insns=1 stmt=0
// [cov] bf524..bf554 insns=13 stmt=1
L_bf524:
Object v4fc = v2c8.array()
// [cov] bf558..bf558 insns=1 stmt=1
if (x20.a0 == 0) goto L_bf6b8
// [cov] bf55c..bf560 insns=2 stmt=0
// [cov] bf564..bf58c insns=11 stmt=0
// [cov] bf590..bf590 insns=1 stmt=0
// [cov] bf594..bf594 insns=1 stmt=0
// [cov] bf598..bf5c8 insns=13 stmt=1
L_bf598:
x20.a0.write(v4fc)
// [cov] bf5cc..bf5d0 insns=2 stmt=0
// [cov] bf5d4..bf5fc insns=11 stmt=0
// [cov] bf600..bf600 insns=1 stmt=0
// [cov] bf604..bf604 insns=1 stmt=0
// [cov] bf608..bf634 insns=12 stmt=0
L_bf608:
// [cov] bf638..bf64c insns=6 stmt=1
if (x20.a0 == 0) goto L_bf6b8
// [cov] bf650..bf654 insns=2 stmt=0
// [cov] bf658..bf680 insns=11 stmt=0
// [cov] bf684..bf684 insns=1 stmt=0
// [cov] bf688..bf688 insns=1 stmt=0
// [cov] bf68c..bf6b4 insns=11 stmt=2
L_bf68c:
x20.a0.flush()
goto L_bf0fc
// [cov] bf6b8..bf6cc insns=6 stmt=1
L_bf6b8:
throw new NullPointerException()
// [cov] bf6d0..bf6d0 insns=1 stmt=1
goto L_bf0fc
// [cov] bf6d4..bf6d4 insns=1 stmt=0
L_bf6d4:

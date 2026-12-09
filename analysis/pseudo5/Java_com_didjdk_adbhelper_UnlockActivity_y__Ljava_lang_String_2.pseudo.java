// Java_com_didjdk_adbhelper_UnlockActivity_y__Ljava_lang_String_2  803 insns, 147 blocks, 6 个异常处理块
//   异常 L_127168: catch (finally / 重抛)
// [cov] 126db4..126e5c insns=43 stmt=0
// [cov] 126e60..126e60 insns=1 stmt=0
// [cov] 126e64..126e90 insns=12 stmt=1
Object vc0 = new java.io.File
// [cov] 126e94..126e94 insns=1 stmt=0
// [cov] 126e98..126e9c insns=2 stmt=0
// [cov] 126ea0..126ec8 insns=11 stmt=0
// [cov] 126ecc..126ecc insns=1 stmt=0
// [cov] 126ed0..126ed0 insns=1 stmt=0
// [cov] 126ed4..126f04 insns=13 stmt=1
L_126ed4:
Object v134 = this.getFilesDir()
// [cov] 126f08..126f08 insns=1 stmt=1
if (v134 == 0) goto L_1279f0
// [cov] 126f0c..126f10 insns=2 stmt=0
// [cov] 126f14..126f3c insns=11 stmt=0
// [cov] 126f40..126f40 insns=1 stmt=0
// [cov] 126f44..126f44 insns=1 stmt=0
// [cov] 126f48..126f78 insns=13 stmt=1
L_126f48:
Object v1a8 = v134.getAbsolutePath()
// [cov] 126f7c..126fac insns=13 stmt=2
String v1f0 = "sign"
if (vc0 == 0) goto L_1279f0
// [cov] 126fb0..126fb4 insns=2 stmt=0
// [cov] 126fb8..126fe0 insns=11 stmt=0
// [cov] 126fe4..126fe4 insns=1 stmt=0
// [cov] 126fe8..126fe8 insns=1 stmt=0
// [cov] 126fec..12701c insns=13 stmt=1
L_126fec:
vc0.<init>(v1a8, v1f0)
// [cov] 127020..127020 insns=1 stmt=1
if (v1a8 == 0) goto L_127038
// [cov] 127024..127034 insns=5 stmt=0
// [cov] 127038..12703c insns=2 stmt=0
L_127038:
// [cov] 127040..127050 insns=5 stmt=0
// [cov] 127054..127054 insns=1 stmt=0
// [cov] 127058..127058 insns=1 stmt=0
// [cov] 12705c..127084 insns=11 stmt=1
L_12705c:
Object v2b4 = new java.io.FileOutputStream
// [cov] 127088..127088 insns=1 stmt=1
if (v2b4 == 0) goto L_1279f0
// [cov] 12708c..127090 insns=2 stmt=0
// [cov] 127094..1270bc insns=11 stmt=0
// [cov] 1270c0..1270c0 insns=1 stmt=0
// [cov] 1270c4..1270c4 insns=1 stmt=0
// [cov] 1270c8..1270f8 insns=13 stmt=1
L_1270c8:
v2b4.<init>(vc0)
// [cov] 1270fc..127100 insns=2 stmt=0
// [cov] 127104..12712c insns=11 stmt=0
    try {   // 受检区间 127130..127464，handler L_127168
        // [cov] 127130..127130 insns=1 stmt=0
        // [cov] 127134..127134 insns=1 stmt=0
        // [cov] 127138..127164 insns=12 stmt=0
L_127138:
        // [cov] 127168..12718c insns=10 stmt=0
L_127168:
        // [cov] 127190..1271c0 insns=13 stmt=1
L_127190:
        Object v3e8 = exception
        // [cov] 1271c4..1271c4 insns=1 stmt=1
        if (!v3e8 instanceof java.lang.Throwable) goto L_127564
        // [cov] 1271c8..1271c8 insns=1 stmt=1
        if (x24 == 0) goto L_1271e0
        // [cov] 1271cc..1271dc insns=5 stmt=0
        // [cov] 1271e0..1271e0 insns=1 stmt=1
L_1271e0:
        if (v3e8 == 0) goto L_127218
        // [cov] 1271e4..127210 insns=12 stmt=1
        throw v3e8
        // [cov] 127214..127214 insns=1 stmt=1
        goto L_127260
        // [cov] 127218..127224 insns=4 stmt=1
L_127218:
        throw new NullPointerException()
        // [cov] 127228..127258 insns=13 stmt=1
L_127228:
        Object v480 = exception
        // [cov] 12725c..12725c insns=1 stmt=1
        if (!v480 instanceof java.lang.Throwable) goto L_1275ac
        // [cov] 127260..127260 insns=1 stmt=1
L_127260:
        if (x20 == 0) goto L_127278
        // [cov] 127264..127274 insns=5 stmt=0
        // [cov] 127278..127278 insns=1 stmt=1
L_127278:
        if (x23 == 0) goto L_1272ec
        // [cov] 12727c..127280 insns=2 stmt=0
        // [cov] 127284..1272ac insns=11 stmt=0
        // [cov] 1272b0..1272b0 insns=1 stmt=0
        // [cov] 1272b4..1272b4 insns=1 stmt=0
        // [cov] 1272b8..1272e4 insns=12 stmt=1
L_1272b8:
        x23.close()
        // [cov] 1272e8..1272e8 insns=1 stmt=1
        goto L_1273b8
        // [cov] 1272ec..1272f8 insns=4 stmt=1
L_1272ec:
        throw new NullPointerException()
        // [cov] 1272fc..12732c insns=13 stmt=1
L_1272fc:
        Object v554 = exception
        // [cov] 127330..127330 insns=1 stmt=1
        if (!v554 instanceof java.lang.Throwable) goto L_127588
        // [cov] 127334..127334 insns=1 stmt=1
        if (x23 == 0) goto L_12734c
        // [cov] 127338..127348 insns=5 stmt=0
        // [cov] 12734c..12734c insns=1 stmt=1
L_12734c:
        if (v3e8 == 0) goto L_1279f0
        // [cov] 127350..127354 insns=2 stmt=0
        // [cov] 127358..127374 insns=8 stmt=0
        // [cov] 127378..127378 insns=1 stmt=0
        // [cov] 12737c..12737c insns=1 stmt=0
        // [cov] 127380..1273b4 insns=14 stmt=1
L_127380:
        v3e8.x2(v554)
        // [cov] 1273b8..1273b8 insns=1 stmt=1
L_1273b8:
        if (x24 == 0) goto L_1279f0
        // [cov] 1273bc..1273ec insns=13 stmt=1
        throw x24
        // [cov] 1273f0..1273f0 insns=1 stmt=1
        goto L_127a08
        // [cov] 1273f4..1273f4 insns=1 stmt=1
L_1273f4:
        if (? == 0) goto L_1275d8
        // [cov] 1273f8..1273fc insns=2 stmt=0
        // [cov] 127400..127428 insns=11 stmt=0
        // [cov] 12742c..12742c insns=1 stmt=0
        // [cov] 127430..127430 insns=1 stmt=0
        // [cov] 127434..127468 insns=14 stmt=1
L_127434:
        Object v698 = ?.getBytes(l88.UTF_8)
    } catch (Throwable e) {   // 127130
        goto L_127168;
    }
// [cov] 12746c..127484 insns=7 stmt=0
// [cov] 127488..1274b0 insns=11 stmt=0
// [cov] 1274b4..1274b4 insns=1 stmt=0
// [cov] 1274b8..1274b8 insns=1 stmt=0
// [cov] 1274bc..1274ec insns=13 stmt=1
L_1274bc:
v2b4.write(v698)
// [cov] 1274f0..1274f4 insns=2 stmt=0
// [cov] 1274f8..127520 insns=11 stmt=0
// [cov] 127524..127524 insns=1 stmt=0
// [cov] 127528..127528 insns=1 stmt=0
// [cov] 12752c..127558 insns=12 stmt=1
L_12752c:
v2b4.flush()
// [cov] 12755c..127560 insns=2 stmt=1
L_12755c:
goto L_127168
// [cov] 127564..127584 insns=9 stmt=2
L_127564:
throw v3e8
goto L_1275cc
// [cov] 127588..1275a8 insns=9 stmt=2
L_127588:
throw v554
goto L_1275cc
// [cov] 1275ac..1275c8 insns=8 stmt=1
L_1275ac:
throw v480
// [cov] 1275cc..1275d4 insns=3 stmt=1
L_1275cc:
goto L_127a08
// [cov] 1275d8..1275ec insns=6 stmt=1
L_1275d8:
throw new NullPointerException()
// [cov] 1275f0..1275f0 insns=1 stmt=1
goto L_127168
// [cov] 1275f4..1275f8 insns=2 stmt=0
L_1275f4:
// [cov] 1275fc..127624 insns=11 stmt=0
// [cov] 127628..127628 insns=1 stmt=0
// [cov] 12762c..12762c insns=1 stmt=0
// [cov] 127630..12765c insns=12 stmt=1
L_127630:
v2b4.close()
// [cov] 127660..127664 insns=2 stmt=0
// [cov] 127668..127690 insns=11 stmt=0
// [cov] 127694..127694 insns=1 stmt=0
// [cov] 127698..127698 insns=1 stmt=0
// [cov] 12769c..1276d0 insns=14 stmt=1
L_12769c:
Object v900 = la0.a(this)
// [cov] 1276d4..1276d4 insns=1 stmt=1
if (v698 == 0) goto L_1276ec
// [cov] 1276d8..1276e8 insns=5 stmt=0
// [cov] 1276ec..1276ec insns=1 stmt=1
L_1276ec:
if (v900 == 0) goto L_1279f0
// [cov] 1276f0..1276f4 insns=2 stmt=0
// [cov] 1276f8..127720 insns=11 stmt=0
// [cov] 127724..127724 insns=1 stmt=0
// [cov] 127728..127728 insns=1 stmt=0
// [cov] 12772c..12775c insns=13 stmt=1
L_12772c:
Object v98c = v900.edit()
// [cov] 127760..127778 insns=7 stmt=0
// [cov] 12777c..1277a4 insns=11 stmt=0
// [cov] 1277a8..1277a8 insns=1 stmt=0
// [cov] 1277ac..1277ac insns=1 stmt=0
// [cov] 1277b0..1277e0 insns=13 stmt=1
L_1277b0:
long va10 = vc0.lastModified()
// [cov] 1277e4..1277e8 insns=2 stmt=0
// [cov] 1277ec..127814 insns=11 stmt=0
// [cov] 127818..127818 insns=1 stmt=0
// [cov] 12781c..12781c insns=1 stmt=0
// [cov] 127820..127854 insns=14 stmt=1
L_127820:
Object va84 = l90.valueOf(va10)
// [cov] 127858..127870 insns=7 stmt=0
// [cov] 127874..12789c insns=11 stmt=0
// [cov] 1278a0..1278a0 insns=1 stmt=0
// [cov] 1278a4..1278a4 insns=1 stmt=0
// [cov] 1278a8..1278dc insns=14 stmt=1
L_1278a8:
Object vb0c = lb0.m(va84)
// [cov] 1278e0..1278e0 insns=1 stmt=1
if (va84 == 0) goto L_1278f8
// [cov] 1278e4..1278f4 insns=5 stmt=0
// [cov] 1278f8..1278f8 insns=1 stmt=1
L_1278f8:
if (v98c == 0) goto L_1279f0
// [cov] 1278fc..127900 insns=2 stmt=0
// [cov] 127904..12792c insns=11 stmt=0
// [cov] 127930..127930 insns=1 stmt=0
// [cov] 127934..127934 insns=1 stmt=0
// [cov] 127938..12796c insns=14 stmt=1
L_127938:
Object vb9c = v98c.putString(v1f0, vb0c)
// [cov] 127970..127984 insns=6 stmt=1
if (vb9c == 0) goto L_1279f0
// [cov] 127988..12798c insns=2 stmt=0
// [cov] 127990..1279b8 insns=11 stmt=0
// [cov] 1279bc..1279bc insns=1 stmt=0
// [cov] 1279c0..1279c0 insns=1 stmt=0
// [cov] 1279c4..1279ec insns=11 stmt=2
L_1279c4:
vb9c.apply()
goto L_127a08
// [cov] 1279f0..127a04 insns=6 stmt=1
L_1279f0:
throw new NullPointerException()
// [cov] 127a08..127a18 insns=5 stmt=0
L_127a08:
// [cov] 127a1c..127a38 insns=8 stmt=1
return
// [cov] 127a3c..127a3c insns=1 stmt=0
L_127a3c:

// Java_com_didjdk_adbhelper_UnlockActivity_y__Ljava_lang_String_2  803 insns, 147 blocks, 6 个异常处理块
//   异常 L_127168: catch (finally / 重抛)
Object vc0 = new l70
L_126ed4:
Object v134 = this.getFilesDir()
if (v134 == 0) goto L_1279f0
L_126f48:
Object v1a8 = v134.getAbsolutePath()
String v1f0 = "sign"
if (vc0 == 0) goto L_1279f0
L_126fec:
vc0.<init>(v1a8, v1f0)
if (v1a8 == 0) goto L_127038
L_127038:
L_12705c:
Object v2b4 = new x1
if (v2b4 == 0) goto L_1279f0
L_1270c8:
v2b4.<init>(vc0)
    try {   // 受检区间 127130..127464，handler L_127168
L_127138:
L_127168:
L_127190:
        Object v3e8 = exception
        if (!v3e8 instanceof java.lang.Throwable) goto L_127564
        if (x24 == 0) goto L_1271e0
L_1271e0:
        if (v3e8 == 0) goto L_127218
        throw v3e8
        goto L_127260
L_127218:
        throw new NullPointerException()
L_127228:
        Object v480 = exception
        if (!v480 instanceof java.lang.Throwable) goto L_1275ac
L_127260:
        if (x20 == 0) goto L_127278
L_127278:
        if (x23 == 0) goto L_1272ec
L_1272b8:
        x23.close()
        goto L_1273b8
L_1272ec:
        throw new NullPointerException()
L_1272fc:
        Object v554 = exception
        if (!v554 instanceof java.lang.Throwable) goto L_127588
        if (x23 == 0) goto L_12734c
L_12734c:
        if (v3e8 == 0) goto L_1279f0
L_127380:
        v3e8.x2(v554)
L_1273b8:
        if (x24 == 0) goto L_1279f0
        throw x24
        goto L_127a08
L_1273f4:
        if (? == 0) goto L_1275d8
L_127434:
        Object v698 = ?.getBytes(l88.UTF_8)
    } catch (Throwable e) {   // 127130
        goto L_127168;
    }
L_1274bc:
v2b4.write(v698)
L_12752c:
v2b4.flush()
L_12755c:
goto L_127168
L_127564:
throw v3e8
goto L_1275cc
L_127588:
throw v554
goto L_1275cc
L_1275ac:
throw v480
L_1275cc:
goto L_127a08
L_1275d8:
throw new NullPointerException()
goto L_127168
L_1275f4:
L_127630:
v2b4.close()
L_12769c:
Object v900 = la0.a(this)
if (v698 == 0) goto L_1276ec
L_1276ec:
if (v900 == 0) goto L_1279f0
L_12772c:
Object v98c = v900.edit()
L_1277b0:
long va10 = vc0.lastModified()
L_127820:
Object va84 = l90.valueOf(va10)
L_1278a8:
Object vb0c = lb0.m(va84)
if (va84 == 0) goto L_1278f8
L_1278f8:
if (v98c == 0) goto L_1279f0
L_127938:
Object vb9c = v98c.putString(v1f0, vb0c)
if (vb9c == 0) goto L_1279f0
L_1279c4:
vb9c.apply()
goto L_127a08
L_1279f0:
throw new NullPointerException()
L_127a08:
return
L_127a3c:

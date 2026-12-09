// Java_b_s_m_h__Landroid_content_Context_2ZILjava_lang_String_2  599 insns, 109 blocks, 3 个异常处理块
//   异常 L_11948: catch java.lang.Exception
    try {   // 受检区间 11328..11bcc，handler L_11948
        Object vbc = new l70
        if (? == 0) goto L_11930
L_1139c:
        Object v130 = ?.getFilesDir()
        if (v130 == 0) goto L_11930
L_11410:
        Object v1a4 = v130.getAbsolutePath()
        if (vbc == 0) goto L_11930
L_11498:
        vbc.<init>(v1a4, ?)
L_11508:
        boolean v29c = vbc.exists()
        if (bit#0(x8)) goto L_11564
        goto L_11a58
L_11564:
L_115a0:
        Object v334 = ?.getResources()
        if (v334 == 0) goto L_1162c
        goto L_11948
L_1162c:
        throw new NullPointerException()
        goto L_11948
L_1164c:
L_11650:
        Object v3e8 = v334.openRawResource(?)
        goto L_11948
L_11690:
L_116c8:
        Object v454 = new x1
        if (v454 == 0) goto L_11930
L_11734:
        v454.<init>(vbc)
        if (v3e8 == 0) goto L_11930
L_1178c:
L_117c0:
        int v554 = v3e8.x2()
        if (v554 == 1) goto L_11a90
        if (x21 == 0) goto L_11814
L_11814:
        String v5a4 = "88"
L_11868:
        int v600 = l98.parseInt(v5a4)
L_118dc:
        v454.write(env->)
        goto L_11948
L_11930:
        throw new NullPointerException()
L_11948:
        if (!x19 instanceof java.lang.Exception) goto L_11a10
        if (x20 == 0) goto L_1199c
L_1199c:
        if (x19 == 0) goto L_11a3c
L_119e4:
        goto L_11a54
L_11a10:
        goto L_11a54
L_11a3c:
        throw new NullPointerException()
L_11a54:
L_11a58:
        return
L_11a8c:
L_11a90:
L_11acc:
L_11b38:
L_11ba4:
    } catch (java.lang.Exception e) {   // 11328
        goto L_11948;
    }
goto L_11a58

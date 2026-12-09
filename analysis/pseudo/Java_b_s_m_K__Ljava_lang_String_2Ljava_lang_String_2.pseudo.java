// Java_b_s_m_K__Ljava_lang_String_2Ljava_lang_String_2  494 insns, 84 blocks, 4 个异常处理块
//   异常 L_16f2c: catch java.lang.Exception
Object vd0 = l50.decode(?, 11)
if (? == 0) goto L_16cfc
L_16cfc:
L_16d38:
L_16d68:
L_16d6c:
return
L_16d98:
if (? == 0) goto L_16f94
L_16de0:
L_16e84:
if (x19 == 0) goto L_16edc
L_16edc:
    try {   // 受检区间 16ef8..1737c，handler L_16f2c
L_16f00:
L_16f2c:
        if (x19 instanceof java.lang.Exception) goto L_16d68
        goto L_16d68
L_16f94:
        throw new NullPointerException()
        goto L_16d68
L_16fb0:
        if (x19 == 0) goto L_1738c
L_16ff0:
        if (x19 == 0) goto L_1703c
L_1703c:
L_17094:
        if (x19 == 0) goto L_170e4
L_170e4:
        if (x19 == 0) goto L_1738c
L_17124:
L_171dc:
        if (x19 == 0) goto L_1722c
L_1722c:
        if (x19 == 0) goto L_1738c
L_1726c:
L_172dc:
L_1734c:
    } catch (java.lang.Exception e) {   // 16ef8
        goto L_16f2c;
    }
goto L_16d6c
L_1738c:
throw new NullPointerException()
goto L_16f2c
L_173a8:

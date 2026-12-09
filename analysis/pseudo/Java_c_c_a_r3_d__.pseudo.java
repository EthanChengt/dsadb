// Java_c_c_a_r3_d__  384 insns, 76 blocks, 6 个异常处理块
//   异常 L_4c7fc: catch java.io.IOException
this.g = 1
L_4c7c8:
L_4c7f8:
L_4c7fc:
Object v138 = exception
if (!v138 instanceof java.io.IOException) goto L_4c9f4
if (x21 == 0) goto L_4c850
L_4c850:
if (v138 == 0) goto L_4c9b4
L_4c890:
v138.printStackTrace()
L_4c8c4:
L_4c900:
if (x21 == 0) goto L_4c948
L_4c948:
if (this.e == 0) goto L_4c9cc
L_4c988:
this.e.destroy()
goto L_4c9cc
L_4c9b4:
throw new NullPointerException()
L_4c9cc:
return
L_4c9f4:
throw x22
goto L_4c9cc
L_4ca20:
if (this.b == 0) goto L_4ccb0
    try {   // 受检区间 4ca58..4cca4，handler L_4c7fc
L_4ca60:
        this.b.close()
L_4cacc:
        if (this.d == 0) goto L_4cb54
        goto L_4c7fc
L_4cb54:
        throw new NullPointerException()
        goto L_4c7f8
L_4cb70:
L_4cb74:
        this.d.close()
        goto L_4c7fc
L_4cbac:
        goto L_4c7fc
L_4cbec:
L_4cbf0:
        goto L_4c7fc
L_4cc28:
        if (this.c == 0) goto L_4ccb0
L_4cc7c:
        this.c.close()
    } catch (java.io.IOException e) {   // 4ca58
        goto L_4c7fc;
    }
goto L_4c8c4
L_4ccb0:
throw new NullPointerException()
goto L_4c7fc
L_4cccc:

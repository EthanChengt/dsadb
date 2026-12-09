// Java_com_didjdk_adbhelper_FastbootActivity_00024a_run__  249 insns, 45 blocks, 3 个异常处理块
//   异常 L_a4c04: catch java.io.IOException
goto L_a4c04
L_a49d4:
goto L_a4c04
L_a4a10:
if (this.b == 0) goto L_a4bec
    try {   // 受检区间 a4a48..a4be0，handler L_a4c04
L_a4a50:
        this.b.d0 = 0
L_a4ab8:
        Object v174 = new x1
        String v1a8 = "localhost"
        if (v174 == 0) goto L_a4bec
L_a4b40:
        v174.<init>(v1a8, 5007)
L_a4bb8:
        v174.close()
    } catch (java.io.IOException e) {   // a4a48
        goto L_a4c04;
    }
goto L_a4d08
L_a4bec:
throw new NullPointerException()
L_a4c04:
Object v2c0 = exception
if (!v2c0 instanceof java.io.IOException) goto L_a4cc4
if (x20 == 0) goto L_a4c58
L_a4c58:
if (v2c0 == 0) goto L_a4cf0
L_a4c98:
v2c0.printStackTrace()
goto L_a4d08
L_a4cc4:
throw v2c0
goto L_a4d08
L_a4cf0:
throw new NullPointerException()
L_a4d08:
return
L_a4d30:

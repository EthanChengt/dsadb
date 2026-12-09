// Java_com_didjdk_adbhelper_FastbootActivity_00024a_run__  249 insns, 45 blocks, 3 个异常处理块
//   异常 L_a4c04: catch java.io.IOException
// [cov] a4950..a4998 insns=19 stmt=0
// [cov] a499c..a49c4 insns=11 stmt=0
// [cov] a49c8..a49c8 insns=1 stmt=0
// [cov] a49cc..a49d0 insns=2 stmt=1
goto L_a4c04
// [cov] a49d4..a4a04 insns=13 stmt=0
L_a49d4:
// [cov] a4a08..a4a0c insns=2 stmt=1
goto L_a4c04
// [cov] a4a10..a4a10 insns=1 stmt=1
L_a4a10:
if (this.b == 0) goto L_a4bec
// [cov] a4a14..a4a18 insns=2 stmt=0
// [cov] a4a1c..a4a44 insns=11 stmt=0
    try {   // 受检区间 a4a48..a4be0，handler L_a4c04
        // [cov] a4a48..a4a48 insns=1 stmt=0
        // [cov] a4a4c..a4a4c insns=1 stmt=0
        // [cov] a4a50..a4a7c insns=12 stmt=1
L_a4a50:
        this.b.d0 = 0
        // [cov] a4a80..a4a98 insns=7 stmt=0
        // [cov] a4a9c..a4aac insns=5 stmt=0
        // [cov] a4ab0..a4ab0 insns=1 stmt=0
        // [cov] a4ab4..a4ab4 insns=1 stmt=0
        // [cov] a4ab8..a4ae0 insns=11 stmt=1
L_a4ab8:
        Object v174 = new java.net.Socket
        // [cov] a4ae4..a4b00 insns=8 stmt=2
        String v1a8 = "localhost"
        if (v174 == 0) goto L_a4bec
        // [cov] a4b04..a4b08 insns=2 stmt=0
        // [cov] a4b0c..a4b34 insns=11 stmt=0
        // [cov] a4b38..a4b38 insns=1 stmt=0
        // [cov] a4b3c..a4b3c insns=1 stmt=0
        // [cov] a4b40..a4b78 insns=15 stmt=1
L_a4b40:
        v174.<init>(v1a8, 5007)
        // [cov] a4b7c..a4b80 insns=2 stmt=0
        // [cov] a4b84..a4bac insns=11 stmt=0
        // [cov] a4bb0..a4bb0 insns=1 stmt=0
        // [cov] a4bb4..a4bb4 insns=1 stmt=0
        // [cov] a4bb8..a4be4 insns=12 stmt=1
L_a4bb8:
        v174.close()
    } catch (java.io.IOException e) {   // a4a48
        goto L_a4c04;
    }
// [cov] a4be8..a4be8 insns=1 stmt=1
goto L_a4d08
// [cov] a4bec..a4c00 insns=6 stmt=1
L_a4bec:
throw new NullPointerException()
// [cov] a4c04..a4c38 insns=14 stmt=1
L_a4c04:
Object v2c0 = exception
// [cov] a4c3c..a4c3c insns=1 stmt=1
if (!v2c0 instanceof java.io.IOException) goto L_a4cc4
// [cov] a4c40..a4c40 insns=1 stmt=1
if (x20 == 0) goto L_a4c58
// [cov] a4c44..a4c54 insns=5 stmt=0
// [cov] a4c58..a4c58 insns=1 stmt=1
L_a4c58:
if (v2c0 == 0) goto L_a4cf0
// [cov] a4c5c..a4c60 insns=2 stmt=0
// [cov] a4c64..a4c8c insns=11 stmt=0
// [cov] a4c90..a4c90 insns=1 stmt=0
// [cov] a4c94..a4c94 insns=1 stmt=0
// [cov] a4c98..a4cc0 insns=11 stmt=2
L_a4c98:
v2c0.printStackTrace()
goto L_a4d08
// [cov] a4cc4..a4cec insns=11 stmt=2
L_a4cc4:
throw v2c0
goto L_a4d08
// [cov] a4cf0..a4d04 insns=6 stmt=1
L_a4cf0:
throw new NullPointerException()
// [cov] a4d08..a4d18 insns=5 stmt=0
L_a4d08:
// [cov] a4d1c..a4d2c insns=5 stmt=1
return
// [cov] a4d30..a4d30 insns=1 stmt=0
L_a4d30:

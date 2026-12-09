// Java_com_didjdk_adbhelper_ConnectActivity_x__Lcom_didjdk_adbhelper_ConnectActivity_2Landroid_hardware_usb_UsbDevice_2Landroid_hardware_usb_UsbInterface_2  473 insns, 88 blocks, 2 个异常处理块
//   异常 L_a1d9c: catch (finally / 重抛)
// [cov] a17b0..a1844 insns=38 stmt=1
if (? == 0) goto L_a1e5c
// [cov] a1848..a1870 insns=11 stmt=0
// [cov] a1874..a1894 insns=9 stmt=1
if (bit#0(x9)) goto L_a1d04
// [cov] a1898..a1898 insns=1 stmt=1
if (bit#0(x8)) goto L_a1d04
// [cov] a189c..a18c4 insns=11 stmt=0
    try {   // 受检区间 a18c8..a1cfc，handler L_a1d9c
        // [cov] a18c8..a18c8 insns=1 stmt=0
        // [cov] a18cc..a18fc insns=13 stmt=0
        // [cov] a1900..a1900 insns=1 stmt=1
        if (?.R == 0) goto L_a1c7c
        // [cov] a1904..a1908 insns=2 stmt=0
        // [cov] a190c..a1934 insns=11 stmt=0
        // [cov] a1938..a1938 insns=1 stmt=0
        // [cov] a193c..a193c insns=1 stmt=0
        // [cov] a1940..a1974 insns=14 stmt=1
L_a1940:
        Object v1a8 = ?.R.openDevice(?)
        // [cov] a1978..a198c insns=6 stmt=1
        if (v1a8 == 0) goto L_a1d04
        // [cov] a1990..a1994 insns=2 stmt=0
        // [cov] a1998..a19c0 insns=11 stmt=0
        // [cov] a19c4..a19c4 insns=1 stmt=0
        // [cov] a19c8..a19c8 insns=1 stmt=0
        // [cov] a19cc..a1a04 insns=15 stmt=1
L_a19cc:
        boolean v238 = v1a8.claimInterface(?)
        // [cov] a1a08..a1a0c insns=2 stmt=0
        // [cov] a1a10..a1a14 insns=2 stmt=0
        // [cov] a1a18..a1a28 insns=5 stmt=0
        // [cov] a1a2c..a1a2c insns=1 stmt=0
        // [cov] a1a30..a1a30 insns=1 stmt=0
        // [cov] a1a34..a1a5c insns=11 stmt=1
L_a1a34:
        Object v290 = new java.lang.Thread
        // [cov] a1a60..a1a64 insns=2 stmt=0
        // [cov] a1a68..a1a78 insns=5 stmt=0
        // [cov] a1a7c..a1a7c insns=1 stmt=0
        // [cov] a1a80..a1a80 insns=1 stmt=0
        // [cov] a1a84..a1aac insns=11 stmt=1
L_a1a84:
        Object v2e0 = new c.c.a.d3
        // [cov] a1ab0..a1ab0 insns=1 stmt=1
        if (v2e0 == 0) goto L_a1c7c
        // [cov] a1ab4..a1ab8 insns=2 stmt=0
        // [cov] a1abc..a1ae4 insns=11 stmt=0
        // [cov] a1ae8..a1ae8 insns=1 stmt=0
        // [cov] a1aec..a1aec insns=1 stmt=0
        // [cov] a1af0..a1b24 insns=14 stmt=1
L_a1af0:
        v2e0.<init>(?, v1a8, ?)
        // [cov] a1b28..a1b28 insns=1 stmt=1
        if (v290 == 0) goto L_a1c7c
        // [cov] a1b2c..a1b30 insns=2 stmt=0
        // [cov] a1b34..a1b5c insns=11 stmt=0
        // [cov] a1b60..a1b60 insns=1 stmt=0
        // [cov] a1b64..a1b64 insns=1 stmt=0
        // [cov] a1b68..a1b98 insns=13 stmt=1
L_a1b68:
        v290.<init>(v2e0)
        // [cov] a1b9c..a1ba0 insns=2 stmt=0
        // [cov] a1ba4..a1bcc insns=11 stmt=0
        // [cov] a1bd0..a1bd0 insns=1 stmt=0
        // [cov] a1bd4..a1bd4 insns=1 stmt=0
        // [cov] a1bd8..a1c04 insns=12 stmt=1
L_a1bd8:
        v290.start()
        // [cov] a1c08..a1c0c insns=2 stmt=0
        // [cov] a1c10..a1c38 insns=11 stmt=0
        // [cov] a1c3c..a1c3c insns=1 stmt=0
        // [cov] a1c40..a1c40 insns=1 stmt=0
        // [cov] a1c44..a1c70 insns=12 stmt=1
L_a1c44:
        ?.Q = ?
        // [cov] a1c74..a1c78 insns=2 stmt=1
        goto L_a1edc
        // [cov] a1c7c..a1c90 insns=6 stmt=1
L_a1c7c:
        throw new NullPointerException()
        // [cov] a1c94..a1c94 insns=1 stmt=1
        goto L_a1d9c
        // [cov] a1c98..a1c9c insns=2 stmt=0
L_a1c98:
        // [cov] a1ca0..a1cc8 insns=11 stmt=0
        // [cov] a1ccc..a1ccc insns=1 stmt=0
        // [cov] a1cd0..a1cd0 insns=1 stmt=0
        // [cov] a1cd4..a1d00 insns=12 stmt=1
L_a1cd4:
        v1a8.close()
    } catch (Throwable e) {   // a18c8
        goto L_a1d9c;
    }
// [cov] a1d04..a1d04 insns=1 stmt=1
L_a1d04:
if (? == 0) goto L_a1d1c
// [cov] a1d08..a1d18 insns=5 stmt=0
// [cov] a1d1c..a1d20 insns=2 stmt=0
L_a1d1c:
// [cov] a1d24..a1d4c insns=11 stmt=0
// [cov] a1d50..a1d50 insns=1 stmt=0
// [cov] a1d54..a1d60 insns=4 stmt=1
goto L_a1da4
// [cov] a1d64..a1d64 insns=1 stmt=0
L_a1d64:
// [cov] a1d68..a1d98 insns=13 stmt=1
L_a1d68:
?.Q = 0
// [cov] a1d9c..a1da0 insns=2 stmt=0
L_a1d9c:
// [cov] a1da4..a1dd4 insns=13 stmt=1
L_a1da4:
Object v600 = exception
// [cov] a1dd8..a1dd8 insns=1 stmt=1
if (!v600 instanceof java.lang.Throwable) goto L_a1eac
// [cov] a1ddc..a1ddc insns=1 stmt=1
if (x21 == 0) goto L_a1df4
// [cov] a1de0..a1df0 insns=5 stmt=0
// [cov] a1df4..a1e08 insns=6 stmt=0
L_a1df4:
// [cov] a1e0c..a1e20 insns=6 stmt=0
// [cov] a1e24..a1e24 insns=1 stmt=1
L_a1e24:
if (v600 == 0) goto L_a1e5c
// [cov] a1e28..a1e54 insns=12 stmt=1
throw v600
// [cov] a1e58..a1e58 insns=1 stmt=1
goto L_a1e74
// [cov] a1e5c..a1e70 insns=6 stmt=1
L_a1e5c:
throw new NullPointerException()
// [cov] a1e74..a1e74 insns=1 stmt=0
L_a1e74:
// [cov] a1e78..a1e88 insns=5 stmt=0
L_a1e78:
// [cov] a1e8c..a1ea8 insns=8 stmt=1
return
// [cov] a1eac..a1ed4 insns=11 stmt=2
L_a1eac:
throw x23
goto L_a1e74
// [cov] a1ed8..a1ed8 insns=1 stmt=0
L_a1ed8:
// [cov] a1edc..a1ef0 insns=6 stmt=0
L_a1edc:
// [cov] a1ef4..a1f08 insns=6 stmt=0
// [cov] a1f0c..a1f0c insns=1 stmt=1
goto L_a1e78
// [cov] a1f10..a1f10 insns=1 stmt=0
L_a1f10:

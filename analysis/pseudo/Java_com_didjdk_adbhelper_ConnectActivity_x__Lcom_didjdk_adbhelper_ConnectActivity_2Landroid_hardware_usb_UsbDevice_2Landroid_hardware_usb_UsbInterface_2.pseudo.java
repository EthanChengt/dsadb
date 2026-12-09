// Java_com_didjdk_adbhelper_ConnectActivity_x__Lcom_didjdk_adbhelper_ConnectActivity_2Landroid_hardware_usb_UsbDevice_2Landroid_hardware_usb_UsbInterface_2  473 insns, 88 blocks, 2 个异常处理块
//   异常 L_a1d9c: catch (finally / 重抛)
if (? == 0) goto L_a1e5c
if (bit#0(x9)) goto L_a1d04
if (bit#0(x8)) goto L_a1d04
    try {   // 受检区间 a18c8..a1cfc，handler L_a1d9c
        if (?.R == 0) goto L_a1c7c
L_a1940:
        Object v1a8 = ?.R.openDevice(?)
        if (v1a8 == 0) goto L_a1d04
L_a19cc:
        boolean v238 = v1a8.claimInterface(?)
L_a1a34:
        Object v290 = new x1
L_a1a84:
        Object v2e0 = new x1
        if (v2e0 == 0) goto L_a1c7c
L_a1af0:
        v2e0.<init>(?, v1a8, ?)
        if (v290 == 0) goto L_a1c7c
L_a1b68:
        v290.<init>(v2e0)
L_a1bd8:
        v290.start()
L_a1c44:
        ?.Q = ?
        goto L_a1edc
L_a1c7c:
        throw new NullPointerException()
        goto L_a1d9c
L_a1c98:
L_a1cd4:
        v1a8.close()
    } catch (Throwable e) {   // a18c8
        goto L_a1d9c;
    }
L_a1d04:
if (? == 0) goto L_a1d1c
L_a1d1c:
goto L_a1da4
L_a1d64:
L_a1d68:
?.Q = 0
L_a1d9c:
L_a1da4:
Object v600 = exception
if (!v600 instanceof java.lang.Throwable) goto L_a1eac
if (x21 == 0) goto L_a1df4
L_a1df4:
L_a1e24:
if (v600 == 0) goto L_a1e5c
throw v600
goto L_a1e74
L_a1e5c:
throw new NullPointerException()
L_a1e74:
L_a1e78:
return
L_a1eac:
throw x23
goto L_a1e74
L_a1ed8:
L_a1edc:
goto L_a1e78
L_a1f10:

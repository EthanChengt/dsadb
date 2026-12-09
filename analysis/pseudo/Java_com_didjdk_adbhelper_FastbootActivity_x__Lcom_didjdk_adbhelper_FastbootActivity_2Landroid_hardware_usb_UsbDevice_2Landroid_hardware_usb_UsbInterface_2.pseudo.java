// Java_com_didjdk_adbhelper_FastbootActivity_x__Lcom_didjdk_adbhelper_FastbootActivity_2Landroid_hardware_usb_UsbDevice_2Landroid_hardware_usb_UsbInterface_2  793 insns, 145 blocks, 4 个异常处理块
//   异常 L_dad50: catch java.lang.Throwable
if (? == 0) goto L_dacb8
if (? == 0) goto L_daadc
if (bit#0(x8)) goto L_daadc
    try {   // 受检区间 da29c..dab40，handler L_dad50
        if (?.W == 0) goto L_da9cc
L_da314:
        Object v1a8 = ?.W.openDevice(?)
L_da39c:
        ?.X = v1a8
        if (v1a8 == 0) goto L_daadc
L_da40c:
        boolean v2a4 = v1a8.claimInterface(?)
L_da48c:
        if (?.c0 == 0) goto L_da9cc
L_da4fc:
        boolean v394 = ?.c0.sendEmptyMessage(1)
L_da56c:
        Object v3f4 = new x1
L_da5d4:
        if (v3f4 == 0) goto L_da9cc
L_da644:
        v3f4.<init>(?.X, ?)
L_da6b4:
        ?.Y = v3f4
L_da720:
        ?.V = ?
L_da78c:
        if (?.c0 == 0) goto L_dac28
L_da810:
        boolean v6a8 = ?.c0.sendEmptyMessage(2)
L_da884:
        Object v70c = new x1
        if (v70c == 0) goto L_da9cc
L_da8f0:
        v70c.<init>(?)
L_da960:
        ?.runOnUiThread(v70c)
        goto L_dadb8
L_da9cc:
        throw new NullPointerException()
        goto L_dad50
L_da9e8:
L_daa24:
        if (?.X == 0) goto L_dac28
L_daaa8:
        ?.X.close()
L_daadc:
L_dab18:
    } catch (java.lang.Throwable e) {   // da29c
        goto L_dad50;
    }
if (x21 == 0) goto L_dab60
L_dab60:
if (?.c0 == 0) goto L_dac28
L_daba0:
boolean va34 = ?.c0.sendEmptyMessage()
goto L_dad50
L_dac28:
throw new NullPointerException()
goto L_dad50
L_dac48:
L_dac4c:
?.V = 0
goto L_dadb4
L_dacb0:
goto L_dadb8
L_dacb8:
throw new NullPointerException()
goto L_dadb4
L_dacd4:
L_dacec:
L_dad1c:
if (vbd8 == 0) goto L_dacb8
throw vbd8
L_dad4c:
L_dad50:
Object vbd8 = exception
if (vbd8 instanceof java.lang.Throwable) goto L_dacd4
throw vbd8
L_dadb4:
L_dadb8:
return
L_dade4:

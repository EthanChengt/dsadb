// Java_com_didjdk_adbhelper_FastbootActivity_00024d_onReceive__Landroid_content_Context_2Landroid_content_Intent_2  2834 insns, 582 blocks, 45 个异常处理块
//   异常 L_abab0: catch (finally / 重抛)
//   异常 L_ad570: catch java.lang.Exception
//   异常 L_ad574: catch java.lang.Exception
//   异常 L_ae0d4: catch java.lang.Throwable
if (? == 0) goto L_ae084
Object v118 = ?.getAction()
if (? == 0) goto L_ab6d0
L_ab6d0:
String v164 = "android.hardware.usb.action.USB_DEVICE_DETACHED"
if (v164 == 0) goto L_ae084
L_ab72c:
boolean v1c4 = v164.equals(v118)
String v244 = "device"
L_ab808:
Object v2a0 = ?.getParcelableExtra(v244)
L_ab840:
goto L_ae0d4
L_ab84c:
L_ab850:
if (x24 == 0) goto L_ab868
L_ab854:
L_ab868:
if (x19 == 0) goto L_ae084
L_ab8c4:
if (x8 == 0) goto L_abb70
if (x20 == 0) goto L_ae084
if (x23 == 0) goto L_ab97c
L_ab97c:
    try {   // 受检区间 ab9cc..aba74，handler L_abab0
L_ab9d4:
        if (x19 == 0) goto L_aba20
L_aba20:
    } catch (Throwable e) {   // ab9cc
        goto L_abab0;
    }
L_aba78:
L_abab0:
L_abab8:
if (!x19 instanceof java.lang.Throwable) goto L_abf10
if (x22 == 0) goto L_abb08
L_abb08:
if (x19 == 0) goto L_abb3c
L_abb3c:
if (x19 == 0) goto L_ae084
L_abb70:
if (x24 == 0) goto L_abb88
L_abb74:
L_abb88:
if (x19 == 0) goto L_ae084
L_abbe4:
if (bit#0(x10)) goto L_ae09c
if (bit#0(x8)) goto L_ae09c
if (x20 == 0) goto L_ae084
if (x22 == 0) goto L_abc7c
L_abc7c:
L_abcd4:
L_abd0c:
L_abd14:
if (!x19 instanceof java.lang.Throwable) goto L_ac2fc
if (x19 == 0) goto L_abd64
L_abd64:
if (x19 == 0) goto L_abd98
L_abd98:
if (x19 == 0) goto L_ae084
goto L_ae09c
L_abdc4:
if (v244 == 0) goto L_abddc
L_abddc:
L_abe00:
v2a0 = (android.hardware.usb.UsbDevice) v2a0
L_abe6c:
L_abedc:
L_abf08:
goto L_ae0d4
L_abf10:
goto L_ae1bc
L_abf34:
if (x19 == 0) goto L_abf4c
L_abf4c:
goto L_abab0
L_abf74:
if (this.a == 0) goto L_ac360
L_abfb8:
boolean va50 = this.a.B(v2a0)
L_ac034:
if (this.a == 0) goto L_ac360
L_ac0b8:
String vb84 = "设备已断开"
    try {   // 受检区间 ac140..ac524，handler L_ae0d4
L_ac148:
        la8.H(this.a, vb84)
L_ac1b8:
        if (this.a == 0) goto L_ac94c
L_ac23c:
        if (this.a.c0 == 0) goto L_ac94c
L_ac2c4:
        boolean vd5c = this.a.c0.sendEmptyMessage()
        goto L_ac4b8
L_ac2fc:
        goto L_ae1bc
L_ac320:
        if (x19 == 0) goto L_ac338
L_ac338:
        goto L_abd0c
L_ac360:
        throw new NullPointerException()
        goto L_abf08
L_ac37c:
L_ac380:
        x19 = (android.hardware.usb.UsbDevice) x19
        goto L_abab0
L_ac3a0:
        goto L_abab0
L_ac3c0:
        goto L_abab0
L_ac400:
L_ac404:
        x19 = (android.hardware.usb.UsbDevice) x19
        goto L_abd0c
L_ac424:
        goto L_abd0c
L_ac444:
        goto L_abd0c
L_ac4b4:
L_ac4b8:
        if (v2a0 == 0) goto L_ac94c
L_ac4bc:
L_ac4f8:
        Object vf8c = v2a0.getDeviceName()
    } catch (java.lang.Throwable e) {   // ac140
        goto L_ae0d4;
    }
goto L_ae0d4
L_ac580:
L_ac584:
goto L_abab0
L_ac5bc:
if (x19 == 0) goto L_ac5d4
L_ac5d4:
goto L_abab0
L_ac614:
L_ac618:
goto L_abd0c
L_ac65c:
if (bit#0(x10)) goto L_ad7f4
if (bit#0(x8)) goto L_ad7f4
if (x19 == 0) goto L_ac6c8
L_ac6c8:
goto L_abd0c
L_ac724:
L_ac728:
goto L_abab0
L_ac75c:
if (x19 == 0) goto L_ae048
goto L_abab0
L_ac7a0:
L_ac7a4:
goto L_abd0c
L_ac7e0:
goto L_abd0c
L_ac820:
L_ac824:
goto L_abab0
L_ac864:
if (x8 == 0) goto L_ac968
goto L_abab0
L_ac8ac:
L_ac8b0:
goto L_ae0d4
L_ac8e8:
if (this.a == 0) goto L_ace4c
goto L_ae0d4
L_ac940:
if (v2a0 != 0) goto L_ac4bc
L_ac94c:
throw new NullPointerException()
goto L_ae0d4
L_ac968:
goto L_abab0
L_ac9a4:
L_ac9a8:
goto L_abd0c
L_ac9e0:
if (x19 == 0) goto L_ac9f8
L_ac9f8:
if (x19 == 0) goto L_ad688
goto L_abd0c
L_aca3c:
L_aca40:
goto L_abab0
L_aca78:
if (x19 == 0) goto L_ae048
goto L_abab0
L_acad0:
L_acad4:
goto L_ae0d4
L_acb0c:
if (this.a.V == 0) goto L_ad5b0
goto L_ae0d4
L_acb64:
L_acb68:
goto L_abab0
L_acba0:
if (x19 == 0) goto L_acbb8
L_acbb8:
L_acc24:
L_acc3c:
L_acc5c:
if (x19 == 0) goto L_acc90
L_acc90:
if (x19 != 0) goto L_abb74
goto L_abb88
L_acc9c:
L_acca0:
goto L_abd0c
L_accd8:
if (x19 == 0) goto L_ad688
goto L_abd0c
L_acd30:
L_acd34:
goto L_abab0
L_acd6c:
if (x8 == 0) goto L_ace6c
goto L_abab0
L_acdb4:
L_acdb8:
Object v184c = this.a.V.getDeviceName()
goto L_ae0d4
L_acdf4:
if (v184c == 0) goto L_ace4c
goto L_ae0d4
L_ace4c:
throw new NullPointerException()
goto L_ae0d4
L_ace6c:
goto L_abab0
L_acedc:
L_acee0:
goto L_abd0c
L_acf20:
goto L_abd0c
L_acf60:
L_acf64:
goto L_abab0
L_acf9c:
if (x19 == 0) goto L_acfb4
L_acfb4:
    try {   // 受检区间 acfe4..ad384，handler L_abab0
L_acfec:
        if (x19 == 0) goto L_ad798
L_ad058:
L_ad0e0:
        if (x19 == 0) goto L_ad130
L_ad130:
L_ad16c:
        if (x19 == 0) goto L_ad1b4
L_ad1b4:
        if (x19 == 0) goto L_ad798
L_ad1f4:
L_ad274:
        if (x19 == 0) goto L_ad2c4
L_ad2c4:
L_ad300:
        if (x19 == 0) goto L_ad798
    } catch (Throwable e) {   // acfe4
        goto L_abab0;
    }
L_ad388:
goto L_acc3c
L_ad3a4:
L_ad3a8:
boolean v1e44 = v184c.equals(vf8c)
goto L_ae0d4
L_ad3ec:
    try {   // 受检区间 ad428..ad458，handler L_ad574
L_ad430:
    } catch (java.lang.Exception e) {   // ad428
        goto L_ad574;
    }
if (vf8c == 0) goto L_ad47c
L_ad47c:
    try {   // 受检区间 ad4c4..ad53c，handler L_ad570
L_ad4cc:
        boolean v1f68 = la0.x(this.a)
    } catch (java.lang.Exception e) {   // ad4c4
        goto L_ad570;
    }
L_ad540:
L_ad570:
L_ad574:
Object v2000 = exception
if (!v2000 instanceof java.lang.Exception) goto L_ad738
L_ad5b0:
goto L_ab850
L_ad5e8:
if (? != 0) goto L_ab854
goto L_ab868
L_ad5f4:
L_ad5f8:
goto L_abd0c
L_ad630:
if (x19 == 0) goto L_ad688
goto L_abd0c
L_ad688:
throw new NullPointerException()
goto L_abd0c
L_ad6a8:
L_ad6ac:
goto L_abab0
L_ad6f0:
if (x8 == 0) goto L_ad75c
goto L_abab0
L_ad738:
if (!v2000 instanceof java.lang.Throwable) goto L_ae19c
if (v118 != 0) goto L_ae114
goto L_ae128
L_ad75c:
goto L_abab0
L_ad798:
throw new NullPointerException()
goto L_abab0
L_ad7b4:
L_ad7b8:
goto L_abd0c
L_ad7f4:
if (x19 == 0) goto L_ae09c
goto L_ae09c
L_ad82c:
L_ad830:
goto L_abab0
L_ad868:
if (x19 == 0) goto L_ad880
L_ad880:
if (x19 == 0) goto L_ae048
goto L_abab0
L_ad8c4:
L_ad8c8:
goto L_abab0
L_ad900:
if (x19 == 0) goto L_ad918
L_ad918:
goto L_abab0
L_ad940:
if (this.a == 0) goto L_ad958
L_ad958:
if (this.a == 0) goto L_adc74
    try {   // 受检区间 ad994..adb3c，handler L_ad574
L_ad99c:
        if (this.a.Y == 0) goto L_add98
L_ada20:
        this.a.Y.c()
L_ada8c:
        if (this.a == 0) goto L_adc74
L_adb14:
        this.a.Y = 0
    } catch (java.lang.Exception e) {   // ad994
        goto L_ad574;
    }
goto L_ad5b0
L_adb48:
L_adb4c:
goto L_abab0
L_adb84:
if (x19 == 0) goto L_ae048
goto L_abab0
L_adbdc:
L_adbe0:
goto L_abab0
L_adc14:
if (x19 == 0) goto L_ae048
goto L_abab0
L_adc74:
throw new NullPointerException()
goto L_ad574
L_adc94:
L_adc98:
goto L_abab0
L_adcd8:
goto L_abab0
L_add18:
L_add1c:
goto L_abab0
L_add58:
goto L_abab0
L_add98:
goto L_ad5b0
L_adda0:
L_adda4:
goto L_abab0
L_adddc:
if (x19 == 0) goto L_ae048
goto L_abab0
L_ade34:
L_ade38:
goto L_abab0
L_ade88:
if (x19 == 0) goto L_adea0
L_adea0:
goto L_abab0
L_adee0:
L_adee4:
goto L_abab0
L_adf1c:
if (x19 == 0) goto L_ae048
goto L_abab0
L_adf74:
L_adf78:
L_adf8c:
goto L_acc5c
L_adfb4:
L_adfb8:
goto L_abab0
L_adff0:
if (x19 == 0) goto L_ae048
goto L_abab0
L_ae048:
throw new NullPointerException()
goto L_abab0
L_ae068:
L_ae06c:
goto L_adf8c
L_ae084:
throw new NullPointerException()
L_ae09c:
return
L_ae0d0:
L_ae0d4:
if (!x19 instanceof java.lang.Throwable) goto L_ae19c
if (x22 == 0) goto L_ae128
L_ae114:
L_ae128:
if (x19 == 0) goto L_ae160
goto L_ae0d4
L_ae160:
if (x25 == 0) goto L_ae084
if (x24 != 0) goto L_ab854
goto L_ab868
L_ae19c:
L_ae1bc:
goto L_ae09c

// Java_com_didjdk_adbhelper_ConnectActivity_00024d_onReceive__Landroid_content_Context_2Landroid_content_Intent_2  3461 insns, 722 blocks, 44 个异常处理块
//   异常 L_71cfc: catch java.lang.Throwable
//   异常 L_734e0: catch java.lang.Throwable
//   异常 L_737d4: catch (finally / 重抛)
//   异常 L_73bac: catch (finally / 重抛)
if (? == 0) goto L_73444
Object v124 = ?.getAction()
if (? == 0) goto L_71b8c
L_71b8c:
String v170 = "android.hardware.usb.action.USB_DEVICE_DETACHED"
if (v170 == 0) goto L_73444
L_71be8:
boolean v1d0 = v170.equals(v124)
String v250 = "device"
    try {   // 受检区间 71cbc..72068，handler L_71cfc
L_71cc4:
        Object v2ac = ?.getParcelableExtra(v250)
L_71cfc:
        Object v2d8 = exception
        if (!v2d8 instanceof java.lang.Throwable) goto L_7351c
        if (v124 != 0) goto L_73498
        goto L_734ac
L_71d44:
        if (v250 == 0) goto L_71d5c
L_71d5c:
        goto L_71cfc
L_71d84:
L_71d88:
        v2ac = (android.hardware.usb.UsbDevice) v2ac
        goto L_71cfc
L_71da8:
        goto L_71cfc
L_71dc8:
        if (v2ac == 0) goto L_71e0c
        goto L_71cfc
L_71e0c:
        throw new NullPointerException()
        goto L_71cfc
L_71e2c:
L_71e30:
        Object v414 = v2ac.getDeviceName()
        goto L_71cfc
L_71e6c:
L_71ebc:
        if (this.a == 0) goto L_720b8
L_71f2c:
        if (this.a.Q == 0) goto L_720d4
L_71fb0:
        Object v594 = this.a.Q.getDeviceName()
        if (v594 == 0) goto L_720b8
L_72038:
        boolean v620 = v594.equals(v414)
    } catch (java.lang.Throwable e) {   // 71cbc
        goto L_71cfc;
    }
goto L_72420
L_720b8:
throw new NullPointerException()
goto L_71cfc
L_720d4:
L_720dc:
L_720e4:
    try {   // 受检区间 72110..7341c，handler L_734e0
L_72118:
        if (x23 == 0) goto L_72160
L_72160:
        if (this.a == 0) goto L_72bc0
        goto L_734e0
L_721a4:
L_721a8:
        goto L_734e0
L_721e0:
        if (this.a.P == 0) goto L_733f4
L_72234:
        this.a.P.c()
L_722a0:
        if (this.a == 0) goto L_72bc0
        goto L_734e0
L_72328:
        goto L_720e4
L_72338:
L_7233c:
        goto L_72420
L_72374:
        if (v414 == 0) goto L_7238c
L_7238c:
        goto L_72420
L_723e0:
L_723e4:
        boolean v9d0 = la0.x(this.a)
L_72420:
        Object v9fc = exception
        if (!v9fc instanceof java.lang.Exception) goto L_73504
        if (x23 == 0) goto L_72474
L_72474:
        if (v9fc == 0) goto L_724ec
L_724b4:
        v9fc.printStackTrace()
        goto L_720dc
L_724ec:
        throw new NullPointerException()
L_72504:
        goto L_734e0
L_7250c:
L_72510:
        goto L_734e0
L_72548:
        if (x24 == 0) goto L_72574
L_72574:
L_72598:
        Object vb74 = new x1
        if (vb74 == 0) goto L_73428
L_72604:
        vb74.<init>()
L_72670:
        if (this.a == 0) goto L_73428
L_726e0:
L_72760:
        Object vd48 = vb74.append(this.a.w)
        if (vd48 == 0) goto L_727b0
L_727b0:
        if (this.a.w == 0) goto L_727c8
L_727c8:
        String vdac = "disconnect "
L_72820:
        Object ve08 = vb74.append(vdac)
        if (ve08 == 0) goto L_72870
L_72870:
L_728ac:
        if (vdac == 0) goto L_728f4
L_728f4:
        if (this.a == 0) goto L_73428
L_72934:
L_729b4:
        Object vf9c = vb74.append(this.a.r)
        if (vf9c == 0) goto L_72a04
L_72a04:
L_72a40:
        Object v1024 = vb74.toString()
        if (this.a.I == 0) goto L_73428
L_72ac8:
        this.a.I.c(v1024)
L_72b38:
        if (this.a == 0) goto L_72bc0
        goto L_734e0
L_72bc0:
        throw new NullPointerException()
        goto L_734e0
L_72be0:
L_72be4:
        goto L_734e0
L_72c1c:
        if (v1024 == 0) goto L_72c48
L_72c48:
L_72c6c:
        Object v1248 = new x1
        if (v1248 == 0) goto L_73428
L_72cd8:
        v1248.<init>()
L_72d44:
        if (this.a.r == 0) goto L_72d8c
L_72d8c:
        if (this.a == 0) goto L_73428
L_72dcc:
L_72e4c:
        Object v1434 = v1248.append(this.a.w)
        if (v1434 == 0) goto L_72e9c
L_72e9c:
        if (this.a.w == 0) goto L_72eb4
L_72eb4:
        String v1498 = "devices -l;echo "
L_72f0c:
        Object v14f4 = v1248.append(v1498)
        if (v14f4 == 0) goto L_72f5c
L_72f5c:
        if (v1498 == 0) goto L_72f74
L_72f74:
L_72fb0:
L_7301c:
        Object v1604 = v1248.append(la0.W)
        if (v1604 == 0) goto L_7306c
L_7306c:
L_730a8:
        Object v168c = v1248.toString()
        if (this.a.I == 0) goto L_73428
L_73130:
        this.a.I.c(v168c)
L_7319c:
        Object v1778 = new x1
        if (v168c == 0) goto L_731e0
L_731e0:
        String v17c4 = "com.didjdk.adbhelper.USB_DEVICE_DETACHED"
        if (v1778 == 0) goto L_73428
L_7323c:
        v1778.<init>(v17c4)
L_732ac:
        if (v17c4 == 0) goto L_732f4
L_732f4:
L_73330:
        Object v1918 = lc8.a(this.a)
        if (this.a == 0) goto L_73380
L_73380:
        if (v1918 == 0) goto L_73428
L_733c0:
        boolean v19a8 = v1918.b(v1778)
L_733f4:
    } catch (java.lang.Throwable e) {   // 72110
        goto L_734e0;
    }
goto L_7357c
L_73428:
throw new NullPointerException()
goto L_734e0
L_73444:
throw new NullPointerException()
L_7345c:
return
L_73490:
L_73494:
if (x22 == 0) goto L_734ac
L_73498:
L_734ac:
if (x19 == 0) goto L_73548
L_734e0:
L_73504:
if (x26 instanceof java.lang.Throwable) goto L_73494
L_7351c:
L_7353c:
goto L_7345c
L_73548:
if (x26 == 0) goto L_73444
L_7357c:
if (x23 == 0) goto L_73594
L_73594:
if (x19 == 0) goto L_73444
L_735f0:
if (x8 == 0) goto L_73894
if (x20 == 0) goto L_73444
    try {   // 受检区间 73694..736c4，handler L_737d4
L_7369c:
    } catch (Throwable e) {   // 73694
        goto L_737d4;
    }
if (x19 == 0) goto L_737b8
goto L_737d4
L_73724:
L_73728:
goto L_737d4
L_73760:
if (x19 == 0) goto L_737b8
goto L_737d4
L_737b8:
throw new NullPointerException()
L_737d4:
L_737dc:
if (!x19 instanceof java.lang.Throwable) goto L_73a50
if (x22 == 0) goto L_7382c
L_7382c:
if (x19 == 0) goto L_73860
L_73860:
if (x19 == 0) goto L_73444
L_73894:
if (x24 == 0) goto L_738ac
L_73898:
L_738ac:
if (x19 == 0) goto L_73444
L_73908:
if (bit#0(x10)) goto L_7345c
if (bit#0(x8)) goto L_7345c
if (x20 == 0) goto L_73444
    try {   // 受检区间 739bc..739ec，handler L_73bac
L_739c4:
    } catch (Throwable e) {   // 739bc
        goto L_73bac;
    }
if (x22 == 0) goto L_73a0c
L_73a0c:
if (x19 == 0) goto L_73b90
goto L_73bac
L_73a50:
goto L_7353c
L_73a74:
L_73a78:
goto L_737d4
L_73ab4:
if (x19 >= 2) goto L_73c88
L_73ac4:
goto L_737d4
L_73afc:
L_73b00:
goto L_73bac
L_73b38:
if (x19 == 0) goto L_73b90
goto L_73bac
L_73b90:
throw new NullPointerException()
L_73bac:
L_73bb4:
if (!x19 instanceof java.lang.Throwable) goto L_73c64
if (x22 == 0) goto L_73c04
L_73c04:
if (x19 == 0) goto L_73c38
L_73c38:
if (x19 == 0) goto L_73444
goto L_7345c
L_73c64:
goto L_7353c
L_73c88:
goto L_737d4
L_73cc8:
L_73ccc:
goto L_73bac
L_73d08:
if (x19 >= 2) goto L_73fdc
L_73d18:
goto L_73bac
L_73d50:
L_73d54:
goto L_737d4
L_73d8c:
if (x19 == 0) goto L_73da4
L_73da4:
if (x19 == 0) goto L_7401c
    try {   // 受检区间 73ddc..74060，handler L_737d4
L_73de4:
        if (? == 0) goto L_7403c
L_73e88:
        if (x19 == 0) goto L_73ed8
L_73ed8:
        goto L_737d4
L_73f00:
L_73f04:
        goto L_737d4
L_73f3c:
L_73f8c:
        if (x8 == 0) goto L_74038
        goto L_73ac4
L_73fdc:
        goto L_73bac
L_7401c:
        throw new NullPointerException()
        goto L_737d4
L_74038:
L_7403c:
        if (x19 == 0) goto L_7345c
    } catch (Throwable e) {   // 73ddc
        goto L_737d4;
    }
goto L_7345c
L_7406c:
L_74070:
goto L_73bac
L_740a8:
if (x19 == 0) goto L_740c0
L_740c0:
if (x19 == 0) goto L_742f8
    try {   // 受检区间 740f8..7433c，handler L_73bac
L_74100:
        if (? == 0) goto L_74318
L_741a4:
        if (x19 == 0) goto L_741f4
L_741f4:
        goto L_73bac
L_7421c:
L_74220:
        goto L_73bac
L_74258:
L_742a8:
        if (x8 == 0) goto L_74314
        goto L_73d18
L_742f8:
        throw new NullPointerException()
        goto L_73bac
L_74314:
L_74318:
        if (x19 == 0) goto L_7345c
    } catch (Throwable e) {   // 740f8
        goto L_73bac;
    }
goto L_7345c
L_74348:
L_7434c:
x19 = (android.hardware.usb.UsbDevice) x19
goto L_737d4
L_7436c:
goto L_737d4
L_7438c:
goto L_737d4
L_743cc:
L_743d0:
x19 = (android.hardware.usb.UsbDevice) x19
goto L_73bac
L_743f0:
goto L_73bac
L_74410:
L_74414:
goto L_737d4
L_7444c:
if (x19 == 0) goto L_74fa4
goto L_737d4
L_74490:
goto L_73bac
L_744d0:
L_744d4:
goto L_737d4
L_74514:
if (? == 0) goto L_74620
goto L_737d4
L_7458c:
L_74590:
goto L_73bac
L_745c8:
if (x19 == 0) goto L_74ad0
goto L_73bac
L_74620:
if (x19 == 0) goto L_7345c
goto L_7345c
L_74654:
L_74658:
goto L_737d4
L_7469c:
if (x8 == 0) goto L_747a4
if (x19 == 0) goto L_75004
goto L_737d4
L_746e8:
L_746ec:
goto L_73bac
L_7472c:
if (? == 0) goto L_74c48
goto L_73bac
L_747a4:
goto L_737d4
L_747e4:
L_747e8:
goto L_73bac
L_7482c:
if (bit#0(x10)) goto L_74c44
if (bit#0(x8)) goto L_74c44
goto L_73bac
L_74890:
L_74894:
goto L_737d4
L_748cc:
if (x19 == 0) goto L_748e4
L_748e4:
if (x19 == 0) goto L_74fa4
goto L_737d4
L_74928:
L_7492c:
goto L_737d4
L_74964:
if (x19 == 0) goto L_7497c
L_7497c:
goto L_737d4
L_749a4:
L_749a8:
goto L_737d4
L_749dc:
if (x19 == 0) goto L_74fa4
goto L_737d4
L_74a3c:
L_74a40:
goto L_73bac
L_74a78:
if (x19 == 0) goto L_74ad0
goto L_73bac
L_74ad0:
throw new NullPointerException()
goto L_73bac
L_74af0:
L_74af4:
goto L_737d4
L_74b2c:
if (x19 == 0) goto L_74fa4
goto L_737d4
L_74b84:
L_74b88:
goto L_737d4
L_74bc4:
goto L_737d4
L_74c04:
L_74c08:
goto L_73bac
L_74c44:
L_74c48:
if (x19 == 0) goto L_7345c
goto L_7345c
L_74c7c:
L_74c80:
goto L_737d4
L_74cbc:
goto L_737d4
L_74cfc:
L_74d00:
goto L_737d4
L_74d50:
if (x19 == 0) goto L_74d68
L_74d68:
goto L_737d4
L_74da8:
L_74dac:
goto L_737d4
L_74de4:
if (x19 == 0) goto L_74fa4
goto L_737d4
L_74e3c:
L_74e40:
goto L_737d4
L_74e78:
if (x19 == 0) goto L_74fa4
goto L_737d4
L_74ed0:
L_74ed4:
goto L_737d4
L_74f10:
L_74f14:
goto L_737d4
L_74f4c:
if (x19 == 0) goto L_74fa4
goto L_737d4
L_74fa4:
throw new NullPointerException()
goto L_737d4
L_74fc4:
L_74fc8:
goto L_737d4
L_75004:
if (x19 == 0) goto L_75038
L_75038:
if (x19 != 0) goto L_73898
goto L_738ac

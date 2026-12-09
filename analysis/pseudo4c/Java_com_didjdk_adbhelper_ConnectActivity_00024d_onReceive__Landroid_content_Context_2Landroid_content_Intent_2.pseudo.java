// Java_com_didjdk_adbhelper_ConnectActivity_00024d_onReceive__Landroid_content_Context_2Landroid_content_Intent_2  3461 insns, 722 blocks, 44 个异常处理块
//   异常 L_71cfc: catch java.lang.Throwable
//   异常 L_734e0: catch java.lang.Throwable
//   异常 L_737d4: catch (finally / 重抛)
//   异常 L_73bac: catch (finally / 重抛)
// [cov] 71a30..71b08 insns=55 stmt=1
if (? == 0) goto L_73444
// [cov] 71b0c..71b34 insns=11 stmt=0
// [cov] 71b38..71b38 insns=1 stmt=0
// [cov] 71b3c..71b70 insns=14 stmt=1
Object v124 = ?.getAction()
// [cov] 71b74..71b74 insns=1 stmt=1
if (? == 0) goto L_71b8c
// [cov] 71b78..71b88 insns=5 stmt=0
// [cov] 71b8c..71ba8 insns=8 stmt=2
L_71b8c:
String v170 = "android.hardware.usb.action.USB_DEVICE_DETACHED"
if (v170 == 0) goto L_73444
// [cov] 71bac..71bb0 insns=2 stmt=0
// [cov] 71bb4..71bdc insns=11 stmt=0
// [cov] 71be0..71be0 insns=1 stmt=0
// [cov] 71be4..71be4 insns=1 stmt=0
// [cov] 71be8..71c1c insns=14 stmt=1
L_71be8:
boolean v1d0 = v170.equals(v124)
// [cov] 71c20..71c24 insns=2 stmt=0
// [cov] 71c28..71c28 insns=1 stmt=0
// [cov] 71c2c..71c54 insns=11 stmt=0
// [cov] 71c58..71c8c insns=14 stmt=1
String v250 = "device"
// [cov] 71c90..71cb8 insns=11 stmt=0
    try {   // 受检区间 71cbc..72068，handler L_71cfc
        // [cov] 71cbc..71cbc insns=1 stmt=0
        // [cov] 71cc0..71cc0 insns=1 stmt=0
        // [cov] 71cc4..71cf8 insns=14 stmt=1
L_71cc4:
        Object v2ac = ?.getParcelableExtra(v250)
        // [cov] 71cfc..71d30 insns=14 stmt=1
L_71cfc:
        Object v2d8 = exception
        // [cov] 71d34..71d34 insns=1 stmt=1
        if (!v2d8 instanceof java.lang.Throwable) goto L_7351c
        // [cov] 71d38..71d3c insns=2 stmt=1
        if (v124 != 0) goto L_73498
        // [cov] 71d40..71d40 insns=1 stmt=1
        goto L_734ac
        // [cov] 71d44..71d44 insns=1 stmt=1
L_71d44:
        if (v250 == 0) goto L_71d5c
        // [cov] 71d48..71d58 insns=5 stmt=0
        // [cov] 71d5c..71d60 insns=2 stmt=0
L_71d5c:
        // [cov] 71d64..71d74 insns=5 stmt=0
        // [cov] 71d78..71d78 insns=1 stmt=0
        // [cov] 71d7c..71d80 insns=2 stmt=1
        goto L_71cfc
        // [cov] 71d84..71d84 insns=1 stmt=0
L_71d84:
        // [cov] 71d88..71d98 insns=5 stmt=1
L_71d88:
        v2ac = (android.hardware.usb.UsbDevice) v2ac
        // [cov] 71d9c..71d9c insns=1 stmt=0
        // [cov] 71da0..71da4 insns=2 stmt=1
        goto L_71cfc
        // [cov] 71da8..71dbc insns=6 stmt=0
L_71da8:
        // [cov] 71dc0..71dc4 insns=2 stmt=1
        goto L_71cfc
        // [cov] 71dc8..71dc8 insns=1 stmt=1
L_71dc8:
        if (v2ac == 0) goto L_71e0c
        // [cov] 71dcc..71dd0 insns=2 stmt=0
        // [cov] 71dd4..71dfc insns=11 stmt=0
        // [cov] 71e00..71e00 insns=1 stmt=0
        // [cov] 71e04..71e08 insns=2 stmt=1
        goto L_71cfc
        // [cov] 71e0c..71e20 insns=6 stmt=1
L_71e0c:
        throw new NullPointerException()
        // [cov] 71e24..71e28 insns=2 stmt=1
        goto L_71cfc
        // [cov] 71e2c..71e2c insns=1 stmt=0
L_71e2c:
        // [cov] 71e30..71e60 insns=13 stmt=1
L_71e30:
        Object v414 = v2ac.getDeviceName()
        // [cov] 71e64..71e68 insns=2 stmt=1
        goto L_71cfc
        // [cov] 71e6c..71e84 insns=7 stmt=0
L_71e6c:
        // [cov] 71e88..71eb0 insns=11 stmt=0
        // [cov] 71eb4..71eb4 insns=1 stmt=0
        // [cov] 71eb8..71eb8 insns=1 stmt=0
        // [cov] 71ebc..71ee8 insns=12 stmt=0
L_71ebc:
        // [cov] 71eec..71eec insns=1 stmt=1
        if (this.a == 0) goto L_720b8
        // [cov] 71ef0..71ef4 insns=2 stmt=0
        // [cov] 71ef8..71f20 insns=11 stmt=0
        // [cov] 71f24..71f24 insns=1 stmt=0
        // [cov] 71f28..71f28 insns=1 stmt=0
        // [cov] 71f2c..71f58 insns=12 stmt=0
L_71f2c:
        // [cov] 71f5c..71f70 insns=6 stmt=1
        if (this.a.Q == 0) goto L_720d4
        // [cov] 71f74..71f78 insns=2 stmt=0
        // [cov] 71f7c..71fa4 insns=11 stmt=0
        // [cov] 71fa8..71fa8 insns=1 stmt=0
        // [cov] 71fac..71fac insns=1 stmt=0
        // [cov] 71fb0..71fe0 insns=13 stmt=1
L_71fb0:
        Object v594 = this.a.Q.getDeviceName()
        // [cov] 71fe4..71ff8 insns=6 stmt=1
        if (v594 == 0) goto L_720b8
        // [cov] 71ffc..72000 insns=2 stmt=0
        // [cov] 72004..7202c insns=11 stmt=0
        // [cov] 72030..72030 insns=1 stmt=0
        // [cov] 72034..72034 insns=1 stmt=0
        // [cov] 72038..7206c insns=14 stmt=1
L_72038:
        boolean v620 = v594.equals(v414)
    } catch (java.lang.Throwable e) {   // 71cbc
        goto L_71cfc;
    }
// [cov] 72070..72074 insns=2 stmt=0
// [cov] 72078..7207c insns=2 stmt=0
// [cov] 72080..720a8 insns=11 stmt=0
// [cov] 720ac..720ac insns=1 stmt=0
// [cov] 720b0..720b4 insns=2 stmt=1
goto L_72420
// [cov] 720b8..720cc insns=6 stmt=1
L_720b8:
throw new NullPointerException()
// [cov] 720d0..720d0 insns=1 stmt=1
goto L_71cfc
// [cov] 720d4..720d8 insns=2 stmt=0
L_720d4:
// [cov] 720dc..720e0 insns=2 stmt=0
L_720dc:
// [cov] 720e4..7210c insns=11 stmt=0
L_720e4:
    try {   // 受检区间 72110..7341c，handler L_734e0
        // [cov] 72110..72110 insns=1 stmt=0
        // [cov] 72114..72114 insns=1 stmt=0
        // [cov] 72118..72144 insns=12 stmt=0
L_72118:
        // [cov] 72148..72148 insns=1 stmt=1
        if (x23 == 0) goto L_72160
        // [cov] 7214c..7215c insns=5 stmt=0
        // [cov] 72160..72160 insns=1 stmt=1
L_72160:
        if (this.a == 0) goto L_72bc0
        // [cov] 72164..72168 insns=2 stmt=0
        // [cov] 7216c..72194 insns=11 stmt=0
        // [cov] 72198..72198 insns=1 stmt=0
        // [cov] 7219c..721a0 insns=2 stmt=1
        goto L_734e0
        // [cov] 721a4..721a4 insns=1 stmt=0
L_721a4:
        // [cov] 721a8..721d4 insns=12 stmt=0
L_721a8:
        // [cov] 721d8..721dc insns=2 stmt=1
        goto L_734e0
        // [cov] 721e0..721f4 insns=6 stmt=1
L_721e0:
        if (this.a.P == 0) goto L_733f4
        // [cov] 721f8..721fc insns=2 stmt=0
        // [cov] 72200..72228 insns=11 stmt=0
        // [cov] 7222c..7222c insns=1 stmt=0
        // [cov] 72230..72230 insns=1 stmt=0
        // [cov] 72234..72260 insns=12 stmt=1
L_72234:
        this.a.P.c()
        // [cov] 72264..72268 insns=2 stmt=0
        // [cov] 7226c..72294 insns=11 stmt=0
        // [cov] 72298..72298 insns=1 stmt=0
        // [cov] 7229c..7229c insns=1 stmt=0
        // [cov] 722a0..722cc insns=12 stmt=0
L_722a0:
        // [cov] 722d0..722e4 insns=6 stmt=1
        if (this.a == 0) goto L_72bc0
        // [cov] 722e8..722ec insns=2 stmt=0
        // [cov] 722f0..72318 insns=11 stmt=0
        // [cov] 7231c..7231c insns=1 stmt=0
        // [cov] 72320..72324 insns=2 stmt=1
        goto L_734e0
        // [cov] 72328..72330 insns=3 stmt=0
L_72328:
        // [cov] 72334..72334 insns=1 stmt=1
        goto L_720e4
        // [cov] 72338..72338 insns=1 stmt=0
L_72338:
        // [cov] 7233c..72368 insns=12 stmt=0
L_7233c:
        // [cov] 7236c..72370 insns=2 stmt=1
        goto L_72420
        // [cov] 72374..72374 insns=1 stmt=1
L_72374:
        if (v414 == 0) goto L_7238c
        // [cov] 72378..72388 insns=5 stmt=0
        // [cov] 7238c..723a4 insns=7 stmt=0
L_7238c:
        // [cov] 723a8..723d0 insns=11 stmt=0
        // [cov] 723d4..723d4 insns=1 stmt=0
        // [cov] 723d8..723dc insns=2 stmt=1
        goto L_72420
        // [cov] 723e0..723e0 insns=1 stmt=0
L_723e0:
        // [cov] 723e4..7241c insns=15 stmt=1
L_723e4:
        boolean v9d0 = la0.x(this.a)
        // [cov] 72420..72454 insns=14 stmt=1
L_72420:
        Object v9fc = exception
        // [cov] 72458..72458 insns=1 stmt=1
        if (!v9fc instanceof java.lang.Exception) goto L_73504
        // [cov] 7245c..7245c insns=1 stmt=1
        if (x23 == 0) goto L_72474
        // [cov] 72460..72470 insns=5 stmt=0
        // [cov] 72474..72474 insns=1 stmt=1
L_72474:
        if (v9fc == 0) goto L_724ec
        // [cov] 72478..7247c insns=2 stmt=0
        // [cov] 72480..724a8 insns=11 stmt=0
        // [cov] 724ac..724ac insns=1 stmt=0
        // [cov] 724b0..724b0 insns=1 stmt=0
        // [cov] 724b4..724e4 insns=13 stmt=1
L_724b4:
        v9fc.printStackTrace()
        // [cov] 724e8..724e8 insns=1 stmt=1
        goto L_720dc
        // [cov] 724ec..72500 insns=6 stmt=1
L_724ec:
        throw new NullPointerException()
        // [cov] 72504..72508 insns=2 stmt=1
L_72504:
        goto L_734e0
        // [cov] 7250c..7250c insns=1 stmt=0
L_7250c:
        // [cov] 72510..7253c insns=12 stmt=0
L_72510:
        // [cov] 72540..72544 insns=2 stmt=1
        goto L_734e0
        // [cov] 72548..7255c insns=6 stmt=1
L_72548:
        if (x24 == 0) goto L_72574
        // [cov] 72560..72570 insns=5 stmt=0
        // [cov] 72574..72578 insns=2 stmt=0
L_72574:
        // [cov] 7257c..7258c insns=5 stmt=0
        // [cov] 72590..72590 insns=1 stmt=0
        // [cov] 72594..72594 insns=1 stmt=0
        // [cov] 72598..725c0 insns=11 stmt=1
L_72598:
        Object vb74 = new java.lang.StringBuilder
        // [cov] 725c4..725c4 insns=1 stmt=1
        if (vb74 == 0) goto L_73428
        // [cov] 725c8..725cc insns=2 stmt=0
        // [cov] 725d0..725f8 insns=11 stmt=0
        // [cov] 725fc..725fc insns=1 stmt=0
        // [cov] 72600..72600 insns=1 stmt=0
        // [cov] 72604..72630 insns=12 stmt=1
L_72604:
        vb74.<init>()
        // [cov] 72634..72638 insns=2 stmt=0
        // [cov] 7263c..72664 insns=11 stmt=0
        // [cov] 72668..72668 insns=1 stmt=0
        // [cov] 7266c..7266c insns=1 stmt=0
        // [cov] 72670..7269c insns=12 stmt=0
L_72670:
        // [cov] 726a0..726a0 insns=1 stmt=1
        if (this.a == 0) goto L_73428
        // [cov] 726a4..726a8 insns=2 stmt=0
        // [cov] 726ac..726d4 insns=11 stmt=0
        // [cov] 726d8..726d8 insns=1 stmt=0
        // [cov] 726dc..726dc insns=1 stmt=0
        // [cov] 726e0..7270c insns=12 stmt=0
L_726e0:
        // [cov] 72710..72728 insns=7 stmt=0
        // [cov] 7272c..72754 insns=11 stmt=0
        // [cov] 72758..72758 insns=1 stmt=0
        // [cov] 7275c..7275c insns=1 stmt=0
        // [cov] 72760..72794 insns=14 stmt=1
L_72760:
        Object vd48 = vb74.append(this.a.w)
        // [cov] 72798..72798 insns=1 stmt=1
        if (vd48 == 0) goto L_727b0
        // [cov] 7279c..727ac insns=5 stmt=0
        // [cov] 727b0..727b0 insns=1 stmt=1
L_727b0:
        if (this.a.w == 0) goto L_727c8
        // [cov] 727b4..727c4 insns=5 stmt=0
        // [cov] 727c8..727e8 insns=9 stmt=1
L_727c8:
        String vdac = "disconnect "
        // [cov] 727ec..72814 insns=11 stmt=0
        // [cov] 72818..72818 insns=1 stmt=0
        // [cov] 7281c..7281c insns=1 stmt=0
        // [cov] 72820..72854 insns=14 stmt=1
L_72820:
        Object ve08 = vb74.append(vdac)
        // [cov] 72858..72858 insns=1 stmt=1
        if (ve08 == 0) goto L_72870
        // [cov] 7285c..7286c insns=5 stmt=0
        // [cov] 72870..72874 insns=2 stmt=0
L_72870:
        // [cov] 72878..728a0 insns=11 stmt=0
        // [cov] 728a4..728a4 insns=1 stmt=0
        // [cov] 728a8..728a8 insns=1 stmt=0
        // [cov] 728ac..728d8 insns=12 stmt=0
L_728ac:
        // [cov] 728dc..728dc insns=1 stmt=1
        if (vdac == 0) goto L_728f4
        // [cov] 728e0..728f0 insns=5 stmt=0
        // [cov] 728f4..728f4 insns=1 stmt=1
L_728f4:
        if (this.a == 0) goto L_73428
        // [cov] 728f8..728fc insns=2 stmt=0
        // [cov] 72900..72928 insns=11 stmt=0
        // [cov] 7292c..7292c insns=1 stmt=0
        // [cov] 72930..72930 insns=1 stmt=0
        // [cov] 72934..72960 insns=12 stmt=0
L_72934:
        // [cov] 72964..7297c insns=7 stmt=0
        // [cov] 72980..729a8 insns=11 stmt=0
        // [cov] 729ac..729ac insns=1 stmt=0
        // [cov] 729b0..729b0 insns=1 stmt=0
        // [cov] 729b4..729e8 insns=14 stmt=1
L_729b4:
        Object vf9c = vb74.append(this.a.r)
        // [cov] 729ec..729ec insns=1 stmt=1
        if (vf9c == 0) goto L_72a04
        // [cov] 729f0..72a00 insns=5 stmt=0
        // [cov] 72a04..72a08 insns=2 stmt=0
L_72a04:
        // [cov] 72a0c..72a34 insns=11 stmt=0
        // [cov] 72a38..72a38 insns=1 stmt=0
        // [cov] 72a3c..72a3c insns=1 stmt=0
        // [cov] 72a40..72a70 insns=13 stmt=1
L_72a40:
        Object v1024 = vb74.toString()
        // [cov] 72a74..72a88 insns=6 stmt=1
        if (this.a.I == 0) goto L_73428
        // [cov] 72a8c..72a90 insns=2 stmt=0
        // [cov] 72a94..72abc insns=11 stmt=0
        // [cov] 72ac0..72ac0 insns=1 stmt=0
        // [cov] 72ac4..72ac4 insns=1 stmt=0
        // [cov] 72ac8..72af8 insns=13 stmt=1
L_72ac8:
        this.a.I.c(v1024)
        // [cov] 72afc..72b00 insns=2 stmt=0
        // [cov] 72b04..72b2c insns=11 stmt=0
        // [cov] 72b30..72b30 insns=1 stmt=0
        // [cov] 72b34..72b34 insns=1 stmt=0
        // [cov] 72b38..72b64 insns=12 stmt=0
L_72b38:
        // [cov] 72b68..72b7c insns=6 stmt=1
        if (this.a == 0) goto L_72bc0
        // [cov] 72b80..72b84 insns=2 stmt=0
        // [cov] 72b88..72bb0 insns=11 stmt=0
        // [cov] 72bb4..72bb4 insns=1 stmt=0
        // [cov] 72bb8..72bbc insns=2 stmt=1
        goto L_734e0
        // [cov] 72bc0..72bd4 insns=6 stmt=1
L_72bc0:
        throw new NullPointerException()
        // [cov] 72bd8..72bdc insns=2 stmt=1
        goto L_734e0
        // [cov] 72be0..72be0 insns=1 stmt=0
L_72be0:
        // [cov] 72be4..72c10 insns=12 stmt=0
L_72be4:
        // [cov] 72c14..72c18 insns=2 stmt=1
        goto L_734e0
        // [cov] 72c1c..72c30 insns=6 stmt=1
L_72c1c:
        if (v1024 == 0) goto L_72c48
        // [cov] 72c34..72c44 insns=5 stmt=0
        // [cov] 72c48..72c4c insns=2 stmt=0
L_72c48:
        // [cov] 72c50..72c60 insns=5 stmt=0
        // [cov] 72c64..72c64 insns=1 stmt=0
        // [cov] 72c68..72c68 insns=1 stmt=0
        // [cov] 72c6c..72c94 insns=11 stmt=1
L_72c6c:
        Object v1248 = new java.lang.StringBuilder
        // [cov] 72c98..72c98 insns=1 stmt=1
        if (v1248 == 0) goto L_73428
        // [cov] 72c9c..72ca0 insns=2 stmt=0
        // [cov] 72ca4..72ccc insns=11 stmt=0
        // [cov] 72cd0..72cd0 insns=1 stmt=0
        // [cov] 72cd4..72cd4 insns=1 stmt=0
        // [cov] 72cd8..72d04 insns=12 stmt=1
L_72cd8:
        v1248.<init>()
        // [cov] 72d08..72d0c insns=2 stmt=0
        // [cov] 72d10..72d38 insns=11 stmt=0
        // [cov] 72d3c..72d3c insns=1 stmt=0
        // [cov] 72d40..72d40 insns=1 stmt=0
        // [cov] 72d44..72d70 insns=12 stmt=0
L_72d44:
        // [cov] 72d74..72d74 insns=1 stmt=1
        if (this.a.r == 0) goto L_72d8c
        // [cov] 72d78..72d88 insns=5 stmt=0
        // [cov] 72d8c..72d8c insns=1 stmt=1
L_72d8c:
        if (this.a == 0) goto L_73428
        // [cov] 72d90..72d94 insns=2 stmt=0
        // [cov] 72d98..72dc0 insns=11 stmt=0
        // [cov] 72dc4..72dc4 insns=1 stmt=0
        // [cov] 72dc8..72dc8 insns=1 stmt=0
        // [cov] 72dcc..72df8 insns=12 stmt=0
L_72dcc:
        // [cov] 72dfc..72e14 insns=7 stmt=0
        // [cov] 72e18..72e40 insns=11 stmt=0
        // [cov] 72e44..72e44 insns=1 stmt=0
        // [cov] 72e48..72e48 insns=1 stmt=0
        // [cov] 72e4c..72e80 insns=14 stmt=1
L_72e4c:
        Object v1434 = v1248.append(this.a.w)
        // [cov] 72e84..72e84 insns=1 stmt=1
        if (v1434 == 0) goto L_72e9c
        // [cov] 72e88..72e98 insns=5 stmt=0
        // [cov] 72e9c..72e9c insns=1 stmt=1
L_72e9c:
        if (this.a.w == 0) goto L_72eb4
        // [cov] 72ea0..72eb0 insns=5 stmt=0
        // [cov] 72eb4..72ed4 insns=9 stmt=1
L_72eb4:
        String v1498 = "devices -l;echo "
        // [cov] 72ed8..72f00 insns=11 stmt=0
        // [cov] 72f04..72f04 insns=1 stmt=0
        // [cov] 72f08..72f08 insns=1 stmt=0
        // [cov] 72f0c..72f40 insns=14 stmt=1
L_72f0c:
        Object v14f4 = v1248.append(v1498)
        // [cov] 72f44..72f44 insns=1 stmt=1
        if (v14f4 == 0) goto L_72f5c
        // [cov] 72f48..72f58 insns=5 stmt=0
        // [cov] 72f5c..72f5c insns=1 stmt=1
L_72f5c:
        if (v1498 == 0) goto L_72f74
        // [cov] 72f60..72f70 insns=5 stmt=0
        // [cov] 72f74..72f78 insns=2 stmt=0
L_72f74:
        // [cov] 72f7c..72fa4 insns=11 stmt=0
        // [cov] 72fa8..72fa8 insns=1 stmt=0
        // [cov] 72fac..72fac insns=1 stmt=0
        // [cov] 72fb0..72fdc insns=12 stmt=0
L_72fb0:
        // [cov] 72fe0..72fe4 insns=2 stmt=0
        // [cov] 72fe8..73010 insns=11 stmt=0
        // [cov] 73014..73014 insns=1 stmt=0
        // [cov] 73018..73018 insns=1 stmt=0
        // [cov] 7301c..73050 insns=14 stmt=1
L_7301c:
        Object v1604 = v1248.append(la0.W)
        // [cov] 73054..73054 insns=1 stmt=1
        if (v1604 == 0) goto L_7306c
        // [cov] 73058..73068 insns=5 stmt=0
        // [cov] 7306c..73070 insns=2 stmt=0
L_7306c:
        // [cov] 73074..7309c insns=11 stmt=0
        // [cov] 730a0..730a0 insns=1 stmt=0
        // [cov] 730a4..730a4 insns=1 stmt=0
        // [cov] 730a8..730d8 insns=13 stmt=1
L_730a8:
        Object v168c = v1248.toString()
        // [cov] 730dc..730f0 insns=6 stmt=1
        if (this.a.I == 0) goto L_73428
        // [cov] 730f4..730f8 insns=2 stmt=0
        // [cov] 730fc..73124 insns=11 stmt=0
        // [cov] 73128..73128 insns=1 stmt=0
        // [cov] 7312c..7312c insns=1 stmt=0
        // [cov] 73130..73160 insns=13 stmt=1
L_73130:
        this.a.I.c(v168c)
        // [cov] 73164..7317c insns=7 stmt=0
        // [cov] 73180..73190 insns=5 stmt=0
        // [cov] 73194..73194 insns=1 stmt=0
        // [cov] 73198..73198 insns=1 stmt=0
        // [cov] 7319c..731c4 insns=11 stmt=1
L_7319c:
        Object v1778 = new android.content.Intent
        // [cov] 731c8..731c8 insns=1 stmt=1
        if (v168c == 0) goto L_731e0
        // [cov] 731cc..731dc insns=5 stmt=0
        // [cov] 731e0..731fc insns=8 stmt=2
L_731e0:
        String v17c4 = "com.didjdk.adbhelper.USB_DEVICE_DETACHED"
        if (v1778 == 0) goto L_73428
        // [cov] 73200..73204 insns=2 stmt=0
        // [cov] 73208..73230 insns=11 stmt=0
        // [cov] 73234..73234 insns=1 stmt=0
        // [cov] 73238..73238 insns=1 stmt=0
        // [cov] 7323c..7326c insns=13 stmt=1
L_7323c:
        v1778.<init>(v17c4)
        // [cov] 73270..73274 insns=2 stmt=0
        // [cov] 73278..732a0 insns=11 stmt=0
        // [cov] 732a4..732a4 insns=1 stmt=0
        // [cov] 732a8..732a8 insns=1 stmt=0
        // [cov] 732ac..732d8 insns=12 stmt=0
L_732ac:
        // [cov] 732dc..732dc insns=1 stmt=1
        if (v17c4 == 0) goto L_732f4
        // [cov] 732e0..732f0 insns=5 stmt=0
        // [cov] 732f4..732f8 insns=2 stmt=0
L_732f4:
        // [cov] 732fc..73324 insns=11 stmt=0
        // [cov] 73328..73328 insns=1 stmt=0
        // [cov] 7332c..7332c insns=1 stmt=0
        // [cov] 73330..73364 insns=14 stmt=1
L_73330:
        Object v1918 = lc8.a(this.a)
        // [cov] 73368..73368 insns=1 stmt=1
        if (this.a == 0) goto L_73380
        // [cov] 7336c..7337c insns=5 stmt=0
        // [cov] 73380..73380 insns=1 stmt=1
L_73380:
        if (v1918 == 0) goto L_73428
        // [cov] 73384..73388 insns=2 stmt=0
        // [cov] 7338c..733b4 insns=11 stmt=0
        // [cov] 733b8..733b8 insns=1 stmt=0
        // [cov] 733bc..733bc insns=1 stmt=0
        // [cov] 733c0..733f0 insns=13 stmt=1
L_733c0:
        boolean v19a8 = v1918.b(v1778)
        // [cov] 733f4..73408 insns=6 stmt=0
L_733f4:
        // [cov] 7340c..73420 insns=6 stmt=0
    } catch (java.lang.Throwable e) {   // 72110
        goto L_734e0;
    }
// [cov] 73424..73424 insns=1 stmt=1
goto L_7357c
// [cov] 73428..7343c insns=6 stmt=1
L_73428:
throw new NullPointerException()
// [cov] 73440..73440 insns=1 stmt=1
goto L_734e0
// [cov] 73444..73458 insns=6 stmt=1
L_73444:
throw new NullPointerException()
// [cov] 7345c..7346c insns=5 stmt=0
L_7345c:
// [cov] 73470..7348c insns=8 stmt=1
return
// [cov] 73490..73490 insns=1 stmt=0
L_73490:
// [cov] 73494..73494 insns=1 stmt=1
L_73494:
if (x22 == 0) goto L_734ac
// [cov] 73498..734a8 insns=5 stmt=0
L_73498:
// [cov] 734ac..734c0 insns=6 stmt=1
L_734ac:
if (x19 == 0) goto L_73548
// [cov] 734c4..734d8 insns=6 stmt=0
// [cov] 734dc..734dc insns=1 stmt=0
// [cov] 734e0..73500 insns=9 stmt=1
L_734e0:
Object v1abc = exception
// [cov] 73504..73514 insns=5 stmt=0
L_73504:
// [cov] 73518..73518 insns=1 stmt=1
if (x26 instanceof java.lang.Throwable) goto L_73494
// [cov] 7351c..73538 insns=8 stmt=1
L_7351c:
throw x26
// [cov] 7353c..73544 insns=3 stmt=1
L_7353c:
goto L_7345c
// [cov] 73548..73548 insns=1 stmt=1
L_73548:
if (x26 == 0) goto L_73444
// [cov] 7354c..73574 insns=11 stmt=1
throw x26
// [cov] 73578..73578 insns=1 stmt=0
// [cov] 7357c..7357c insns=1 stmt=1
L_7357c:
if (x23 == 0) goto L_73594
// [cov] 73580..73590 insns=5 stmt=0
// [cov] 73594..735b0 insns=8 stmt=2
L_73594:
String v1b78 = "android.hardware.usb.action.USB_DEVICE_ATTACHED"
if (v1b78 == 0) goto L_73444
// [cov] 735b4..735b8 insns=2 stmt=0
// [cov] 735bc..735e4 insns=11 stmt=0
// [cov] 735e8..735e8 insns=1 stmt=0
// [cov] 735ec..735ec insns=1 stmt=0
// [cov] 735f0..73624 insns=14 stmt=1
L_735f0:
boolean v1bd8 = v1b78.equals(x22)
// [cov] 73628..7362c insns=2 stmt=1
if (x8 == 0) goto L_73894
// [cov] 73630..73630 insns=1 stmt=1
if (x20 == 0) goto L_73444
// [cov] 73634..7365c insns=11 stmt=0
// [cov] 73660..73664 insns=2 stmt=0
// [cov] 73668..73690 insns=11 stmt=0
    try {   // 受检区间 73694..736c4，handler L_737d4
        // [cov] 73694..73694 insns=1 stmt=0
        // [cov] 73698..73698 insns=1 stmt=0
        // [cov] 7369c..736c8 insns=12 stmt=0
L_7369c:
    } catch (Throwable e) {   // 73694
        goto L_737d4;
    }
// [cov] 736cc..736e0 insns=6 stmt=1
if (x20.a == 0) goto L_737b8
// [cov] 736e4..736e8 insns=2 stmt=0
// [cov] 736ec..73714 insns=11 stmt=0
// [cov] 73718..73718 insns=1 stmt=0
// [cov] 7371c..73720 insns=2 stmt=1
goto L_737d4
// [cov] 73724..73724 insns=1 stmt=0
L_73724:
// [cov] 73728..73754 insns=12 stmt=0
L_73728:
// [cov] 73758..7375c insns=2 stmt=1
goto L_737d4
// [cov] 73760..73774 insns=6 stmt=1
L_73760:
if (x20.a.E == 0) goto L_737b8
// [cov] 73778..7377c insns=2 stmt=0
// [cov] 73780..737a8 insns=11 stmt=0
// [cov] 737ac..737ac insns=1 stmt=0
// [cov] 737b0..737b4 insns=2 stmt=1
goto L_737d4
// [cov] 737b8..737cc insns=6 stmt=1
L_737b8:
throw new NullPointerException()
// [cov] 737d0..737d0 insns=1 stmt=0
// [cov] 737d4..737d8 insns=2 stmt=0
L_737d4:
// [cov] 737dc..7380c insns=13 stmt=1
L_737dc:
Object v1db8 = exception
// [cov] 73810..73810 insns=1 stmt=1
if (!v1db8 instanceof java.lang.Throwable) goto L_73a50
// [cov] 73814..73814 insns=1 stmt=1
if (x22 == 0) goto L_7382c
// [cov] 73818..73828 insns=5 stmt=0
// [cov] 7382c..73840 insns=6 stmt=1
L_7382c:
if (x19 == 0) goto L_73860
// [cov] 73844..7385c insns=7 stmt=0
// [cov] 73860..73860 insns=1 stmt=1
L_73860:
if (v1db8 == 0) goto L_73444
// [cov] 73864..7388c insns=11 stmt=1
throw v1db8
// [cov] 73890..73890 insns=1 stmt=0
// [cov] 73894..73894 insns=1 stmt=1
L_73894:
if (x24 == 0) goto L_738ac
// [cov] 73898..738a8 insns=5 stmt=0
L_73898:
// [cov] 738ac..738c8 insns=8 stmt=2
L_738ac:
String v1e90 = "com.didjdk.adbhelper.usb.permission"
if (v1e90 == 0) goto L_73444
// [cov] 738cc..738d0 insns=2 stmt=0
// [cov] 738d4..738fc insns=11 stmt=0
// [cov] 73900..73900 insns=1 stmt=0
// [cov] 73904..73904 insns=1 stmt=0
// [cov] 73908..7394c insns=18 stmt=2
L_73908:
boolean v1ef0 = v1e90.equals(x22)
if (bit#0(x10)) goto L_7345c
// [cov] 73950..73954 insns=2 stmt=1
if (bit#0(x8)) goto L_7345c
// [cov] 73958..73958 insns=1 stmt=1
if (x20 == 0) goto L_73444
// [cov] 7395c..73984 insns=11 stmt=0
// [cov] 73988..7398c insns=2 stmt=0
// [cov] 73990..739b8 insns=11 stmt=0
    try {   // 受检区间 739bc..739ec，handler L_73bac
        // [cov] 739bc..739bc insns=1 stmt=0
        // [cov] 739c0..739c0 insns=1 stmt=0
        // [cov] 739c4..739f0 insns=12 stmt=0
L_739c4:
    } catch (Throwable e) {   // 739bc
        goto L_73bac;
    }
// [cov] 739f4..739f4 insns=1 stmt=1
if (x22 == 0) goto L_73a0c
// [cov] 739f8..73a08 insns=5 stmt=0
// [cov] 73a0c..73a0c insns=1 stmt=1
L_73a0c:
if (x20.a == 0) goto L_73b90
// [cov] 73a10..73a14 insns=2 stmt=0
// [cov] 73a18..73a40 insns=11 stmt=0
// [cov] 73a44..73a44 insns=1 stmt=0
// [cov] 73a48..73a4c insns=2 stmt=1
goto L_73bac
// [cov] 73a50..73a70 insns=9 stmt=2
L_73a50:
throw v1db8
goto L_7353c
// [cov] 73a74..73a74 insns=1 stmt=0
L_73a74:
// [cov] 73a78..73aa8 insns=13 stmt=1
L_73a78:
int v205c = x20.a.E.size()
// [cov] 73aac..73ab0 insns=2 stmt=1
goto L_737d4
// [cov] 73ab4..73ab8 insns=2 stmt=1
L_73ab4:
if (v205c >= 2) goto L_73c88
// [cov] 73abc..73ac0 insns=2 stmt=0
// [cov] 73ac4..73aec insns=11 stmt=0
L_73ac4:
// [cov] 73af0..73af0 insns=1 stmt=0
// [cov] 73af4..73af8 insns=2 stmt=1
goto L_737d4
// [cov] 73afc..73afc insns=1 stmt=0
L_73afc:
// [cov] 73b00..73b2c insns=12 stmt=0
L_73b00:
// [cov] 73b30..73b34 insns=2 stmt=1
goto L_73bac
// [cov] 73b38..73b4c insns=6 stmt=1
L_73b38:
if (x20.a.E == 0) goto L_73b90
// [cov] 73b50..73b54 insns=2 stmt=0
// [cov] 73b58..73b80 insns=11 stmt=0
// [cov] 73b84..73b84 insns=1 stmt=0
// [cov] 73b88..73b8c insns=2 stmt=1
goto L_73bac
// [cov] 73b90..73ba4 insns=6 stmt=1
L_73b90:
throw new NullPointerException()
// [cov] 73ba8..73ba8 insns=1 stmt=0
// [cov] 73bac..73bb0 insns=2 stmt=0
L_73bac:
// [cov] 73bb4..73be4 insns=13 stmt=1
L_73bb4:
Object v2190 = exception
// [cov] 73be8..73be8 insns=1 stmt=1
if (!v2190 instanceof java.lang.Throwable) goto L_73c64
// [cov] 73bec..73bec insns=1 stmt=1
if (x22 == 0) goto L_73c04
// [cov] 73bf0..73c00 insns=5 stmt=0
// [cov] 73c04..73c18 insns=6 stmt=1
L_73c04:
if (x19 == 0) goto L_73c38
// [cov] 73c1c..73c34 insns=7 stmt=0
// [cov] 73c38..73c38 insns=1 stmt=1
L_73c38:
if (v2190 == 0) goto L_73444
// [cov] 73c3c..73c60 insns=10 stmt=2
throw v2190
goto L_7345c
// [cov] 73c64..73c84 insns=9 stmt=2
L_73c64:
throw v2190
goto L_7353c
// [cov] 73c88..73c8c insns=2 stmt=0
L_73c88:
// [cov] 73c90..73cb8 insns=11 stmt=0
// [cov] 73cbc..73cbc insns=1 stmt=0
// [cov] 73cc0..73cc4 insns=2 stmt=1
goto L_737d4
// [cov] 73cc8..73cc8 insns=1 stmt=0
L_73cc8:
// [cov] 73ccc..73cfc insns=13 stmt=1
L_73ccc:
int v22b0 = x20.a.E.size()
// [cov] 73d00..73d04 insns=2 stmt=1
goto L_73bac
// [cov] 73d08..73d0c insns=2 stmt=1
L_73d08:
if (v22b0 >= 2) goto L_73fdc
// [cov] 73d10..73d14 insns=2 stmt=0
// [cov] 73d18..73d40 insns=11 stmt=0
L_73d18:
// [cov] 73d44..73d44 insns=1 stmt=0
// [cov] 73d48..73d4c insns=2 stmt=1
goto L_73bac
// [cov] 73d50..73d50 insns=1 stmt=0
L_73d50:
// [cov] 73d54..73d80 insns=12 stmt=0
L_73d54:
// [cov] 73d84..73d88 insns=2 stmt=1
goto L_737d4
// [cov] 73d8c..73d8c insns=1 stmt=1
L_73d8c:
if (x23 == 0) goto L_73da4
// [cov] 73d90..73da0 insns=5 stmt=0
// [cov] 73da4..73da4 insns=1 stmt=1
L_73da4:
if (x20.a == 0) goto L_7401c
// [cov] 73da8..73dac insns=2 stmt=0
// [cov] 73db0..73dd8 insns=11 stmt=0
    try {   // 受检区间 73ddc..74060，handler L_737d4
        // [cov] 73ddc..73ddc insns=1 stmt=0
        // [cov] 73de0..73de0 insns=1 stmt=0
        // [cov] 73de4..73e10 insns=12 stmt=0
L_73de4:
        // [cov] 73e14..73e1c insns=3 stmt=1
        if (? == 0) goto L_7403c
        // [cov] 73e20..73e50 insns=13 stmt=1
        String v2414 = "device"
        // [cov] 73e54..73e7c insns=11 stmt=0
        // [cov] 73e80..73e80 insns=1 stmt=0
        // [cov] 73e84..73e84 insns=1 stmt=0
        // [cov] 73e88..73ebc insns=14 stmt=1
L_73e88:
        Object v2470 = x21.getParcelableExtra(v2414)
        // [cov] 73ec0..73ec0 insns=1 stmt=1
        if (v2414 == 0) goto L_73ed8
        // [cov] 73ec4..73ed4 insns=5 stmt=0
        // [cov] 73ed8..73edc insns=2 stmt=0
L_73ed8:
        // [cov] 73ee0..73ef0 insns=5 stmt=0
        // [cov] 73ef4..73ef4 insns=1 stmt=0
        // [cov] 73ef8..73efc insns=2 stmt=1
        goto L_737d4
        // [cov] 73f00..73f00 insns=1 stmt=0
L_73f00:
        // [cov] 73f04..73f30 insns=12 stmt=0
L_73f04:
        // [cov] 73f34..73f38 insns=2 stmt=1
        goto L_737d4
        // [cov] 73f3c..73f54 insns=7 stmt=0
L_73f3c:
        // [cov] 73f58..73f80 insns=11 stmt=0
        // [cov] 73f84..73f84 insns=1 stmt=0
        // [cov] 73f88..73f88 insns=1 stmt=0
        // [cov] 73f8c..73fc0 insns=14 stmt=1
L_73f8c:
        boolean v2574 = ld8.J(x20.a)
        // [cov] 73fc4..73fc8 insns=2 stmt=1
        if (x8 == 0) goto L_74038
        // [cov] 73fcc..73fd4 insns=3 stmt=0
        // [cov] 73fd8..73fd8 insns=1 stmt=1
        goto L_73ac4
        // [cov] 73fdc..73fe0 insns=2 stmt=0
L_73fdc:
        // [cov] 73fe4..7400c insns=11 stmt=0
        // [cov] 74010..74010 insns=1 stmt=0
        // [cov] 74014..74018 insns=2 stmt=1
        goto L_73bac
        // [cov] 7401c..74030 insns=6 stmt=1
L_7401c:
        throw new NullPointerException()
        // [cov] 74034..74034 insns=1 stmt=1
        goto L_737d4
        // [cov] 74038..74038 insns=1 stmt=0
L_74038:
        // [cov] 7403c..7404c insns=5 stmt=1
L_7403c:
        if (x19 == 0) goto L_7345c
        // [cov] 74050..74064 insns=6 stmt=0
    } catch (Throwable e) {   // 73ddc
        goto L_737d4;
    }
// [cov] 74068..74068 insns=1 stmt=1
goto L_7345c
// [cov] 7406c..7406c insns=1 stmt=0
L_7406c:
// [cov] 74070..7409c insns=12 stmt=0
L_74070:
// [cov] 740a0..740a4 insns=2 stmt=1
goto L_73bac
// [cov] 740a8..740a8 insns=1 stmt=1
L_740a8:
if (x24 == 0) goto L_740c0
// [cov] 740ac..740bc insns=5 stmt=0
// [cov] 740c0..740c0 insns=1 stmt=1
L_740c0:
if (x20.a == 0) goto L_742f8
// [cov] 740c4..740c8 insns=2 stmt=0
// [cov] 740cc..740f4 insns=11 stmt=0
    try {   // 受检区间 740f8..7433c，handler L_73bac
        // [cov] 740f8..740f8 insns=1 stmt=0
        // [cov] 740fc..740fc insns=1 stmt=0
        // [cov] 74100..7412c insns=12 stmt=0
L_74100:
        // [cov] 74130..74138 insns=3 stmt=1
        if (? == 0) goto L_74318
        // [cov] 7413c..7416c insns=13 stmt=1
        String v2730 = "device"
        // [cov] 74170..74198 insns=11 stmt=0
        // [cov] 7419c..7419c insns=1 stmt=0
        // [cov] 741a0..741a0 insns=1 stmt=0
        // [cov] 741a4..741d8 insns=14 stmt=1
L_741a4:
        Object v278c = x21.getParcelableExtra(v2730)
        // [cov] 741dc..741dc insns=1 stmt=1
        if (v2730 == 0) goto L_741f4
        // [cov] 741e0..741f0 insns=5 stmt=0
        // [cov] 741f4..741f8 insns=2 stmt=0
L_741f4:
        // [cov] 741fc..7420c insns=5 stmt=0
        // [cov] 74210..74210 insns=1 stmt=0
        // [cov] 74214..74218 insns=2 stmt=1
        goto L_73bac
        // [cov] 7421c..7421c insns=1 stmt=0
L_7421c:
        // [cov] 74220..7424c insns=12 stmt=0
L_74220:
        // [cov] 74250..74254 insns=2 stmt=1
        goto L_73bac
        // [cov] 74258..74270 insns=7 stmt=0
L_74258:
        // [cov] 74274..7429c insns=11 stmt=0
        // [cov] 742a0..742a0 insns=1 stmt=0
        // [cov] 742a4..742a4 insns=1 stmt=0
        // [cov] 742a8..742dc insns=14 stmt=1
L_742a8:
        boolean v2890 = ld8.J(x20.a)
        // [cov] 742e0..742e4 insns=2 stmt=1
        if (x8 == 0) goto L_74314
        // [cov] 742e8..742f0 insns=3 stmt=0
        // [cov] 742f4..742f4 insns=1 stmt=1
        goto L_73d18
        // [cov] 742f8..7430c insns=6 stmt=1
L_742f8:
        throw new NullPointerException()
        // [cov] 74310..74310 insns=1 stmt=1
        goto L_73bac
        // [cov] 74314..74314 insns=1 stmt=0
L_74314:
        // [cov] 74318..74328 insns=5 stmt=1
L_74318:
        if (x19 == 0) goto L_7345c
        // [cov] 7432c..74340 insns=6 stmt=0
    } catch (Throwable e) {   // 740f8
        goto L_73bac;
    }
// [cov] 74344..74344 insns=1 stmt=1
goto L_7345c
// [cov] 74348..74348 insns=1 stmt=0
L_74348:
// [cov] 7434c..7435c insns=5 stmt=1
L_7434c:
v2470 = (android.hardware.usb.UsbDevice) v2470
// [cov] 74360..74360 insns=1 stmt=0
// [cov] 74364..74368 insns=2 stmt=1
goto L_737d4
// [cov] 7436c..74380 insns=6 stmt=0
L_7436c:
// [cov] 74384..74388 insns=2 stmt=1
goto L_737d4
// [cov] 7438c..74390 insns=2 stmt=0
L_7438c:
// [cov] 74394..743bc insns=11 stmt=0
// [cov] 743c0..743c0 insns=1 stmt=0
// [cov] 743c4..743c8 insns=2 stmt=1
goto L_737d4
// [cov] 743cc..743cc insns=1 stmt=0
L_743cc:
// [cov] 743d0..743e0 insns=5 stmt=1
L_743d0:
v278c = (android.hardware.usb.UsbDevice) v278c
// [cov] 743e4..743e4 insns=1 stmt=0
// [cov] 743e8..743ec insns=2 stmt=1
goto L_73bac
// [cov] 743f0..74404 insns=6 stmt=0
L_743f0:
// [cov] 74408..7440c insns=2 stmt=1
goto L_73bac
// [cov] 74410..74410 insns=1 stmt=0
L_74410:
// [cov] 74414..74440 insns=12 stmt=0
L_74414:
// [cov] 74444..74448 insns=2 stmt=1
goto L_737d4
// [cov] 7444c..7444c insns=1 stmt=1
L_7444c:
if (x20.a == 0) goto L_74fa4
// [cov] 74450..74454 insns=2 stmt=0
// [cov] 74458..74480 insns=11 stmt=0
// [cov] 74484..74484 insns=1 stmt=0
// [cov] 74488..7448c insns=2 stmt=1
goto L_737d4
// [cov] 74490..74494 insns=2 stmt=0
L_74490:
// [cov] 74498..744c0 insns=11 stmt=0
// [cov] 744c4..744c4 insns=1 stmt=0
// [cov] 744c8..744cc insns=2 stmt=1
goto L_73bac
// [cov] 744d0..744d0 insns=1 stmt=0
L_744d0:
// [cov] 744d4..74508 insns=14 stmt=1
L_744d4:
boolean v2abc = x20.a.A(v2470)
// [cov] 7450c..74510 insns=2 stmt=1
goto L_737d4
// [cov] 74514..7451c insns=3 stmt=1
L_74514:
if (? == 0) goto L_74620
// [cov] 74520..74550 insns=13 stmt=1
String v2b14 = "permission"
// [cov] 74554..7457c insns=11 stmt=0
// [cov] 74580..74580 insns=1 stmt=0
// [cov] 74584..74588 insns=2 stmt=1
goto L_737d4
// [cov] 7458c..7458c insns=1 stmt=0
L_7458c:
// [cov] 74590..745bc insns=12 stmt=0
L_74590:
// [cov] 745c0..745c4 insns=2 stmt=1
goto L_73bac
// [cov] 745c8..745dc insns=6 stmt=1
L_745c8:
if (x20.a == 0) goto L_74ad0
// [cov] 745e0..745e4 insns=2 stmt=0
// [cov] 745e8..74610 insns=11 stmt=0
// [cov] 74614..74614 insns=1 stmt=0
// [cov] 74618..7461c insns=2 stmt=1
goto L_73bac
// [cov] 74620..74630 insns=5 stmt=1
L_74620:
if (x19 == 0) goto L_7345c
// [cov] 74634..7464c insns=7 stmt=0
// [cov] 74650..74650 insns=1 stmt=1
goto L_7345c
// [cov] 74654..74654 insns=1 stmt=0
L_74654:
// [cov] 74658..74690 insns=15 stmt=1
L_74658:
boolean v2c44 = x21.getBooleanExtra(v2b14)
// [cov] 74694..74698 insns=2 stmt=1
goto L_737d4
// [cov] 7469c..746a0 insns=2 stmt=1
L_7469c:
if (x8 == 0) goto L_747a4
// [cov] 746a4..746a4 insns=1 stmt=1
if (v2470 == 0) goto L_75004
// [cov] 746a8..746ac insns=2 stmt=0
// [cov] 746b0..746d8 insns=11 stmt=0
// [cov] 746dc..746dc insns=1 stmt=0
// [cov] 746e0..746e4 insns=2 stmt=1
goto L_737d4
// [cov] 746e8..746e8 insns=1 stmt=0
L_746e8:
// [cov] 746ec..74720 insns=14 stmt=1
L_746ec:
boolean v2cd4 = x20.a.A(v278c)
// [cov] 74724..74728 insns=2 stmt=1
goto L_73bac
// [cov] 7472c..74734 insns=3 stmt=1
L_7472c:
if (? == 0) goto L_74c48
// [cov] 74738..74768 insns=13 stmt=1
String v2d2c = "permission"
// [cov] 7476c..74794 insns=11 stmt=0
// [cov] 74798..74798 insns=1 stmt=0
// [cov] 7479c..747a0 insns=2 stmt=1
goto L_73bac
// [cov] 747a4..747a8 insns=2 stmt=0
L_747a4:
// [cov] 747ac..747d4 insns=11 stmt=0
// [cov] 747d8..747d8 insns=1 stmt=0
// [cov] 747dc..747e0 insns=2 stmt=1
goto L_737d4
// [cov] 747e4..747e4 insns=1 stmt=0
L_747e4:
// [cov] 747e8..74820 insns=15 stmt=1
L_747e8:
boolean v2dd4 = x21.getBooleanExtra(v2d2c)
// [cov] 74824..74828 insns=2 stmt=1
goto L_73bac
// [cov] 7482c..74840 insns=6 stmt=1
L_7482c:
if (bit#0(x10)) goto L_74c44
// [cov] 74844..7484c insns=3 stmt=1
if (bit#0(x8)) goto L_74c44
// [cov] 74850..74854 insns=2 stmt=0
// [cov] 74858..74880 insns=11 stmt=0
// [cov] 74884..74884 insns=1 stmt=0
// [cov] 74888..7488c insns=2 stmt=1
goto L_73bac
// [cov] 74890..74890 insns=1 stmt=0
L_74890:
// [cov] 74894..748c0 insns=12 stmt=0
L_74894:
// [cov] 748c4..748c8 insns=2 stmt=1
goto L_737d4
// [cov] 748cc..748cc insns=1 stmt=1
L_748cc:
if (v2b14 == 0) goto L_748e4
// [cov] 748d0..748e0 insns=5 stmt=0
// [cov] 748e4..748e4 insns=1 stmt=1
L_748e4:
if (x20.a == 0) goto L_74fa4
// [cov] 748e8..748ec insns=2 stmt=0
// [cov] 748f0..74918 insns=11 stmt=0
// [cov] 7491c..7491c insns=1 stmt=0
// [cov] 74920..74924 insns=2 stmt=1
goto L_737d4
// [cov] 74928..74928 insns=1 stmt=0
L_74928:
// [cov] 7492c..74958 insns=12 stmt=0
L_7492c:
// [cov] 7495c..74960 insns=2 stmt=1
goto L_737d4
// [cov] 74964..74964 insns=1 stmt=1
L_74964:
if (v2b14 == 0) goto L_7497c
// [cov] 74968..74978 insns=5 stmt=0
// [cov] 7497c..74980 insns=2 stmt=0
L_7497c:
// [cov] 74984..74994 insns=5 stmt=0
// [cov] 74998..74998 insns=1 stmt=0
// [cov] 7499c..749a0 insns=2 stmt=1
goto L_737d4
// [cov] 749a4..749a4 insns=1 stmt=0
L_749a4:
// [cov] 749a8..749d0 insns=11 stmt=1
L_749a8:
Object v2f84 = new android.content.Intent
// [cov] 749d4..749d8 insns=2 stmt=1
goto L_737d4
// [cov] 749dc..749f8 insns=8 stmt=2
L_749dc:
String v2fc0 = "com.didjdk.adbhelper.usb.permission"
if (v2f84 == 0) goto L_74fa4
// [cov] 749fc..74a00 insns=2 stmt=0
// [cov] 74a04..74a2c insns=11 stmt=0
// [cov] 74a30..74a30 insns=1 stmt=0
// [cov] 74a34..74a38 insns=2 stmt=1
goto L_737d4
// [cov] 74a3c..74a3c insns=1 stmt=0
L_74a3c:
// [cov] 74a40..74a6c insns=12 stmt=0
L_74a40:
// [cov] 74a70..74a74 insns=2 stmt=1
goto L_73bac
// [cov] 74a78..74a8c insns=6 stmt=1
L_74a78:
if (x20.a == 0) goto L_74ad0
// [cov] 74a90..74a94 insns=2 stmt=0
// [cov] 74a98..74ac0 insns=11 stmt=0
// [cov] 74ac4..74ac4 insns=1 stmt=0
// [cov] 74ac8..74acc insns=2 stmt=1
goto L_73bac
// [cov] 74ad0..74ae4 insns=6 stmt=1
L_74ad0:
throw new NullPointerException()
// [cov] 74ae8..74aec insns=2 stmt=1
goto L_73bac
// [cov] 74af0..74af0 insns=1 stmt=0
L_74af0:
// [cov] 74af4..74b20 insns=12 stmt=0
L_74af4:
// [cov] 74b24..74b28 insns=2 stmt=1
goto L_737d4
// [cov] 74b2c..74b40 insns=6 stmt=1
L_74b2c:
if (x20.a.x == 0) goto L_74fa4
// [cov] 74b44..74b48 insns=2 stmt=0
// [cov] 74b4c..74b74 insns=11 stmt=0
// [cov] 74b78..74b78 insns=1 stmt=0
// [cov] 74b7c..74b80 insns=2 stmt=1
goto L_737d4
// [cov] 74b84..74b84 insns=1 stmt=0
L_74b84:
// [cov] 74b88..74bb8 insns=13 stmt=1
L_74b88:
v2f84.<init>(v2fc0)
// [cov] 74bbc..74bc0 insns=2 stmt=1
goto L_737d4
// [cov] 74bc4..74bc8 insns=2 stmt=0
L_74bc4:
// [cov] 74bcc..74bf4 insns=11 stmt=0
// [cov] 74bf8..74bf8 insns=1 stmt=0
// [cov] 74bfc..74c00 insns=2 stmt=1
goto L_737d4
// [cov] 74c04..74c04 insns=1 stmt=0
L_74c04:
// [cov] 74c08..74c38 insns=13 stmt=1
L_74c08:
x20.a.y(v278c)
// [cov] 74c3c..74c40 insns=2 stmt=1
goto L_73bac
// [cov] 74c44..74c44 insns=1 stmt=0
L_74c44:
// [cov] 74c48..74c58 insns=5 stmt=1
L_74c48:
if (x19 == 0) goto L_7345c
// [cov] 74c5c..74c74 insns=7 stmt=0
// [cov] 74c78..74c78 insns=1 stmt=1
goto L_7345c
// [cov] 74c7c..74c7c insns=1 stmt=0
L_74c7c:
// [cov] 74c80..74cb0 insns=13 stmt=1
L_74c80:
boolean v3268 = x20.a.x.sendEmptyMessage()
// [cov] 74cb4..74cb8 insns=2 stmt=1
goto L_737d4
// [cov] 74cbc..74cc0 insns=2 stmt=0
L_74cbc:
// [cov] 74cc4..74cec insns=11 stmt=0
// [cov] 74cf0..74cf0 insns=1 stmt=0
// [cov] 74cf4..74cf8 insns=2 stmt=1
goto L_737d4
// [cov] 74cfc..74cfc insns=1 stmt=0
L_74cfc:
// [cov] 74d00..74d44 insns=18 stmt=1
L_74d00:
Object v32f8 = le8.getBroadcast(x20.a)
// [cov] 74d48..74d4c insns=2 stmt=1
goto L_737d4
// [cov] 74d50..74d50 insns=1 stmt=1
L_74d50:
if (x20.a == 0) goto L_74d68
// [cov] 74d54..74d64 insns=5 stmt=0
// [cov] 74d68..74d6c insns=2 stmt=0
L_74d68:
// [cov] 74d70..74d98 insns=11 stmt=0
// [cov] 74d9c..74d9c insns=1 stmt=0
// [cov] 74da0..74da4 insns=2 stmt=1
goto L_737d4
// [cov] 74da8..74da8 insns=1 stmt=0
L_74da8:
// [cov] 74dac..74dd8 insns=12 stmt=0
L_74dac:
// [cov] 74ddc..74de0 insns=2 stmt=1
goto L_737d4
// [cov] 74de4..74df8 insns=6 stmt=1
L_74de4:
if (x20.a == 0) goto L_74fa4
// [cov] 74dfc..74e00 insns=2 stmt=0
// [cov] 74e04..74e2c insns=11 stmt=0
// [cov] 74e30..74e30 insns=1 stmt=0
// [cov] 74e34..74e38 insns=2 stmt=1
goto L_737d4
// [cov] 74e3c..74e3c insns=1 stmt=0
L_74e3c:
// [cov] 74e40..74e6c insns=12 stmt=0
L_74e40:
// [cov] 74e70..74e74 insns=2 stmt=1
goto L_737d4
// [cov] 74e78..74e8c insns=6 stmt=1
L_74e78:
if (x20.a == 0) goto L_74fa4
// [cov] 74e90..74e94 insns=2 stmt=0
// [cov] 74e98..74ec0 insns=11 stmt=0
// [cov] 74ec4..74ec4 insns=1 stmt=0
// [cov] 74ec8..74ecc insns=2 stmt=1
goto L_737d4
// [cov] 74ed0..74ed0 insns=1 stmt=0
L_74ed0:
// [cov] 74ed4..74f04 insns=13 stmt=1
L_74ed4:
x20.a.y(v2470)
// [cov] 74f08..74f0c insns=2 stmt=1
goto L_737d4
// [cov] 74f10..74f10 insns=1 stmt=0
L_74f10:
// [cov] 74f14..74f40 insns=12 stmt=0
L_74f14:
// [cov] 74f44..74f48 insns=2 stmt=1
goto L_737d4
// [cov] 74f4c..74f60 insns=6 stmt=1
L_74f4c:
if (x20.a.R == 0) goto L_74fa4
// [cov] 74f64..74f68 insns=2 stmt=0
// [cov] 74f6c..74f94 insns=11 stmt=0
// [cov] 74f98..74f98 insns=1 stmt=0
// [cov] 74f9c..74fa0 insns=2 stmt=1
goto L_737d4
// [cov] 74fa4..74fb8 insns=6 stmt=1
L_74fa4:
throw new NullPointerException()
// [cov] 74fbc..74fc0 insns=2 stmt=1
goto L_737d4
// [cov] 74fc4..74fc4 insns=1 stmt=0
L_74fc4:
// [cov] 74fc8..74ff8 insns=13 stmt=1
L_74fc8:
x20.a.R.requestPermission(v2470, v32f8)
// [cov] 74ffc..75000 insns=2 stmt=1
goto L_737d4
// [cov] 75004..75018 insns=6 stmt=1
L_75004:
if (x19 == 0) goto L_75038
// [cov] 7501c..75034 insns=7 stmt=0
// [cov] 75038..7503c insns=2 stmt=1
L_75038:
if (v2470 != 0) goto L_73898
// [cov] 75040..75040 insns=1 stmt=1
goto L_738ac

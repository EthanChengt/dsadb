// Java_com_didjdk_adbhelper_MainActivity_onDestroy__  1525 insns, 304 blocks, 7 个异常处理块
//   异常 L_100c84: catch java.lang.Throwable
if (this.J == 0) goto L_100a4c
String v100 = "rm -rf "
L_10039c:
Object v15c = l70.e(v100)
if (v100 == 0) goto L_1003ec
L_1003ec:
L_100428:
if (v15c == 0) goto L_100dac
L_100498:
Object v258 = v15c.append(this.t)
if (v258 == 0) goto L_1004e8
L_1004e8:
if (this.t == 0) goto L_100500
L_100500:
String v2bc = "/adbhelper_server.apk;rm -rf "
L_100558:
Object v318 = v15c.append(v2bc)
if (v318 == 0) goto L_1005a8
L_1005a8:
L_1005e4:
if (v2bc == 0) goto L_10062c
L_10062c:
L_100668:
Object v428 = v15c.append(this.t)
if (v428 == 0) goto L_1006b8
L_1006b8:
if (this.t == 0) goto L_1006d0
L_1006d0:
String v48c = "/scrcpy_server.apk;rm -rf "
L_100728:
Object v4e8 = v15c.append(v48c)
if (v4e8 == 0) goto L_100778
L_100778:
L_1007b4:
if (v48c == 0) goto L_1007fc
L_1007fc:
L_100838:
Object v5f8 = v15c.append(this.t)
if (v5f8 == 0) goto L_100888
L_100888:
if (this.t == 0) goto L_1008a0
L_1008a0:
String v65c = "/oat"
L_1008f8:
Object v6b8 = v15c.append(v65c)
if (v6b8 == 0) goto L_100948
L_100948:
L_100984:
Object v740 = v15c.toString()
L_100a08:
this.J.c(v740)
goto L_100a60
L_100a4c:
L_100a60:
L_100a94:
if (this.J == 0) goto L_100adc
L_100adc:
L_100b18:
if (x25 == 0) goto L_100b60
L_100b60:
if (this.L == 0) goto L_100dac
L_100ba0:
if (x24 == 0) goto L_100be8
L_100be8:
if (this.L.b == 0) goto L_100dac
    try {   // 受检区间 100c4c..10199c，handler L_100c84
L_100c54:
L_100c84:
        if (!x19 instanceof java.lang.Throwable) goto L_100d4c
L_100cc8:
        if (x21 == 0) goto L_100ce0
L_100ce0:
        if (x19 == 0) goto L_100d78
        if (x19 instanceof java.lang.Throwable) goto L_100cc8
L_100d4c:
        goto L_100dc4
L_100d78:
        if (x19 == 0) goto L_100dac
L_100d7c:
        goto L_100dc4
L_100dac:
        throw new NullPointerException()
L_100dc4:
        return
L_100df8:
        if (x25 == 0) goto L_101a0c
L_100e38:
L_100ea8:
        x19 = (java.util.ArrayList) x19
        if (x19 == 0) goto L_101974
L_100f18:
        if (x19 < 1) goto L_101974
L_100f6c:
L_100fa8:
        if (x27 == 0) goto L_101008
L_101008:
L_10102c:
        x19 = (b.q.a.a$c) x19
        if (x19 == 0) goto L_101a0c
L_1010a0:
        goto L_101294
L_1010e4:
L_101120:
        if (x19 <= 0) goto L_10116c
        goto L_101280
L_101164:
        goto L_101280
L_10116c:
L_1011a8:
        if (x19 == 0) goto L_101a0c
L_10122c:
        if (x19 == 0) goto L_101280
L_101280:
L_101294:
L_1012c8:
        if (? == 0) goto L_101314
L_101314:
        if (x19 == 0) goto L_101a0c
L_101354:
        if (? >= x19) goto L_10195c
L_1013d0:
        if (x19 == 0) goto L_101a0c
L_101454:
L_1014e0:
        if (x26 == 0) goto L_101528
L_101528:
        if (x19 == 0) goto L_101a0c
L_101568:
L_1015dc:
        x19 = (java.util.ArrayList) x19
        if (x19 == 0) goto L_101164
L_10164c:
        if (上次比较) goto L_1010e4
L_101688:
L_1016c4:
        if (x19 == 0) goto L_101718
L_101718:
L_10173c:
        x19 = (b.q.a.a$c) x19
        if (x19 == 0) goto L_101a0c
L_1017b4:
        if (x19 == 0) goto L_101800
L_101800:
        if (x19 == x23) goto L_101848
        if (bit#0(x8)) goto L_101940
        if (x23 == 0) goto L_101940
L_101848:
L_101884:
L_1018f0:
        if (x19 == 0) goto L_101940
L_101940:
        if (x26+1 >= 2) goto L_101688
        goto L_1010e4
L_10195c:
        if (? >= 2) goto L_100f6c
L_101974:
        if (x19 == 0) goto L_1019a4
    } catch (java.lang.Throwable e) {   // 100c4c
        goto L_100c84;
    }
L_1019a4:
L_1019dc:
goto L_100dc4
L_101a0c:
throw new NullPointerException()
goto L_100c84
L_101a28:

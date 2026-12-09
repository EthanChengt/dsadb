// Java_c_c_a_r3_a__  1866 insns, 370 blocks, 12 个异常处理块
//   异常 L_42e3c: catch java.io.IOException
if (this.c == 0) goto L_43878
    try {   // 受检区间 41c90..42c64，handler L_42e3c
L_41c98:
        int v138 = this.c.available()
        String v16c = "utf-8"
        String v188 = <jstring>
        if (v138 < 1) goto L_42bf8
L_41d20:
L_41d50:
L_41d8c:
        if (x27 == 0) goto L_41dd4
L_41dd4:
        if (this.c == 0) goto L_43878
L_41e14:
        int v2b4 = this.c.available()
        if (v2b4 < 1) goto L_42cc8
L_41e8c:
        if (this.c == 0) goto L_43878
L_41f10:
        int v3b0 = this.c.available()
        if (bit#31(x25)) goto L_436c0
        if (v3fc == 0) goto L_41f60
L_41f60:
        byte[] v3fc = new byte[v3b0]
L_41fcc:
        if (this.c == 0) goto L_42014
L_42014:
        if (this.c == 0) goto L_43878
L_42054:
        int v4fc = this.c.read(v3fc)
        if (v3b0 < 1) goto L_4227c
L_420a0:
L_420dc:
        if (x22 == 0) goto L_42124
L_42124:
        if (v3fc == 0) goto L_43878
        GetByteArrayRegion(v3fc, x24)
L_421a4:
        Object v648 = l80.valueOf()
        if (x23 == 0) goto L_421f8
L_421f8:
        if (this.f == 0) goto L_43878
L_42238:
        boolean v6dc = this.f.add(v648)
        if (x24+1 < v3b0) goto L_420a0
L_4227c:
        if (v3fc == 0) goto L_43878
        GetByteArrayRegion(v3fc, x2)
        if (x23 != 10) goto L_41d50
L_42318:
        if (v188 == 0) goto L_42360
L_42360:
        if (this.f == 0) goto L_42e20
L_423a0:
        int v840 = this.f.size()
        if (bit#31(x20)) goto L_436dc
        byte[] v888 = new byte[v840]
L_42420:
L_4245c:
        if (x27 == 0) goto L_424a4
L_424a4:
        if (this.f == 0) goto L_43878
L_424e4:
        int v984 = this.f.size()
        if (0 >= v984) goto L_4274c
L_4255c:
        if (this.f == 0) goto L_43878
L_425e0:
        Object va84 = this.f.get(0)
L_42650:
        va84 = (java.lang.Byte) va84
        if (va84 == 0) goto L_43878
L_426c0:
        byte vb60 = va84.byteValue()
        if (v888 == 0) goto L_43878
        SetByteArrayRegion(v888, 0)
        goto L_42e3c
L_4274c:
L_42784:
        if (this.f == 0) goto L_43878
L_42808:
        this.f.clear()
L_42870:
        Object vd08 = new x1
        if (vd08 == 0) goto L_43878
L_428dc:
        vd08.<init>(v888, v16c)
L_42954:
        if (v888 == 0) goto L_4299c
L_4299c:
        if (this.j == 0) goto L_42e20
L_429dc:
        Object ve7c = this.j.obtainMessage()
        if (ve7c == 0) goto L_43878
L_42a64:
        ve7c.what = 1
L_42ad0:
        ve7c.obj = vd08
L_42b3c:
        if (this.j == 0) goto L_43878
L_42bc0:
        boolean v1064 = this.j.sendMessage(ve7c)
        goto L_42e3c
L_42bf8:
L_42c08:
L_42c3c:
    } catch (java.io.IOException e) {   // 41c90
        goto L_42e3c;
    }
if (x20 == 0) goto L_42c84
L_42c84:
if (this.d == 0) goto L_42e20
goto L_42e3c
L_42cc8:
if (v188 == 0) goto L_42ce0
L_42ce0:
goto L_42c08
L_42d04:
L_42d08:
int v11a8 = this.d.available()
goto L_42e3c
L_42d44:
if (v11a8 < 1) goto L_42f40
goto L_42e3c
L_42d8c:
L_42d90:
goto L_42e3c
L_42dc8:
if (this.j == 0) goto L_42e20
goto L_42e3c
L_42e20:
throw new NullPointerException()
L_42e38:
L_42e3c:
if (!x19 instanceof java.io.IOException) goto L_42efc
if (x20 == 0) goto L_42e90
L_42e90:
if (x19 == 0) goto L_42f28
L_42ed0:
goto L_42f40
L_42efc:
goto L_42f40
L_42f28:
throw new NullPointerException()
L_42f40:
return
L_42f74:
L_42f78:
goto L_42e3c
L_42fb4:
if (x19 == 0) goto L_43878
    try {   // 受检区间 43000..4386c，handler L_42e3c
L_43008:
L_43050:
        goto L_430a0
L_43084:
L_430a0:
        if (x26 == 0) goto L_430e8
L_430e8:
        if (x19 == 0) goto L_43878
L_43128:
        if (x19 < 1) goto L_43710
L_4319c:
        if (x19 == 0) goto L_43878
L_43220:
        if (bit#31(x23)) goto L_436c0
L_432d4:
        if (? == 0) goto L_43320
L_43320:
        if (x19 == 0) goto L_43878
L_43360:
L_433c8:
        if (x19 == 0) goto L_43878
L_43434:
L_4349c:
        if (x19 == 0) goto L_434ec
L_434ec:
        if (x27 == 0) goto L_43504
L_43504:
L_43528:
        if (x19 == 0) goto L_43878
L_43594:
L_43600:
        if (x19 == 0) goto L_43650
L_43650:
L_43688:
        goto L_42e3c
L_436c0:
        goto L_43888
L_436d4:
        goto L_42e3c
L_436dc:
        throw new negative array size()
        goto L_42e3c
L_436fc:
        goto L_42e3c
L_43704:
L_43708:
        goto L_42e3c
L_43710:
L_4374c:
L_437b8:
        if (x25 == 0) goto L_43800
L_43800:
        if (x19 == 0) goto L_43878
L_43840:
    } catch (java.io.IOException e) {   // 43000
        goto L_42e3c;
    }
goto L_42f40
L_43878:
L_43888:
throw new x2()
goto L_42e3c
L_43894:
goto L_42e3c

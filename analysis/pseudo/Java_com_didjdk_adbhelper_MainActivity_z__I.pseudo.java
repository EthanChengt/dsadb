// Java_com_didjdk_adbhelper_MainActivity_z__I  816 insns, 152 blocks, 1 个异常处理块
if (this.A == 0) goto L_10eb2c
L_10dfe4:
this.A.setCurrentItem(?)
L_10e054:
Object v1ac = this.r()
L_10e0d8:
if (this.H == 0) goto L_10eb2c
L_10e148:
if (this.H.c == 0) goto L_10eb2c
L_10e1cc:
Object v328 = this.H.c.get(?)
L_10e228:
v328 = (java.lang.Integer) v328
if (v328 == 0) goto L_10eb2c
L_10e298:
int v3f0 = v328.intValue()
if (v1ac == 0) goto L_10eb2c
L_10e30c:
v1ac.p(v3f0)
goto L_10e378
L_10e35c:
L_10e378:
L_10e3ac:
if (x21 == 0) goto L_10e3f4
L_10e3f4:
if (this.H == 0) goto L_10eb2c
L_10e434:
int v58c = this.H.b()
if (上次比较) goto L_10eb44
L_10e4b0:
if (this.B == 0) goto L_10eb2c
L_10e534:
Object v690 = this.B.g(0)
L_10e5bc:
if (x24 == 0) goto L_10e604
L_10e604:
if (this.H == 0) goto L_10eb2c
L_10e644:
if (this.H.b == 0) goto L_10eb2c
L_10e6c8:
Object v824 = this.H.b.get(0)
L_10e734:
v824 = (java.lang.Integer) v824
if (v824 == 0) goto L_10eb2c
L_10e79c:
int v8f4 = v824.intValue()
if (v690 == 0) goto L_10eb2c
L_10e810:
if (x26 == 0) goto L_10e858
L_10e858:
if (v690.f == 0) goto L_10e9fc
L_10e898:
Object v9f0 = v690.f.getContext()
L_10e91c:
Object va7c = lc0.b(v9f0, v8f4)
L_10e9a8:
Object vb04 = v690.a(va7c)
if (vb04 == 0) goto L_10e35c
goto L_10e35c
L_10e9fc:
L_10ea34:
Object vb84 = new x1
String vbcc = "Tab not attached to a TabLayout"
if (vb84 == 0) goto L_10eb2c
L_10ead0:
vb84.<init>(vbcc)
throw vb84
goto L_10eb44
L_10eb2c:
throw new NullPointerException()
L_10eb44:
return
L_10eb78:

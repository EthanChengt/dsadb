// Java_com_didjdk_adbhelper_MainActivity_onActivityResult__IILandroid_content_Intent_2  4347 insns, 860 blocks, 1 个异常处理块
String v118 = ";"
String v134 = ";echo $?"
String v150 = "echo $?"
String v16c = " "
if (? == 0) goto L_eac48
L_ea700:
String v1a4 = "pull "
if (x25 == 0) goto L_ea738
L_ea738:
String v1d8 = "currentDirectory_return"
if (? != 1) goto L_eb124
if (? == 0) goto L_ee8f4
L_ea7a0:
Object v244 = ?.getStringExtra(v1d8)
if (x8 == 0) goto L_ea7f0
L_ea7f0:
L_ea834:
if (x22 == 0) goto L_ea87c
L_ea87c:
if (this.H == 0) goto L_ee8f4
L_ea8c0:
Object v368 = this.H.a(3)
L_ea920:
v368 = (c.c.a.x3.k0.t) v368
L_ea98c:
Object v430 = lf8.a(v244)
if (v244 == 0) goto L_ea9dc
L_ea9dc:
L_eaa14:
Object v4ac = new x1
if (v4ac == 0) goto L_ee8f4
L_eaa80:
v4ac.<init>()
if (v368 == 0) goto L_ee8f4
L_eaaf4:
v368.B0 = 0
L_eab60:
if (x28 == 0) goto L_eaba8
L_eaba8:
if (v368.X == 0) goto L_ee8f4
L_eabe8:
Object v688 = v368.X.iterator()
if (v688 == 0) goto L_ee8f4
goto L_ed778
L_eac48:
String v6ec = "selectedFiles_return"
if (? == 0) goto L_ee8f4
L_eaca8:
Object v74c = ?.getStringArrayListExtra(v6ec)
if (v6ec == 0) goto L_eacf8
L_eacf8:
L_ead3c:
if (this.H == 0) goto L_ee8f4
L_eadac:
Object v854 = this.H.a(3)
L_eae20:
v854 = (c.c.a.x3.k0.t) v854
L_eae8c:
Object v930 = la8.requireNonNull(v854)
if (v930 == 0) goto L_eaedc
L_eaedc:
L_eaf00:
Object v998 = new x1
if (v998 == 0) goto L_ee8f4
L_eaf6c:
v998.<init>()
if (v74c == 0) goto L_ee8f4
L_eafdc:
int va7c = v74c.size()
if (v854 == 0) goto L_ee8f4
L_eb050:
v854.B0 = va7c
L_eb0bc:
Object vb5c = v74c.iterator()
if (vb5c == 0) goto L_ee8f4
goto L_ec768
L_eb124:
L_eb12c:
if (x24 == 0) goto L_eb144
L_eb144:
String vbe4 = " 2>&1;echo $?"
if (? != 2) goto L_ebe48
if (? == 0) goto L_ee8f4
L_eb1a8:
Object vc4c = ?.getStringExtra(v1d8)
if (? == 0) goto L_eb1f8
L_eb1f8:
L_eb23c:
if (? == 0) goto L_eb284
L_eb284:
if (this.H == 0) goto L_ee8f4
L_eb2c4:
Object vd6c = this.H.a(4)
L_eb338:
vd6c = (c.c.a.x3.i0.q) vd6c
L_eb3a4:
Object ve48 = lf8.a(vc4c)
if (vc4c == 0) goto L_eb3f4
L_eb3f4:
if (vd6c == 0) goto L_ee8f4
L_eb438:
if (x28 == 0) goto L_eb480
L_eb480:
if (v1d8 == 0) goto L_eb498
L_eb498:
L_eb4bc:
Object vf54 = new x1
if (vf54 == 0) goto L_ee8f4
L_eb528:
vf54.<init>()
L_eb594:
if (? == 0) goto L_eb5e0
L_eb5e0:
L_eb61c:
Object v10c0 = vf54.append(vd6c.W)
if (v10c0 == 0) goto L_eb66c
L_eb66c:
L_eb6a8:
Object v1150 = vf54.append(v1a4)
if (v1150 == 0) goto L_eb6fc
L_eb6fc:
L_eb738:
if (v1a4 == 0) goto L_eb784
L_eb784:
if (vd6c.v0 == 0) goto L_ee8f4
GetObjectArrayElement(vd6c.v0, 0)
if (vd6c.W == 0) goto L_eb7e8
L_eb7e8:
String v1288 = "/"
L_eb840:
ld8.h(vf54, env, v16c, ve48, v1288)
L_eb8c4:
if (ve48 == 0) goto L_eb90c
L_eb90c:
if (vd6c.v0 == 0) goto L_ee8f4
GetObjectArrayElement(vd6c.v0, 1)
L_eb994:
Object v1438 = vf54.append(env)
if (v1438 == 0) goto L_eb9e4
L_eb9e4:
L_eb9fc:
String v149c = ".apk"
L_eba54:
Object v14f8 = vf54.append(v149c)
if (v14f8 == 0) goto L_ebaa4
L_ebaa4:
L_ebae0:
Object v1584 = vf54.append(vbe4)
if (v1584 == 0) goto L_ebb30
L_ebb30:
L_ebb6c:
if (v149c == 0) goto L_ebbb4
L_ebbb4:
L_ebbf0:
Object v1694 = vf54.append(vd6c.r0)
if (v1694 == 0) goto L_ebc40
L_ebc40:
L_ebc7c:
Object v171c = vf54.toString()
if (vd6c.r0 == 0) goto L_ebcc8
L_ebcc8:
if (vd6c.j0 == 0) goto L_ee8f4
L_ebd08:
vd6c.j0.c(v171c)
L_ebd78:
Object v1824 = vd6c.y(2131820544)
if (v171c == 0) goto L_ebdd0
L_ebdd0:
L_ebe0c:
vd6c.M0(v1824)
goto L_ebe4c
L_ebe48:
L_ebe4c:
if (? != 3) goto L_ec6c4
if (? == 0) goto L_ebe6c
L_ebe6c:
String v190c = "selectedAPK_return"
if (? == 0) goto L_ee8f4
L_ebec8:
Object v196c = ?.getStringExtra(v190c)
if (v190c == 0) goto L_ebf18
L_ebf18:
L_ebf5c:
if (? == 0) goto L_ebfa4
L_ebfa4:
if (this.H == 0) goto L_ee8f4
L_ebfe4:
Object v1a8c = this.H.a(4)
L_ec058:
v1a8c = (c.c.a.x3.i0.q) v1a8c
L_ec0c4:
Object v1b68 = lf8.a(v196c)
if (v196c == 0) goto L_ec114
L_ec114:
if (v1a8c == 0) goto L_ee8f4
L_ec154:
if (? == 0) goto L_ec1a0
L_ec1a0:
if (v16c == 0) goto L_ec1bc
L_ec1bc:
L_ec1e0:
Object v1c78 = new x1
if (v1c78 == 0) goto L_ee8f4
L_ec24c:
v1c78.<init>()
L_ec2b8:
if (? == 0) goto L_ec304
L_ec304:
if (x24 == 0) goto L_ec31c
L_ec31c:
String v1dbc = "install -r "
L_ec374:
ld8.h(v1c78, v1a8c.W, v1dbc, v1b68, vbe4)
L_ec3ec:
if (v1b68 == 0) goto L_ec434
L_ec434:
L_ec470:
Object v1f14 = v1c78.append(v1a8c.p0)
if (v1f14 == 0) goto L_ec4c0
L_ec4c0:
L_ec4fc:
Object v1f9c = v1c78.toString()
if (v1a8c.p0 == 0) goto L_ec548
L_ec548:
if (v1a8c.j0 == 0) goto L_ee8f4
L_ec588:
v1a8c.j0.c(v1f9c)
L_ec5f8:
Object v20a8 = v1a8c.y(2131820575)
if (v1f9c == 0) goto L_ec654
L_ec654:
L_ec690:
v1a8c.M0(v20a8)
L_ec6c4:
L_ec704:
CallNonvirtualVoidMethodA(this, l130)
goto L_ee90c
L_ec748:
L_ec760:
L_ec768:
L_ec79c:
boolean v223c = vb5c.hasNext()
L_ec814:
Object v22b4 = vb5c.next()
if (? == 0) goto L_ec864
L_ec864:
L_ec888:
v22b4 = (java.lang.String) v22b4
L_ec8f4:
if (x22 == 0) goto L_ec93c
L_ec93c:
if (x23 == 0) goto L_ec954
L_ec954:
String v23f4 = "push "
L_ec9ac:
ld8.h(v998, v854.W, v23f4, v22b4, v16c)
L_eca30:
if (v22b4 == 0) goto L_eca78
L_eca78:
L_ecab4:
Object v2558 = v998.append(v854.d0)
if (v2558 == 0) goto L_ecb04
L_ecb04:
L_ecb40:
Object v25e4 = v998.append(v134)
if (v25e4 == 0) goto L_ecb90
L_ecb90:
L_ecbcc:
if (v854.d0 == 0) goto L_ecc14
L_ecc14:
L_ecc50:
Object v26f8 = v998.append(v854.g0)
if (v26f8 == 0) goto L_ecca4
L_ecca4:
L_ecce0:
Object v2788 = v998.append(v118)
if (v2788 == 0) goto L_ec760
goto L_ec748
L_ecd28:
L_ecd64:
if (? == 0) goto L_ecdc4
L_ecdc4:
L_ecde8:
Object v2880 = new x1
if (v2880 == 0) goto L_ee8f4
L_ece58:
v2880.<init>()
L_ecec4:
Object v2964 = v998.toString()
L_ecf48:
Object v29ec = v2880.append(v2964)
if (v29ec == 0) goto L_ecf98
L_ecf98:
L_ecfd4:
Object v2a78 = v2880.append(v150)
if (v2a78 == 0) goto L_ed024
L_ed024:
L_ed060:
if (v2964 == 0) goto L_ed0a8
L_ed0a8:
L_ed0e4:
Object v2b88 = v2880.append(v854.h0)
if (v2b88 == 0) goto L_ed134
L_ed134:
L_ed170:
Object v2c10 = v2880.toString()
if (v854.h0 == 0) goto L_ed1bc
L_ed1bc:
if (v854.l0 == 0) goto L_ee8f4
L_ed200:
v854.l0.c(v2c10)
L_ed26c:
Object v2d04 = new x1
if (v2d04 == 0) goto L_ee8f4
L_ed2d8:
v2d04.<init>()
L_ed344:
Object v2df4 = v854.y(2131820761)
if (v2c10 == 0) goto L_ed3a0
L_ed3a0:
L_ed3dc:
Object v2e84 = v2d04.append(v2df4)
if (v2e84 == 0) goto L_ed430
L_ed430:
L_ed46c:
L_ed4d8:
Object v2f7c = v2d04.append(v854.B0)
if (v2f7c == 0) goto L_ed528
L_ed528:
L_ed564:
Object v3014 = v854.y(2131820579)
L_ed5e4:
Object v308c = v2d04.append(v3014)
if (v308c == 0) goto L_ed638
L_ed638:
L_ed674:
Object v3114 = v2d04.toString()
if (v3014 == 0) goto L_ed6c4
L_ed6c4:
L_ed700:
lf0.G(v854, v3114)
if (v3114 == 0) goto L_ed74c
L_ed74c:
goto L_ea700
L_ed754:
L_ed770:
L_ed778:
L_ed7ac:
boolean v324c = v688.hasNext()
L_ed824:
Object v32c4 = v688.next()
if (x23 == 0) goto L_ed870
L_ed870:
L_ed894:
v32c4 = (c.c.a.x3.k0.v) v32c4
if (v32c4 == 0) goto L_ee944
L_ed904:
L_ed97c:
L_ed9e8:
v368.B0 = x3
L_eda64:
if (? == 0) goto L_edab0
L_edab0:
L_edaec:
Object v3594 = v4ac.append(v368.W)
if (v3594 == 0) goto L_edb40
L_edb40:
L_edb7c:
Object v3624 = v4ac.append(v1a4)
if (v3624 == 0) goto L_edbd0
L_edbd0:
L_edc0c:
L_edc8c:
ld8.h(v4ac, v32c4.l, v16c, v430, v134)
L_edd0c:
if (v32c4.l == 0) goto L_edd54
L_edd54:
L_edd90:
Object v3834 = v4ac.append(v368.g0)
if (v3834 == 0) goto L_edde0
L_edde0:
L_ede1c:
Object v38c4 = v4ac.append(v118)
if (v38c4 == 0) goto L_ed770
goto L_ed754
L_ede68:
L_edea4:
if (v118 == 0) goto L_edef0
L_edef0:
if (v134 == 0) goto L_edf08
L_edf08:
L_edf2c:
Object v39c4 = new x1
if (v39c4 == 0) goto L_ee8f4
L_edf98:
v39c4.<init>()
L_ee004:
Object v3aa4 = v4ac.toString()
L_ee088:
Object v3b2c = v39c4.append(v3aa4)
if (v3b2c == 0) goto L_ee0d8
L_ee0d8:
L_ee114:
Object v3bb8 = v39c4.append(v150)
if (v3bb8 == 0) goto L_ee164
L_ee164:
L_ee1a0:
if (v150 == 0) goto L_ee1e8
L_ee1e8:
L_ee224:
Object v3ccc = v39c4.append(v368.h0)
if (v3ccc == 0) goto L_ee278
L_ee278:
L_ee2b4:
Object v3d54 = v39c4.toString()
if (v368.l0 == 0) goto L_ee8f4
L_ee33c:
v368.l0.c(v3d54)
L_ee3a8:
Object v3e40 = new x1
if (v3e40 == 0) goto L_ee8f4
L_ee414:
v3e40.<init>()
L_ee480:
Object v3f2c = v368.y(2131820544)
if (v3d54 == 0) goto L_ee4d8
L_ee4d8:
L_ee514:
Object v3fb8 = v3e40.append(v3f2c)
if (v3fb8 == 0) goto L_ee564
L_ee564:
L_ee5a0:
L_ee60c:
Object v40b0 = v3e40.append(v368.B0)
if (v40b0 == 0) goto L_ee65c
L_ee65c:
L_ee698:
Object v4148 = v368.y(2131820579)
if (v3f2c == 0) goto L_ee6f4
L_ee6f4:
L_ee730:
Object v41d4 = v3e40.append(v4148)
if (v41d4 == 0) goto L_ee780
L_ee780:
L_ee7bc:
Object v425c = v3e40.toString()
L_ee840:
lf0.G(v368, v425c)
L_ee8bc:
v368.O0()
goto L_eb12c
L_ee8f4:
throw new NullPointerException()
L_ee90c:
return
L_ee940:
L_ee944:
throw new NullPointerException()
goto L_ee90c

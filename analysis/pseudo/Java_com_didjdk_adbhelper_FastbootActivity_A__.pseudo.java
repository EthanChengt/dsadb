// Java_com_didjdk_adbhelper_FastbootActivity_A__  1042 insns, 190 blocks, 1 个异常处理块
if (this.P == 0) goto L_b4fb8
L_b42d4:
Object v13c = this.P.getText()
if (v13c == 0) goto L_b4fb8
L_b435c:
Object v1c4 = v13c.toString()
L_b43e0:
if (v1c4 == 0) goto L_b4fb8
L_b4458:
Object v2c0 = v1c4.trim()
if (v2c0 == 0) goto L_b4fb8
L_b44cc:
boolean v334 = v2c0.isEmpty()
L_b4548:
Object v3b0 = v1c4.trim()
String v3f8 = "su"
if (v3b0 == 0) goto L_b4fb8
L_b45ec:
boolean v458 = v3b0.equals(v3f8)
L_b4668:
this.C()
L_b469c:
L_b46d8:
if (x23 == 0) goto L_b4720
L_b4720:
if (x24 == 0) goto L_b4738
L_b4738:
L_b475c:
Object v5bc = new x1
if (v5bc == 0) goto L_b4fb8
L_b47c8:
v5bc.<init>()
L_b4834:
Object v6a0 = v5bc.append(x21)
if (v6a0 == 0) goto L_b4884
L_b4884:
if (x25 == 0) goto L_b489c
L_b489c:
String v704 = "
"
L_b48f4:
Object v760 = v5bc.append(v704)
if (v760 == 0) goto L_b4944
L_b4944:
L_b4980:
Object v7e8 = v5bc.toString()
L_b4a04:
Object v874 = x20.z(v7e8)
if (v7e8 == 0) goto L_b4a58
L_b4a58:
if (x20.N == 0) goto L_b4fb8
L_b4a98:
x20.N.append(v874)
L_b4b08:
if (x20.Q == 0) goto L_b4fb8
L_b4b8c:
boolean v9f8 = x20.Q.add(x21)
L_b4bfc:
if (x20.Q == 0) goto L_b4fb8
L_b4c80:
int vae8 = x20.Q.size()
L_b4cec:
String vbac = <jstring>
if (x20.P == 0) goto L_b4fb8
L_b4da0:
goto L_b4e44
L_b4dbc:
if (v1c4 == 0) goto L_b4dd4
L_b4dd4:
L_b4de0:
String vc3c = <jstring>
L_b4e2c:
L_b4e44:
goto L_b4fd0
L_b4e5c:
L_b4e98:
Object vd00 = v1c4.trim()
if (v3f8 == 0) goto L_b4ef8
L_b4ef8:
String vd60 = ".*;"
if (vd00 == 0) goto L_b4fb8
L_b4f54:
boolean vdc0 = vd00.matches(vd60)
goto L_b4de0
L_b4fb8:
throw new NullPointerException()
L_b4fd0:
return
L_b5000:
L_b5004:
L_b5040:
L_b50c0:
Object vf2c = l90.e(x21)
if (x22 == 0) goto L_b5110
L_b5110:
L_b514c:
L_b51b8:
l90.g(vf2c, x20.U, x20.R)
goto L_b469c

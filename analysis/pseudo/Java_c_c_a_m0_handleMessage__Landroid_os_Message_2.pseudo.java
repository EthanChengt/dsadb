// Java_c_c_a_m0_handleMessage__Landroid_os_Message_2  4790 insns, 896 blocks, 1 个异常处理块
L_2ce98:
if (this.a == 0) goto L_317fc
L_2cf08:
if (? == 0) goto L_317fc
L_2cf78:
L_2cfe0:
?.obj = (java.lang.String) ?.obj
if (this.a.S == 0) goto L_317fc
L_2d050:
Object v2f0 = this.a.S.append(?.obj)
if (v2f0 == 0) goto L_2d0a0
L_2d0a0:
L_2d0dc:
String v3bc = "# "
String v3d8 = "$ "
String v3f4 = "root"
String v410 = "0|"
String v42c = <jstring>
L_2d1f0:
if (?.obj == 0) goto L_2d238
L_2d238:
if (this.a.S == 0) goto L_314f0
L_2d278:
Object v514 = this.a.S.toString()
L_2d2fc:
if (v514 == 0) goto L_314f0
L_2d36c:
boolean v60c = v514.contains(this.a.q)
L_2d3e8:
if (this.a.L == 0) goto L_2d4d4
if (this.a.q == 0) goto L_2d448
L_2d448:
String v6e4 = "刷入完成 (100%)"
L_2d4a0:
this.a.L.setText(v6e4)
L_2d4d4:
L_2d510:
this.a.w = 0
L_2d57c:
if (this.a.L == 0) goto L_2d5c4
L_2d5c4:
if (this.a.S == 0) goto L_314f0
L_2d604:
Object v8a0 = this.a.S.toString()
L_2d688:
if (x26 == 0) goto L_2d6d0
L_2d6d0:
if (v8a0 == 0) goto L_314f0
L_2d710:
Object v9b0 = v8a0.split(this.a.q)
L_2d798:
if (this.a.q == 0) goto L_2d7e0
L_2d7e0:
if (v9b0 == 0) goto L_314f0
GetObjectArrayElement(v9b0, 0)
if (this.a.N == 0) goto L_314f0
L_2d858:
this.a.N.append(env)
GetObjectArrayElement(v9b0, 1)
GetObjectArrayElement(v9b0, 1)
L_2d95c:
int vbf8 = env.length()
L_2d9d0:
Object vc88 = env.substring()
if (vc88 == 0) goto L_314f0
L_2da74:
Object vd14 = vc88.replace(v410, v42c)
if (vd14 == 0) goto L_314f0
L_2db00:
boolean vda0 = vd14.contains(v3f4)
if (v3bc == 0) goto L_2db58
L_2db58:
L_2db70:
L_2dbac:
L_2dc2c:
Object ved0 = this.a.z(x21)
if (x21 == 0) goto L_303cc
if (this.a.N != 0) goto L_303d0
goto L_314f0
L_2dc88:
L_2dcc0:
if (?.obj == 0) goto L_2dd08
L_2dd08:
if (this.a.S == 0) goto L_317fc
L_2dd48:
Object vfe4 = this.a.S.toString()
L_2ddcc:
if (vfe4 == 0) goto L_317fc
L_2de3c:
boolean v10dc = vfe4.contains(this.a.r)
L_2deb8:
if (this.a.S == 0) goto L_314f0
L_2df3c:
Object v11d8 = this.a.S.toString()
if (v11d8 == 0) goto L_2df88
L_2df88:
L_2dfc4:
if (this.a.r == 0) goto L_2e020
L_2e020:
String v12bc = "已连接"
if (this.a.A == 0) goto L_314f0
L_2e07c:
this.a.A.setText(v12bc)
L_2e0ec:
if (this.a.S == 0) goto L_314f0
L_2e170:
Object v140c = this.a.S.toString()
if (v12bc == 0) goto L_2e1d0
L_2e1d0:
String v146c = "
"
if (v140c == 0) goto L_314f0
L_2e22c:
Object v14cc = v140c.split(v146c)
if (v14cc == 0) goto L_314f0
int v1518 = v14cc.length
if (v1518 < 1) goto L_2ed28
L_2e2cc:
GetObjectArrayElement(v14cc)
if (x28 == 0) goto L_2e318
L_2e318:
L_2e354:
L_2e3c8:
if (? == 0) goto L_2e41c
L_2e41c:
String v16b8 = "fastboot"
L_2e47c:
boolean v1720 = env.contains(v16b8)
L_2e4fc:
this.a.s = 1
L_2e568:
if (? == 0) goto L_2e5b4
L_2e5b4:
if (this.a.c0 == 0) goto L_314f0
L_2e5f4:
boolean v1898 = this.a.c0.sendEmptyMessage(2)
L_2e668:
L_2e6e8:
Object v198c = env.replace(v16b8, v42c)
if (v198c != 0) goto L_2ebfc
goto L_314f0
L_2e740:
if (? == 0) goto L_2e75c
L_2e75c:
String v19f8 = "serialno:"
L_2e7bc:
boolean v1a60 = env.contains(v19f8)
L_2e83c:
this.a.s = 1
if (v19f8 == 0) goto L_2e888
L_2e888:
String v1b24 = ":"
L_2e8e0:
Object v1b84 = env.split(v1b24)
if (? == 0) goto L_2e938
L_2e938:
if (v1b84 == 0) goto L_314f0
int v1bd8 = v1b84.length
if (v1bd8 >= 2) goto L_2ea9c
L_2e9b4:
if (v1b24 == 0) goto L_2ea14
L_2ea14:
String v1cb0 = "无法获取序列号"
if (this.a.z == 0) goto L_314f0
L_2ea70:
goto L_2ecd8
L_2ea8c:
goto L_2ecf8
L_2ea9c:
L_2ead4:
L_2eb54:
Object v1df8 = env.split(v1b24)
if (v1df8 == 0) goto L_314f0
GetObjectArrayElement(v1df8, 1)
L_2ebfc:
L_2ec38:
Object v1ed4 = x27.trim()
if (this.a.z == 0) goto L_314f0
L_2ecc4:
L_2ecd8:
this.a.z.setText()
L_2ecf8:
if (99024896 < v1518) goto L_2e2cc
L_2ed28:
L_2ed64:
if (this.a.S == 0) goto L_314f0
L_2ede8:
int v2084 = this.a.S.length()
L_2ee58:
Object v20fc = this.a.S.delete()
if (v20fc == 0) goto L_2eeac
L_2eeac:
L_2eee8:
if (this.a.S == 0) goto L_317fc
L_2ef6c:
Object v2208 = this.a.S.toString()
L_2eff0:
if (x26 == 0) goto L_2f038
L_2f038:
if (v2208 == 0) goto L_317fc
L_2f078:
boolean v2318 = v2208.contains(this.a.q)
if (bit#0(x10)) goto L_31814
if (bit#0(x8)) goto L_31814
L_2f108:
if (this.a.S == 0) goto L_317fc
L_2f18c:
Object v2428 = this.a.S.toString()
L_2f210:
if (this.a.q == 0) goto L_2f258
L_2f258:
if (v2428 == 0) goto L_317fc
L_2f298:
Object v2538 = v2428.split(this.a.q)
if (v2538 == 0) goto L_317fc
GetObjectArrayElement(v2538, 1)
if (this.a.q == 0) goto L_2f334
L_2f334:
GetObjectArrayElement(v2538, 1)
L_2f3bc:
int v2658 = env.length()
L_2f430:
Object v26e8 = env.substring()
if (v26e8 == 0) goto L_317fc
L_2f4d4:
Object v2774 = v26e8.replace(v410, v42c)
if (v2774 == 0) goto L_317fc
L_2f560:
boolean v2800 = v2774.contains(v3f4)
if (v3bc == 0) goto L_2f5b8
L_2f5b8:
L_2f5d0:
L_2f60c:
L_2f644:
L_2f680:
if (x26 == 0) goto L_2f6c8
L_2f6c8:
if (this.a.S == 0) goto L_317fc
L_2f708:
int v29a4 = this.a.S.length()
L_2f778:
Object v2a1c = this.a.S.delete()
if (bit#0(x10)) goto L_31814
if (bit#0(x8)) goto L_31814
goto L_31814
L_2f7f0:
L_2f82c:
if (this.a.S == 0) goto L_314f0
L_2f8b0:
Object v2b4c = this.a.S.toString()
if (v3bc == 0) goto L_2f910
L_2f910:
String v2bac = "waiting for tcp:localhost"
if (v2b4c == 0) goto L_314f0
L_2f96c:
boolean v2c0c = v2b4c.contains(v2bac)
L_2f9ac:
L_2f9e4:
Object v2c78 = new x1
if (v2c78 == 0) goto L_314f0
L_2fa50:
v2c78.<init>(this.a)
if (v3d8 == 0) goto L_2fa9c
L_2fa9c:
L_2fad8:
Object v2d88 = le0.inflate(this.a, 2131492864)
if (x21 == 0) goto L_2fb38
L_2fb38:
if (v2d88 == 0) goto L_314f0
L_2fb78:
Object v2e24 = v2d88.findViewById(2131296423)
L_2fbe0:
v2e24 = (android.widget.TextView) v2e24
if (v3f4 == 0) goto L_2fc28
L_2fc28:
String v2ec4 = "设备连接异常，请退出软件再试"
if (v2e24 == 0) goto L_314f0
L_2fc84:
v2e24.setText(v2ec4)
L_2fcf4:
v2c78.setView(v2d88)
L_2fd64:
v2c78.setDuration(1)
L_2fdd8:
x24.x2()
goto L_30414
L_2fe0c:
L_2fe48:
if (this.a.S == 0) goto L_314f0
L_2fecc:
Object v3168 = this.a.S.toString()
if (v2bac == 0) goto L_2ff2c
L_2ff2c:
String v31c8 = "not support TCP fastboot"
if (v3168 == 0) goto L_314f0
L_2ff88:
boolean v3228 = v3168.contains(v31c8)
L_30004:
L_30084:
if (v31c8 == 0) goto L_300cc
L_300cc:
if (this.a.S == 0) goto L_314f0
L_3010c:
Object v33a8 = this.a.S.toString()
if (this.a.N == 0) goto L_314f0
L_30194:
this.a.N.append(v33a8)
L_30204:
L_30278:
L_302f8:
if (v33a8 == 0) goto L_30340
L_30340:
if (this.a.S == 0) goto L_314f0
L_30380:
Object v361c = this.a.S.toString()
L_303cc:
if (x24 == 0) goto L_314f0
L_303d0:
L_3040c:
goto L_2fdd8
L_30414:
L_30450:
if (x24 == 0) goto L_30498
L_30498:
if (this.a.S == 0) goto L_314f0
L_304d8:
int v3774 = this.a.S.length()
L_30548:
Object v37ec = this.a.S.delete()
if (v37ec == 0) goto L_3059c
L_3059c:
L_305d8:
Object v3880 = this.a.findViewById(2131296256)
L_30650:
v3880 = (androidx.core.widget.NestedScrollView) v3880
if (x23 == 0) goto L_30698
L_30698:
L_306bc:
Object v3950 = new x1
if (v3950 == 0) goto L_314f0
L_30728:
v3950.<init>(this.a, v3880)
if (v3880 == 0) goto L_314f0
L_3079c:
boolean v3a3c = v3880.post(v3950)
goto L_31814
L_307cc:
L_30808:
this.a.t = 1
String v3ae8 = "#"
if (x21 == 0) goto L_317fc
L_308a8:
boolean v3b48 = x21.contains(v3ae8)
L_30924:
this.a.v = 1
if (v3ae8 == 0) goto L_3096c
L_3096c:
String v3c08 = "已获取root权限"
L_309c4:
lb0.H(this.a, v3c08)
L_30a34:
if (v3c08 == 0) goto L_30a7c
L_30a7c:
if (v3d8 == 0) goto L_30a94
L_30a94:
String v3d30 = "alias fastboot="
L_30aec:
Object v3d8c = lb8.e(v3d30)
if (v3d30 == 0) goto L_30b3c
L_30b3c:
L_30b78:
Object v3e14 = this.a.getFilesDir()
if (v3f4 == 0) goto L_30bc4
L_30bc4:
if (v3e14 == 0) goto L_314f0
L_30c04:
Object v3ea0 = v3e14.getPath()
if (v3d8c == 0) goto L_314f0
L_30c8c:
Object v3f2c = v3d8c.append(v3ea0)
if (v3f2c == 0) goto L_30cdc
L_30cdc:
if (v3ea0 == 0) goto L_30cf4
L_30cf4:
String v3f90 = "/fastboot"
L_30d4c:
Object v3fec = v3d8c.append(v3f90)
if (v3fec == 0) goto L_30d9c
L_30d9c:
L_30dd8:
Object v4074 = v3d8c.toString()
if (this.a.R == 0) goto L_314f0
L_30e60:
goto L_31644
L_30e68:
L_30ea4:
boolean v4144 = lb0.J(this.a)
if (v3d8 == 0) goto L_30ef4
L_30ef4:
String v4190 = "未获取root权限"
L_30f54:
if (v3ae8 == 0) goto L_30f9c
L_30f9c:
if (v3f4 == 0) goto L_30fb4
L_30fb4:
String v4250 = "alias fastboot='"
L_3100c:
Object v42ac = lb8.e(v4250)
if (v4250 == 0) goto L_3105c
L_3105c:
L_31098:
Object v4334 = this.a.getFilesDir()
if (v410 == 0) goto L_310e4
L_310e4:
if (v4334 == 0) goto L_317fc
L_31124:
Object v43c0 = v4334.getPath()
if (v42ac == 0) goto L_317fc
L_311ac:
Object v444c = v42ac.append(v43c0)
if (v444c == 0) goto L_311fc
L_311fc:
if (v43c0 == 0) goto L_31214
L_31214:
String v44b0 = "/fastboot -s tcp:localhost:5007'"
L_3126c:
Object v450c = v42ac.append(v44b0)
if (v450c == 0) goto L_312bc
L_312bc:
L_312f8:
Object v4594 = v42ac.toString()
if (this.a.R == 0) goto L_314f0
L_31380:
this.a.R.c(v4594)
L_313f0:
L_31464:
lb0.H(this.a, v4190)
L_314d4:
this.a.u = 0
goto L_3165c
L_314f0:
throw new NullPointerException()
goto L_31814
L_3150c:
L_31548:
lb0.H(this.a, v4190)
L_315b8:
if (v3ae8 == 0) goto L_31600
L_31600:
if (this.a.B == 0) goto L_317fc
L_31640:
L_31644:
x25.x2()
L_3165c:
L_31674:
L_316b0:
if (x25 == 0) goto L_316f8
L_316f8:
L_31734:
Object v49d8 = this.a.z(x21)
if (this.a.N == 0) goto L_317fc
L_317c4:
this.a.N.append(v49d8)
goto L_2f644
L_317fc:
throw new NullPointerException()
L_31814:
return 0
L_3184c:

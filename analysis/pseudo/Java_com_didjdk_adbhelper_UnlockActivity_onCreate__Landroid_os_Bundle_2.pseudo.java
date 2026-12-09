// Java_com_didjdk_adbhelper_UnlockActivity_onCreate__Landroid_os_Bundle_2  2128 insns, 398 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l70)
L_11c8d8:
this.setContentView(2131492864)
L_11c950:
Object v200 = this.r()
if (? == 0) goto L_11c99c
L_11c99c:
if (v200 == 0) goto L_11ca14
L_11c9dc:
v200.m()
L_11ca14:
L_11ca50:
Object v310 = this.findViewById(2131296480)
if (v200 == 0) goto L_11caac
L_11caac:
L_11cae8:
this.v = v310
L_11cb54:
Object v40c = this.findViewById(2131296265)
if (v310 == 0) goto L_11cba8
L_11cba8:
L_11cbe4:
this.w = v40c
L_11cc50:
Object v508 = this.findViewById(2131296264)
if (v40c == 0) goto L_11cca4
L_11cca4:
L_11cce0:
this.x = v508
L_11cd4c:
boolean v600 = l88.J(this)
L_11cdc8:
if (v508 == 0) goto L_11ce10
L_11ce10:
if (this.v == 0) goto L_11e854
L_11ce50:
this.v.setVisibility()
L_11cec0:
if (this.x == 0) goto L_11e854
L_11cf44:
this.x.setVisibility()
L_11cfb4:
if (this.w == 0) goto L_11e854
L_11d038:
this.w.setVisibility(8)
L_11d074:
L_11d0b0:
Object v968 = this.findViewById(2131296796)
L_11d124:
v968 = (android.widget.TextView) v968
L_11d190:
this.u = v968
L_11d1fc:
Object vab0 = this.findViewById(2131296256)
if (v968 == 0) goto L_11d24c
L_11d24c:
if (x21 == 0) goto L_11d264
L_11d264:
L_11d288:
Object vb30 = new x1
if (vb30 == 0) goto L_11e854
L_11d2f4:
vb30.<init>(this)
if (vab0 == 0) goto L_11e854
L_11d368:
vab0.setOnClickListener(vb30)
L_11d3d8:
Object vc90 = this.findViewById(2131296800)
L_11d460:
Object vd08 = new x1
if (vd08 == 0) goto L_11e854
L_11d4cc:
vd08.<init>(this)
if (vc90 == 0) goto L_11e854
L_11d540:
vc90.setOnClickListener(vd08)
L_11d5b0:
Object ve68 = this.findViewById(2131296257)
L_11d638:
Object vee0 = new x1
if (vee0 == 0) goto L_11e854
L_11d6a4:
vee0.<init>(this)
if (ve68 == 0) goto L_11e854
L_11d718:
ve68.setOnClickListener(vee0)
L_11d788:
Object v1040 = this.findViewById(2131296258)
L_11d810:
Object v10b8 = new x1
if (v10b8 == 0) goto L_11e854
L_11d87c:
v10b8.<init>(this)
if (v1040 == 0) goto L_11e854
L_11d8f0:
v1040.setOnClickListener(v10b8)
goto L_11e86c
L_11d920:
L_11d958:
if (v508 == 0) goto L_11d9a0
L_11d9a0:
if (this.v == 0) goto L_11e854
L_11d9e0:
this.v.setVisibility(8)
L_11da54:
if (this.x == 0) goto L_11e854
L_11dad8:
this.x.setVisibility(8)
L_11db4c:
if (this.w == 0) goto L_11e854
L_11dbd0:
this.w.setVisibility()
L_11dc40:
Object v14f4 = l98.a(this)
String v153c = "signed_id"
String v1558 = <jstring>
if (v14f4 == 0) goto L_11e854
L_11dd04:
Object v15b8 = v14f4.getString(v153c, v1558)
if (v15b8 == 0) goto L_11e854
L_11dd90:
boolean v1640 = v15b8.isEmpty()
L_11ddcc:
L_11de04:
Object v16ac = new x1
if (x22 == 0) goto L_11de48
L_11de48:
L_11de6c:
Object v1714 = new x1
if (v1714 == 0) goto L_11e854
L_11ded8:
v1714.<init>(this)
if (v16ac == 0) goto L_11e854
L_11df4c:
v16ac.<init>(v1714)
L_11dfbc:
v16ac.start()
goto L_11d074
L_11dff0:
L_11e028:
Object v18d0 = new x1
if (v18d0 == 0) goto L_11e854
L_11e094:
v18d0.<init>(this)
L_11e104:
if (v153c == 0) goto L_11e14c
L_11e14c:
if (v18d0.b == 0) goto L_11e854
L_11e18c:
v18d0.b.setVisibility()
L_11e1fc:
if (v1558 == 0) goto L_11e258
L_11e258:
String v1b08 = "由于升级了验证方式，旧版本的激活码无法在新版本使用，请输入原来购买激活码的支付单号来解锁高级版。"
if (v18d0.b == 0) goto L_11e854
L_11e2b4:
v18d0.b.setText(v1b08)
String v1bac = "确定"
L_11e354:
v18d0.c(v1bac)
if (v1bac == 0) goto L_11e3a0
L_11e3a0:
L_11e3c4:
Object v1c6c = new x1
if (v1c6c == 0) goto L_11e854
L_11e430:
v1c6c.<init>(this, v18d0)
L_11e4a0:
if (v1b08 == 0) goto L_11e4e8
L_11e4e8:
if (v18d0.g == 0) goto L_11e854
L_11e528:
v18d0.g.setVisibility()
L_11e598:
String v1e8c = "不再提示"
if (v18d0.g == 0) goto L_11e854
L_11e638:
v18d0.g.setText(v1e8c)
L_11e6a8:
if (v18d0.g == 0) goto L_11e854
L_11e72c:
v18d0.g.setOnClickListener(v1c6c)
L_11e79c:
if (v18d0.a == 0) goto L_11e854
L_11e820:
v18d0.a.show()
goto L_11ddcc
L_11e854:
throw new NullPointerException()
L_11e86c:
return
L_11e8a0:

// Java_com_didjdk_adbhelper_RemoteActivity_onCreate__Landroid_os_Bundle_2  3489 insns, 686 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l60)
L_1114d8:
Object v1a4 = this.getIntent()
String v1d8 = "ADB"
if (v1a4 == 0) goto L_114980
L_111568:
Object v238 = v1a4.getStringExtra(v1d8)
if (v1d8 == 0) goto L_1115b8
L_1115b8:
L_1115f4:
this.q = v238
if (v238 == 0) goto L_11163c
L_11163c:
String v308 = "SERVER_DIR"
L_111694:
Object v364 = v1a4.getStringExtra(v308)
if (v308 == 0) goto L_1116e4
L_1116e4:
L_111720:
this.r = v364
if (v364 == 0) goto L_111768
L_111768:
String v434 = "COMPATIBLE_MODE"
L_1117c0:
boolean v494 = v1a4.getBooleanExtra(v434)
L_111838:
this.A = v494
if (v434 == 0) goto L_111880
L_111880:
String v54c = "API"
L_1118d8:
int v5b0 = v1a4.getIntExtra(v54c, 21)
L_111954:
this.B = v5b0
if (v54c == 0) goto L_11199c
L_11199c:
String v668 = "maxSize"
L_1119f4:
int v6c8 = v1a4.getIntExtra(v668)
L_111a6c:
this.s = v6c8
if (v668 == 0) goto L_111ab4
L_111ab4:
String v780 = "bitRate"
L_111b0c:
Object v7dc = v1a4.getStringExtra(v780)
if (v780 == 0) goto L_111b5c
L_111b5c:
L_111b98:
this.u = v7dc
if (v7dc == 0) goto L_111be0
L_111be0:
String v8ac = "keepAspectRatio"
L_111c38:
boolean v910 = v1a4.getBooleanExtra(v8ac)
L_111cb4:
this.v = v910
if (v8ac == 0) goto L_111cfc
L_111cfc:
String v9c8 = "navigation"
L_111d54:
int va28 = v1a4.getIntExtra(v9c8)
L_111dcc:
this.t = va28
if (v9c8 == 0) goto L_111e14
L_111e14:
String vae0 = "turnScreenOff"
L_111e6c:
boolean vb40 = v1a4.getBooleanExtra(vae0)
L_111ee4:
this.x = vb40
if (vae0 == 0) goto L_111f2c
L_111f2c:
String vbf8 = "renderAll"
L_111f84:
boolean vc58 = v1a4.getBooleanExtra(vbf8)
L_111ffc:
this.y = vc58
if (vbf8 == 0) goto L_112044
L_112044:
String vd10 = "stayAwake"
L_11209c:
boolean vd70 = v1a4.getBooleanExtra(vd10)
L_112114:
this.z = vd70
L_112180:
Object ve4c = this.getIntent()
if (vd10 == 0) goto L_1121e0
L_1121e0:
String veac = "fullScreen"
if (ve4c == 0) goto L_114980
L_11223c:
boolean vf10 = ve4c.getBooleanExtra(veac)
L_1122b4:
this.w = vf10
if (? == 0) goto L_1123c8
L_112324:
boolean vff4 = ?.getBoolean(veac)
L_112398:
this.w = vff4
L_1123c8:
L_112404:
L_112478:
Object v1144 = this.getWindow()
if (? == 0) goto L_1124c4
L_1124c4:
if (v1144 == 0) goto L_1147bc
L_112504:
Object v11d0 = v1144.getDecorView()
if (v11d0 == 0) goto L_1147bc
L_11258c:
v11d0.setSystemUiVisibility(5894)
L_1125c4:
L_112600:
this.setContentView(2131492864)
L_112678:
Object v1354 = this.findViewById(2131296587)
if (x21 == 0) goto L_1126d4
L_1126d4:
L_1126f8:
v1354 = (android.widget.ImageView) v1354
L_112764:
this.U = v1354
L_1127d0:
Object v14a4 = this.findViewById(2131296640)
if (v1354 == 0) goto L_112824
L_112824:
L_112848:
v14a4 = (android.view.SurfaceView) v14a4
L_1128b4:
this.Q = v14a4
if (v14a4 == 0) goto L_114980
L_112924:
Object v15f0 = v14a4.getHolder()
L_1129a4:
Object v1668 = new x1
if (v1668 == 0) goto L_114980
L_112a10:
v1668.<init>(this)
if (v15f0 == 0) goto L_114980
L_112a84:
v15f0.addCallback(v1668)
L_112af4:
L_112b74:
if (this.U == 0) goto L_114980
L_112bec:
this.U.setVisibility(env->)
L_112c60:
L_112ce0:
if (this.Q == 0) goto L_114980
L_112d5c:
this.Q.setVisibility(this.A)
L_112dcc:
Object v1aa0 = this.findViewById(2131296578)
L_112e40:
v1aa0 = (android.widget.TextView) v1aa0
L_112eac:
this.S = v1aa0
L_112f18:
Object v1bec = this.findViewById(2131296563)
if (v1aa0 == 0) goto L_112f6c
L_112f6c:
L_112f90:
v1bec = (android.widget.ProgressBar) v1bec
L_112ffc:
this.T = v1bec
L_113068:
Object v1d38 = this.findViewById(2131296256)
if (v1bec == 0) goto L_1130b8
L_1130b8:
L_1130dc:
v1d38 = (com.didjdk.adbhelper.view.ControlView) v1d38
L_113148:
this.R = v1d38
L_1131b4:
Object v1e88 = this.findViewById(2131296575)
if (v1d38 == 0) goto L_113208
L_113208:
L_11322c:
v1e88 = (androidx.constraintlayout.widget.ConstraintLayout) v1e88
L_113298:
Object v1f6c = this.findViewById(2131296381)
L_11330c:
v1f6c = (android.widget.ImageView) v1f6c
L_113360:
Object v2024 = new x1
if (v2024 == 0) goto L_114980
L_1133cc:
v2024.<init>(v1e88)
if (v1f6c == 0) goto L_114980
L_113440:
v1f6c.setOnClickListener(v2024)
L_1134b0:
Object v2184 = this.findViewById(2131296392)
if (v1e88 == 0) goto L_113504
L_113504:
L_113528:
v2184 = (android.widget.ImageView) v2184
L_113590:
Object v2254 = new x1
if (v2254 == 0) goto L_114980
L_1135fc:
v2254.<init>(this)
if (v2184 == 0) goto L_114980
L_113670:
v2184.setOnClickListener(v2254)
L_1136e0:
Object v23b4 = this.findViewById(2131296391)
L_113754:
v23b4 = (android.widget.ImageView) v23b4
L_1137bc:
Object v2480 = new x1
if (v2480 == 0) goto L_114980
L_113828:
v2480.<init>(this)
if (v23b4 == 0) goto L_114980
L_11389c:
v23b4.setOnClickListener(v2480)
L_11390c:
Object v25e0 = this.findViewById(2131296390)
L_113980:
v25e0 = (android.widget.ImageView) v25e0
L_1139e8:
Object v26ac = new x1
if (v26ac == 0) goto L_114980
L_113a54:
v26ac.<init>(this)
if (v25e0 == 0) goto L_114980
L_113ac8:
v25e0.setOnClickListener(v26ac)
L_113b38:
Object v280c = this.findViewById(2131296389)
L_113bac:
v280c = (android.widget.ImageView) v280c
L_113c14:
Object v28d8 = new x1
if (v28d8 == 0) goto L_114980
L_113c80:
v28d8.<init>(this)
if (v280c == 0) goto L_114980
L_113cf4:
v280c.setOnClickListener(v28d8)
L_113d64:
Object v2a38 = this.findViewById(2131296576)
L_113df0:
Object v2ac4 = this.findViewById(2131296526)
L_113e64:
v2ac4 = (android.widget.ImageView) v2ac4
L_113ecc:
Object v2b90 = new x1
if (v2b90 == 0) goto L_114980
L_113f38:
v2b90.<init>(this)
if (v2ac4 == 0) goto L_114980
L_113fac:
v2ac4.setOnClickListener(v2b90)
L_11401c:
Object v2cf0 = this.findViewById(2131296524)
L_114090:
v2cf0 = (android.widget.ImageView) v2cf0
L_1140f8:
Object v2dbc = new x1
if (v2dbc == 0) goto L_114980
L_114164:
v2dbc.<init>(this)
if (v2cf0 == 0) goto L_114980
L_1141d8:
v2cf0.setOnClickListener(v2dbc)
L_114248:
Object v2f1c = this.findViewById(2131296523)
L_1142bc:
v2f1c = (android.widget.ImageView) v2f1c
L_114324:
Object v2fe8 = new x1
if (v2fe8 == 0) goto L_114980
L_114390:
v2fe8.<init>(this)
if (v2f1c == 0) goto L_114980
L_114404:
v2f1c.setOnClickListener(v2fe8)
L_114474:
Object v3148 = this.findViewById(2131296525)
L_1144e8:
v3148 = (android.widget.ImageView) v3148
L_114550:
Object v3214 = new x1
if (v3214 == 0) goto L_114980
L_1145bc:
v3214.<init>(this)
if (v3148 == 0) goto L_114980
L_114630:
v3148.setOnClickListener(v3214)
L_1146a0:
Object v3374 = this.findViewById(2131296284)
L_11472c:
if (this.t == 0) goto L_1147d8
if (this.t == 1) goto L_114898
if (this.t != 2) goto L_114998
if (v3374 == 0) goto L_114980
L_1147b0:
goto L_11481c
L_1147bc:
throw new NullPointerException()
goto L_114998
L_1147d8:
if (v3374 == 0) goto L_114980
L_114818:
L_11481c:
v3374.setVisibility()
if (v2a38 == 0) goto L_114980
L_11488c:
goto L_114954
L_114898:
if (v3374 == 0) goto L_114980
L_1148d8:
v3374.setVisibility(8)
if (v2a38 == 0) goto L_114980
L_114950:
L_114954:
v2a38.setVisibility()
goto L_114998
L_114980:
throw new NullPointerException()
L_114998:
return
L_1149c8:

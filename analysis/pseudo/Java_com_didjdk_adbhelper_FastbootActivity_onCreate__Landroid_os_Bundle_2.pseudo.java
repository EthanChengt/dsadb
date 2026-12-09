// Java_com_didjdk_adbhelper_FastbootActivity_onCreate__Landroid_os_Bundle_2  5309 insns, 1035 blocks, 3 个异常处理块
L_c2b30:
CallNonvirtualVoidMethodA(this, l80)
L_c2ba4:
this.setContentView(2131492864)
L_c2c1c:
Object v31c = this.findViewById(2131296651)
if (? == 0) goto L_c2c78
L_c2c78:
L_c2c9c:
v31c = (androidx.appcompat.widget.Toolbar) v31c
L_c2d08:
this.w(v31c)
L_c2d78:
Object v468 = this.r()
if (v31c == 0) goto L_c2dc4
L_c2dc4:
if (v468 == 0) goto L_c2e3c
L_c2e04:
v468.m()
L_c2e3c:
L_c2e78:
Object v570 = this.findViewById(2131296697)
if (v468 == 0) goto L_c2ecc
L_c2ecc:
L_c2ef0:
v570 = (android.widget.TextView) v570
L_c2f5c:
this.B = v570
L_c2fc8:
Object v6c0 = this.findViewById(2131296389)
if (v570 == 0) goto L_c301c
L_c301c:
L_c3058:
this.x = v6c0
if (v6c0 == 0) goto L_c7ad8
L_c30c8:
v6c0.setVisibility()
L_c3138:
Object v830 = this.findViewById(2131296381)
L_c31c4:
this.y = v830
if (v830 == 0) goto L_c7ad8
L_c3234:
v830.setVisibility(4)
L_c32a8:
Object v9a0 = this.findViewById(2131296260)
L_c331c:
v9a0 = (android.widget.TextView) v9a0
L_c3388:
this.z = v9a0
L_c33f4:
Object vaec = this.findViewById(2131296261)
if (v9a0 == 0) goto L_c3448
L_c3448:
L_c346c:
vaec = (android.widget.TextView) vaec
L_c34d8:
this.A = vaec
L_c3544:
Object vc3c = this.findViewById(2131296262)
if (vaec == 0) goto L_c3598
L_c3598:
L_c35bc:
vc3c = (android.widget.ImageView) vc3c
L_c3628:
this.C = vc3c
L_c367c:
Object vd64 = new x1
if (vd64 == 0) goto L_c7ad8
L_c36e8:
vd64.<init>(this)
if (vc3c == 0) goto L_c7ad8
L_c375c:
vc3c.setOnClickListener(vd64)
L_c37cc:
Object vec4 = this.findViewById(2131296263)
L_c3840:
vec4 = (android.widget.ImageView) vec4
L_c38ac:
this.D = vec4
L_c3914:
Object vffc = new x1
if (vffc == 0) goto L_c7ad8
L_c3980:
vffc.<init>(this)
if (vec4 == 0) goto L_c7ad8
L_c39f4:
vec4.setOnClickListener(vffc)
L_c3a64:
Object v115c = this.findViewById(2131296345)
L_c3ad8:
v115c = (android.widget.TextView) v115c
L_c3b44:
this.E = v115c
L_c3bb0:
Object v12a8 = this.findViewById(2131296559)
if (v115c == 0) goto L_c3c04
L_c3c04:
L_c3c28:
v12a8 = (android.widget.Button) v12a8
L_c3c94:
this.H = v12a8
L_c3cfc:
Object v13e4 = new x1
if (v13e4 == 0) goto L_c7ad8
L_c3d68:
v13e4.<init>(this)
if (v12a8 == 0) goto L_c7ad8
L_c3ddc:
v12a8.setOnClickListener(v13e4)
L_c3e4c:
Object v1544 = this.findViewById(2131296284)
L_c3ec0:
v1544 = (android.widget.Spinner) v1544
L_c3f2c:
this.G = v1544
L_c3f94:
Object v167c = new x1
if (v167c == 0) goto L_c7ad8
L_c4000:
v167c.<init>(this)
if (v1544 == 0) goto L_c7ad8
L_c4074:
v1544.setOnItemSelectedListener(v167c)
L_c40e4:
Object v17dc = this.findViewById(2131296265)
L_c4158:
v17dc = (android.widget.TextView) v17dc
L_c41c4:
this.F = v17dc
L_c422c:
Object v1914 = new x1
if (v1914 == 0) goto L_c7ad8
L_c4298:
v1914.<init>(this)
if (v17dc == 0) goto L_c7ad8
L_c430c:
v17dc.setOnClickListener(v1914)
L_c437c:
Object v1a74 = this.findViewById(2131296264)
L_c43f0:
v1a74 = (android.widget.Button) v1a74
L_c445c:
this.I = v1a74
L_c44c4:
Object v1bac = new x1
if (v1bac == 0) goto L_c7ad8
L_c4530:
v1bac.<init>(this)
if (v1a74 == 0) goto L_c7ad8
L_c45a4:
v1a74.setOnClickListener(v1bac)
L_c4614:
Object v1d0c = this.findViewById(2131296259)
L_c4688:
v1d0c = (android.widget.TextView) v1d0c
L_c46f4:
this.N = v1d0c
L_c4760:
Object v1e54 = this.findViewById(2131296256)
if (v1d0c == 0) goto L_c47b0
L_c47b0:
L_c47d4:
v1e54 = (android.widget.EditText) v1e54
L_c4840:
this.P = v1e54
L_c48a8:
Object v1f90 = new x1
if (v1f90 == 0) goto L_c7ad8
L_c4914:
v1f90.<init>(this)
if (v1e54 == 0) goto L_c7ad8
L_c4988:
v1e54.setOnKeyListener(v1f90)
L_c49f8:
if (this.P == 0) goto L_c7ad8
L_c4a7c:
boolean v216c = this.P.requestFocus()
L_c4ae8:
Object v21e0 = this.findViewById(2131296258)
L_c4b5c:
v21e0 = (android.widget.Button) v21e0
L_c4bc8:
this.O = v21e0
L_c4c30:
Object v2318 = new x1
if (v2318 == 0) goto L_c7ad8
L_c4c9c:
v2318.<init>(this)
if (v21e0 == 0) goto L_c7ad8
L_c4d10:
v21e0.setOnClickListener(v2318)
L_c4d7c:
Object v2464 = new x1
if (v2464 == 0) goto L_c7ad8
L_c4de8:
v2464.<init>()
String v251c = "android.hardware.usb.action.USB_DEVICE_ATTACHED"
L_c4e84:
v2464.addAction(v251c)
if (v251c == 0) goto L_c4ed0
L_c4ed0:
String v25c0 = "android.hardware.usb.action.USB_DEVICE_DETACHED"
L_c4f28:
v2464.addAction(v25c0)
if (v25c0 == 0) goto L_c4f74
L_c4f74:
String v2664 = "com.didjdk.adbconnect.usb.permission"
L_c4fcc:
v2464.addAction(v2664)
L_c5040:
L_c50ac:
Object v27a0 = this.registerReceiver(this.b0, v2464)
if (v27a0 == 0) goto L_c50fc
L_c50fc:
String v2800 = "usb"
L_c5168:
Object v285c = this.getSystemService(v2800)
if (v2800 == 0) goto L_c51b8
L_c51b8:
L_c51dc:
v285c = (android.hardware.usb.UsbManager) v285c
L_c5248:
this.W = v285c
L_c52b4:
Object v29a4 = this.getIntent()
if (v285c == 0) goto L_c5300
L_c5300:
if (this.b0 == 0) goto L_c5318
L_c5318:
String v2a08 = "device"
if (v29a4 == 0) goto L_c7ad8
L_c5374:
Object v2a68 = v29a4.getParcelableExtra(v2a08)
L_c53e4:
v2a68 = (android.hardware.usb.UsbDevice) v2a68
L_c5450:
boolean v2b44 = this.B(v2a68)
L_c54cc:
this.y(v2a68)
goto L_c5fdc
L_c5510:
L_c554c:
if (v2a68 == 0) goto L_c5594
L_c5594:
if (this.W == 0) goto L_c7ad8
L_c55d4:
Object v2cc4 = this.W.getDeviceList()
if (v2cc4 == 0) goto L_c7ad8
L_c565c:
Object v2d4c = v2cc4.keySet()
if (v2d4c == 0) goto L_c7ad8
L_c56e4:
Object v2dd4 = v2d4c.iterator()
if (v2dd4 == 0) goto L_c7ad8
L_c5744:
L_c5748:
L_c5784:
boolean v2e74 = v2dd4.hasNext()
L_c57fc:
Object v2eec = v2dd4.next()
if (x22 == 0) goto L_c5848
L_c5848:
L_c586c:
v2eec = (java.lang.String) v2eec
L_c58d4:
if (x25 == 0) goto L_c591c
L_c591c:
if (this.W == 0) goto L_c7b28
L_c595c:
Object v304c = this.W.getDeviceList()
if (v304c == 0) goto L_c7b28
L_c59e4:
Object v30d8 = v304c.get(v2eec)
if (v2eec == 0) goto L_c5a34
L_c5a34:
L_c5a58:
v30d8 = (android.hardware.usb.UsbDevice) v30d8
L_c5ac0:
boolean v31b4 = this.B(v30d8)
L_c5b3c:
if (this.W == 0) goto L_c7b28
L_c5bc0:
boolean v32b4 = this.W.hasPermission(v30d8)
L_c5c38:
this.y(v30d8)
goto L_c7af0
L_c5c70:
L_c5ca8:
L_c5d18:
L_c5d98:
Object v3488 = this.getApplicationContext()
if (x23 == 0) goto L_c5de4
L_c5de4:
if (x26 == 0) goto L_c5dfc
L_c5dfc:
L_c5e20:
Object v3508 = new x1
if (v3508 == 0) goto L_c7b28
L_c5e8c:
v3508.<init>(v2664)
L_c5f00:
Object v3600 = l308.getBroadcast(v3488)
if (v3488 == 0) goto L_c5f5c
L_c5f5c:
if (this.W == 0) goto L_c7b28
L_c5f9c:
this.W.requestPermission(v30d8, v3600)
goto L_c7af0
L_c5fd4:
L_c5fdc:
L_c6010:
this.s = 0
L_c607c:
boolean v3770 = l300.J(this)
L_c60f8:
this.u = 0
L_c6164:
this.D()
L_c61d0:
this.d0 = 1
if (x24 == 0) goto L_c6218
L_c6218:
L_c623c:
Object v3924 = new x1
if (v2664 == 0) goto L_c6284
L_c6284:
L_c62a8:
Object v3990 = new x1
if (v3990 == 0) goto L_c7b28
L_c6314:
v3990.<init>(this)
if (v3924 == 0) goto L_c7b28
L_c6388:
v3924.<init>(v3990)
L_c63f8:
v3924.start()
L_c6464:
if (bit#0(x10)) goto L_c7af0
if (bit#0(x8)) goto L_c7af0
String v3bb0 = "android.permission.READ_EXTERNAL_STORAGE"
String v3be0 = "android.permission.WRITE_EXTERNAL_STORAGE"
if (l310 != 0) goto L_c6530
L_c6530:
NewObjectArray(2, l310)
Object[] v3c44 = new Object[]{}
if (v3bb0 == 0) goto L_c659c
L_c659c:
GetObjectArrayElement(env, 0)
L_c6610:
int v3d04 = l2e0.a(this, env)
if (bit#0(x10)) goto L_c7af0
if (bit#0(x8)) goto L_c7af0
GetObjectArrayElement(env, 1)
L_c66ac:
L_c66e8:
int v3ddc = l2e0.a(this, env)
if (bit#0(x10)) goto L_c7af0
if (bit#0(x8)) goto L_c7af0
L_c6778:
l2d8.d(this, env, 1)
goto L_c7af0
L_c67b0:
L_c67ec:
Object v3ee0 = l2d0.a(this)
if (x24 == 0) goto L_c683c
L_c683c:
if (v2664 == 0) goto L_c6858
L_c6858:
String v3f48 = "show_fastboot_dialog"
if (v3ee0 == 0) goto L_c7ad8
L_c68b4:
boolean v3fb0 = v3ee0.getBoolean(v3f48)
L_c6920:
Object v4008 = new x1
if (v4008 == 0) goto L_c7ad8
L_c698c:
v4008.<init>(this)
L_c69fc:
if (v3f48 == 0) goto L_c6a44
L_c6a44:
if (v4008.a == 0) goto L_c7ad8
L_c6a84:
v4008.a.setCancelable()
L_c6af4:
if (v4008.b == 0) goto L_c7ad8
L_c6b78:
v4008.b.setVisibility()
L_c6be8:
if (x22 == 0) goto L_c6c44
L_c6c44:
String v4334 = "您还没有解锁高级功能，只能以root权限运行fastboot命令。"
if (v4008.b == 0) goto L_c7ad8
L_c6ca0:
v4008.b.setText(v4334)
L_c6d24:
if (v4334 == 0) goto L_c6d6c
L_c6d6c:
if (v4008.d == 0) goto L_c7ad8
L_c6dac:
v4008.d.setVisibility()
L_c6e1c:
if (x25 == 0) goto L_c6e78
L_c6e78:
String v4568 = "不再提示"
if (v4008.d == 0) goto L_c7ad8
L_c6ed4:
v4008.d.setText(v4568)
L_c6f44:
if (v4008.d == 0) goto L_c7ad8
L_c6fc8:
v4008.d.setChecked()
L_c7038:
if (v4008.d == 0) goto L_c7ad8
L_c70bc:
v4008.d.setOnClickListener()
L_c7114:
Object v47fc = new x1
if (v47fc == 0) goto L_c7ad8
L_c7180:
v47fc.<init>(this, v4008)
String v48b8 = "取消"
L_c7220:
v4008.d(v48b8, v47fc)
L_c728c:
Object v4974 = new x1
if (v4974 == 0) goto L_c7ad8
L_c72f8:
v4974.<init>(this, v4008)
L_c7368:
if (v48b8 == 0) goto L_c73b0
L_c73b0:
if (v4008.f == 0) goto L_c7ad8
L_c73f0:
v4008.f.setVisibility()
L_c7460:
if (v4568 == 0) goto L_c74bc
L_c74bc:
String v4bac = "解锁"
if (v4008.f == 0) goto L_c7ad8
L_c7518:
v4008.f.setText(v4bac)
L_c7588:
if (v4008.f == 0) goto L_c7ad8
L_c760c:
v4008.f.setOnClickListener(v4974)
L_c7678:
Object v4d60 = new x1
if (v4d60 == 0) goto L_c7ad8
L_c76e4:
v4d60.<init>(this, v3ee0, v4008)
L_c7758:
if (v4008.g == 0) goto L_c7ad8
L_c77dc:
v4008.g.setVisibility()
L_c784c:
String v4f80 = "使用root运行"
if (v4008.g == 0) goto L_c7ad8
L_c78ec:
v4008.g.setText(v4f80)
L_c795c:
if (v4008.g == 0) goto L_c7ad8
L_c79e0:
v4008.g.setOnClickListener(v4d60)
L_c7a50:
if (v4008.a == 0) goto L_c7ad8
goto L_c7bec
L_c7ad8:
throw new NullPointerException()
L_c7af0:
return
L_c7b24:
L_c7b28:
throw new NullPointerException()
goto L_c7af0
L_c7b44:
L_c7b80:
this.u = 1
L_c7bec:
x20.x2()
goto L_c7af0

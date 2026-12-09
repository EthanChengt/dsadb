// Java_com_didjdk_adbhelper_MainActivity_onCreate__Landroid_os_Bundle_2  4068 insns, 785 blocks, 13 个异常处理块
//   异常 L_f7504: catch java.lang.Throwable
//   异常 L_f8168: catch java.lang.Exception
//   异常 L_f8434: catch java.lang.Throwable
L_f4a3c:
CallNonvirtualVoidMethodA(this, l70)
L_f4ab0:
l78.b = 1
if (? == 0) goto L_f6990
String v254 = "ADB"
L_f4b3c:
Object v2b0 = ?.getString(v254)
if (v254 == 0) goto L_f4b8c
L_f4b8c:
L_f4bc8:
this.u = v2b0
if (v2b0 == 0) goto L_f4c10
L_f4c10:
String v380 = "deviceFromUSB"
L_f4c68:
boolean v3dc = ?.getBoolean(v380)
L_f4cdc:
this.v = v3dc
if (v380 == 0) goto L_f4d24
L_f4d24:
String v494 = "API_LEVEL"
L_f4d7c:
Object v4f0 = ?.getString(v494)
if (v494 == 0) goto L_f4dcc
L_f4dcc:
L_f4e08:
this.y = v4f0
L_f4e3c:
L_f4e78:
this.setContentView(2131492864)
L_f4ef0:
this.setRequestedOrientation(1)
L_f4f64:
this.y()
L_f4fd0:
Object v750 = this.findViewById(2131296577)
if (x23 == 0) goto L_f502c
L_f502c:
L_f5050:
v750 = (com.google.android.material.navigation.NavigationView) v750
L_f50bc:
Object v834 = this.findViewById(2131296333)
if (x24 == 0) goto L_f5110
L_f5110:
L_f5134:
v834 = (androidx.drawerlayout.widget.DrawerLayout) v834
if (v750 == 0) goto L_f87e4
L_f51a4:
Object v918 = v750.c()
if (v918 == 0) goto L_f87e4
L_f521c:
Object v994 = v918.findViewById(2131296801)
L_f5290:
v994 = (android.widget.TextView) v994
L_f52fc:
this.C = v994
L_f5368:
Object vadc = v750.c()
if (v994 == 0) goto L_f53b8
L_f53b8:
if (vadc == 0) goto L_f87e4
L_f53f8:
Object vb70 = vadc.findViewById(2131296800)
L_f546c:
vb70 = (android.widget.TextView) vb70
L_f54d8:
this.D = vb70
L_f5544:
if (vb70 == 0) goto L_f558c
L_f558c:
L_f55c8:
Object vd38 = this.getIntent()
String vd6c = "model"
if (vd38 == 0) goto L_f87e4
L_f5658:
Object vdcc = vd38.getStringExtra(vd6c)
if (this.C == 0) goto L_f87e4
L_f56e4:
this.C.setText(vdcc)
L_f5754:
L_f57d4:
Object vf44 = this.getIntent()
if (vdcc == 0) goto L_f5820
L_f5820:
if (vd6c == 0) goto L_f5838
L_f5838:
String vfa8 = "address"
if (vf44 == 0) goto L_f87e4
L_f5894:
Object v1008 = vf44.getStringExtra(vfa8)
if (this.D == 0) goto L_f87e4
L_f5920:
this.D.setText(v1008)
L_f5990:
Object v1104 = v750.c()
if (v1104 == 0) goto L_f87e4
L_f5a20:
Object v1194 = v1104.findViewById(2131296256)
if (v1008 == 0) goto L_f5a84
L_f5a84:
L_f5aa8:
Object v1210 = new x1
if (v1210 == 0) goto L_f87e4
L_f5b14:
v1210.<init>(this)
if (v1194 == 0) goto L_f87e4
L_f5b88:
v1194.setOnClickListener(v1210)
L_f5bf8:
Object v1370 = this.findViewById(2131296749)
L_f5c6c:
v1370 = (androidx.appcompat.widget.Toolbar) v1370
L_f5cd8:
this.w(v1370)
L_f5d44:
Object v14ac = new x1
if (v14ac == 0) goto L_f87e4
L_f5db0:
v14ac.<init>(v834)
if (v1370 == 0) goto L_f87e4
L_f5e24:
v1370.setNavigationOnClickListener(v14ac)
L_f5e94:
Object v1608 = v750.c()
if (v1608 == 0) goto L_f87e4
L_f5f20:
Object v1698 = v1608.findViewById(2131296406)
L_f5f94:
v1698 = (android.widget.ImageView) v1698
L_f5ffc:
Object v1764 = new x1
if (v1764 == 0) goto L_f87e4
L_f6068:
v1764.<init>(v834)
if (v1698 == 0) goto L_f87e4
L_f60e0:
v1698.setOnClickListener(v1764)
if (v834 == 0) goto L_f612c
L_f612c:
L_f6150:
Object v18b8 = new x1
if (v18b8 == 0) goto L_f87e4
L_f61bc:
v18b8.<init>(this)
L_f622c:
v750.setNavigationItemSelectedListener(v18b8)
L_f6298:
Object v1a00 = new x1
if (v1a00 == 0) goto L_f87e4
L_f6308:
v1a00.<init>()
String v1abc = "com.didjdk.adbhelper.USB_DEVICE_DETACHED"
L_f63a4:
v1a00.addAction(v1abc)
if (v1abc == 0) goto L_f63f0
L_f63f0:
L_f6414:
Object v1b7c = new x1
if (v1b7c == 0) goto L_f87e4
L_f6480:
v1b7c.<init>(this)
L_f64f0:
this.K = v1b7c
L_f655c:
Object v1cd0 = l268.a(this)
L_f65e4:
this.L = v1cd0
L_f6650:
if (v1cd0 == 0) goto L_f87e4
L_f66d4:
if (v1cd0.b == 0) goto L_f87e4
if (vfa8 == 0) goto L_f6764
L_f6764:
    try {   // 受检区间 f6780..f6974，handler L_f7504
L_f6788:
        Object v1ef0 = new x1
        if (v1ef0 == 0) goto L_f74ec
L_f67f8:
        v1ef0.<init>(v1a00, this.K)
L_f686c:
        if (v1cd0.b == 0) goto L_f74ec
L_f68dc:
        Object v2050 = v1cd0.b.get(this.K)
L_f694c:
        v2050 = (java.util.ArrayList) v2050
    } catch (java.lang.Throwable e) {   // f6780
        goto L_f7504;
    }
if (v2050 == 0) goto L_f6cbc
goto L_f6e88
L_f6990:
L_f69cc:
Object v213c = this.getIntent()
String v2170 = "ADB"
if (v213c == 0) goto L_f87e4
L_f6a5c:
Object v21d0 = v213c.getStringExtra(v2170)
L_f6ae4:
this.u = v21d0
L_f6b50:
Object v22c0 = this.getIntent()
if (v21d0 == 0) goto L_f6b9c
L_f6b9c:
if (v2170 == 0) goto L_f6bb4
L_f6bb4:
String v2324 = "deviceFromUSB"
if (v22c0 == 0) goto L_f87e4
L_f6c10:
boolean v2388 = v22c0.getBooleanExtra(v2324)
L_f6c88:
this.v = v2388
goto L_f4e3c
L_f6cbc:
    try {   // 受检区间 f6cd8..f73e0，handler L_f7504
L_f6ce0:
        Object v2448 = new x1
        if (v2448 == 0) goto L_f74ec
L_f6d4c:
        v2448.<init>(1)
L_f6dc0:
        if (v1cd0.b == 0) goto L_f74ec
L_f6e30:
        Object v25a4 = v1cd0.b.put(this.K, v2448)
        if (v25a4 == 0) goto L_f6e80
L_f6e80:
L_f6e88:
L_f6ebc:
        boolean v2634 = x26.add(v1ef0)
L_f6f00:
L_f6f3c:
        int v26ac = v1a00.countActions()
        if (x23 >= v26ac) goto L_f73b8
L_f6fb4:
        Object v2728 = v1a00.getAction(x23)
        if (x28 == 0) goto L_f7004
L_f7004:
L_f7040:
        if (x26 == 0) goto L_f7088
L_f7088:
        if (v1cd0.c == 0) goto L_f74ec
L_f70c8:
        Object v283c = v1cd0.c.get(v2728)
L_f7134:
        v283c = (java.util.ArrayList) v283c
        if (v283c != 0) goto L_f733c
L_f7184:
        Object v28ec = new x1
        if (v28ec == 0) goto L_f74ec
L_f71ec:
        v28ec.<init>(1)
L_f7260:
        if (x27 == 0) goto L_f72a8
L_f72a8:
        if (v1cd0.c == 0) goto L_f74ec
L_f72e8:
        Object v2a5c = v1cd0.c.put(v2728, v28ec)
        if (v2a5c == 0) goto L_f7338
L_f7338:
L_f733c:
L_f7374:
        boolean v2aec = x26.add(v1ef0)
        goto L_f7504
L_f73b8:
    } catch (java.lang.Throwable e) {   // f6cd8
        goto L_f7504;
    }
L_f73e8:
if (? == 0) goto L_f7548
String v2b5c = "FragmentIndex"
L_f7444:
int v2bb8 = ?.getInt(v2b5c)
L_f74b8:
this.z = v2bb8
goto L_f8230
L_f74ec:
throw new NullPointerException()
L_f7504:
Object v2c6c = exception
if (!v2c6c instanceof java.lang.Throwable) goto L_f8784
goto L_f86f8
L_f7548:
L_f756c:
Object v2cd4 = new x1
if (v2cd4 == 0) goto L_f87e4
L_f75d8:
v2cd4.<init>(this)
L_f7648:
this.J = v2cd4
L_f76b4:
v2cd4.h = 1
L_f7708:
Object v2e70 = new x1
L_f776c:
Object v2ed4 = new x1
if (v2ed4 == 0) goto L_f87e4
L_f77d8:
v2ed4.<init>(this)
if (v2e70 == 0) goto L_f87e4
L_f784c:
v2e70.<init>(v2ed4)
L_f78bc:
v2cd4.j = v2e70
L_f7928:
L_f79a4:
Object v310c = new x1
if (v310c == 0) goto L_f87e4
L_f7a10:
v310c.<init>()
L_f7a7c:
L_f7afc:
Object v3270 = v310c.append(this.u)
if (v3270 == 0) goto L_f7b4c
L_f7b4c:
if (this.u == 0) goto L_f7b64
L_f7b64:
String v32d4 = "shell"
L_f7bbc:
Object v3330 = v310c.append(v32d4)
if (v3330 == 0) goto L_f7c0c
L_f7c0c:
L_f7c48:
Object v33b8 = v310c.toString()
if (this.J == 0) goto L_f87e4
L_f7cd0:
this.J.c(v33b8)
L_f7d3c:
Object v34a4 = new x1
if (v34a4 == 0) goto L_f87e4
L_f7da8:
v34a4.<init>()
if (v33b8 == 0) goto L_f7df0
L_f7df0:
L_f7e14:
Object v357c = new x1
if (v357c == 0) goto L_f87e4
L_f7e80:
v357c.<init>(this)
L_f7ef0:
boolean v3668 = v34a4.postDelayed(v357c, 1000)
L_f7f64:
Object v36d8 = l220.a(this)
String v3720 = "default_fragment"
String v3750 = "0"
if (v36d8 == 0) goto L_f87e4
L_f803c:
Object v37b0 = v36d8.getString(v3720, v3750)
    try {   // 受检区间 f80bc..f8134，handler L_f8168
L_f80c4:
        int v3838 = l210.parseInt(v37b0)
    } catch (java.lang.Exception e) {   // f80bc
        goto L_f8168;
    }
L_f8138:
this.z = v3838
L_f8168:
Object v38d0 = exception
if (!v38d0 instanceof java.lang.Exception) goto L_f8358
if (v37b0 == 0) goto L_f81bc
L_f81bc:
if (v38d0 == 0) goto L_f87e4
L_f81fc:
v38d0.printStackTrace()
L_f8230:
L_f826c:
if (x21 == 0) goto L_f82b4
L_f82b4:
if (this.I == 0) goto L_f87e4
L_f8320:
L_f8350:
goto L_f8434
L_f8358:
throw v38d0
goto L_f87a4
L_f837c:
if (x22 == 0) goto L_f8394
L_f8394:
if (this.I.b == 0) goto L_f8404
    try {   // 受检区间 f83cc..f83fc，handler L_f8434
L_f83d4:
        this.I.b.onChanged()
    } catch (java.lang.Throwable e) {   // f83cc
        goto L_f8434;
    }
L_f8404:
L_f8434:
Object v3b9c = exception
if (!v3b9c instanceof java.lang.Throwable) goto L_f8784
L_f8478:
if (x21 == 0) goto L_f8490
L_f8490:
Object v3c2c = exception
if (v3c2c instanceof java.lang.Throwable) goto L_f8478
goto L_f8784
L_f8500:
L_f853c:
if (this.I.a == 0) goto L_f87e4
L_f85c0:
this.I.a.notifyChanged()
L_f862c:
L_f8698:
this.z(this.z)
goto L_f87fc
L_f86c8:
if (x20 == 0) goto L_f87e4
throw x20
L_f86f8:
L_f8700:
if (x23 == 0) goto L_f8718
L_f8718:
Object v3eb4 = exception
if (v3eb4 instanceof java.lang.Throwable) goto L_f8700
L_f8784:
throw x20
L_f87a4:
goto L_f87fc
L_f87b0:
if (x20 == 0) goto L_f87e4
L_f87b4:
throw x20
goto L_f87fc
L_f87e4:
throw new NullPointerException()
L_f87fc:
return
L_f8830:

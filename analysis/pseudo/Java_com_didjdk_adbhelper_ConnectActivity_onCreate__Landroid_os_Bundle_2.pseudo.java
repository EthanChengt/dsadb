// Java_com_didjdk_adbhelper_ConnectActivity_onCreate__Landroid_os_Bundle_2  6403 insns, 1228 blocks, 9 个异常处理块
//   异常 L_815fc: catch java.lang.Exception, java.lang.Exception
//   异常 L_816a0: catch java.lang.Exception
L_811bc:
CallNonvirtualVoidMethodA(this, l80)
L_81230:
l88.b = 1
L_8129c:
this.setContentView(2131492864)
L_81314:
Object v3dc = this.findViewById(2131296752)
L_8137c:
v3dc = (androidx.appcompat.widget.Toolbar) v3dc
L_813e8:
this.w(v3dc)
L_81458:
Object v510 = this.r()
if (v3dc == 0) goto L_814a4
L_814a4:
if (v510 == 0) goto L_8152c
L_814e4:
v510.n()
L_8152c:
byte[] v5e0 = new byte[20]
SetByteArrayRegion(v5e0, 0)
L_815bc:
Object v674 = this.getPackageName()
L_815f0:
L_815fc:
Object v6ac = exception
if (!v6ac instanceof java.lang.Exception) goto L_81ff0
L_81638:
if (v5e0 == 0) goto L_81650
L_81650:
L_81674:
Object v724 = new x1
L_816a0:
Object v750 = exception
if (!v750 instanceof java.lang.Exception) goto L_81ff0
L_816dc:
L_81718:
if (x24 == 0) goto L_81760
L_81760:
if (x25 == 0) goto L_81778
L_81778:
String v830 = "smWBkeFvo/zBcBMtm/WKVA=="
if (this.t == 0) goto L_87318
L_817d4:
Object v890 = this.t.a(v830)
L_8185c:
this.s = v890
if (v890 == 0) goto L_818a4
L_818a4:
String v95c = "localhost:5008"
L_818fc:
this.r = v95c
if (v95c == 0) goto L_81944
L_81944:
String v9fc = "history"
L_8199c:
Object va5c = this.getSharedPreferences(v9fc)
if (v830 == 0) goto L_819f0
L_819f0:
L_81a2c:
this.q = va5c
if (va5c == 0) goto L_81a74
L_81a74:
L_81a98:
Object vb48 = new x1
if (vb48 == 0) goto L_87318
L_81b04:
vb48.<init>()
L_81b70:
this.O = vb48
L_81bdc:
if (x22 == 0) goto L_81c38
L_81c38:
String vcf0 = <jstring>
if (this.q == 0) goto L_87318
L_81c94:
Object vd58 = this.q.getString(v9fc, vcf0)
if (v9fc == 0) goto L_81cec
L_81cec:
String vdb8 = ","
if (vd58 == 0) goto L_87318
L_81d5c:
Object ve18 = vd58.split(vdb8)
if (ve18 == 0) goto L_87318
int ve64 = ve18.length
if (ve64 < 1) goto L_823e8
L_81df8:
GetObjectArrayElement(ve18, 0)
if (x26 == 0) goto L_81e44
L_81e44:
L_81e84:
boolean vf3c = env.isEmpty()
goto L_81fc4
L_81ec8:
L_81f04:
if (x24 == 0) goto L_81f4c
L_81f4c:
if (this.O == 0) goto L_87318
L_81f90:
boolean v104c = this.O.add(env)
L_81fc4:
if (0 < ve64) goto L_81df8
goto L_823ec
L_81ff0:
throw x26
goto L_87330
L_8201c:
goto L_815fc
L_82048:
if (v724 == 0) goto L_821a0
    try {   // 受检区间 82080..82194，handler L_816a0
L_82088:
        v724.<init>(2)
L_820fc:
        this.t = v724
L_82168:
        v724.b(this)
    } catch (java.lang.Exception e) {   // 82080
        goto L_816a0;
    }
goto L_816dc
L_821a0:
throw new NullPointerException()
goto L_816a0
L_821bc:
L_821c0:
Object v1270 = new x1
goto L_815fc
L_821f4:
goto L_815fc
L_82234:
L_82238:
    try {   // 受检区间 8225c..823c0，handler L_815fc
        if (v1270 == 0) goto L_823cc
L_822a8:
        v1270.<init>(v5e0, lb8.UTF_8)
        if (v674 == 0) goto L_823cc
L_8231c:
        boolean v13d8 = v674.equals(v1270)
L_82398:
        lc0.a()
    } catch (java.lang.Exception e) {   // 8225c
        goto L_815fc;
    }
goto L_81638
L_823cc:
throw new NullPointerException()
goto L_815fc
L_823e8:
L_823ec:
L_82428:
Object v14e8 = this.findViewById(2131296351)
L_8249c:
v14e8 = (android.widget.AutoCompleteTextView) v14e8
L_82508:
this.z = v14e8
if (vdb8 == 0) goto L_82550
L_82550:
L_82574:
Object v1624 = new x1
if (v1624 == 0) goto L_87318
L_825e0:
v1624.<init>(this)
if (v14e8 == 0) goto L_87318
L_82654:
v14e8.addTextChangedListener(v1624)
L_826c0:
Object v1770 = new x1
L_82728:
if (v1770 == 0) goto L_87318
L_827ac:
v1770.<init>(this, this, 2131492924, this.O)
L_82828:
this.N = v1770
L_82894:
if (this.O == 0) goto L_828dc
L_828dc:
if (this.z == 0) goto L_87318
L_8291c:
this.z.setAdapter(v1770)
L_8298c:
if (this.z == 0) goto L_87318
L_82a10:
this.z.setThreshold(1)
L_82a84:
Object v1b44 = this.findViewById(2131296407)
L_82b0c:
Object v1bbc = new x1
if (v1bbc == 0) goto L_87318
L_82b78:
v1bbc.<init>(this)
if (v1b44 == 0) goto L_87318
L_82bec:
v1b44.setOnClickListener(v1bbc)
L_82c5c:
Object v1d1c = this.findViewById(2131296443)
L_82cd0:
v1d1c = (android.widget.ImageView) v1d1c
L_82d38:
Object v1de8 = new x1
if (v1de8 == 0) goto L_87318
L_82da4:
v1de8.<init>(this)
if (v1d1c == 0) goto L_87318
L_82e18:
v1d1c.setOnClickListener(v1de8)
L_82e88:
Object v1f44 = this.findViewById(2131296256)
L_82ef8:
v1f44 = (android.widget.Button) v1f44
L_82f60:
Object v2010 = new x1
if (v2010 == 0) goto L_87318
L_82fcc:
v2010.<init>(this)
if (v1f44 == 0) goto L_87318
L_83040:
v1f44.setOnClickListener(v2010)
L_830b0:
Object v2170 = this.findViewById(2131296808)
L_83124:
v2170 = (android.widget.TextView) v2170
L_83190:
this.L = v2170
if (v2170 == 0) goto L_831d8
L_831d8:
L_831fc:
Object v22ac = new x1
L_83264:
if (v22ac == 0) goto L_87318
L_832e8:
v22ac.<init>(this, this, 2131492916, this.E)
L_83364:
this.M = v22ac
L_833d0:
Object v2490 = this.findViewById(2131296496)
L_83444:
v2490 = (android.widget.ListView) v2490
L_834b0:
if (this.E == 0) goto L_834f8
L_834f8:
if (v2490 == 0) goto L_87318
L_83538:
v2490.setAdapter(this.M)
if (this.M == 0) goto L_83584
L_83584:
L_835a8:
Object v2658 = new x1
if (v2658 == 0) goto L_87318
L_83614:
v2658.<init>(this)
L_83684:
v2490.setOnItemClickListener(v2658)
L_836f4:
l3b8.C(this)
L_83760:
Object v2810 = new x1
if (v2810 == 0) goto L_87318
L_837cc:
v2810.<init>(this)
L_8383c:
this.runOnUiThread(v2810)
L_838a8:
Object v2958 = new x1
L_83910:
Object v29c8 = this.getFilesDir()
if (vcf0 == 0) goto L_83974
L_83974:
String v2a2c = "icons"
if (v2958 == 0) goto L_87318
L_839d0:
v2958.<init>(v29c8, v2a2c)
L_83a48:
boolean v2b00 = v2958.isDirectory()
L_83ac0:
boolean v2b78 = v2958.delete()
L_83af0:
L_83b2c:
boolean v2be4 = v2958.exists()
L_83ba4:
boolean v2c5c = v2958.mkdir()
L_83bd4:
L_83c10:
Object v2ccc = l3a0.a(this)
if (v29c8 == 0) goto L_83c74
L_83c74:
String v2d2c = "app_version"
if (v2ccc == 0) goto L_87318
L_83cd0:
int v2d94 = v2ccc.getInt(v2d2c)
L_83d54:
if (x23 == 0) goto L_83d9c
L_83d9c:
if (? == 0) goto L_83db8
L_83db8:
String v2e70 = "t2SV"
if (this.t == 0) goto L_87318
L_83e14:
Object v2ed0 = this.t.a(v2e70)
L_83e9c:
if (this.t == 0) goto L_87318
L_83f0c:
Object v2fc8 = this.t.a(v2e70)
if (v2e70 == 0) goto L_83f5c
L_83f5c:
L_83f98:
boolean v305c = l3b8.g(this)
L_8401c:
if (v2ed0 == 0) goto L_84064
L_84064:
if (v2fc8 == 0) goto L_8407c
L_8407c:
String v3134 = "pWOFm/Jzj6+Jbl4tig=="
if (this.t == 0) goto L_8678c
L_840d8:
Object v3194 = this.t.a(v3134)
L_84160:
if (this.t == 0) goto L_8678c
L_841e4:
Object v32a0 = this.t.a(v3134)
if (v3134 == 0) goto L_84234
L_84234:
L_84270:
boolean v3334 = l3b8.g(this)
L_842f4:
if (v32a0 == 0) goto L_8433c
L_8433c:
String v3408 = "pWWFjud4"
if (this.t == 0) goto L_8678c
L_843ac:
Object v3468 = this.t.a(v3408)
L_84434:
boolean v3504 = l3b8.h(this)
L_844c4:
if (v3468 == 0) goto L_8450c
L_8450c:
if (v3408 == 0) goto L_84524
L_84524:
String v35dc = "tS6WiOk="
if (this.t == 0) goto L_8678c
L_84580:
Object v363c = this.t.a(v35dc)
L_84608:
boolean v36d0 = l3b8.h(this)
if (v3194 == 0) goto L_8466c
L_8466c:
String v3724 = "fastboot"
L_846c4:
boolean v3788 = l3b8.g(this)
L_84748:
Object v3804 = l3a0.a(this)
if (? == 0) goto L_84798
L_84798:
if (v3804 == 0) goto L_8678c
L_847d8:
Object v3890 = v3804.edit()
if (v3890 == 0) goto L_8678c
L_84860:
Object v3928 = v3890.putInt(v2d2c, 15)
if (v3928 == 0) goto L_8678c
L_848f8:
v3928.apply()
L_84960:
Object v3a10 = new x1
if (v3a10 == 0) goto L_8678c
L_849cc:
v3a10.<init>(this)
L_84a3c:
this.I = v3a10
L_84aa4:
Object v3b54 = new x1
if (v2d2c == 0) goto L_84aec
L_84aec:
L_84b10:
Object v3bc0 = new x1
if (v3bc0 == 0) goto L_8678c
L_84b7c:
v3bc0.<init>(this)
if (v3b54 == 0) goto L_8678c
L_84bf0:
v3b54.<init>(v3bc0)
L_84c60:
v3a10.j = v3b54
L_84cc8:
Object v3d78 = new x1
if (v3d78 == 0) goto L_8678c
L_84d34:
v3d78.<init>(this)
L_84da4:
this.J = v3d78
L_84e0c:
Object v3ebc = new x1
L_84e70:
Object v3f20 = new x1
if (v3f20 == 0) goto L_8678c
L_84edc:
v3f20.<init>(this)
if (v3ebc == 0) goto L_8678c
L_84f50:
v3ebc.<init>(v3f20)
L_84fc0:
v3d78.j = v3ebc
L_8502c:
String v413c = "pm path com.didjdk.adbhelper 2>/dev/null;echo "
L_850dc:
Object v4198 = l370.e(v413c)
if (v413c == 0) goto L_8512c
L_8512c:
L_8517c:
L_851e8:
l370.g(v4198, ld0.X, this.J)
L_8525c:
if (this.J == 0) goto L_852a4
L_852a4:
if (v4198 == 0) goto L_852bc
L_852bc:
String v4374 = "t2SV2A=="
if (this.t == 0) goto L_8678c
L_85318:
Object v43d4 = this.t.a(v4374)
L_853a0:
this.w = v43d4
L_8540c:
if (v43d4 == 0) goto L_85454
L_85454:
if (v4374 == 0) goto L_8546c
L_8546c:
L_85490:
Object v4540 = new x1
if (v4540 == 0) goto L_8678c
L_854fc:
v4540.<init>()
L_85568:
if (ld0.X == 0) goto L_855b0
L_855b0:
L_855ec:
Object v46a8 = v4540.append(this.w)
if (v46a8 == 0) goto L_8563c
L_8563c:
if (this.w == 0) goto L_85654
L_85654:
String v470c = "kill-server 2>&1;"
L_856ac:
Object v4768 = v4540.append(v470c)
if (v4768 == 0) goto L_856fc
L_856fc:
L_85738:
if (v470c == 0) goto L_85780
L_85780:
L_857bc:
Object v4878 = v4540.append(this.w)
if (v4878 == 0) goto L_8580c
L_8580c:
if (this.w == 0) goto L_85824
L_85824:
String v48dc = "start-server 2>&1;echo "
L_8587c:
Object v4938 = v4540.append(v48dc)
if (v4938 == 0) goto L_858cc
L_858cc:
if (v48dc == 0) goto L_858e4
L_858e4:
L_85920:
L_8598c:
l370.g(v4540, ld0.V, this.I)
goto L_859d0
L_859cc:
L_859d0:
L_85a0c:
Object v4ac8 = l3a0.a(this)
if (x21 == 0) goto L_85a5c
L_85a5c:
if (x27 == 0) goto L_85a74
L_85a74:
String v4b2c = "accept_policy"
if (v4ac8 == 0) goto L_87318
L_85ad0:
boolean v4b90 = v4ac8.getBoolean(v4b2c)
L_85b4c:
Object v4bfc = new x1
if (v4b2c == 0) goto L_85b90
L_85b90:
L_85bb4:
Object v4c64 = new x1
if (v4c64 == 0) goto L_87318
L_85c20:
v4c64.<init>(this)
if (v4bfc == 0) goto L_87318
L_85c94:
v4bfc.<init>(v4c64)
L_85d04:
v4bfc.start()
L_85d34:
L_85d6c:
Object v4e1c = new x1
if (x21 == 0) goto L_85db0
L_85db0:
L_85dd4:
Object v4e84 = new x1
if (v4e84 == 0) goto L_87318
L_85e40:
v4e84.<init>(this)
if (v4e1c == 0) goto L_87318
L_85eb4:
v4e1c.<init>(v4e84)
L_85f24:
this.x = v4e1c
L_85f8c:
Object v503c = new x1
if (v503c == 0) goto L_87318
L_85ff8:
v503c.<init>()
L_86064:
this.S = v503c
String v5160 = "android.hardware.usb.action.USB_DEVICE_ATTACHED"
L_86100:
v503c.addAction(v5160)
L_86170:
if (v5160 == 0) goto L_861cc
L_861cc:
String v5284 = "android.hardware.usb.action.USB_DEVICE_DETACHED"
if (this.S == 0) goto L_87318
L_86228:
this.S.addAction(v5284)
L_86298:
if (v5284 == 0) goto L_862f4
L_862f4:
String v53ac = "com.didjdk.adbhelper.usb.permission"
if (this.S == 0) goto L_87318
L_86350:
this.S.addAction(v53ac)
String v5454 = "usb"
L_863f4:
Object v54b0 = this.getSystemService(v5454)
if (v5454 == 0) goto L_86444
L_86444:
L_86468:
v54b0 = (android.hardware.usb.UsbManager) v54b0
L_864d4:
this.R = v54b0
L_86540:
Object v55f8 = this.getIntent()
if (v54b0 == 0) goto L_8658c
L_8658c:
if (? == 0) goto L_865a8
L_865a8:
String v5660 = "device"
if (v55f8 == 0) goto L_87318
L_86604:
Object v56c0 = v55f8.getParcelableExtra(v5660)
L_86674:
v56c0 = (android.hardware.usb.UsbDevice) v56c0
L_866e0:
boolean v579c = this.A(v56c0)
L_8675c:
this.y(v56c0)
goto L_87330
L_8678c:
throw new NullPointerException()
goto L_87330
L_867a8:
L_867e4:
if (v5660 == 0) goto L_8682c
L_8682c:
if (this.R == 0) goto L_87318
L_8686c:
Object v5924 = this.R.getDeviceList()
if (v5924 == 0) goto L_87318
L_868f4:
Object v59ac = v5924.keySet()
if (v59ac == 0) goto L_87318
L_8697c:
Object v5a34 = v59ac.iterator()
if (v5a34 == 0) goto L_87318
L_869d0:
L_869d4:
L_86a10:
boolean v5ac8 = v5a34.hasNext()
if (bit#0(x10)) goto L_87330
if (bit#0(x8)) goto L_87330
L_86a98:
Object v5b50 = v5a34.next()
if (? == 0) goto L_86ae8
L_86ae8:
L_86b0c:
v5b50 = (java.lang.String) v5b50
L_86b74:
if (x22 == 0) goto L_86bbc
L_86bbc:
if (this.R == 0) goto L_87318
L_86bfc:
Object v5cb4 = this.R.getDeviceList()
if (v5cb4 == 0) goto L_87318
L_86c84:
Object v5d40 = v5cb4.get(v5b50)
if (v5b50 == 0) goto L_86cd4
L_86cd4:
L_86cf8:
v5d40 = (android.hardware.usb.UsbDevice) v5d40
L_86d60:
boolean v5e1c = this.A(v56c0)
if (bit#0(x10)) goto L_87330
if (bit#0(x8)) goto L_87330
L_86df4:
if (this.x == 0) goto L_87318
L_86e78:
boolean v5f34 = this.x.sendEmptyMessage()
L_86ee4:
if (this.R == 0) goto L_87318
L_86f68:
boolean v6028 = this.R.hasPermission(v5d40)
L_86fe4:
this.y(v5d40)
goto L_87330
L_87020:
L_87058:
L_870d8:
Object v6190 = this.getApplicationContext()
if (x24 == 0) goto L_87124
L_87124:
if (x23 == 0) goto L_8713c
L_8713c:
L_87160:
Object v6210 = new x1
if (v6210 == 0) goto L_87318
L_871cc:
v6210.<init>(v53ac)
L_87240:
Object v6308 = l310.getBroadcast(v6190)
if (v6190 == 0) goto L_8729c
L_8729c:
if (this.R == 0) goto L_87318
L_872dc:
this.R.requestPermission(v5d40, v6308)
goto L_87330
L_87318:
throw new NullPointerException()
L_87330:
return
L_87364:

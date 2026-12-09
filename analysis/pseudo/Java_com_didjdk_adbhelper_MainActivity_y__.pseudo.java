// Java_com_didjdk_adbhelper_MainActivity_y__  1465 insns, 290 blocks, 1 个异常处理块
if (l60 != 0) goto L_108ea8
L_108ea8:
Object vbc = new l60
if (vbc == 0) goto L_10a490
L_108f14:
vbc.<init>()
L_108f84:
this.H = vbc
String v1e4 = "mFragmentList"
L_109020:
Object v240 = l70.e(v1e4)
if (v1e4 == 0) goto L_109070
L_109070:
L_1090ac:
if (this.H == 0) goto L_10a490
L_10911c:
Object v340 = this.H.a(1)
if (v240 == 0) goto L_10a490
L_1091ac:
Object v3cc = v240.append(v340)
if (v3cc == 0) goto L_1091fc
L_1091fc:
L_109238:
Object v454 = v240.toString()
if (v454 == 0) goto L_109284
L_109284:
L_1092bc:
Object v4d0 = new x1
L_109324:
Object v540 = this.m()
if (v340 == 0) goto L_109370
L_109370:
if (v4d0 == 0) goto L_10a490
L_1093b0:
v4d0.<init>(this, v540)
L_109420:
this.I = v4d0
L_10948c:
Object v6b8 = this.findViewById(2131296726)
L_109508:
v6b8 = (androidx.viewpager.widget.ViewPager) v6b8
L_109574:
this.A = v6b8
L_1095e0:
if (v540 == 0) goto L_109628
L_109628:
if (v6b8 == 0) goto L_10a490
L_109668:
v6b8.setAdapter(this.I)
L_1096d8:
Object v8fc = this.findViewById(2131296596)
L_10974c:
v8fc = (com.google.android.material.tabs.TabLayout) v8fc
L_1097b8:
this.B = v8fc
L_109824:
if (this.I == 0) goto L_10986c
L_10986c:
if (v8fc == 0) goto L_10a490
L_1098ac:
v8fc.setupWithViewPager(this.A)
L_10991c:
Object vb3c = this.findViewById(2131296256)
L_10998c:
vb3c = (com.google.android.material.floatingactionbutton.FloatingActionButton) vb3c
L_1099f8:
this.E = vb3c
L_109a64:
Object vc88 = this.findViewById(2131296257)
if (vb3c == 0) goto L_109ab8
L_109ab8:
L_109adc:
vc88 = (com.google.android.material.floatingactionbutton.FloatingActionButton) vc88
L_109b48:
this.F = vc88
L_109bb4:
if (vc88 == 0) goto L_109bfc
L_109bfc:
if (this.E == 0) goto L_10a490
L_109c3c:
this.E.setVisibility(8)
L_109cb0:
if (this.F == 0) goto L_10a490
L_109d34:
this.F.setVisibility(8)
L_109da8:
Object vfcc = this.findViewById(2131296278)
L_109e1c:
vfcc = (android.widget.LinearLayout) vfcc
L_109e88:
this.G = vfcc
L_109ef4:
if (vfcc == 0) goto L_109f3c
L_109f3c:
L_109f78:
if (this.A == 0) goto L_109fc0
L_109fc0:
if (this.H == 0) goto L_10a490
L_10a000:
int v121c = this.H.b()
if (this.A == 0) goto L_10a490
L_10a074:
this.A.setOffscreenPageLimit(v121c)
L_10a0e4:
L_10a160:
Object v1374 = new x1
if (v1374 == 0) goto L_10a490
L_10a1cc:
v1374.<init>(this)
if (this.A == 0) goto L_10a490
L_10a240:
if (this.A.S != 0) goto L_10a3a0
L_10a298:
Object v14ac = new x1
if (v14ac == 0) goto L_10a490
L_10a304:
v14ac.<init>()
L_10a370:
this.A.S = v14ac
L_10a3a0:
L_10a3dc:
if (this.A.S == 0) goto L_10a490
L_10a460:
boolean v1680 = this.A.S.add(v1374)
goto L_10a4a8
L_10a490:
throw new NullPointerException()
L_10a4a8:
return
L_10a4d8:

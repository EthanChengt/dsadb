// Java_com_didjdk_adbhelper_ConnectActivity_onCreate__Landroid_os_Bundle_2  6403 insns, 1228 blocks, 9 个异常处理块
//   异常 L_815f0: catch java.lang.Exception, java.lang.Exception
//   异常 L_815fc: catch java.lang.Exception, java.lang.Exception
//   异常 L_816a0: catch java.lang.Exception
// [cov] 80f5c..81180 insns=138 stmt=0
// [cov] 81184..81188 insns=2 stmt=0
// [cov] 8118c..811b0 insns=10 stmt=0
// [cov] 811b4..811b4 insns=1 stmt=0
// [cov] 811b8..811b8 insns=1 stmt=0
// [cov] 811bc..811f0 insns=14 stmt=1
L_811bc:
CallNonvirtualVoidMethodA(this, l80)
// [cov] 811f4..811f8 insns=2 stmt=0
// [cov] 811fc..81224 insns=11 stmt=0
// [cov] 81228..81228 insns=1 stmt=0
// [cov] 8122c..8122c insns=1 stmt=0
// [cov] 81230..8125c insns=12 stmt=1
L_81230:
l88.b = 1
// [cov] 81260..81264 insns=2 stmt=0
// [cov] 81268..81290 insns=11 stmt=0
// [cov] 81294..81294 insns=1 stmt=0
// [cov] 81298..81298 insns=1 stmt=0
// [cov] 8129c..812d4 insns=15 stmt=1
L_8129c:
this.setContentView(2131492894)
// [cov] 812d8..812dc insns=2 stmt=0
// [cov] 812e0..81308 insns=11 stmt=0
// [cov] 8130c..8130c insns=1 stmt=0
// [cov] 81310..81310 insns=1 stmt=0
// [cov] 81314..81354 insns=17 stmt=1
L_81314:
Object v3dc = this.findViewById(2131296848)
// [cov] 81358..8135c insns=2 stmt=0
// [cov] 81360..81370 insns=5 stmt=0
// [cov] 81374..81374 insns=1 stmt=0
// [cov] 81378..81378 insns=1 stmt=0
// [cov] 8137c..8138c insns=5 stmt=1
L_8137c:
v3dc = (androidx.appcompat.widget.Toolbar) v3dc
// [cov] 81390..81390 insns=1 stmt=0
// [cov] 81394..813a8 insns=6 stmt=0
// [cov] 813ac..813b0 insns=2 stmt=0
// [cov] 813b4..813dc insns=11 stmt=0
// [cov] 813e0..813e0 insns=1 stmt=0
// [cov] 813e4..813e4 insns=1 stmt=0
// [cov] 813e8..81418 insns=13 stmt=1
L_813e8:
this.w(v3dc)
// [cov] 8141c..81420 insns=2 stmt=0
// [cov] 81424..8144c insns=11 stmt=0
// [cov] 81450..81450 insns=1 stmt=0
// [cov] 81454..81454 insns=1 stmt=0
// [cov] 81458..81488 insns=13 stmt=1
L_81458:
Object v510 = this.r()
// [cov] 8148c..8148c insns=1 stmt=1
if (v3dc == 0) goto L_814a4
// [cov] 81490..814a0 insns=5 stmt=0
// [cov] 814a4..814a4 insns=1 stmt=1
L_814a4:
if (v510 == 0) goto L_8152c
// [cov] 814a8..814ac insns=2 stmt=0
// [cov] 814b0..814d8 insns=11 stmt=0
// [cov] 814dc..814dc insns=1 stmt=0
// [cov] 814e0..814e0 insns=1 stmt=0
// [cov] 814e4..81514 insns=13 stmt=1
L_814e4:
v510.n()
// [cov] 81518..81528 insns=5 stmt=0
// [cov] 8152c..81558 insns=12 stmt=1
L_8152c:
byte[] v5e0 = new byte[20]
// [cov] 8155c..81584 insns=11 stmt=1
SetByteArrayRegion(v5e0, 0)
// [cov] 81588..815b0 insns=11 stmt=0
    try {   // 受检区间 815b4..815b8，handler L_815f0
        // [cov] 815b4..815b4 insns=1 stmt=0
    } catch (java.lang.Exception e) {   // 815b4
        goto L_815f0;
    }
// [cov] 815b8..815b8 insns=1 stmt=0
// [cov] 815bc..815ec insns=13 stmt=1
L_815bc:
Object v674 = this.getPackageName()
// [cov] 815f0..815f8 insns=3 stmt=0
L_815f0:
// [cov] 815fc..81630 insns=14 stmt=1
L_815fc:
Object v6ac = exception
// [cov] 81634..81634 insns=1 stmt=1
if (!v6ac instanceof java.lang.Exception) goto L_81ff0
// [cov] 81638..81638 insns=1 stmt=1
L_81638:
if (v5e0 == 0) goto L_81650
// [cov] 8163c..8164c insns=5 stmt=0
// [cov] 81650..81654 insns=2 stmt=0
L_81650:
// [cov] 81658..81668 insns=5 stmt=0
    try {   // 受检区间 8166c..81670，handler L_816a0
        // [cov] 8166c..8166c insns=1 stmt=0
    } catch (java.lang.Exception e) {   // 8166c
        goto L_816a0;
    }
// [cov] 81670..81670 insns=1 stmt=0
// [cov] 81674..8169c insns=11 stmt=1
L_81674:
Object v724 = new c.c.a.z3.a
// [cov] 816a0..816d4 insns=14 stmt=1
L_816a0:
Object v750 = exception
// [cov] 816d8..816d8 insns=1 stmt=1
if (!v750 instanceof java.lang.Exception) goto L_81ff0
// [cov] 816dc..816e0 insns=2 stmt=0
L_816dc:
// [cov] 816e4..8170c insns=11 stmt=0
// [cov] 81710..81710 insns=1 stmt=0
// [cov] 81714..81714 insns=1 stmt=0
// [cov] 81718..81744 insns=12 stmt=0
L_81718:
// [cov] 81748..81748 insns=1 stmt=1
if (x24 == 0) goto L_81760
// [cov] 8174c..8175c insns=5 stmt=0
// [cov] 81760..81760 insns=1 stmt=1
L_81760:
if (x25 == 0) goto L_81778
// [cov] 81764..81774 insns=5 stmt=0
// [cov] 81778..81794 insns=8 stmt=2
L_81778:
String v830 = "smWBkeFvo/zBcBMtm/WKVA=="
if (this.t == 0) goto L_87318
// [cov] 81798..8179c insns=2 stmt=0
// [cov] 817a0..817c8 insns=11 stmt=0
// [cov] 817cc..817cc insns=1 stmt=0
// [cov] 817d0..817d0 insns=1 stmt=0
// [cov] 817d4..81808 insns=14 stmt=1
L_817d4:
Object v890 = this.t.a(v830)
// [cov] 8180c..81824 insns=7 stmt=0
// [cov] 81828..81850 insns=11 stmt=0
// [cov] 81854..81854 insns=1 stmt=0
// [cov] 81858..81858 insns=1 stmt=0
// [cov] 8185c..81888 insns=12 stmt=1
L_8185c:
this.s = v890
// [cov] 8188c..8188c insns=1 stmt=1
if (v890 == 0) goto L_818a4
// [cov] 81890..818a0 insns=5 stmt=0
// [cov] 818a4..818c4 insns=9 stmt=1
L_818a4:
String v95c = "localhost:5008"
// [cov] 818c8..818f0 insns=11 stmt=0
// [cov] 818f4..818f4 insns=1 stmt=0
// [cov] 818f8..818f8 insns=1 stmt=0
// [cov] 818fc..81928 insns=12 stmt=1
L_818fc:
this.r = v95c
// [cov] 8192c..8192c insns=1 stmt=1
if (v95c == 0) goto L_81944
// [cov] 81930..81940 insns=5 stmt=0
// [cov] 81944..81964 insns=9 stmt=1
L_81944:
String v9fc = "history"
// [cov] 81968..81990 insns=11 stmt=0
// [cov] 81994..81994 insns=1 stmt=0
// [cov] 81998..81998 insns=1 stmt=0
// [cov] 8199c..819d4 insns=15 stmt=1
L_8199c:
Object va5c = this.getSharedPreferences(v9fc)
// [cov] 819d8..819d8 insns=1 stmt=1
if (v830 == 0) goto L_819f0
// [cov] 819dc..819ec insns=5 stmt=0
// [cov] 819f0..819f4 insns=2 stmt=0
L_819f0:
// [cov] 819f8..81a20 insns=11 stmt=0
// [cov] 81a24..81a24 insns=1 stmt=0
// [cov] 81a28..81a28 insns=1 stmt=0
// [cov] 81a2c..81a58 insns=12 stmt=1
L_81a2c:
this.q = va5c
// [cov] 81a5c..81a5c insns=1 stmt=1
if (va5c == 0) goto L_81a74
// [cov] 81a60..81a70 insns=5 stmt=0
// [cov] 81a74..81a78 insns=2 stmt=0
L_81a74:
// [cov] 81a7c..81a8c insns=5 stmt=0
// [cov] 81a90..81a90 insns=1 stmt=0
// [cov] 81a94..81a94 insns=1 stmt=0
// [cov] 81a98..81ac0 insns=11 stmt=1
L_81a98:
Object vb48 = new java.util.ArrayList
// [cov] 81ac4..81ac4 insns=1 stmt=1
if (vb48 == 0) goto L_87318
// [cov] 81ac8..81acc insns=2 stmt=0
// [cov] 81ad0..81af8 insns=11 stmt=0
// [cov] 81afc..81afc insns=1 stmt=0
// [cov] 81b00..81b00 insns=1 stmt=0
// [cov] 81b04..81b30 insns=12 stmt=1
L_81b04:
vb48.<init>()
// [cov] 81b34..81b38 insns=2 stmt=0
// [cov] 81b3c..81b64 insns=11 stmt=0
// [cov] 81b68..81b68 insns=1 stmt=0
// [cov] 81b6c..81b6c insns=1 stmt=0
// [cov] 81b70..81b9c insns=12 stmt=1
L_81b70:
this.O = vb48
// [cov] 81ba0..81ba4 insns=2 stmt=0
// [cov] 81ba8..81bd0 insns=11 stmt=0
// [cov] 81bd4..81bd4 insns=1 stmt=0
// [cov] 81bd8..81bd8 insns=1 stmt=0
// [cov] 81bdc..81c08 insns=12 stmt=0
L_81bdc:
// [cov] 81c0c..81c20 insns=6 stmt=1
if (x22 == 0) goto L_81c38
// [cov] 81c24..81c34 insns=5 stmt=0
// [cov] 81c38..81c54 insns=8 stmt=2
L_81c38:
String vcf0 = <jstring>
if (this.q == 0) goto L_87318
// [cov] 81c58..81c5c insns=2 stmt=0
// [cov] 81c60..81c88 insns=11 stmt=0
// [cov] 81c8c..81c8c insns=1 stmt=0
// [cov] 81c90..81c90 insns=1 stmt=0
// [cov] 81c94..81cd0 insns=16 stmt=1
L_81c94:
Object vd58 = this.q.getString(v9fc, vcf0)
// [cov] 81cd4..81cd4 insns=1 stmt=1
if (v9fc == 0) goto L_81cec
// [cov] 81cd8..81ce8 insns=5 stmt=0
// [cov] 81cec..81d1c insns=13 stmt=2
L_81cec:
String vdb8 = ","
if (vd58 == 0) goto L_87318
// [cov] 81d20..81d24 insns=2 stmt=0
// [cov] 81d28..81d50 insns=11 stmt=0
// [cov] 81d54..81d54 insns=1 stmt=0
// [cov] 81d58..81d58 insns=1 stmt=0
// [cov] 81d5c..81d90 insns=14 stmt=1
L_81d5c:
Object ve18 = vd58.split(vdb8)
// [cov] 81d94..81dac insns=7 stmt=1
if (ve18 == 0) goto L_87318
// [cov] 81db0..81ddc insns=12 stmt=1
int ve64 = ve18.length
// [cov] 81de0..81de8 insns=3 stmt=1
if (ve64 < 1) goto L_823e8
// [cov] 81dec..81df4 insns=3 stmt=0
// [cov] 81df8..81e28 insns=13 stmt=1
L_81df8:
GetObjectArrayElement(ve18, 0)
// [cov] 81e2c..81e2c insns=1 stmt=1
if (x26 == 0) goto L_81e44
// [cov] 81e30..81e40 insns=5 stmt=0
// [cov] 81e44..81e44 insns=1 stmt=0
L_81e44:
// [cov] 81e48..81e4c insns=2 stmt=0
// [cov] 81e50..81e78 insns=11 stmt=0
// [cov] 81e7c..81e7c insns=1 stmt=0
// [cov] 81e80..81e80 insns=1 stmt=0
// [cov] 81e84..81eb4 insns=13 stmt=1
L_81e84:
boolean vf3c = env.isEmpty()
// [cov] 81eb8..81ebc insns=2 stmt=0
// [cov] 81ec0..81ec4 insns=2 stmt=1
goto L_81fc4
// [cov] 81ec8..81ecc insns=2 stmt=0
L_81ec8:
// [cov] 81ed0..81ef8 insns=11 stmt=0
// [cov] 81efc..81efc insns=1 stmt=0
// [cov] 81f00..81f00 insns=1 stmt=0
// [cov] 81f04..81f30 insns=12 stmt=0
L_81f04:
// [cov] 81f34..81f34 insns=1 stmt=1
if (x24 == 0) goto L_81f4c
// [cov] 81f38..81f48 insns=5 stmt=0
// [cov] 81f4c..81f50 insns=2 stmt=1
L_81f4c:
if (this.O == 0) goto L_87318
// [cov] 81f54..81f58 insns=2 stmt=0
// [cov] 81f5c..81f84 insns=11 stmt=0
// [cov] 81f88..81f88 insns=1 stmt=0
// [cov] 81f8c..81f8c insns=1 stmt=0
// [cov] 81f90..81fc0 insns=13 stmt=1
L_81f90:
boolean v104c = this.O.add(env)
// [cov] 81fc4..81fe8 insns=10 stmt=1
L_81fc4:
if (0 < ve64) goto L_81df8
// [cov] 81fec..81fec insns=1 stmt=1
goto L_823ec
// [cov] 81ff0..82018 insns=11 stmt=2
L_81ff0:
throw x26
goto L_87330
// [cov] 8201c..82020 insns=2 stmt=0
L_8201c:
// [cov] 82024..82034 insns=5 stmt=0
// [cov] 82038..82038 insns=1 stmt=0
// [cov] 8203c..82044 insns=3 stmt=1
goto L_815fc
// [cov] 82048..82048 insns=1 stmt=1
L_82048:
if (v724 == 0) goto L_821a0
// [cov] 8204c..82050 insns=2 stmt=0
// [cov] 82054..8207c insns=11 stmt=0
    try {   // 受检区间 82080..82194，handler L_816a0
        // [cov] 82080..82080 insns=1 stmt=0
        // [cov] 82084..82084 insns=1 stmt=0
        // [cov] 82088..820bc insns=14 stmt=1
L_82088:
        v724.<init>(2)
        // [cov] 820c0..820c4 insns=2 stmt=0
        // [cov] 820c8..820f0 insns=11 stmt=0
        // [cov] 820f4..820f4 insns=1 stmt=0
        // [cov] 820f8..820f8 insns=1 stmt=0
        // [cov] 820fc..82128 insns=12 stmt=1
L_820fc:
        this.t = v724
        // [cov] 8212c..82130 insns=2 stmt=0
        // [cov] 82134..8215c insns=11 stmt=0
        // [cov] 82160..82160 insns=1 stmt=0
        // [cov] 82164..82164 insns=1 stmt=0
        // [cov] 82168..82198 insns=13 stmt=1
L_82168:
        v724.b(this)
    } catch (java.lang.Exception e) {   // 82080
        goto L_816a0;
    }
// [cov] 8219c..8219c insns=1 stmt=1
goto L_816dc
// [cov] 821a0..821b4 insns=6 stmt=1
L_821a0:
throw new NullPointerException()
// [cov] 821b8..821b8 insns=1 stmt=1
goto L_816a0
// [cov] 821bc..821bc insns=1 stmt=0
L_821bc:
// [cov] 821c0..821e8 insns=11 stmt=1
L_821c0:
Object v1270 = new java.lang.String
// [cov] 821ec..821f0 insns=2 stmt=1
goto L_815fc
// [cov] 821f4..821f8 insns=2 stmt=0
L_821f4:
// [cov] 821fc..82224 insns=11 stmt=0
// [cov] 82228..82228 insns=1 stmt=0
// [cov] 8222c..82230 insns=2 stmt=1
goto L_815fc
// [cov] 82234..82234 insns=1 stmt=0
L_82234:
// [cov] 82238..82264 insns=12 stmt=0
L_82238:
    try {   // 受检区间 8225c..823c0，handler L_815fc
        // [cov] 82268..82268 insns=1 stmt=1
        if (v1270 == 0) goto L_823cc
        // [cov] 8226c..82270 insns=2 stmt=0
        // [cov] 82274..8229c insns=11 stmt=0
        // [cov] 822a0..822a0 insns=1 stmt=0
        // [cov] 822a4..822a4 insns=1 stmt=0
        // [cov] 822a8..822d8 insns=13 stmt=1
L_822a8:
        v1270.<init>(v5e0, lb8.UTF_8)
        // [cov] 822dc..822dc insns=1 stmt=1
        if (v674 == 0) goto L_823cc
        // [cov] 822e0..822e4 insns=2 stmt=0
        // [cov] 822e8..82310 insns=11 stmt=0
        // [cov] 82314..82314 insns=1 stmt=0
        // [cov] 82318..82318 insns=1 stmt=0
        // [cov] 8231c..82350 insns=14 stmt=1
L_8231c:
        boolean v13d8 = v674.equals(v1270)
        // [cov] 82354..82358 insns=2 stmt=0
        // [cov] 8235c..82360 insns=2 stmt=0
        // [cov] 82364..8238c insns=11 stmt=0
        // [cov] 82390..82390 insns=1 stmt=0
        // [cov] 82394..82394 insns=1 stmt=0
        // [cov] 82398..823c4 insns=12 stmt=1
L_82398:
        lc0.a()
    } catch (java.lang.Exception e) {   // 8225c
        goto L_815fc;
    }
// [cov] 823c8..823c8 insns=1 stmt=1
goto L_81638
// [cov] 823cc..823e0 insns=6 stmt=1
L_823cc:
throw new NullPointerException()
// [cov] 823e4..823e4 insns=1 stmt=1
goto L_815fc
// [cov] 823e8..823e8 insns=1 stmt=0
L_823e8:
// [cov] 823ec..823f0 insns=2 stmt=0
L_823ec:
// [cov] 823f4..8241c insns=11 stmt=0
// [cov] 82420..82420 insns=1 stmt=0
// [cov] 82424..82424 insns=1 stmt=0
// [cov] 82428..82460 insns=15 stmt=1
L_82428:
Object v14e8 = this.findViewById(2131296447)
// [cov] 82464..8247c insns=7 stmt=0
// [cov] 82480..82490 insns=5 stmt=0
// [cov] 82494..82494 insns=1 stmt=0
// [cov] 82498..82498 insns=1 stmt=0
// [cov] 8249c..824ac insns=5 stmt=1
L_8249c:
v14e8 = (android.widget.AutoCompleteTextView) v14e8
// [cov] 824b0..824b0 insns=1 stmt=0
// [cov] 824b4..824c8 insns=6 stmt=0
// [cov] 824cc..824d0 insns=2 stmt=0
// [cov] 824d4..824fc insns=11 stmt=0
// [cov] 82500..82500 insns=1 stmt=0
// [cov] 82504..82504 insns=1 stmt=0
// [cov] 82508..82534 insns=12 stmt=1
L_82508:
this.z = v14e8
// [cov] 82538..82538 insns=1 stmt=1
if (vdb8 == 0) goto L_82550
// [cov] 8253c..8254c insns=5 stmt=0
// [cov] 82550..82554 insns=2 stmt=0
L_82550:
// [cov] 82558..82568 insns=5 stmt=0
// [cov] 8256c..8256c insns=1 stmt=0
// [cov] 82570..82570 insns=1 stmt=0
// [cov] 82574..8259c insns=11 stmt=1
L_82574:
Object v1624 = new c.c.a.z2
// [cov] 825a0..825a0 insns=1 stmt=1
if (v1624 == 0) goto L_87318
// [cov] 825a4..825a8 insns=2 stmt=0
// [cov] 825ac..825d4 insns=11 stmt=0
// [cov] 825d8..825d8 insns=1 stmt=0
// [cov] 825dc..825dc insns=1 stmt=0
// [cov] 825e0..82610 insns=13 stmt=1
L_825e0:
v1624.<init>(this)
// [cov] 82614..82614 insns=1 stmt=1
if (v14e8 == 0) goto L_87318
// [cov] 82618..8261c insns=2 stmt=0
// [cov] 82620..82648 insns=11 stmt=0
// [cov] 8264c..8264c insns=1 stmt=0
// [cov] 82650..82650 insns=1 stmt=0
// [cov] 82654..82684 insns=13 stmt=1
L_82654:
v14e8.addTextChangedListener(v1624)
// [cov] 82688..826a0 insns=7 stmt=0
// [cov] 826a4..826b4 insns=5 stmt=0
// [cov] 826b8..826b8 insns=1 stmt=0
// [cov] 826bc..826bc insns=1 stmt=0
// [cov] 826c0..826e8 insns=11 stmt=1
L_826c0:
Object v1770 = new com.didjdk.adbhelper.ConnectActivity$c
// [cov] 826ec..826f0 insns=2 stmt=0
// [cov] 826f4..8271c insns=11 stmt=0
// [cov] 82720..82720 insns=1 stmt=0
// [cov] 82724..82724 insns=1 stmt=0
// [cov] 82728..82754 insns=12 stmt=0
L_82728:
// [cov] 82758..8276c insns=6 stmt=1
if (v1770 == 0) goto L_87318
// [cov] 82770..82774 insns=2 stmt=0
// [cov] 82778..827a0 insns=11 stmt=0
// [cov] 827a4..827a4 insns=1 stmt=0
// [cov] 827a8..827a8 insns=1 stmt=0
// [cov] 827ac..827e8 insns=16 stmt=1
L_827ac:
v1770.<init>(this, this, 2131492954, this.O)
// [cov] 827ec..827f0 insns=2 stmt=0
// [cov] 827f4..8281c insns=11 stmt=0
// [cov] 82820..82820 insns=1 stmt=0
// [cov] 82824..82824 insns=1 stmt=0
// [cov] 82828..82854 insns=12 stmt=1
L_82828:
this.N = v1770
// [cov] 82858..8285c insns=2 stmt=0
// [cov] 82860..82888 insns=11 stmt=0
// [cov] 8288c..8288c insns=1 stmt=0
// [cov] 82890..82890 insns=1 stmt=0
// [cov] 82894..828c0 insns=12 stmt=0
L_82894:
// [cov] 828c4..828c4 insns=1 stmt=1
if (this.O == 0) goto L_828dc
// [cov] 828c8..828d8 insns=5 stmt=0
// [cov] 828dc..828dc insns=1 stmt=1
L_828dc:
if (this.z == 0) goto L_87318
// [cov] 828e0..828e4 insns=2 stmt=0
// [cov] 828e8..82910 insns=11 stmt=0
// [cov] 82914..82914 insns=1 stmt=0
// [cov] 82918..82918 insns=1 stmt=0
// [cov] 8291c..8294c insns=13 stmt=1
L_8291c:
this.z.setAdapter(v1770)
// [cov] 82950..82954 insns=2 stmt=0
// [cov] 82958..82980 insns=11 stmt=0
// [cov] 82984..82984 insns=1 stmt=0
// [cov] 82988..82988 insns=1 stmt=0
// [cov] 8298c..829b8 insns=12 stmt=0
L_8298c:
// [cov] 829bc..829d0 insns=6 stmt=1
if (this.z == 0) goto L_87318
// [cov] 829d4..829d8 insns=2 stmt=0
// [cov] 829dc..82a04 insns=11 stmt=0
// [cov] 82a08..82a08 insns=1 stmt=0
// [cov] 82a0c..82a0c insns=1 stmt=0
// [cov] 82a10..82a44 insns=14 stmt=1
L_82a10:
this.z.setThreshold(1)
// [cov] 82a48..82a4c insns=2 stmt=0
// [cov] 82a50..82a78 insns=11 stmt=0
// [cov] 82a7c..82a7c insns=1 stmt=0
// [cov] 82a80..82a80 insns=1 stmt=0
// [cov] 82a84..82abc insns=15 stmt=1
L_82a84:
Object v1b44 = this.findViewById(2131296503)
// [cov] 82ac0..82aec insns=12 stmt=0
// [cov] 82af0..82b00 insns=5 stmt=0
// [cov] 82b04..82b04 insns=1 stmt=0
// [cov] 82b08..82b08 insns=1 stmt=0
// [cov] 82b0c..82b34 insns=11 stmt=1
L_82b0c:
Object v1bbc = new c.c.a.i
// [cov] 82b38..82b38 insns=1 stmt=1
if (v1bbc == 0) goto L_87318
// [cov] 82b3c..82b40 insns=2 stmt=0
// [cov] 82b44..82b6c insns=11 stmt=0
// [cov] 82b70..82b70 insns=1 stmt=0
// [cov] 82b74..82b74 insns=1 stmt=0
// [cov] 82b78..82ba8 insns=13 stmt=1
L_82b78:
v1bbc.<init>(this)
// [cov] 82bac..82bac insns=1 stmt=1
if (v1b44 == 0) goto L_87318
// [cov] 82bb0..82bb4 insns=2 stmt=0
// [cov] 82bb8..82be0 insns=11 stmt=0
// [cov] 82be4..82be4 insns=1 stmt=0
// [cov] 82be8..82be8 insns=1 stmt=0
// [cov] 82bec..82c1c insns=13 stmt=1
L_82bec:
v1b44.setOnClickListener(v1bbc)
// [cov] 82c20..82c24 insns=2 stmt=0
// [cov] 82c28..82c50 insns=11 stmt=0
// [cov] 82c54..82c54 insns=1 stmt=0
// [cov] 82c58..82c58 insns=1 stmt=0
// [cov] 82c5c..82c94 insns=15 stmt=1
L_82c5c:
Object v1d1c = this.findViewById(2131296539)
// [cov] 82c98..82cb0 insns=7 stmt=0
// [cov] 82cb4..82cc4 insns=5 stmt=0
// [cov] 82cc8..82cc8 insns=1 stmt=0
// [cov] 82ccc..82ccc insns=1 stmt=0
// [cov] 82cd0..82ce0 insns=5 stmt=1
L_82cd0:
v1d1c = (android.widget.ImageView) v1d1c
// [cov] 82ce4..82ce4 insns=1 stmt=0
// [cov] 82ce8..82cfc insns=6 stmt=0
// [cov] 82d00..82d18 insns=7 stmt=0
// [cov] 82d1c..82d2c insns=5 stmt=0
// [cov] 82d30..82d30 insns=1 stmt=0
// [cov] 82d34..82d34 insns=1 stmt=0
// [cov] 82d38..82d60 insns=11 stmt=1
L_82d38:
Object v1de8 = new c.c.a.g
// [cov] 82d64..82d64 insns=1 stmt=1
if (v1de8 == 0) goto L_87318
// [cov] 82d68..82d6c insns=2 stmt=0
// [cov] 82d70..82d98 insns=11 stmt=0
// [cov] 82d9c..82d9c insns=1 stmt=0
// [cov] 82da0..82da0 insns=1 stmt=0
// [cov] 82da4..82dd4 insns=13 stmt=1
L_82da4:
v1de8.<init>(this)
// [cov] 82dd8..82dd8 insns=1 stmt=1
if (v1d1c == 0) goto L_87318
// [cov] 82ddc..82de0 insns=2 stmt=0
// [cov] 82de4..82e0c insns=11 stmt=0
// [cov] 82e10..82e10 insns=1 stmt=0
// [cov] 82e14..82e14 insns=1 stmt=0
// [cov] 82e18..82e48 insns=13 stmt=1
L_82e18:
v1d1c.setOnClickListener(v1de8)
// [cov] 82e4c..82e50 insns=2 stmt=0
// [cov] 82e54..82e7c insns=11 stmt=0
// [cov] 82e80..82e80 insns=1 stmt=0
// [cov] 82e84..82e84 insns=1 stmt=0
// [cov] 82e88..82ebc insns=14 stmt=1
L_82e88:
Object v1f44 = this.findViewById(2131296352)
// [cov] 82ec0..82ed8 insns=7 stmt=0
// [cov] 82edc..82eec insns=5 stmt=0
// [cov] 82ef0..82ef0 insns=1 stmt=0
// [cov] 82ef4..82ef4 insns=1 stmt=0
// [cov] 82ef8..82f08 insns=5 stmt=1
L_82ef8:
v1f44 = (android.widget.Button) v1f44
// [cov] 82f0c..82f0c insns=1 stmt=0
// [cov] 82f10..82f24 insns=6 stmt=0
// [cov] 82f28..82f40 insns=7 stmt=0
// [cov] 82f44..82f54 insns=5 stmt=0
// [cov] 82f58..82f58 insns=1 stmt=0
// [cov] 82f5c..82f5c insns=1 stmt=0
// [cov] 82f60..82f88 insns=11 stmt=1
L_82f60:
Object v2010 = new c.c.a.o
// [cov] 82f8c..82f8c insns=1 stmt=1
if (v2010 == 0) goto L_87318
// [cov] 82f90..82f94 insns=2 stmt=0
// [cov] 82f98..82fc0 insns=11 stmt=0
// [cov] 82fc4..82fc4 insns=1 stmt=0
// [cov] 82fc8..82fc8 insns=1 stmt=0
// [cov] 82fcc..82ffc insns=13 stmt=1
L_82fcc:
v2010.<init>(this)
// [cov] 83000..83000 insns=1 stmt=1
if (v1f44 == 0) goto L_87318
// [cov] 83004..83008 insns=2 stmt=0
// [cov] 8300c..83034 insns=11 stmt=0
// [cov] 83038..83038 insns=1 stmt=0
// [cov] 8303c..8303c insns=1 stmt=0
// [cov] 83040..83070 insns=13 stmt=1
L_83040:
v1f44.setOnClickListener(v2010)
// [cov] 83074..83078 insns=2 stmt=0
// [cov] 8307c..830a4 insns=11 stmt=0
// [cov] 830a8..830a8 insns=1 stmt=0
// [cov] 830ac..830ac insns=1 stmt=0
// [cov] 830b0..830e8 insns=15 stmt=1
L_830b0:
Object v2170 = this.findViewById(2131296904)
// [cov] 830ec..83104 insns=7 stmt=0
// [cov] 83108..83118 insns=5 stmt=0
// [cov] 8311c..8311c insns=1 stmt=0
// [cov] 83120..83120 insns=1 stmt=0
// [cov] 83124..83134 insns=5 stmt=1
L_83124:
v2170 = (android.widget.TextView) v2170
// [cov] 83138..83138 insns=1 stmt=0
// [cov] 8313c..83150 insns=6 stmt=0
// [cov] 83154..83158 insns=2 stmt=0
// [cov] 8315c..83184 insns=11 stmt=0
// [cov] 83188..83188 insns=1 stmt=0
// [cov] 8318c..8318c insns=1 stmt=0
// [cov] 83190..831bc insns=12 stmt=1
L_83190:
this.L = v2170
// [cov] 831c0..831c0 insns=1 stmt=1
if (v2170 == 0) goto L_831d8
// [cov] 831c4..831d4 insns=5 stmt=0
// [cov] 831d8..831dc insns=2 stmt=0
L_831d8:
// [cov] 831e0..831f0 insns=5 stmt=0
// [cov] 831f4..831f4 insns=1 stmt=0
// [cov] 831f8..831f8 insns=1 stmt=0
// [cov] 831fc..83224 insns=11 stmt=1
L_831fc:
Object v22ac = new com.didjdk.adbhelper.ConnectActivity$b
// [cov] 83228..8322c insns=2 stmt=0
// [cov] 83230..83258 insns=11 stmt=0
// [cov] 8325c..8325c insns=1 stmt=0
// [cov] 83260..83260 insns=1 stmt=0
// [cov] 83264..83290 insns=12 stmt=0
L_83264:
// [cov] 83294..832a8 insns=6 stmt=1
if (v22ac == 0) goto L_87318
// [cov] 832ac..832b0 insns=2 stmt=0
// [cov] 832b4..832dc insns=11 stmt=0
// [cov] 832e0..832e0 insns=1 stmt=0
// [cov] 832e4..832e4 insns=1 stmt=0
// [cov] 832e8..83324 insns=16 stmt=1
L_832e8:
v22ac.<init>(this, this, 2131492946, this.E)
// [cov] 83328..8332c insns=2 stmt=0
// [cov] 83330..83358 insns=11 stmt=0
// [cov] 8335c..8335c insns=1 stmt=0
// [cov] 83360..83360 insns=1 stmt=0
// [cov] 83364..83390 insns=12 stmt=1
L_83364:
this.M = v22ac
// [cov] 83394..83398 insns=2 stmt=0
// [cov] 8339c..833c4 insns=11 stmt=0
// [cov] 833c8..833c8 insns=1 stmt=0
// [cov] 833cc..833cc insns=1 stmt=0
// [cov] 833d0..83408 insns=15 stmt=1
L_833d0:
Object v2490 = this.findViewById(2131296592)
// [cov] 8340c..83424 insns=7 stmt=0
// [cov] 83428..83438 insns=5 stmt=0
// [cov] 8343c..8343c insns=1 stmt=0
// [cov] 83440..83440 insns=1 stmt=0
// [cov] 83444..83454 insns=5 stmt=1
L_83444:
v2490 = (android.widget.ListView) v2490
// [cov] 83458..83458 insns=1 stmt=0
// [cov] 8345c..83470 insns=6 stmt=0
// [cov] 83474..83478 insns=2 stmt=0
// [cov] 8347c..834a4 insns=11 stmt=0
// [cov] 834a8..834a8 insns=1 stmt=0
// [cov] 834ac..834ac insns=1 stmt=0
// [cov] 834b0..834dc insns=12 stmt=0
L_834b0:
// [cov] 834e0..834e0 insns=1 stmt=1
if (this.E == 0) goto L_834f8
// [cov] 834e4..834f4 insns=5 stmt=0
// [cov] 834f8..834f8 insns=1 stmt=1
L_834f8:
if (v2490 == 0) goto L_87318
// [cov] 834fc..83500 insns=2 stmt=0
// [cov] 83504..8352c insns=11 stmt=0
// [cov] 83530..83530 insns=1 stmt=0
// [cov] 83534..83534 insns=1 stmt=0
// [cov] 83538..83568 insns=13 stmt=1
L_83538:
v2490.setAdapter(this.M)
// [cov] 8356c..8356c insns=1 stmt=1
if (this.M == 0) goto L_83584
// [cov] 83570..83580 insns=5 stmt=0
// [cov] 83584..83588 insns=2 stmt=0
L_83584:
// [cov] 8358c..8359c insns=5 stmt=0
// [cov] 835a0..835a0 insns=1 stmt=0
// [cov] 835a4..835a4 insns=1 stmt=0
// [cov] 835a8..835d0 insns=11 stmt=1
L_835a8:
Object v2658 = new c.c.a.p
// [cov] 835d4..835d4 insns=1 stmt=1
if (v2658 == 0) goto L_87318
// [cov] 835d8..835dc insns=2 stmt=0
// [cov] 835e0..83608 insns=11 stmt=0
// [cov] 8360c..8360c insns=1 stmt=0
// [cov] 83610..83610 insns=1 stmt=0
// [cov] 83614..83644 insns=13 stmt=1
L_83614:
v2658.<init>(this)
// [cov] 83648..8364c insns=2 stmt=0
// [cov] 83650..83678 insns=11 stmt=0
// [cov] 8367c..8367c insns=1 stmt=0
// [cov] 83680..83680 insns=1 stmt=0
// [cov] 83684..836b4 insns=13 stmt=1
L_83684:
v2490.setOnItemClickListener(v2658)
// [cov] 836b8..836bc insns=2 stmt=0
// [cov] 836c0..836e8 insns=11 stmt=0
// [cov] 836ec..836ec insns=1 stmt=0
// [cov] 836f0..836f0 insns=1 stmt=0
// [cov] 836f4..83724 insns=13 stmt=1
L_836f4:
l3b8.C(this)
// [cov] 83728..83740 insns=7 stmt=0
// [cov] 83744..83754 insns=5 stmt=0
// [cov] 83758..83758 insns=1 stmt=0
// [cov] 8375c..8375c insns=1 stmt=0
// [cov] 83760..83788 insns=11 stmt=1
L_83760:
Object v2810 = new c.c.a.r
// [cov] 8378c..8378c insns=1 stmt=1
if (v2810 == 0) goto L_87318
// [cov] 83790..83794 insns=2 stmt=0
// [cov] 83798..837c0 insns=11 stmt=0
// [cov] 837c4..837c4 insns=1 stmt=0
// [cov] 837c8..837c8 insns=1 stmt=0
// [cov] 837cc..837fc insns=13 stmt=1
L_837cc:
v2810.<init>(this)
// [cov] 83800..83804 insns=2 stmt=0
// [cov] 83808..83830 insns=11 stmt=0
// [cov] 83834..83834 insns=1 stmt=0
// [cov] 83838..83838 insns=1 stmt=0
// [cov] 8383c..8386c insns=13 stmt=1
L_8383c:
this.runOnUiThread(v2810)
// [cov] 83870..83888 insns=7 stmt=0
// [cov] 8388c..8389c insns=5 stmt=0
// [cov] 838a0..838a0 insns=1 stmt=0
// [cov] 838a4..838a4 insns=1 stmt=0
// [cov] 838a8..838d0 insns=11 stmt=1
L_838a8:
Object v2958 = new java.io.File
// [cov] 838d4..838d8 insns=2 stmt=0
// [cov] 838dc..83904 insns=11 stmt=0
// [cov] 83908..83908 insns=1 stmt=0
// [cov] 8390c..8390c insns=1 stmt=0
// [cov] 83910..83940 insns=13 stmt=1
L_83910:
Object v29c8 = this.getFilesDir()
// [cov] 83944..8395c insns=7 stmt=1
if (vcf0 == 0) goto L_83974
// [cov] 83960..83970 insns=5 stmt=0
// [cov] 83974..83990 insns=8 stmt=2
L_83974:
String v2a2c = "icons"
if (v2958 == 0) goto L_87318
// [cov] 83994..83998 insns=2 stmt=0
// [cov] 8399c..839c4 insns=11 stmt=0
// [cov] 839c8..839c8 insns=1 stmt=0
// [cov] 839cc..839cc insns=1 stmt=0
// [cov] 839d0..83a08 insns=15 stmt=1
L_839d0:
v2958.<init>(v29c8, v2a2c)
// [cov] 83a0c..83a10 insns=2 stmt=0
// [cov] 83a14..83a3c insns=11 stmt=0
// [cov] 83a40..83a40 insns=1 stmt=0
// [cov] 83a44..83a44 insns=1 stmt=0
// [cov] 83a48..83a78 insns=13 stmt=1
L_83a48:
boolean v2b00 = v2958.isDirectory()
// [cov] 83a7c..83a80 insns=2 stmt=0
// [cov] 83a84..83a88 insns=2 stmt=0
// [cov] 83a8c..83ab4 insns=11 stmt=0
// [cov] 83ab8..83ab8 insns=1 stmt=0
// [cov] 83abc..83abc insns=1 stmt=0
// [cov] 83ac0..83aec insns=12 stmt=1
L_83ac0:
boolean v2b78 = v2958.delete()
// [cov] 83af0..83af4 insns=2 stmt=0
L_83af0:
// [cov] 83af8..83b20 insns=11 stmt=0
// [cov] 83b24..83b24 insns=1 stmt=0
// [cov] 83b28..83b28 insns=1 stmt=0
// [cov] 83b2c..83b5c insns=13 stmt=1
L_83b2c:
boolean v2be4 = v2958.exists()
// [cov] 83b60..83b64 insns=2 stmt=0
// [cov] 83b68..83b6c insns=2 stmt=0
// [cov] 83b70..83b98 insns=11 stmt=0
// [cov] 83b9c..83b9c insns=1 stmt=0
// [cov] 83ba0..83ba0 insns=1 stmt=0
// [cov] 83ba4..83bd0 insns=12 stmt=1
L_83ba4:
boolean v2c5c = v2958.mkdir()
// [cov] 83bd4..83bd8 insns=2 stmt=0
L_83bd4:
// [cov] 83bdc..83c04 insns=11 stmt=0
// [cov] 83c08..83c08 insns=1 stmt=0
// [cov] 83c0c..83c0c insns=1 stmt=0
// [cov] 83c10..83c44 insns=14 stmt=1
L_83c10:
Object v2ccc = l3a0.a(this)
// [cov] 83c48..83c5c insns=6 stmt=1
if (v29c8 == 0) goto L_83c74
// [cov] 83c60..83c70 insns=5 stmt=0
// [cov] 83c74..83c90 insns=8 stmt=2
L_83c74:
String v2d2c = "app_version"
if (v2ccc == 0) goto L_87318
// [cov] 83c94..83c98 insns=2 stmt=0
// [cov] 83c9c..83cc4 insns=11 stmt=0
// [cov] 83cc8..83cc8 insns=1 stmt=0
// [cov] 83ccc..83ccc insns=1 stmt=0
// [cov] 83cd0..83d0c insns=16 stmt=1
L_83cd0:
int v2d94 = v2ccc.getInt(v2d2c)
// [cov] 83d10..83d1c insns=4 stmt=0
// [cov] 83d20..83d48 insns=11 stmt=0
// [cov] 83d4c..83d4c insns=1 stmt=0
// [cov] 83d50..83d50 insns=1 stmt=0
// [cov] 83d54..83d80 insns=12 stmt=0
L_83d54:
// [cov] 83d84..83d84 insns=1 stmt=1
if (x23 == 0) goto L_83d9c
// [cov] 83d88..83d98 insns=5 stmt=0
// [cov] 83d9c..83da0 insns=2 stmt=1
L_83d9c:
if (? == 0) goto L_83db8
// [cov] 83da4..83db4 insns=5 stmt=0
// [cov] 83db8..83dd4 insns=8 stmt=2
L_83db8:
String v2e70 = "t2SV"
if (this.t == 0) goto L_87318
// [cov] 83dd8..83ddc insns=2 stmt=0
// [cov] 83de0..83e08 insns=11 stmt=0
// [cov] 83e0c..83e0c insns=1 stmt=0
// [cov] 83e10..83e10 insns=1 stmt=0
// [cov] 83e14..83e48 insns=14 stmt=1
L_83e14:
Object v2ed0 = this.t.a(v2e70)
// [cov] 83e4c..83e64 insns=7 stmt=0
// [cov] 83e68..83e90 insns=11 stmt=0
// [cov] 83e94..83e94 insns=1 stmt=0
// [cov] 83e98..83e98 insns=1 stmt=0
// [cov] 83e9c..83ec8 insns=12 stmt=0
L_83e9c:
// [cov] 83ecc..83ecc insns=1 stmt=1
if (this.t == 0) goto L_87318
// [cov] 83ed0..83ed4 insns=2 stmt=0
// [cov] 83ed8..83f00 insns=11 stmt=0
// [cov] 83f04..83f04 insns=1 stmt=0
// [cov] 83f08..83f08 insns=1 stmt=0
// [cov] 83f0c..83f40 insns=14 stmt=1
L_83f0c:
Object v2fc8 = this.t.a(v2e70)
// [cov] 83f44..83f44 insns=1 stmt=1
if (v2e70 == 0) goto L_83f5c
// [cov] 83f48..83f58 insns=5 stmt=0
// [cov] 83f5c..83f60 insns=2 stmt=0
L_83f5c:
// [cov] 83f64..83f8c insns=11 stmt=0
// [cov] 83f90..83f90 insns=1 stmt=0
// [cov] 83f94..83f94 insns=1 stmt=0
// [cov] 83f98..83fd4 insns=16 stmt=1
L_83f98:
boolean v305c = l3b8.g(this)
// [cov] 83fd8..83fdc insns=2 stmt=0
// [cov] 83fe0..83fe4 insns=2 stmt=0
// [cov] 83fe8..84010 insns=11 stmt=0
// [cov] 84014..84014 insns=1 stmt=0
// [cov] 84018..84018 insns=1 stmt=0
// [cov] 8401c..84048 insns=12 stmt=0
L_8401c:
// [cov] 8404c..8404c insns=1 stmt=1
if (v2ed0 == 0) goto L_84064
// [cov] 84050..84060 insns=5 stmt=0
// [cov] 84064..84064 insns=1 stmt=1
L_84064:
if (v2fc8 == 0) goto L_8407c
// [cov] 84068..84078 insns=5 stmt=0
// [cov] 8407c..84098 insns=8 stmt=2
L_8407c:
String v3134 = "pWOFm/Jzj6+Jbl4tig=="
if (this.t == 0) goto L_8678c
// [cov] 8409c..840a0 insns=2 stmt=0
// [cov] 840a4..840cc insns=11 stmt=0
// [cov] 840d0..840d0 insns=1 stmt=0
// [cov] 840d4..840d4 insns=1 stmt=0
// [cov] 840d8..8410c insns=14 stmt=1
L_840d8:
Object v3194 = this.t.a(v3134)
// [cov] 84110..84128 insns=7 stmt=0
// [cov] 8412c..84154 insns=11 stmt=0
// [cov] 84158..84158 insns=1 stmt=0
// [cov] 8415c..8415c insns=1 stmt=0
// [cov] 84160..8418c insns=12 stmt=0
L_84160:
// [cov] 84190..841a4 insns=6 stmt=1
if (this.t == 0) goto L_8678c
// [cov] 841a8..841ac insns=2 stmt=0
// [cov] 841b0..841d8 insns=11 stmt=0
// [cov] 841dc..841dc insns=1 stmt=0
// [cov] 841e0..841e0 insns=1 stmt=0
// [cov] 841e4..84218 insns=14 stmt=1
L_841e4:
Object v32a0 = this.t.a(v3134)
// [cov] 8421c..8421c insns=1 stmt=1
if (v3134 == 0) goto L_84234
// [cov] 84220..84230 insns=5 stmt=0
// [cov] 84234..84238 insns=2 stmt=0
L_84234:
// [cov] 8423c..84264 insns=11 stmt=0
// [cov] 84268..84268 insns=1 stmt=0
// [cov] 8426c..8426c insns=1 stmt=0
// [cov] 84270..842ac insns=16 stmt=1
L_84270:
boolean v3334 = l3b8.g(this)
// [cov] 842b0..842b4 insns=2 stmt=0
// [cov] 842b8..842bc insns=2 stmt=0
// [cov] 842c0..842e8 insns=11 stmt=0
// [cov] 842ec..842ec insns=1 stmt=0
// [cov] 842f0..842f0 insns=1 stmt=0
// [cov] 842f4..84320 insns=12 stmt=0
L_842f4:
// [cov] 84324..84324 insns=1 stmt=1
if (v32a0 == 0) goto L_8433c
// [cov] 84328..84338 insns=5 stmt=0
// [cov] 8433c..8436c insns=13 stmt=2
L_8433c:
String v3408 = "pWWFjud4"
if (this.t == 0) goto L_8678c
// [cov] 84370..84374 insns=2 stmt=0
// [cov] 84378..843a0 insns=11 stmt=0
// [cov] 843a4..843a4 insns=1 stmt=0
// [cov] 843a8..843a8 insns=1 stmt=0
// [cov] 843ac..843e0 insns=14 stmt=1
L_843ac:
Object v3468 = this.t.a(v3408)
// [cov] 843e4..843fc insns=7 stmt=0
// [cov] 84400..84428 insns=11 stmt=0
// [cov] 8442c..8442c insns=1 stmt=0
// [cov] 84430..84430 insns=1 stmt=0
// [cov] 84434..8447c insns=19 stmt=1
L_84434:
boolean v3504 = l3b8.h(this)
// [cov] 84480..84484 insns=2 stmt=0
// [cov] 84488..8448c insns=2 stmt=0
// [cov] 84490..844b8 insns=11 stmt=0
// [cov] 844bc..844bc insns=1 stmt=0
// [cov] 844c0..844c0 insns=1 stmt=0
// [cov] 844c4..844f0 insns=12 stmt=0
L_844c4:
// [cov] 844f4..844f4 insns=1 stmt=1
if (v3468 == 0) goto L_8450c
// [cov] 844f8..84508 insns=5 stmt=0
// [cov] 8450c..8450c insns=1 stmt=1
L_8450c:
if (v3408 == 0) goto L_84524
// [cov] 84510..84520 insns=5 stmt=0
// [cov] 84524..84540 insns=8 stmt=2
L_84524:
String v35dc = "tS6WiOk="
if (this.t == 0) goto L_8678c
// [cov] 84544..84548 insns=2 stmt=0
// [cov] 8454c..84574 insns=11 stmt=0
// [cov] 84578..84578 insns=1 stmt=0
// [cov] 8457c..8457c insns=1 stmt=0
// [cov] 84580..845b4 insns=14 stmt=1
L_84580:
Object v363c = this.t.a(v35dc)
// [cov] 845b8..845d0 insns=7 stmt=0
// [cov] 845d4..845fc insns=11 stmt=0
// [cov] 84600..84600 insns=1 stmt=0
// [cov] 84604..84604 insns=1 stmt=0
// [cov] 84608..84648 insns=17 stmt=1
L_84608:
boolean v36d0 = l3b8.h(this)
// [cov] 8464c..84650 insns=2 stmt=0
// [cov] 84654..84654 insns=1 stmt=1
if (v3194 == 0) goto L_8466c
// [cov] 84658..84668 insns=5 stmt=0
// [cov] 8466c..8468c insns=9 stmt=1
L_8466c:
String v3724 = "fastboot"
// [cov] 84690..846b8 insns=11 stmt=0
// [cov] 846bc..846bc insns=1 stmt=0
// [cov] 846c0..846c0 insns=1 stmt=0
// [cov] 846c4..84700 insns=16 stmt=1
L_846c4:
boolean v3788 = l3b8.g(this)
// [cov] 84704..84708 insns=2 stmt=0
// [cov] 8470c..84710 insns=2 stmt=0
// [cov] 84714..8473c insns=11 stmt=0
// [cov] 84740..84740 insns=1 stmt=0
// [cov] 84744..84744 insns=1 stmt=0
// [cov] 84748..8477c insns=14 stmt=1
L_84748:
Object v3804 = l3a0.a(this)
// [cov] 84780..84780 insns=1 stmt=1
if (? == 0) goto L_84798
// [cov] 84784..84794 insns=5 stmt=0
// [cov] 84798..84798 insns=1 stmt=1
L_84798:
if (v3804 == 0) goto L_8678c
// [cov] 8479c..847a0 insns=2 stmt=0
// [cov] 847a4..847cc insns=11 stmt=0
// [cov] 847d0..847d0 insns=1 stmt=0
// [cov] 847d4..847d4 insns=1 stmt=0
// [cov] 847d8..84808 insns=13 stmt=1
L_847d8:
Object v3890 = v3804.edit()
// [cov] 8480c..84820 insns=6 stmt=1
if (v3890 == 0) goto L_8678c
// [cov] 84824..84828 insns=2 stmt=0
// [cov] 8482c..84854 insns=11 stmt=0
// [cov] 84858..84858 insns=1 stmt=0
// [cov] 8485c..8485c insns=1 stmt=0
// [cov] 84860..848a0 insns=17 stmt=1
L_84860:
Object v3928 = v3890.putInt(v2d2c, 15)
// [cov] 848a4..848b8 insns=6 stmt=1
if (v3928 == 0) goto L_8678c
// [cov] 848bc..848c0 insns=2 stmt=0
// [cov] 848c4..848ec insns=11 stmt=0
// [cov] 848f0..848f0 insns=1 stmt=0
// [cov] 848f4..848f4 insns=1 stmt=0
// [cov] 848f8..84924 insns=12 stmt=1
L_848f8:
v3928.apply()
// [cov] 84928..84940 insns=7 stmt=0
// [cov] 84944..84954 insns=5 stmt=0
// [cov] 84958..84958 insns=1 stmt=0
// [cov] 8495c..8495c insns=1 stmt=0
// [cov] 84960..84988 insns=11 stmt=1
L_84960:
Object v3a10 = new c.c.a.r3
// [cov] 8498c..8498c insns=1 stmt=1
if (v3a10 == 0) goto L_8678c
// [cov] 84990..84994 insns=2 stmt=0
// [cov] 84998..849c0 insns=11 stmt=0
// [cov] 849c4..849c4 insns=1 stmt=0
// [cov] 849c8..849c8 insns=1 stmt=0
// [cov] 849cc..849fc insns=13 stmt=1
L_849cc:
v3a10.<init>(this)
// [cov] 84a00..84a04 insns=2 stmt=0
// [cov] 84a08..84a30 insns=11 stmt=0
// [cov] 84a34..84a34 insns=1 stmt=0
// [cov] 84a38..84a38 insns=1 stmt=0
// [cov] 84a3c..84a68 insns=12 stmt=1
L_84a3c:
this.I = v3a10
// [cov] 84a6c..84a84 insns=7 stmt=0
// [cov] 84a88..84a98 insns=5 stmt=0
// [cov] 84a9c..84a9c insns=1 stmt=0
// [cov] 84aa0..84aa0 insns=1 stmt=0
// [cov] 84aa4..84acc insns=11 stmt=1
L_84aa4:
Object v3b54 = new android.os.Handler
// [cov] 84ad0..84ad4 insns=2 stmt=1
if (v2d2c == 0) goto L_84aec
// [cov] 84ad8..84ae8 insns=5 stmt=0
// [cov] 84aec..84af0 insns=2 stmt=0
L_84aec:
// [cov] 84af4..84b04 insns=5 stmt=0
// [cov] 84b08..84b08 insns=1 stmt=0
// [cov] 84b0c..84b0c insns=1 stmt=0
// [cov] 84b10..84b38 insns=11 stmt=1
L_84b10:
Object v3bc0 = new c.c.a.t
// [cov] 84b3c..84b3c insns=1 stmt=1
if (v3bc0 == 0) goto L_8678c
// [cov] 84b40..84b44 insns=2 stmt=0
// [cov] 84b48..84b70 insns=11 stmt=0
// [cov] 84b74..84b74 insns=1 stmt=0
// [cov] 84b78..84b78 insns=1 stmt=0
// [cov] 84b7c..84bac insns=13 stmt=1
L_84b7c:
v3bc0.<init>(this)
// [cov] 84bb0..84bb0 insns=1 stmt=1
if (v3b54 == 0) goto L_8678c
// [cov] 84bb4..84bb8 insns=2 stmt=0
// [cov] 84bbc..84be4 insns=11 stmt=0
// [cov] 84be8..84be8 insns=1 stmt=0
// [cov] 84bec..84bec insns=1 stmt=0
// [cov] 84bf0..84c20 insns=13 stmt=1
L_84bf0:
v3b54.<init>(v3bc0)
// [cov] 84c24..84c28 insns=2 stmt=0
// [cov] 84c2c..84c54 insns=11 stmt=0
// [cov] 84c58..84c58 insns=1 stmt=0
// [cov] 84c5c..84c5c insns=1 stmt=0
// [cov] 84c60..84c8c insns=12 stmt=1
L_84c60:
v3a10.j = v3b54
// [cov] 84c90..84ca8 insns=7 stmt=0
// [cov] 84cac..84cbc insns=5 stmt=0
// [cov] 84cc0..84cc0 insns=1 stmt=0
// [cov] 84cc4..84cc4 insns=1 stmt=0
// [cov] 84cc8..84cf0 insns=11 stmt=1
L_84cc8:
Object v3d78 = new c.c.a.r3
// [cov] 84cf4..84cf4 insns=1 stmt=1
if (v3d78 == 0) goto L_8678c
// [cov] 84cf8..84cfc insns=2 stmt=0
// [cov] 84d00..84d28 insns=11 stmt=0
// [cov] 84d2c..84d2c insns=1 stmt=0
// [cov] 84d30..84d30 insns=1 stmt=0
// [cov] 84d34..84d64 insns=13 stmt=1
L_84d34:
v3d78.<init>(this)
// [cov] 84d68..84d6c insns=2 stmt=0
// [cov] 84d70..84d98 insns=11 stmt=0
// [cov] 84d9c..84d9c insns=1 stmt=0
// [cov] 84da0..84da0 insns=1 stmt=0
// [cov] 84da4..84dd0 insns=12 stmt=1
L_84da4:
this.J = v3d78
// [cov] 84dd4..84dec insns=7 stmt=0
// [cov] 84df0..84e00 insns=5 stmt=0
// [cov] 84e04..84e04 insns=1 stmt=0
// [cov] 84e08..84e08 insns=1 stmt=0
// [cov] 84e0c..84e34 insns=11 stmt=1
L_84e0c:
Object v3ebc = new android.os.Handler
// [cov] 84e38..84e50 insns=7 stmt=0
// [cov] 84e54..84e64 insns=5 stmt=0
// [cov] 84e68..84e68 insns=1 stmt=0
// [cov] 84e6c..84e6c insns=1 stmt=0
// [cov] 84e70..84e98 insns=11 stmt=1
L_84e70:
Object v3f20 = new c.c.a.k
// [cov] 84e9c..84e9c insns=1 stmt=1
if (v3f20 == 0) goto L_8678c
// [cov] 84ea0..84ea4 insns=2 stmt=0
// [cov] 84ea8..84ed0 insns=11 stmt=0
// [cov] 84ed4..84ed4 insns=1 stmt=0
// [cov] 84ed8..84ed8 insns=1 stmt=0
// [cov] 84edc..84f0c insns=13 stmt=1
L_84edc:
v3f20.<init>(this)
// [cov] 84f10..84f10 insns=1 stmt=1
if (v3ebc == 0) goto L_8678c
// [cov] 84f14..84f18 insns=2 stmt=0
// [cov] 84f1c..84f44 insns=11 stmt=0
// [cov] 84f48..84f48 insns=1 stmt=0
// [cov] 84f4c..84f4c insns=1 stmt=0
// [cov] 84f50..84f80 insns=13 stmt=1
L_84f50:
v3ebc.<init>(v3f20)
// [cov] 84f84..84f88 insns=2 stmt=0
// [cov] 84f8c..84fb4 insns=11 stmt=0
// [cov] 84fb8..84fb8 insns=1 stmt=0
// [cov] 84fbc..84fbc insns=1 stmt=0
// [cov] 84fc0..84fec insns=12 stmt=1
L_84fc0:
v3d78.j = v3ebc
// [cov] 84ff0..84ff4 insns=2 stmt=0
// [cov] 84ff8..85020 insns=11 stmt=0
// [cov] 85024..85024 insns=1 stmt=0
// [cov] 85028..85028 insns=1 stmt=0
// [cov] 8502c..85058 insns=12 stmt=0
L_8502c:
// [cov] 8505c..850a4 insns=19 stmt=1
String v413c = "pm path com.didjdk.adbhelper 2>/dev/null;echo "
// [cov] 850a8..850d0 insns=11 stmt=0
// [cov] 850d4..850d4 insns=1 stmt=0
// [cov] 850d8..850d8 insns=1 stmt=0
// [cov] 850dc..85110 insns=14 stmt=1
L_850dc:
Object v4198 = l370.e(v413c)
// [cov] 85114..85114 insns=1 stmt=1
if (v413c == 0) goto L_8512c
// [cov] 85118..85128 insns=5 stmt=0
// [cov] 8512c..85144 insns=7 stmt=0
L_8512c:
// [cov] 85148..85170 insns=11 stmt=0
// [cov] 85174..85174 insns=1 stmt=0
// [cov] 85178..85178 insns=1 stmt=0
// [cov] 8517c..851a8 insns=12 stmt=0
L_8517c:
// [cov] 851ac..851b0 insns=2 stmt=0
// [cov] 851b4..851dc insns=11 stmt=0
// [cov] 851e0..851e0 insns=1 stmt=0
// [cov] 851e4..851e4 insns=1 stmt=0
// [cov] 851e8..8521c insns=14 stmt=1
L_851e8:
l370.g(v4198, ld0.X, this.J)
// [cov] 85220..85224 insns=2 stmt=0
// [cov] 85228..85250 insns=11 stmt=0
// [cov] 85254..85254 insns=1 stmt=0
// [cov] 85258..85258 insns=1 stmt=0
// [cov] 8525c..85288 insns=12 stmt=0
L_8525c:
// [cov] 8528c..8528c insns=1 stmt=1
if (this.J == 0) goto L_852a4
// [cov] 85290..852a0 insns=5 stmt=0
// [cov] 852a4..852a4 insns=1 stmt=1
L_852a4:
if (v4198 == 0) goto L_852bc
// [cov] 852a8..852b8 insns=5 stmt=0
// [cov] 852bc..852d8 insns=8 stmt=2
L_852bc:
String v4374 = "t2SV2A=="
if (this.t == 0) goto L_8678c
// [cov] 852dc..852e0 insns=2 stmt=0
// [cov] 852e4..8530c insns=11 stmt=0
// [cov] 85310..85310 insns=1 stmt=0
// [cov] 85314..85314 insns=1 stmt=0
// [cov] 85318..8534c insns=14 stmt=1
L_85318:
Object v43d4 = this.t.a(v4374)
// [cov] 85350..85368 insns=7 stmt=0
// [cov] 8536c..85394 insns=11 stmt=0
// [cov] 85398..85398 insns=1 stmt=0
// [cov] 8539c..8539c insns=1 stmt=0
// [cov] 853a0..853cc insns=12 stmt=1
L_853a0:
this.w = v43d4
// [cov] 853d0..853d4 insns=2 stmt=0
// [cov] 853d8..85400 insns=11 stmt=0
// [cov] 85404..85404 insns=1 stmt=0
// [cov] 85408..85408 insns=1 stmt=0
// [cov] 8540c..85438 insns=12 stmt=0
L_8540c:
// [cov] 8543c..8543c insns=1 stmt=1
if (v43d4 == 0) goto L_85454
// [cov] 85440..85450 insns=5 stmt=0
// [cov] 85454..85454 insns=1 stmt=1
L_85454:
if (v4374 == 0) goto L_8546c
// [cov] 85458..85468 insns=5 stmt=0
// [cov] 8546c..85470 insns=2 stmt=0
L_8546c:
// [cov] 85474..85484 insns=5 stmt=0
// [cov] 85488..85488 insns=1 stmt=0
// [cov] 8548c..8548c insns=1 stmt=0
// [cov] 85490..854b8 insns=11 stmt=1
L_85490:
Object v4540 = new java.lang.StringBuilder
// [cov] 854bc..854bc insns=1 stmt=1
if (v4540 == 0) goto L_8678c
// [cov] 854c0..854c4 insns=2 stmt=0
// [cov] 854c8..854f0 insns=11 stmt=0
// [cov] 854f4..854f4 insns=1 stmt=0
// [cov] 854f8..854f8 insns=1 stmt=0
// [cov] 854fc..85528 insns=12 stmt=1
L_854fc:
v4540.<init>()
// [cov] 8552c..85530 insns=2 stmt=0
// [cov] 85534..8555c insns=11 stmt=0
// [cov] 85560..85560 insns=1 stmt=0
// [cov] 85564..85564 insns=1 stmt=0
// [cov] 85568..85594 insns=12 stmt=0
L_85568:
// [cov] 85598..85598 insns=1 stmt=1
if (ld0.X == 0) goto L_855b0
// [cov] 8559c..855ac insns=5 stmt=0
// [cov] 855b0..855b4 insns=2 stmt=0
L_855b0:
// [cov] 855b8..855e0 insns=11 stmt=0
// [cov] 855e4..855e4 insns=1 stmt=0
// [cov] 855e8..855e8 insns=1 stmt=0
// [cov] 855ec..85620 insns=14 stmt=1
L_855ec:
Object v46a8 = v4540.append(this.w)
// [cov] 85624..85624 insns=1 stmt=1
if (v46a8 == 0) goto L_8563c
// [cov] 85628..85638 insns=5 stmt=0
// [cov] 8563c..8563c insns=1 stmt=1
L_8563c:
if (this.w == 0) goto L_85654
// [cov] 85640..85650 insns=5 stmt=0
// [cov] 85654..85674 insns=9 stmt=1
L_85654:
String v470c = "kill-server 2>&1;"
// [cov] 85678..856a0 insns=11 stmt=0
// [cov] 856a4..856a4 insns=1 stmt=0
// [cov] 856a8..856a8 insns=1 stmt=0
// [cov] 856ac..856e0 insns=14 stmt=1
L_856ac:
Object v4768 = v4540.append(v470c)
// [cov] 856e4..856e4 insns=1 stmt=1
if (v4768 == 0) goto L_856fc
// [cov] 856e8..856f8 insns=5 stmt=0
// [cov] 856fc..85700 insns=2 stmt=0
L_856fc:
// [cov] 85704..8572c insns=11 stmt=0
// [cov] 85730..85730 insns=1 stmt=0
// [cov] 85734..85734 insns=1 stmt=0
// [cov] 85738..85764 insns=12 stmt=0
L_85738:
// [cov] 85768..85768 insns=1 stmt=1
if (v470c == 0) goto L_85780
// [cov] 8576c..8577c insns=5 stmt=0
// [cov] 85780..85784 insns=2 stmt=0
L_85780:
// [cov] 85788..857b0 insns=11 stmt=0
// [cov] 857b4..857b4 insns=1 stmt=0
// [cov] 857b8..857b8 insns=1 stmt=0
// [cov] 857bc..857f0 insns=14 stmt=1
L_857bc:
Object v4878 = v4540.append(this.w)
// [cov] 857f4..857f4 insns=1 stmt=1
if (v4878 == 0) goto L_8580c
// [cov] 857f8..85808 insns=5 stmt=0
// [cov] 8580c..8580c insns=1 stmt=1
L_8580c:
if (this.w == 0) goto L_85824
// [cov] 85810..85820 insns=5 stmt=0
// [cov] 85824..85844 insns=9 stmt=1
L_85824:
String v48dc = "start-server 2>&1;echo "
// [cov] 85848..85870 insns=11 stmt=0
// [cov] 85874..85874 insns=1 stmt=0
// [cov] 85878..85878 insns=1 stmt=0
// [cov] 8587c..858b0 insns=14 stmt=1
L_8587c:
Object v4938 = v4540.append(v48dc)
// [cov] 858b4..858b4 insns=1 stmt=1
if (v4938 == 0) goto L_858cc
// [cov] 858b8..858c8 insns=5 stmt=0
// [cov] 858cc..858cc insns=1 stmt=1
L_858cc:
if (v48dc == 0) goto L_858e4
// [cov] 858d0..858e0 insns=5 stmt=0
// [cov] 858e4..858e8 insns=2 stmt=0
L_858e4:
// [cov] 858ec..85914 insns=11 stmt=0
// [cov] 85918..85918 insns=1 stmt=0
// [cov] 8591c..8591c insns=1 stmt=0
// [cov] 85920..8594c insns=12 stmt=0
L_85920:
// [cov] 85950..85954 insns=2 stmt=0
// [cov] 85958..85980 insns=11 stmt=0
// [cov] 85984..85984 insns=1 stmt=0
// [cov] 85988..85988 insns=1 stmt=0
// [cov] 8598c..859c4 insns=15 stmt=1
L_8598c:
l370.g(v4540, ld0.V, this.I)
// [cov] 859c8..859c8 insns=1 stmt=1
goto L_859d0
// [cov] 859cc..859cc insns=1 stmt=0
L_859cc:
// [cov] 859d0..859d4 insns=2 stmt=0
L_859d0:
// [cov] 859d8..85a00 insns=11 stmt=0
// [cov] 85a04..85a04 insns=1 stmt=0
// [cov] 85a08..85a08 insns=1 stmt=0
// [cov] 85a0c..85a40 insns=14 stmt=1
L_85a0c:
Object v4ac8 = l3a0.a(this)
// [cov] 85a44..85a44 insns=1 stmt=1
if (x21 == 0) goto L_85a5c
// [cov] 85a48..85a58 insns=5 stmt=0
// [cov] 85a5c..85a5c insns=1 stmt=1
L_85a5c:
if (x27 == 0) goto L_85a74
// [cov] 85a60..85a70 insns=5 stmt=0
// [cov] 85a74..85a90 insns=8 stmt=2
L_85a74:
String v4b2c = "accept_policy"
if (v4ac8 == 0) goto L_87318
// [cov] 85a94..85a98 insns=2 stmt=0
// [cov] 85a9c..85ac4 insns=11 stmt=0
// [cov] 85ac8..85ac8 insns=1 stmt=0
// [cov] 85acc..85acc insns=1 stmt=0
// [cov] 85ad0..85b08 insns=15 stmt=1
L_85ad0:
boolean v4b90 = v4ac8.getBoolean(v4b2c)
// [cov] 85b0c..85b10 insns=2 stmt=0
// [cov] 85b14..85b2c insns=7 stmt=0
// [cov] 85b30..85b40 insns=5 stmt=0
// [cov] 85b44..85b44 insns=1 stmt=0
// [cov] 85b48..85b48 insns=1 stmt=0
// [cov] 85b4c..85b74 insns=11 stmt=1
L_85b4c:
Object v4bfc = new java.lang.Thread
// [cov] 85b78..85b78 insns=1 stmt=1
if (v4b2c == 0) goto L_85b90
// [cov] 85b7c..85b8c insns=5 stmt=0
// [cov] 85b90..85b94 insns=2 stmt=0
L_85b90:
// [cov] 85b98..85ba8 insns=5 stmt=0
// [cov] 85bac..85bac insns=1 stmt=0
// [cov] 85bb0..85bb0 insns=1 stmt=0
// [cov] 85bb4..85bdc insns=11 stmt=1
L_85bb4:
Object v4c64 = new c.c.a.l
// [cov] 85be0..85be0 insns=1 stmt=1
if (v4c64 == 0) goto L_87318
// [cov] 85be4..85be8 insns=2 stmt=0
// [cov] 85bec..85c14 insns=11 stmt=0
// [cov] 85c18..85c18 insns=1 stmt=0
// [cov] 85c1c..85c1c insns=1 stmt=0
// [cov] 85c20..85c50 insns=13 stmt=1
L_85c20:
v4c64.<init>(this)
// [cov] 85c54..85c54 insns=1 stmt=1
if (v4bfc == 0) goto L_87318
// [cov] 85c58..85c5c insns=2 stmt=0
// [cov] 85c60..85c88 insns=11 stmt=0
// [cov] 85c8c..85c8c insns=1 stmt=0
// [cov] 85c90..85c90 insns=1 stmt=0
// [cov] 85c94..85cc4 insns=13 stmt=1
L_85c94:
v4bfc.<init>(v4c64)
// [cov] 85cc8..85ccc insns=2 stmt=0
// [cov] 85cd0..85cf8 insns=11 stmt=0
// [cov] 85cfc..85cfc insns=1 stmt=0
// [cov] 85d00..85d00 insns=1 stmt=0
// [cov] 85d04..85d30 insns=12 stmt=1
L_85d04:
v4bfc.start()
// [cov] 85d34..85d4c insns=7 stmt=0
L_85d34:
// [cov] 85d50..85d60 insns=5 stmt=0
// [cov] 85d64..85d64 insns=1 stmt=0
// [cov] 85d68..85d68 insns=1 stmt=0
// [cov] 85d6c..85d94 insns=11 stmt=1
L_85d6c:
Object v4e1c = new android.os.Handler
// [cov] 85d98..85d98 insns=1 stmt=1
if (x21 == 0) goto L_85db0
// [cov] 85d9c..85dac insns=5 stmt=0
// [cov] 85db0..85db4 insns=2 stmt=0
L_85db0:
// [cov] 85db8..85dc8 insns=5 stmt=0
// [cov] 85dcc..85dcc insns=1 stmt=0
// [cov] 85dd0..85dd0 insns=1 stmt=0
// [cov] 85dd4..85dfc insns=11 stmt=1
L_85dd4:
Object v4e84 = new c.c.a.y
// [cov] 85e00..85e00 insns=1 stmt=1
if (v4e84 == 0) goto L_87318
// [cov] 85e04..85e08 insns=2 stmt=0
// [cov] 85e0c..85e34 insns=11 stmt=0
// [cov] 85e38..85e38 insns=1 stmt=0
// [cov] 85e3c..85e3c insns=1 stmt=0
// [cov] 85e40..85e70 insns=13 stmt=1
L_85e40:
v4e84.<init>(this)
// [cov] 85e74..85e74 insns=1 stmt=1
if (v4e1c == 0) goto L_87318
// [cov] 85e78..85e7c insns=2 stmt=0
// [cov] 85e80..85ea8 insns=11 stmt=0
// [cov] 85eac..85eac insns=1 stmt=0
// [cov] 85eb0..85eb0 insns=1 stmt=0
// [cov] 85eb4..85ee4 insns=13 stmt=1
L_85eb4:
v4e1c.<init>(v4e84)
// [cov] 85ee8..85eec insns=2 stmt=0
// [cov] 85ef0..85f18 insns=11 stmt=0
// [cov] 85f1c..85f1c insns=1 stmt=0
// [cov] 85f20..85f20 insns=1 stmt=0
// [cov] 85f24..85f50 insns=12 stmt=1
L_85f24:
this.x = v4e1c
// [cov] 85f54..85f6c insns=7 stmt=0
// [cov] 85f70..85f80 insns=5 stmt=0
// [cov] 85f84..85f84 insns=1 stmt=0
// [cov] 85f88..85f88 insns=1 stmt=0
// [cov] 85f8c..85fb4 insns=11 stmt=1
L_85f8c:
Object v503c = new android.content.IntentFilter
// [cov] 85fb8..85fb8 insns=1 stmt=1
if (v503c == 0) goto L_87318
// [cov] 85fbc..85fc0 insns=2 stmt=0
// [cov] 85fc4..85fec insns=11 stmt=0
// [cov] 85ff0..85ff0 insns=1 stmt=0
// [cov] 85ff4..85ff4 insns=1 stmt=0
// [cov] 85ff8..86024 insns=12 stmt=1
L_85ff8:
v503c.<init>()
// [cov] 86028..8602c insns=2 stmt=0
// [cov] 86030..86058 insns=11 stmt=0
// [cov] 8605c..8605c insns=1 stmt=0
// [cov] 86060..86060 insns=1 stmt=0
// [cov] 86064..86090 insns=12 stmt=1
L_86064:
this.S = v503c
// [cov] 86094..860c8 insns=14 stmt=1
String v5160 = "android.hardware.usb.action.USB_DEVICE_ATTACHED"
// [cov] 860cc..860f4 insns=11 stmt=0
// [cov] 860f8..860f8 insns=1 stmt=0
// [cov] 860fc..860fc insns=1 stmt=0
// [cov] 86100..86130 insns=13 stmt=1
L_86100:
v503c.addAction(v5160)
// [cov] 86134..86138 insns=2 stmt=0
// [cov] 8613c..86164 insns=11 stmt=0
// [cov] 86168..86168 insns=1 stmt=0
// [cov] 8616c..8616c insns=1 stmt=0
// [cov] 86170..8619c insns=12 stmt=0
L_86170:
// [cov] 861a0..861b4 insns=6 stmt=1
if (v5160 == 0) goto L_861cc
// [cov] 861b8..861c8 insns=5 stmt=0
// [cov] 861cc..861e8 insns=8 stmt=2
L_861cc:
String v5284 = "android.hardware.usb.action.USB_DEVICE_DETACHED"
if (this.S == 0) goto L_87318
// [cov] 861ec..861f0 insns=2 stmt=0
// [cov] 861f4..8621c insns=11 stmt=0
// [cov] 86220..86220 insns=1 stmt=0
// [cov] 86224..86224 insns=1 stmt=0
// [cov] 86228..86258 insns=13 stmt=1
L_86228:
this.S.addAction(v5284)
// [cov] 8625c..86260 insns=2 stmt=0
// [cov] 86264..8628c insns=11 stmt=0
// [cov] 86290..86290 insns=1 stmt=0
// [cov] 86294..86294 insns=1 stmt=0
// [cov] 86298..862c4 insns=12 stmt=0
L_86298:
// [cov] 862c8..862dc insns=6 stmt=1
if (v5284 == 0) goto L_862f4
// [cov] 862e0..862f0 insns=5 stmt=0
// [cov] 862f4..86310 insns=8 stmt=2
L_862f4:
String v53ac = "com.didjdk.adbhelper.usb.permission"
if (this.S == 0) goto L_87318
// [cov] 86314..86318 insns=2 stmt=0
// [cov] 8631c..86344 insns=11 stmt=0
// [cov] 86348..86348 insns=1 stmt=0
// [cov] 8634c..8634c insns=1 stmt=0
// [cov] 86350..86384 insns=14 stmt=1
L_86350:
this.S.addAction(v53ac)
// [cov] 86388..863bc insns=14 stmt=1
String v5454 = "usb"
// [cov] 863c0..863e8 insns=11 stmt=0
// [cov] 863ec..863ec insns=1 stmt=0
// [cov] 863f0..863f0 insns=1 stmt=0
// [cov] 863f4..86428 insns=14 stmt=1
L_863f4:
Object v54b0 = this.getSystemService(v5454)
// [cov] 8642c..8642c insns=1 stmt=1
if (v5454 == 0) goto L_86444
// [cov] 86430..86440 insns=5 stmt=0
// [cov] 86444..86448 insns=2 stmt=0
L_86444:
// [cov] 8644c..8645c insns=5 stmt=0
// [cov] 86460..86460 insns=1 stmt=0
// [cov] 86464..86464 insns=1 stmt=0
// [cov] 86468..86478 insns=5 stmt=1
L_86468:
v54b0 = (android.hardware.usb.UsbManager) v54b0
// [cov] 8647c..8647c insns=1 stmt=0
// [cov] 86480..86494 insns=6 stmt=0
// [cov] 86498..8649c insns=2 stmt=0
// [cov] 864a0..864c8 insns=11 stmt=0
// [cov] 864cc..864cc insns=1 stmt=0
// [cov] 864d0..864d0 insns=1 stmt=0
// [cov] 864d4..86500 insns=12 stmt=1
L_864d4:
this.R = v54b0
// [cov] 86504..86508 insns=2 stmt=0
// [cov] 8650c..86534 insns=11 stmt=0
// [cov] 86538..86538 insns=1 stmt=0
// [cov] 8653c..8653c insns=1 stmt=0
// [cov] 86540..86570 insns=13 stmt=1
L_86540:
Object v55f8 = this.getIntent()
// [cov] 86574..86574 insns=1 stmt=1
if (v54b0 == 0) goto L_8658c
// [cov] 86578..86588 insns=5 stmt=0
// [cov] 8658c..86590 insns=2 stmt=1
L_8658c:
if (? == 0) goto L_865a8
// [cov] 86594..865a4 insns=5 stmt=0
// [cov] 865a8..865c4 insns=8 stmt=2
L_865a8:
String v5660 = "device"
if (v55f8 == 0) goto L_87318
// [cov] 865c8..865cc insns=2 stmt=0
// [cov] 865d0..865f8 insns=11 stmt=0
// [cov] 865fc..865fc insns=1 stmt=0
// [cov] 86600..86600 insns=1 stmt=0
// [cov] 86604..86638 insns=14 stmt=1
L_86604:
Object v56c0 = v55f8.getParcelableExtra(v5660)
// [cov] 8663c..86654 insns=7 stmt=0
// [cov] 86658..86668 insns=5 stmt=0
// [cov] 8666c..8666c insns=1 stmt=0
// [cov] 86670..86670 insns=1 stmt=0
// [cov] 86674..86684 insns=5 stmt=1
L_86674:
v56c0 = (android.hardware.usb.UsbDevice) v56c0
// [cov] 86688..86688 insns=1 stmt=0
// [cov] 8668c..866a0 insns=6 stmt=0
// [cov] 866a4..866a8 insns=2 stmt=0
// [cov] 866ac..866d4 insns=11 stmt=0
// [cov] 866d8..866d8 insns=1 stmt=0
// [cov] 866dc..866dc insns=1 stmt=0
// [cov] 866e0..86714 insns=14 stmt=1
L_866e0:
boolean v579c = this.A(v56c0)
// [cov] 86718..8671c insns=2 stmt=0
// [cov] 86720..86724 insns=2 stmt=0
// [cov] 86728..86750 insns=11 stmt=0
// [cov] 86754..86754 insns=1 stmt=0
// [cov] 86758..86758 insns=1 stmt=0
// [cov] 8675c..86788 insns=12 stmt=2
L_8675c:
this.y(v56c0)
goto L_87330
// [cov] 8678c..867a0 insns=6 stmt=1
L_8678c:
throw new NullPointerException()
// [cov] 867a4..867a4 insns=1 stmt=1
goto L_87330
// [cov] 867a8..867ac insns=2 stmt=0
L_867a8:
// [cov] 867b0..867d8 insns=11 stmt=0
// [cov] 867dc..867dc insns=1 stmt=0
// [cov] 867e0..867e0 insns=1 stmt=0
// [cov] 867e4..86810 insns=12 stmt=0
L_867e4:
// [cov] 86814..86814 insns=1 stmt=1
if (v5660 == 0) goto L_8682c
// [cov] 86818..86828 insns=5 stmt=0
// [cov] 8682c..8682c insns=1 stmt=1
L_8682c:
if (this.R == 0) goto L_87318
// [cov] 86830..86834 insns=2 stmt=0
// [cov] 86838..86860 insns=11 stmt=0
// [cov] 86864..86864 insns=1 stmt=0
// [cov] 86868..86868 insns=1 stmt=0
// [cov] 8686c..8689c insns=13 stmt=1
L_8686c:
Object v5924 = this.R.getDeviceList()
// [cov] 868a0..868b4 insns=6 stmt=1
if (v5924 == 0) goto L_87318
// [cov] 868b8..868bc insns=2 stmt=0
// [cov] 868c0..868e8 insns=11 stmt=0
// [cov] 868ec..868ec insns=1 stmt=0
// [cov] 868f0..868f0 insns=1 stmt=0
// [cov] 868f4..86924 insns=13 stmt=1
L_868f4:
Object v59ac = v5924.keySet()
// [cov] 86928..8693c insns=6 stmt=1
if (v59ac == 0) goto L_87318
// [cov] 86940..86944 insns=2 stmt=0
// [cov] 86948..86970 insns=11 stmt=0
// [cov] 86974..86974 insns=1 stmt=0
// [cov] 86978..86978 insns=1 stmt=0
// [cov] 8697c..869ac insns=13 stmt=1
L_8697c:
Object v5a34 = v59ac.iterator()
// [cov] 869b0..869c4 insns=6 stmt=1
if (v5a34 == 0) goto L_87318
// [cov] 869c8..869cc insns=2 stmt=0
// [cov] 869d0..869d0 insns=1 stmt=0
L_869d0:
// [cov] 869d4..869d8 insns=2 stmt=0
L_869d4:
// [cov] 869dc..86a04 insns=11 stmt=0
// [cov] 86a08..86a08 insns=1 stmt=0
// [cov] 86a0c..86a0c insns=1 stmt=0
// [cov] 86a10..86a50 insns=17 stmt=2
L_86a10:
boolean v5ac8 = v5a34.hasNext()
if (bit#0(x10)) goto L_87330
// [cov] 86a54..86a58 insns=2 stmt=1
if (bit#0(x8)) goto L_87330
// [cov] 86a5c..86a60 insns=2 stmt=0
// [cov] 86a64..86a8c insns=11 stmt=0
// [cov] 86a90..86a90 insns=1 stmt=0
// [cov] 86a94..86a94 insns=1 stmt=0
// [cov] 86a98..86ac8 insns=13 stmt=1
L_86a98:
Object v5b50 = v5a34.next()
// [cov] 86acc..86ad0 insns=2 stmt=1
if (? == 0) goto L_86ae8
// [cov] 86ad4..86ae4 insns=5 stmt=0
// [cov] 86ae8..86aec insns=2 stmt=0
L_86ae8:
// [cov] 86af0..86b00 insns=5 stmt=0
// [cov] 86b04..86b04 insns=1 stmt=0
// [cov] 86b08..86b08 insns=1 stmt=0
// [cov] 86b0c..86b1c insns=5 stmt=1
L_86b0c:
v5b50 = (java.lang.String) v5b50
// [cov] 86b20..86b20 insns=1 stmt=0
// [cov] 86b24..86b38 insns=6 stmt=0
// [cov] 86b3c..86b40 insns=2 stmt=0
// [cov] 86b44..86b68 insns=10 stmt=0
// [cov] 86b6c..86b6c insns=1 stmt=0
// [cov] 86b70..86b70 insns=1 stmt=0
// [cov] 86b74..86ba0 insns=12 stmt=0
L_86b74:
// [cov] 86ba4..86ba4 insns=1 stmt=1
if (x22 == 0) goto L_86bbc
// [cov] 86ba8..86bb8 insns=5 stmt=0
// [cov] 86bbc..86bbc insns=1 stmt=1
L_86bbc:
if (this.R == 0) goto L_87318
// [cov] 86bc0..86bc4 insns=2 stmt=0
// [cov] 86bc8..86bf0 insns=11 stmt=0
// [cov] 86bf4..86bf4 insns=1 stmt=0
// [cov] 86bf8..86bf8 insns=1 stmt=0
// [cov] 86bfc..86c2c insns=13 stmt=1
L_86bfc:
Object v5cb4 = this.R.getDeviceList()
// [cov] 86c30..86c44 insns=6 stmt=1
if (v5cb4 == 0) goto L_87318
// [cov] 86c48..86c4c insns=2 stmt=0
// [cov] 86c50..86c78 insns=11 stmt=0
// [cov] 86c7c..86c7c insns=1 stmt=0
// [cov] 86c80..86c80 insns=1 stmt=0
// [cov] 86c84..86cb8 insns=14 stmt=1
L_86c84:
Object v5d40 = v5cb4.get(v5b50)
// [cov] 86cbc..86cbc insns=1 stmt=1
if (v5b50 == 0) goto L_86cd4
// [cov] 86cc0..86cd0 insns=5 stmt=0
// [cov] 86cd4..86cd8 insns=2 stmt=0
L_86cd4:
// [cov] 86cdc..86cec insns=5 stmt=0
// [cov] 86cf0..86cf0 insns=1 stmt=0
// [cov] 86cf4..86cf4 insns=1 stmt=0
// [cov] 86cf8..86d08 insns=5 stmt=1
L_86cf8:
v5d40 = (android.hardware.usb.UsbDevice) v5d40
// [cov] 86d0c..86d0c insns=1 stmt=0
// [cov] 86d10..86d24 insns=6 stmt=0
// [cov] 86d28..86d2c insns=2 stmt=0
// [cov] 86d30..86d54 insns=10 stmt=0
// [cov] 86d58..86d58 insns=1 stmt=0
// [cov] 86d5c..86d5c insns=1 stmt=0
// [cov] 86d60..86dac insns=20 stmt=2
L_86d60:
boolean v5e1c = this.A(v56c0)
if (bit#0(x10)) goto L_87330
// [cov] 86db0..86db8 insns=3 stmt=1
if (bit#0(x8)) goto L_87330
// [cov] 86dbc..86dc0 insns=2 stmt=0
// [cov] 86dc4..86de8 insns=10 stmt=0
// [cov] 86dec..86dec insns=1 stmt=0
// [cov] 86df0..86df0 insns=1 stmt=0
// [cov] 86df4..86e20 insns=12 stmt=0
L_86df4:
// [cov] 86e24..86e38 insns=6 stmt=1
if (this.x == 0) goto L_87318
// [cov] 86e3c..86e40 insns=2 stmt=0
// [cov] 86e44..86e6c insns=11 stmt=0
// [cov] 86e70..86e70 insns=1 stmt=0
// [cov] 86e74..86e74 insns=1 stmt=0
// [cov] 86e78..86ea8 insns=13 stmt=1
L_86e78:
boolean v5f34 = this.x.sendEmptyMessage()
// [cov] 86eac..86eb0 insns=2 stmt=0
// [cov] 86eb4..86ed8 insns=10 stmt=0
// [cov] 86edc..86edc insns=1 stmt=0
// [cov] 86ee0..86ee0 insns=1 stmt=0
// [cov] 86ee4..86f10 insns=12 stmt=0
L_86ee4:
// [cov] 86f14..86f28 insns=6 stmt=1
if (this.R == 0) goto L_87318
// [cov] 86f2c..86f30 insns=2 stmt=0
// [cov] 86f34..86f5c insns=11 stmt=0
// [cov] 86f60..86f60 insns=1 stmt=0
// [cov] 86f64..86f64 insns=1 stmt=0
// [cov] 86f68..86fa0 insns=15 stmt=1
L_86f68:
boolean v6028 = this.R.hasPermission(v5d40)
// [cov] 86fa4..86fa8 insns=2 stmt=0
// [cov] 86fac..86fb0 insns=2 stmt=0
// [cov] 86fb4..86fd8 insns=10 stmt=0
// [cov] 86fdc..86fdc insns=1 stmt=0
// [cov] 86fe0..86fe0 insns=1 stmt=0
// [cov] 86fe4..87018 insns=14 stmt=1
L_86fe4:
this.y(v5d40)
// [cov] 8701c..8701c insns=1 stmt=1
goto L_87330
// [cov] 87020..87024 insns=2 stmt=0
L_87020:
// [cov] 87028..8704c insns=10 stmt=0
// [cov] 87050..87050 insns=1 stmt=0
// [cov] 87054..87054 insns=1 stmt=0
// [cov] 87058..87084 insns=12 stmt=0
L_87058:
// [cov] 87088..870a0 insns=7 stmt=0
// [cov] 870a4..870cc insns=11 stmt=0
// [cov] 870d0..870d0 insns=1 stmt=0
// [cov] 870d4..870d4 insns=1 stmt=0
// [cov] 870d8..87108 insns=13 stmt=1
L_870d8:
Object v6190 = this.getApplicationContext()
// [cov] 8710c..8710c insns=1 stmt=1
if (x24 == 0) goto L_87124
// [cov] 87110..87120 insns=5 stmt=0
// [cov] 87124..87124 insns=1 stmt=1
L_87124:
if (x23 == 0) goto L_8713c
// [cov] 87128..87138 insns=5 stmt=0
// [cov] 8713c..87140 insns=2 stmt=0
L_8713c:
// [cov] 87144..87154 insns=5 stmt=0
// [cov] 87158..87158 insns=1 stmt=0
// [cov] 8715c..8715c insns=1 stmt=0
// [cov] 87160..87188 insns=11 stmt=1
L_87160:
Object v6210 = new android.content.Intent
// [cov] 8718c..8718c insns=1 stmt=1
if (v6210 == 0) goto L_87318
// [cov] 87190..87194 insns=2 stmt=0
// [cov] 87198..871c0 insns=11 stmt=0
// [cov] 871c4..871c4 insns=1 stmt=0
// [cov] 871c8..871c8 insns=1 stmt=0
// [cov] 871cc..87200 insns=14 stmt=1
L_871cc:
v6210.<init>(v53ac)
// [cov] 87204..87208 insns=2 stmt=0
// [cov] 8720c..87234 insns=11 stmt=0
// [cov] 87238..87238 insns=1 stmt=0
// [cov] 8723c..8723c insns=1 stmt=0
// [cov] 87240..87280 insns=17 stmt=1
L_87240:
Object v6308 = l310.getBroadcast(v6190)
// [cov] 87284..87284 insns=1 stmt=1
if (v6190 == 0) goto L_8729c
// [cov] 87288..87298 insns=5 stmt=0
// [cov] 8729c..8729c insns=1 stmt=1
L_8729c:
if (this.R == 0) goto L_87318
// [cov] 872a0..872a4 insns=2 stmt=0
// [cov] 872a8..872d0 insns=11 stmt=0
// [cov] 872d4..872d4 insns=1 stmt=0
// [cov] 872d8..872d8 insns=1 stmt=0
// [cov] 872dc..87310 insns=14 stmt=1
L_872dc:
this.R.requestPermission(v5d40, v6308)
// [cov] 87314..87314 insns=1 stmt=1
goto L_87330
// [cov] 87318..8732c insns=6 stmt=1
L_87318:
throw new NullPointerException()
// [cov] 87330..87340 insns=5 stmt=0
L_87330:
// [cov] 87344..87360 insns=8 stmt=1
return
// [cov] 87364..87364 insns=1 stmt=0
L_87364:

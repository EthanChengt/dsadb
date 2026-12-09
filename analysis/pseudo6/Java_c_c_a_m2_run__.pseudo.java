// Java_c_c_a_m2_run__  3803 insns, 769 blocks, 25 个异常处理块
//   异常 L_37ca8: catch java.lang.Exception
//   异常 L_37f60: catch java.io.IOException
//   异常 L_39774: catch java.lang.Exception, java.lang.Throwable
//   异常 L_3abd8: catch java.io.IOException
//   异常 L_3acd4: catch java.lang.Exception, java.lang.Throwable
//   异常 L_3ad7c: catch java.lang.Throwable
//   异常 L_3ae40: catch java.io.IOException
// [cov] 37544..37628 insns=58 stmt=0
// [cov] 3762c..37630 insns=2 stmt=0
// [cov] 37634..3765c insns=11 stmt=0
// [cov] 37660..37660 insns=1 stmt=0
// [cov] 37664..37664 insns=1 stmt=0
// [cov] 37668..37694 insns=12 stmt=0
L_37668:
// [cov] 37698..3769c insns=2 stmt=0
// [cov] 376a0..376c8 insns=11 stmt=0
// [cov] 376cc..376cc insns=1 stmt=0
// [cov] 376d0..376d0 insns=1 stmt=0
// [cov] 376d4..37700 insns=12 stmt=0
L_376d4:
// [cov] 37704..37708 insns=2 stmt=0
// [cov] 3770c..37734 insns=11 stmt=0
// [cov] 37738..37738 insns=1 stmt=0
// [cov] 3773c..3773c insns=1 stmt=0
// [cov] 37740..3776c insns=12 stmt=0
L_37740:
// [cov] 37770..37774 insns=2 stmt=0
// [cov] 37778..377a0 insns=11 stmt=0
// [cov] 377a4..377a4 insns=1 stmt=0
// [cov] 377a8..377a8 insns=1 stmt=0
// [cov] 377ac..377e0 insns=14 stmt=1
L_377ac:
Object v280 = l78.requireNonNull(this.b)
// [cov] 377e4..377e4 insns=1 stmt=1
if (v280 == 0) goto L_377fc
// [cov] 377e8..377f8 insns=5 stmt=0
// [cov] 377fc..3781c insns=9 stmt=1
L_377fc:
String v2cc = " "
// [cov] 37820..37830 insns=5 stmt=0
// [cov] 37834..37834 insns=1 stmt=0
// [cov] 37838..3783c insns=2 stmt=1
goto L_37ca8
// [cov] 37840..37840 insns=1 stmt=0
L_37840:
// [cov] 37844..3786c insns=11 stmt=1
L_37844:
Object v30c = new java.net.URL
    try {   // 受检区间 37864..37c4c，handler L_37ca8
        // [cov] 37870..37874 insns=2 stmt=0
        // [cov] 37878..37888 insns=5 stmt=0
        // [cov] 3788c..3788c insns=1 stmt=0
        // [cov] 37890..37890 insns=1 stmt=0
        // [cov] 37894..378bc insns=11 stmt=1
L_37894:
        Object v35c = new java.lang.StringBuilder
        // [cov] 378c0..378c0 insns=1 stmt=1
        if (v35c == 0) goto L_37c90
        // [cov] 378c4..378c8 insns=2 stmt=0
        // [cov] 378cc..378f4 insns=11 stmt=0
        // [cov] 378f8..378f8 insns=1 stmt=0
        // [cov] 378fc..378fc insns=1 stmt=0
        // [cov] 37900..3792c insns=12 stmt=1
L_37900:
        v35c.<init>()
        // [cov] 37930..37930 insns=1 stmt=1
        if (this.b == 0) goto L_37c90
        // [cov] 37934..37938 insns=2 stmt=0
        // [cov] 3793c..37964 insns=11 stmt=0
        // [cov] 37968..37968 insns=1 stmt=0
        // [cov] 3796c..3796c insns=1 stmt=0
        // [cov] 37970..3799c insns=12 stmt=0
L_37970:
        // [cov] 379a0..379a4 insns=2 stmt=0
        // [cov] 379a8..379d0 insns=11 stmt=0
        // [cov] 379d4..379d4 insns=1 stmt=0
        // [cov] 379d8..379d8 insns=1 stmt=0
        // [cov] 379dc..37a10 insns=14 stmt=1
L_379dc:
        Object v4b0 = v35c.append(this.b.r)
        // [cov] 37a14..37a14 insns=1 stmt=1
        if (v4b0 == 0) goto L_37a2c
        // [cov] 37a18..37a28 insns=5 stmt=0
        // [cov] 37a2c..37a2c insns=1 stmt=1
L_37a2c:
        if (this.b.r == 0) goto L_37a44
        // [cov] 37a30..37a40 insns=5 stmt=0
        // [cov] 37a44..37a64 insns=9 stmt=1
L_37a44:
        String v514 = "/v"
        // [cov] 37a68..37a90 insns=11 stmt=0
        // [cov] 37a94..37a94 insns=1 stmt=0
        // [cov] 37a98..37a98 insns=1 stmt=0
        // [cov] 37a9c..37ad0 insns=14 stmt=1
L_37a9c:
        Object v570 = v35c.append(v514)
        // [cov] 37ad4..37ad4 insns=1 stmt=1
        if (v570 == 0) goto L_37aec
        // [cov] 37ad8..37ae8 insns=5 stmt=0
        // [cov] 37aec..37af0 insns=2 stmt=0
L_37aec:
        // [cov] 37af4..37b1c insns=11 stmt=0
        // [cov] 37b20..37b20 insns=1 stmt=0
        // [cov] 37b24..37b24 insns=1 stmt=0
        // [cov] 37b28..37b58 insns=13 stmt=1
L_37b28:
        Object v5f8 = v35c.toString()
        // [cov] 37b5c..37b70 insns=6 stmt=1
        if (v30c == 0) goto L_37c90
        // [cov] 37b74..37b78 insns=2 stmt=0
        // [cov] 37b7c..37ba4 insns=11 stmt=0
        // [cov] 37ba8..37ba8 insns=1 stmt=0
        // [cov] 37bac..37bac insns=1 stmt=0
        // [cov] 37bb0..37be0 insns=13 stmt=1
L_37bb0:
        v30c.<init>(v5f8)
        // [cov] 37be4..37be8 insns=2 stmt=0
        // [cov] 37bec..37c14 insns=11 stmt=0
        // [cov] 37c18..37c18 insns=1 stmt=0
        // [cov] 37c1c..37c1c insns=1 stmt=0
        // [cov] 37c20..37c50 insns=13 stmt=1
L_37c20:
        Object v6f0 = v30c.openConnection()
    } catch (java.lang.Exception e) {   // 37864
        goto L_37ca8;
    }
// [cov] 37c54..37c6c insns=7 stmt=0
// [cov] 37c70..37c80 insns=5 stmt=0
// [cov] 37c84..37c84 insns=1 stmt=0
// [cov] 37c88..37c8c insns=2 stmt=1
goto L_37ca8
// [cov] 37c90..37ca4 insns=6 stmt=1
L_37c90:
throw new NullPointerException()
// [cov] 37ca8..37cdc insns=14 stmt=1
L_37ca8:
Object v770 = exception
// [cov] 37ce0..37ce0 insns=1 stmt=1
if (!v770 instanceof java.lang.Exception) goto L_38044
// [cov] 37ce4..37ce4 insns=1 stmt=1
if (this.c == 0) goto L_37cfc
// [cov] 37ce8..37cf8 insns=5 stmt=0
// [cov] 37cfc..37cfc insns=1 stmt=1
L_37cfc:
if (x23 == 0) goto L_37d14
// [cov] 37d00..37d10 insns=5 stmt=0
// [cov] 37d14..37d28 insns=6 stmt=0
L_37d14:
// [cov] 37d2c..37d34 insns=3 stmt=1
L_37d2c:
if (x25 == 0) goto L_3ad64
// [cov] 37d38..37d3c insns=2 stmt=0
L_37d38:
// [cov] 37d40..37d68 insns=11 stmt=0
    try {   // 受检区间 37d6c..37ee8，handler L_3ad7c
        // [cov] 37d6c..37d6c insns=1 stmt=0
        // [cov] 37d70..37d70 insns=1 stmt=0
        // [cov] 37d74..37da0 insns=12 stmt=1
L_37d74:
        x22.printStackTrace()
        // [cov] 37da4..37dbc insns=7 stmt=0
        // [cov] 37dc0..37dd0 insns=5 stmt=0
        // [cov] 37dd4..37dd4 insns=1 stmt=0
        // [cov] 37dd8..37dd8 insns=1 stmt=0
        // [cov] 37ddc..37e04 insns=11 stmt=1
L_37ddc:
        Object v8a4 = new c.c.a.p2
        // [cov] 37e08..37e08 insns=1 stmt=1
        if (v8a4 == 0) goto L_3ad64
        // [cov] 37e0c..37e10 insns=2 stmt=0
        // [cov] 37e14..37e3c insns=11 stmt=0
        // [cov] 37e40..37e40 insns=1 stmt=0
        // [cov] 37e44..37e44 insns=1 stmt=0
        // [cov] 37e48..37e78 insns=13 stmt=1
L_37e48:
        v8a4.<init>(this.b)
        // [cov] 37e7c..37e7c insns=1 stmt=1
        if (this.b == 0) goto L_3ad64
        // [cov] 37e80..37e84 insns=2 stmt=0
        // [cov] 37e88..37eb0 insns=11 stmt=0
        // [cov] 37eb4..37eb4 insns=1 stmt=0
        // [cov] 37eb8..37eb8 insns=1 stmt=0
        // [cov] 37ebc..37eec insns=13 stmt=1
L_37ebc:
        this.b.runOnUiThread(v8a4)
    } catch (java.lang.Throwable e) {   // 37d6c
        goto L_3ad7c;
    }
// [cov] 37ef0..37ef0 insns=1 stmt=1
if (x23 == 0) goto L_380ac
// [cov] 37ef4..37ef8 insns=2 stmt=0
// [cov] 37efc..37f24 insns=11 stmt=0
    try {   // 受检区间 37f28..37f2c，handler L_37f60
        // [cov] 37f28..37f28 insns=1 stmt=0
    } catch (java.io.IOException e) {   // 37f28
        goto L_37f60;
    }
// [cov] 37f2c..37f2c insns=1 stmt=0
// [cov] 37f30..37f5c insns=12 stmt=1
L_37f30:
x23.close()
// [cov] 37f60..37f94 insns=14 stmt=1
L_37f60:
Object va28 = exception
// [cov] 37f98..37f9c insns=2 stmt=1
if (!va28 instanceof java.io.IOException) goto L_3ac9c
// [cov] 37fa0..37fb0 insns=5 stmt=1
if (va28 == 0) goto L_3afa8
// [cov] 37fb4..37fb8 insns=2 stmt=0
// [cov] 37fbc..37fe4 insns=11 stmt=0
// [cov] 37fe8..37fe8 insns=1 stmt=0
// [cov] 37fec..37fec insns=1 stmt=0
// [cov] 37ff0..3802c insns=16 stmt=2
L_37ff0:
va28.printStackTrace()
if (bit#0(x10)) goto L_3afc0
// [cov] 38030..38038 insns=3 stmt=1
if (bit#0(x8)) goto L_3afc0
// [cov] 3803c..3803c insns=1 stmt=1
L_3803c:
if (x21 != 0) goto L_380b0
// [cov] 38040..38040 insns=1 stmt=1
goto L_3afa8
// [cov] 38044..38054 insns=5 stmt=0
L_38044:
// [cov] 38058..38058 insns=1 stmt=1
if (!v770 instanceof java.lang.Throwable) goto L_3aff4
// [cov] 3805c..3805c insns=1 stmt=1
if (this.b == 0) goto L_38074
// [cov] 38060..38070 insns=5 stmt=0
// [cov] 38074..38074 insns=1 stmt=1
L_38074:
if (x23 == 0) goto L_3808c
// [cov] 38078..38088 insns=5 stmt=0
// [cov] 3808c..380a4 insns=7 stmt=0
L_3808c:
// [cov] 380a8..380a8 insns=1 stmt=1
goto L_3af74
// [cov] 380ac..380ac insns=1 stmt=1
L_380ac:
if (x21 == 0) goto L_3afc0
// [cov] 380b0..380b4 insns=2 stmt=0
L_380b0:
// [cov] 380b8..380e0 insns=11 stmt=0
// [cov] 380e4..380e4 insns=1 stmt=0
// [cov] 380e8..380e8 insns=1 stmt=0
// [cov] 380ec..38114 insns=11 stmt=2
L_380ec:
x21.disconnect()
goto L_3afc0
// [cov] 38118..38118 insns=1 stmt=0
L_38118:
// [cov] 3811c..3812c insns=5 stmt=1
L_3811c:
v6f0 = (javax.net.ssl.HttpsURLConnection) v6f0
// [cov] 38130..38130 insns=1 stmt=0
// [cov] 38134..38138 insns=2 stmt=1
goto L_37ca8
// [cov] 3813c..38150 insns=6 stmt=0
L_3813c:
// [cov] 38154..38158 insns=2 stmt=1
goto L_37ca8
// [cov] 3815c..3815c insns=1 stmt=1
L_3815c:
if (v5f8 == 0) goto L_38174
// [cov] 38160..38170 insns=5 stmt=0
// [cov] 38174..38190 insns=8 stmt=2
L_38174:
String vc44 = "POST"
if (v6f0 == 0) goto L_3975c
// [cov] 38194..38198 insns=2 stmt=0
// [cov] 3819c..381c4 insns=11 stmt=0
    try {   // 受检区间 381c8..39750，handler L_39774
        // [cov] 381c8..381c8 insns=1 stmt=0
        // [cov] 381cc..381cc insns=1 stmt=0
        // [cov] 381d0..38200 insns=13 stmt=1
L_381d0:
        v6f0.setRequestMethod(vc44)
        // [cov] 38204..38208 insns=2 stmt=0
        // [cov] 3820c..38234 insns=11 stmt=0
        // [cov] 38238..38238 insns=1 stmt=0
        // [cov] 3823c..3823c insns=1 stmt=0
        // [cov] 38240..38274 insns=14 stmt=1
L_38240:
        v6f0.setConnectTimeout(5000)
        // [cov] 38278..3827c insns=2 stmt=0
        // [cov] 38280..382a8 insns=11 stmt=0
        // [cov] 382ac..382ac insns=1 stmt=0
        // [cov] 382b0..382b0 insns=1 stmt=0
        // [cov] 382b4..382e8 insns=14 stmt=1
L_382b4:
        v6f0.setReadTimeout(5000)
        // [cov] 382ec..382f0 insns=2 stmt=0
        // [cov] 382f4..3831c insns=11 stmt=0
        // [cov] 38320..38320 insns=1 stmt=0
        // [cov] 38324..38324 insns=1 stmt=0
        // [cov] 38328..3835c insns=14 stmt=1
L_38328:
        v6f0.setDoOutput()
        // [cov] 38360..38364 insns=2 stmt=0
        // [cov] 38368..38390 insns=11 stmt=0
        // [cov] 38394..38394 insns=1 stmt=0
        // [cov] 38398..38398 insns=1 stmt=0
        // [cov] 3839c..383d0 insns=14 stmt=1
L_3839c:
        v6f0.setDoInput()
        // [cov] 383d4..383d4 insns=1 stmt=1
        if (v514 == 0) goto L_383ec
        // [cov] 383d8..383e8 insns=5 stmt=0
        // [cov] 383ec..38428 insns=16 stmt=2
L_383ec:
        String vebc = "Content-Type"
        String ved8 = "application/x-www-form-urlencoded"
        // [cov] 3842c..38454 insns=11 stmt=0
        // [cov] 38458..38458 insns=1 stmt=0
        // [cov] 3845c..3845c insns=1 stmt=0
        // [cov] 38460..38490 insns=13 stmt=1
L_38460:
        v6f0.setRequestProperty(vebc, ved8)
        // [cov] 38494..38498 insns=2 stmt=0
        // [cov] 3849c..384c4 insns=11 stmt=0
        // [cov] 384c8..384c8 insns=1 stmt=0
        // [cov] 384cc..384cc insns=1 stmt=0
        // [cov] 384d0..38500 insns=13 stmt=1
L_384d0:
        this.b.z(v6f0)
        // [cov] 38504..38504 insns=1 stmt=1
        if (vebc == 0) goto L_3851c
        // [cov] 38508..38518 insns=5 stmt=0
        // [cov] 3851c..38520 insns=2 stmt=0
L_3851c:
        // [cov] 38524..38534 insns=5 stmt=0
        // [cov] 38538..38538 insns=1 stmt=0
        // [cov] 3853c..3853c insns=1 stmt=0
        // [cov] 38540..38568 insns=11 stmt=1
L_38540:
        Object v1008 = new c.c.a.z3.f
        // [cov] 3856c..3856c insns=1 stmt=1
        if (v1008 == 0) goto L_3975c
        // [cov] 38570..38574 insns=2 stmt=0
        // [cov] 38578..385a0 insns=11 stmt=0
        // [cov] 385a4..385a4 insns=1 stmt=0
        // [cov] 385a8..385a8 insns=1 stmt=0
        // [cov] 385ac..385e0 insns=14 stmt=1
L_385ac:
        v1008.<init>(6)
        // [cov] 385e4..385e8 insns=2 stmt=0
        // [cov] 385ec..38614 insns=11 stmt=0
        // [cov] 38618..38618 insns=1 stmt=0
        // [cov] 3861c..3861c insns=1 stmt=0
        // [cov] 38620..38650 insns=13 stmt=1
L_38620:
        Object v10f0 = v1008.toString()
        // [cov] 38654..38668 insns=6 stmt=1
        if (ved8 == 0) goto L_38680
        // [cov] 3866c..3867c insns=5 stmt=0
        // [cov] 38680..38684 insns=2 stmt=0
L_38680:
        // [cov] 38688..38698 insns=5 stmt=0
        // [cov] 3869c..3869c insns=1 stmt=0
        // [cov] 386a0..386a0 insns=1 stmt=0
        // [cov] 386a4..386cc insns=11 stmt=1
L_386a4:
        Object v116c = new java.lang.StringBuilder
        // [cov] 386d0..386d0 insns=1 stmt=1
        if (v116c == 0) goto L_3975c
        // [cov] 386d4..386d8 insns=2 stmt=0
        // [cov] 386dc..38704 insns=11 stmt=0
        // [cov] 38708..38708 insns=1 stmt=0
        // [cov] 3870c..3870c insns=1 stmt=0
        // [cov] 38710..3873c insns=12 stmt=1
L_38710:
        v116c.<init>()
        // [cov] 38740..38744 insns=2 stmt=0
        // [cov] 38748..38770 insns=11 stmt=0
        // [cov] 38774..38774 insns=1 stmt=0
        // [cov] 38778..38778 insns=1 stmt=0
        // [cov] 3877c..387b0 insns=14 stmt=1
L_3877c:
        Object v1250 = v116c.append(this.c)
        // [cov] 387b4..387b4 insns=1 stmt=1
        if (v1250 == 0) goto L_387cc
        // [cov] 387b8..387c8 insns=5 stmt=0
        // [cov] 387cc..387d0 insns=2 stmt=0
L_387cc:
        // [cov] 387d4..387fc insns=11 stmt=0
        // [cov] 38800..38800 insns=1 stmt=0
        // [cov] 38804..38804 insns=1 stmt=0
        // [cov] 38808..3883c insns=14 stmt=1
L_38808:
        Object v12dc = v116c.append(v2cc)
        // [cov] 38840..38840 insns=1 stmt=1
        if (v12dc == 0) goto L_38858
        // [cov] 38844..38854 insns=5 stmt=0
        // [cov] 38858..3885c insns=2 stmt=0
L_38858:
        // [cov] 38860..38888 insns=11 stmt=0
        // [cov] 3888c..3888c insns=1 stmt=0
        // [cov] 38890..38890 insns=1 stmt=0
        // [cov] 38894..388c8 insns=14 stmt=1
L_38894:
        Object v1368 = la8.x(this.b)
        // [cov] 388cc..388d0 insns=2 stmt=0
        // [cov] 388d4..388fc insns=11 stmt=0
        // [cov] 38900..38900 insns=1 stmt=0
        // [cov] 38904..38904 insns=1 stmt=0
        // [cov] 38908..38940 insns=15 stmt=1
L_38908:
        Object v13e0 = v116c.append(v1368)
        // [cov] 38944..38944 insns=1 stmt=1
        if (v13e0 == 0) goto L_3895c
        // [cov] 38948..38958 insns=5 stmt=0
        // [cov] 3895c..38960 insns=2 stmt=0
L_3895c:
        // [cov] 38964..3898c insns=11 stmt=0
        // [cov] 38990..38990 insns=1 stmt=0
        // [cov] 38994..38994 insns=1 stmt=0
        // [cov] 38998..389cc insns=14 stmt=1
L_38998:
        Object v146c = v116c.append(v2cc)
        // [cov] 389d0..389d0 insns=1 stmt=1
        if (v146c == 0) goto L_389e8
        // [cov] 389d4..389e4 insns=5 stmt=0
        // [cov] 389e8..389ec insns=2 stmt=0
L_389e8:
        // [cov] 389f0..38a18 insns=11 stmt=0
        // [cov] 38a1c..38a1c insns=1 stmt=0
        // [cov] 38a20..38a20 insns=1 stmt=0
        // [cov] 38a24..38a58 insns=14 stmt=1
L_38a24:
        Object v14f8 = v116c.append(v10f0)
        // [cov] 38a5c..38a5c insns=1 stmt=1
        if (v14f8 == 0) goto L_38a74
        // [cov] 38a60..38a70 insns=5 stmt=0
        // [cov] 38a74..38a78 insns=2 stmt=0
L_38a74:
        // [cov] 38a7c..38aa4 insns=11 stmt=0
        // [cov] 38aa8..38aa8 insns=1 stmt=0
        // [cov] 38aac..38aac insns=1 stmt=0
        // [cov] 38ab0..38ae0 insns=13 stmt=1
L_38ab0:
        Object v1580 = v116c.toString()
        // [cov] 38ae4..38ae4 insns=1 stmt=1
        if (v2cc == 0) goto L_38afc
        // [cov] 38ae8..38af8 insns=5 stmt=0
        // [cov] 38afc..38b14 insns=7 stmt=0
L_38afc:
        // [cov] 38b18..38b28 insns=5 stmt=0
        // [cov] 38b2c..38b2c insns=1 stmt=0
        // [cov] 38b30..38b30 insns=1 stmt=0
        // [cov] 38b34..38b5c insns=11 stmt=1
L_38b34:
        Object v15fc = new java.lang.StringBuilder
        // [cov] 38b60..38b60 insns=1 stmt=1
        if (v15fc == 0) goto L_3975c
        // [cov] 38b64..38b68 insns=2 stmt=0
        // [cov] 38b6c..38b94 insns=11 stmt=0
        // [cov] 38b98..38b98 insns=1 stmt=0
        // [cov] 38b9c..38b9c insns=1 stmt=0
        // [cov] 38ba0..38bcc insns=12 stmt=1
L_38ba0:
        v15fc.<init>()
        // [cov] 38bd0..38bd4 insns=2 stmt=1
        if (v1368 == 0) goto L_38bec
        // [cov] 38bd8..38be8 insns=5 stmt=0
        // [cov] 38bec..38c0c insns=9 stmt=1
L_38bec:
        String v16bc = "version=10&code=1&msg="
        // [cov] 38c10..38c38 insns=11 stmt=0
        // [cov] 38c3c..38c3c insns=1 stmt=0
        // [cov] 38c40..38c40 insns=1 stmt=0
        // [cov] 38c44..38c7c insns=15 stmt=1
L_38c44:
        Object v171c = v15fc.append(v16bc)
        // [cov] 38c80..38c80 insns=1 stmt=1
        if (v171c == 0) goto L_38c98
        // [cov] 38c84..38c94 insns=5 stmt=0
        // [cov] 38c98..38c9c insns=2 stmt=0
L_38c98:
        // [cov] 38ca0..38cc8 insns=11 stmt=0
        // [cov] 38ccc..38ccc insns=1 stmt=0
        // [cov] 38cd0..38cd0 insns=1 stmt=0
        // [cov] 38cd4..38d08 insns=14 stmt=1
L_38cd4:
        Object v17a8 = la8.m(v1580)
        // [cov] 38d0c..38d0c insns=1 stmt=1
        if (v1580 == 0) goto L_38d24
        // [cov] 38d10..38d20 insns=5 stmt=0
        // [cov] 38d24..38d28 insns=2 stmt=0
L_38d24:
        // [cov] 38d2c..38d54 insns=11 stmt=0
        // [cov] 38d58..38d58 insns=1 stmt=0
        // [cov] 38d5c..38d5c insns=1 stmt=0
        // [cov] 38d60..38d94 insns=14 stmt=1
L_38d60:
        Object v1834 = v15fc.append(v17a8)
        // [cov] 38d98..38d98 insns=1 stmt=1
        if (v1834 == 0) goto L_38db0
        // [cov] 38d9c..38dac insns=5 stmt=0
        // [cov] 38db0..38db4 insns=2 stmt=0
L_38db0:
        // [cov] 38db8..38de0 insns=11 stmt=0
        // [cov] 38de4..38de4 insns=1 stmt=0
        // [cov] 38de8..38de8 insns=1 stmt=0
        // [cov] 38dec..38e1c insns=13 stmt=1
L_38dec:
        Object v18bc = v15fc.toString()
        // [cov] 38e20..38e20 insns=1 stmt=1
        if (v17a8 == 0) goto L_38e38
        // [cov] 38e24..38e34 insns=5 stmt=0
        // [cov] 38e38..38e50 insns=7 stmt=0
L_38e38:
        // [cov] 38e54..38e64 insns=5 stmt=0
        // [cov] 38e68..38e68 insns=1 stmt=0
        // [cov] 38e6c..38e6c insns=1 stmt=0
        // [cov] 38e70..38e98 insns=11 stmt=1
L_38e70:
        Object v1938 = new java.io.BufferedWriter
        // [cov] 38e9c..38ea0 insns=2 stmt=1
        if (v16bc == 0) goto L_38eb8
        // [cov] 38ea4..38eb4 insns=5 stmt=0
        // [cov] 38eb8..38ebc insns=2 stmt=0
L_38eb8:
        // [cov] 38ec0..38ed0 insns=5 stmt=0
        // [cov] 38ed4..38ed4 insns=1 stmt=0
        // [cov] 38ed8..38ed8 insns=1 stmt=0
        // [cov] 38edc..38f04 insns=11 stmt=1
L_38edc:
        Object v19a4 = new java.io.OutputStreamWriter
        // [cov] 38f08..38f0c insns=2 stmt=0
        // [cov] 38f10..38f38 insns=11 stmt=0
        // [cov] 38f3c..38f3c insns=1 stmt=0
        // [cov] 38f40..38f40 insns=1 stmt=0
        // [cov] 38f44..38f74 insns=13 stmt=1
L_38f44:
        Object v1a14 = v6f0.getOutputStream()
        // [cov] 38f78..38f7c insns=2 stmt=0
        // [cov] 38f80..38fa8 insns=11 stmt=0
        // [cov] 38fac..38fac insns=1 stmt=0
        // [cov] 38fb0..38fb0 insns=1 stmt=0
        // [cov] 38fb4..38fe0 insns=12 stmt=0
L_38fb4:
        // [cov] 38fe4..38fe8 insns=2 stmt=1
        if (v19a4 == 0) goto L_3975c
        // [cov] 38fec..38ff0 insns=2 stmt=0
        // [cov] 38ff4..3901c insns=11 stmt=0
        // [cov] 39020..39020 insns=1 stmt=0
        // [cov] 39024..39024 insns=1 stmt=0
        // [cov] 39028..39058 insns=13 stmt=1
L_39028:
        v19a4.<init>(v1a14, lc0.UTF_8)
        // [cov] 3905c..3905c insns=1 stmt=1
        if (v1938 == 0) goto L_3975c
        // [cov] 39060..39064 insns=2 stmt=0
        // [cov] 39068..39090 insns=11 stmt=0
        // [cov] 39094..39094 insns=1 stmt=0
        // [cov] 39098..39098 insns=1 stmt=0
        // [cov] 3909c..390d0 insns=14 stmt=1
L_3909c:
        v1938.<init>(v19a4)
        // [cov] 390d4..390d8 insns=2 stmt=0
        // [cov] 390dc..39104 insns=11 stmt=0
        // [cov] 39108..39108 insns=1 stmt=0
        // [cov] 3910c..3910c insns=1 stmt=0
        // [cov] 39110..39144 insns=14 stmt=1
L_39110:
        v1938.write(v18bc)
        // [cov] 39148..3914c insns=2 stmt=0
        // [cov] 39150..39178 insns=11 stmt=0
        // [cov] 3917c..3917c insns=1 stmt=0
        // [cov] 39180..39180 insns=1 stmt=0
        // [cov] 39184..391b0 insns=12 stmt=1
L_39184:
        v1938.flush()
        // [cov] 391b4..391b8 insns=2 stmt=0
        // [cov] 391bc..391e4 insns=11 stmt=0
        // [cov] 391e8..391e8 insns=1 stmt=0
        // [cov] 391ec..391ec insns=1 stmt=0
        // [cov] 391f0..3921c insns=12 stmt=1
L_391f0:
        v1938.close()
        // [cov] 39220..39224 insns=2 stmt=0
        // [cov] 39228..39250 insns=11 stmt=0
        // [cov] 39254..39254 insns=1 stmt=0
        // [cov] 39258..39258 insns=1 stmt=0
        // [cov] 3925c..3928c insns=13 stmt=1
L_3925c:
        int v1d2c = v6f0.getResponseCode()
        // [cov] 39290..39294 insns=2 stmt=1
        if (v1d2c != 200) goto L_39520
        // [cov] 39298..3929c insns=2 stmt=0
        // [cov] 392a0..392c8 insns=11 stmt=0
        // [cov] 392cc..392cc insns=1 stmt=0
        // [cov] 392d0..392d0 insns=1 stmt=0
        // [cov] 392d4..39304 insns=13 stmt=1
L_392d4:
        Object v1da4 = v6f0.getInputStream()
        // [cov] 39308..3930c insns=2 stmt=1
        if (v18bc == 0) goto L_39324
        // [cov] 39310..39320 insns=5 stmt=0
        // [cov] 39324..3933c insns=7 stmt=0
L_39324:
        // [cov] 39340..39350 insns=5 stmt=0
        // [cov] 39354..39354 insns=1 stmt=0
        // [cov] 39358..39358 insns=1 stmt=0
        // [cov] 3935c..39384 insns=11 stmt=1
L_3935c:
        Object v1e24 = new java.io.BufferedReader
        // [cov] 39388..393a0 insns=7 stmt=0
        // [cov] 393a4..393b4 insns=5 stmt=0
        // [cov] 393b8..393b8 insns=1 stmt=0
        // [cov] 393bc..393bc insns=1 stmt=0
        // [cov] 393c0..393e8 insns=11 stmt=1
L_393c0:
        Object v1e88 = new java.io.InputStreamReader
        // [cov] 393ec..393f0 insns=2 stmt=1
        if (v1e88 == 0) goto L_3975c
        // [cov] 393f4..393f8 insns=2 stmt=0
        // [cov] 393fc..39424 insns=11 stmt=0
        // [cov] 39428..39428 insns=1 stmt=0
        // [cov] 3942c..3942c insns=1 stmt=0
        // [cov] 39430..39460 insns=13 stmt=1
L_39430:
        v1e88.<init>(v1da4)
        // [cov] 39464..39468 insns=2 stmt=1
        if (v1e24 == 0) goto L_3975c
        // [cov] 3946c..39470 insns=2 stmt=0
        // [cov] 39474..3949c insns=11 stmt=0
        // [cov] 394a0..394a0 insns=1 stmt=0
        // [cov] 394a4..394a4 insns=1 stmt=0
        // [cov] 394a8..394dc insns=14 stmt=1
L_394a8:
        v1e24.<init>(v1e88)
        // [cov] 394e0..394e0 insns=1 stmt=1
        if (v1da4 == 0) goto L_394f8
        // [cov] 394e4..394f4 insns=5 stmt=0
        // [cov] 394f8..394fc insns=2 stmt=0
L_394f8:
        // [cov] 39500..39510 insns=5 stmt=0
        // [cov] 39514..39514 insns=1 stmt=0
        // [cov] 39518..3951c insns=2 stmt=1
        goto L_3acd4
        // [cov] 39520..39524 insns=2 stmt=1
L_39520:
        if (v1d2c != 400) goto L_3960c
        // [cov] 39528..39528 insns=1 stmt=1
        if (this.c == 0) goto L_39540
        // [cov] 3952c..3953c insns=5 stmt=0
        // [cov] 39540..39544 insns=2 stmt=0
L_39540:
        // [cov] 39548..39558 insns=5 stmt=0
        // [cov] 3955c..3955c insns=1 stmt=0
        // [cov] 39560..39560 insns=1 stmt=0
        // [cov] 39564..3958c insns=11 stmt=1
L_39564:
        Object v202c = new c.c.a.s2
        // [cov] 39590..39590 insns=1 stmt=1
        if (v202c == 0) goto L_3975c
        // [cov] 39594..39598 insns=2 stmt=0
        // [cov] 3959c..395c4 insns=11 stmt=0
        // [cov] 395c8..395c8 insns=1 stmt=0
        // [cov] 395cc..395d0 insns=2 stmt=1
        goto L_396b4
        // [cov] 395d4..395d4 insns=1 stmt=0
L_395d4:
        // [cov] 395d8..39600 insns=11 stmt=1
L_395d8:
        Object v20a0 = new java.lang.StringBuilder
        // [cov] 39604..39608 insns=2 stmt=1
        goto L_3acd4
        // [cov] 3960c..3960c insns=1 stmt=1
L_3960c:
        if (this.c == 0) goto L_39624
        // [cov] 39610..39620 insns=5 stmt=0
        // [cov] 39624..39628 insns=2 stmt=0
L_39624:
        // [cov] 3962c..3963c insns=5 stmt=0
        // [cov] 39640..39640 insns=1 stmt=0
        // [cov] 39644..39644 insns=1 stmt=0
        // [cov] 39648..39670 insns=11 stmt=1
L_39648:
        Object v2110 = new c.c.a.f2
        // [cov] 39674..39674 insns=1 stmt=1
        if (v2110 == 0) goto L_3975c
        // [cov] 39678..3967c insns=2 stmt=0
        // [cov] 39680..396a8 insns=11 stmt=0
        // [cov] 396ac..396ac insns=1 stmt=0
        // [cov] 396b0..396b0 insns=1 stmt=0
        // [cov] 396b4..396e4 insns=13 stmt=1
L_396b4:
        x22.x2(this.b)
        // [cov] 396e8..396ec insns=2 stmt=0
        // [cov] 396f0..39718 insns=11 stmt=0
        // [cov] 3971c..3971c insns=1 stmt=0
        // [cov] 39720..39720 insns=1 stmt=0
        // [cov] 39724..39754 insns=13 stmt=1
L_39724:
        this.b.runOnUiThread(x22)
    } catch (java.lang.Exception e) {   // 381c8
        goto L_39774;
    }
// [cov] 39758..39758 insns=1 stmt=1
goto L_3803c
// [cov] 3975c..39770 insns=6 stmt=1
L_3975c:
throw new NullPointerException()
// [cov] 39774..397a8 insns=14 stmt=1
L_39774:
Object v223c = exception
// [cov] 397ac..397ac insns=1 stmt=1
if (!v223c instanceof java.lang.Exception) goto L_397cc
// [cov] 397b0..397b0 insns=1 stmt=1
if (x22 == 0) goto L_37d2c
// [cov] 397b4..397c8 insns=6 stmt=1
goto L_37d2c
// [cov] 397cc..397dc insns=5 stmt=0
L_397cc:
// [cov] 397e0..397e0 insns=1 stmt=1
if (!v223c instanceof java.lang.Throwable) goto L_3aff4
// [cov] 397e4..397e8 insns=2 stmt=1
if (this.b != 0) goto L_3adbc
// [cov] 397ec..397ec insns=1 stmt=1
goto L_3add0
// [cov] 397f0..397f0 insns=1 stmt=1
L_397f0:
if (v20a0 == 0) goto L_39b80
// [cov] 397f4..397f8 insns=2 stmt=0
// [cov] 397fc..39824 insns=11 stmt=0
// [cov] 39828..39828 insns=1 stmt=0
// [cov] 3982c..39830 insns=2 stmt=1
goto L_3acd4
// [cov] 39834..39834 insns=1 stmt=0
L_39834:
// [cov] 39838..39864 insns=12 stmt=1
L_39838:
v20a0.<init>()
// [cov] 39868..3986c insns=2 stmt=1
goto L_3acd4
// [cov] 39870..39878 insns=3 stmt=0
L_39870:
// [cov] 3987c..3987c insns=1 stmt=1
goto L_398a0
// [cov] 39880..39894 insns=6 stmt=0
L_39880:
// [cov] 39898..3989c insns=2 stmt=0
L_39898:
// [cov] 398a0..398c8 insns=11 stmt=0
L_398a0:
    try {   // 受检区间 398cc..39900，handler L_3acd4
        // [cov] 398cc..398cc insns=1 stmt=0
        // [cov] 398d0..398d0 insns=1 stmt=0
        // [cov] 398d4..39904 insns=13 stmt=1
L_398d4:
        Object v23a4 = v1e24.readLine()
    } catch (java.lang.Exception e) {   // 398cc
        goto L_3acd4;
    }
// [cov] 39908..3990c insns=2 stmt=1
if (? == 0) goto L_39924
// [cov] 39910..39920 insns=5 stmt=0
// [cov] 39924..39924 insns=1 stmt=1
L_39924:
if (v23a4 == 0) goto L_399b0
// [cov] 39928..3992c insns=2 stmt=0
// [cov] 39930..39958 insns=11 stmt=0
// [cov] 3995c..3995c insns=1 stmt=0
// [cov] 39960..39960 insns=1 stmt=0
// [cov] 39964..39998 insns=14 stmt=1
L_39964:
Object v2438 = v20a0.append(v23a4)
// [cov] 3999c..399a0 insns=2 stmt=1
if (v2438 == 0) goto L_39898
// [cov] 399a4..399a4 insns=1 stmt=1
goto L_39880
// [cov] 399a8..399ac insns=2 stmt=1
L_399a8:
goto L_3acd4
// [cov] 399b0..399b4 insns=2 stmt=0
L_399b0:
// [cov] 399b8..399e0 insns=11 stmt=0
// [cov] 399e4..399e4 insns=1 stmt=0
// [cov] 399e8..399ec insns=2 stmt=1
goto L_3acd4
// [cov] 399f0..399f0 insns=1 stmt=0
L_399f0:
// [cov] 399f4..39a24 insns=13 stmt=1
L_399f4:
Object v24c4 = v20a0.toString()
// [cov] 39a28..39a2c insns=2 stmt=1
goto L_3acd4
// [cov] 39a30..39a30 insns=1 stmt=1
L_39a30:
if (v24c4 == 0) goto L_39a48
// [cov] 39a34..39a44 insns=5 stmt=0
// [cov] 39a48..39a4c insns=2 stmt=0
L_39a48:
// [cov] 39a50..39a60 insns=5 stmt=0
// [cov] 39a64..39a64 insns=1 stmt=0
// [cov] 39a68..39a6c insns=2 stmt=1
goto L_3acd4
// [cov] 39a70..39a70 insns=1 stmt=0
L_39a70:
// [cov] 39a74..39a9c insns=11 stmt=1
L_39a74:
Object v253c = new org.json.JSONObject
// [cov] 39aa0..39aa4 insns=2 stmt=1
goto L_3acd4
// [cov] 39aa8..39aac insns=2 stmt=0
L_39aa8:
// [cov] 39ab0..39ad8 insns=11 stmt=0
// [cov] 39adc..39adc insns=1 stmt=0
// [cov] 39ae0..39ae4 insns=2 stmt=1
goto L_3acd4
// [cov] 39ae8..39ae8 insns=1 stmt=0
L_39ae8:
// [cov] 39aec..39b1c insns=13 stmt=1
L_39aec:
Object v25bc = v20a0.toString()
// [cov] 39b20..39b24 insns=2 stmt=1
goto L_3acd4
// [cov] 39b28..39b3c insns=6 stmt=1
L_39b28:
if (v253c == 0) goto L_39b80
// [cov] 39b40..39b44 insns=2 stmt=0
// [cov] 39b48..39b70 insns=11 stmt=0
// [cov] 39b74..39b74 insns=1 stmt=0
// [cov] 39b78..39b7c insns=2 stmt=1
goto L_3acd4
// [cov] 39b80..39b94 insns=6 stmt=1
L_39b80:
throw new NullPointerException()
// [cov] 39b98..39b9c insns=2 stmt=1
goto L_3acd4
// [cov] 39ba0..39ba0 insns=1 stmt=0
L_39ba0:
// [cov] 39ba4..39bd4 insns=13 stmt=1
L_39ba4:
v253c.<init>(v25bc)
// [cov] 39bd8..39bdc insns=2 stmt=1
goto L_3acd4
// [cov] 39be0..39be0 insns=1 stmt=1
L_39be0:
if (v25bc == 0) goto L_39bf8
// [cov] 39be4..39bf4 insns=5 stmt=0
// [cov] 39bf8..39c18 insns=9 stmt=1
L_39bf8:
String v26c8 = "result_code"
// [cov] 39c1c..39c44 insns=11 stmt=0
// [cov] 39c48..39c48 insns=1 stmt=0
// [cov] 39c4c..39c50 insns=2 stmt=1
goto L_3acd4
// [cov] 39c54..39c54 insns=1 stmt=0
L_39c54:
// [cov] 39c58..39c90 insns=15 stmt=1
L_39c58:
int v2730 = v253c.optInt(v26c8)
// [cov] 39c94..39c98 insns=2 stmt=1
goto L_3acd4
// [cov] 39c9c..39cd0 insns=14 stmt=1
L_39c9c:
String v2780 = "result"
// [cov] 39cd4..39cfc insns=11 stmt=0
// [cov] 39d00..39d00 insns=1 stmt=0
// [cov] 39d04..39d08 insns=2 stmt=1
goto L_3acd4
// [cov] 39d0c..39d0c insns=1 stmt=0
L_39d0c:
// [cov] 39d10..39d44 insns=14 stmt=1
L_39d10:
Object v27e4 = v253c.optString(v2780)
// [cov] 39d48..39d4c insns=2 stmt=1
goto L_3acd4
// [cov] 39d50..39d68 insns=7 stmt=1
L_39d50:
if (v2730 == 1) goto L_39e2c
// [cov] 39d6c..39d70 insns=2 stmt=1
if (v2730 != 2) goto L_3ab34
// [cov] 39d74..39d74 insns=1 stmt=1
if (this.c == 0) goto L_39d8c
// [cov] 39d78..39d88 insns=5 stmt=0
// [cov] 39d8c..39d90 insns=2 stmt=0
L_39d8c:
// [cov] 39d94..39da4 insns=5 stmt=0
    try {   // 受检区间 39da8..3ab2c，handler L_3acd4
        // [cov] 39da8..39da8 insns=1 stmt=0
        // [cov] 39dac..39dac insns=1 stmt=0
        // [cov] 39db0..39dd8 insns=11 stmt=1
L_39db0:
        Object v2878 = new c.c.a.e2
        // [cov] 39ddc..39ddc insns=1 stmt=1
        if (v2878 == 0) goto L_3acbc
        // [cov] 39de0..39de4 insns=2 stmt=0
        // [cov] 39de8..39e10 insns=11 stmt=0
        // [cov] 39e14..39e14 insns=1 stmt=0
        // [cov] 39e18..39e18 insns=1 stmt=0
        // [cov] 39e1c..39e28 insns=4 stmt=1
L_39e1c:
        goto L_3aa94
        // [cov] 39e2c..39e30 insns=2 stmt=1
L_39e2c:
        if (v26c8 == 0) goto L_39e48
        // [cov] 39e34..39e44 insns=5 stmt=0
        // [cov] 39e48..39e4c insns=2 stmt=0
L_39e48:
        // [cov] 39e50..39e60 insns=5 stmt=0
        // [cov] 39e64..39e64 insns=1 stmt=0
        // [cov] 39e68..39e68 insns=1 stmt=0
        // [cov] 39e6c..39e94 insns=11 stmt=1
L_39e6c:
        Object v2934 = new java.lang.StringBuilder
        // [cov] 39e98..39e98 insns=1 stmt=1
        if (v2934 == 0) goto L_3acbc
        // [cov] 39e9c..39ea0 insns=2 stmt=0
        // [cov] 39ea4..39ecc insns=11 stmt=0
        // [cov] 39ed0..39ed0 insns=1 stmt=0
        // [cov] 39ed4..39ed4 insns=1 stmt=0
        // [cov] 39ed8..39f04 insns=12 stmt=1
L_39ed8:
        v2934.<init>()
        // [cov] 39f08..39f0c insns=2 stmt=0
        // [cov] 39f10..39f38 insns=11 stmt=0
        // [cov] 39f3c..39f3c insns=1 stmt=0
        // [cov] 39f40..39f40 insns=1 stmt=0
        // [cov] 39f44..39f78 insns=14 stmt=1
L_39f44:
        Object v2a18 = la8.x(this.b)
        // [cov] 39f7c..39f7c insns=1 stmt=1
        if (vc44 == 0) goto L_39f94
        // [cov] 39f80..39f90 insns=5 stmt=0
        // [cov] 39f94..39f98 insns=2 stmt=0
L_39f94:
        // [cov] 39f9c..39fc4 insns=11 stmt=0
        // [cov] 39fc8..39fc8 insns=1 stmt=0
        // [cov] 39fcc..39fcc insns=1 stmt=0
        // [cov] 39fd0..3a004 insns=14 stmt=1
L_39fd0:
        Object v2aa4 = v2934.append(v2a18)
        // [cov] 3a008..3a008 insns=1 stmt=1
        if (v2aa4 == 0) goto L_3a020
        // [cov] 3a00c..3a01c insns=5 stmt=0
        // [cov] 3a020..3a024 insns=2 stmt=0
L_3a020:
        // [cov] 3a028..3a050 insns=11 stmt=0
        // [cov] 3a054..3a054 insns=1 stmt=0
        // [cov] 3a058..3a058 insns=1 stmt=0
        // [cov] 3a05c..3a090 insns=14 stmt=1
L_3a05c:
        Object v2b30 = v2934.append(v10f0)
        // [cov] 3a094..3a094 insns=1 stmt=1
        if (v2b30 == 0) goto L_3a0ac
        // [cov] 3a098..3a0a8 insns=5 stmt=0
        // [cov] 3a0ac..3a0b0 insns=2 stmt=0
L_3a0ac:
        // [cov] 3a0b4..3a0dc insns=11 stmt=0
        // [cov] 3a0e0..3a0e0 insns=1 stmt=0
        // [cov] 3a0e4..3a0e4 insns=1 stmt=0
        // [cov] 3a0e8..3a118 insns=13 stmt=1
L_3a0e8:
        Object v2bb8 = v2934.toString()
        // [cov] 3a11c..3a134 insns=7 stmt=0
        // [cov] 3a138..3a160 insns=11 stmt=0
        // [cov] 3a164..3a164 insns=1 stmt=0
        // [cov] 3a168..3a168 insns=1 stmt=0
        // [cov] 3a16c..3a1a8 insns=16 stmt=1
L_3a16c:
        boolean v2c48 = la8.K(v2bb8, v27e4)
        // [cov] 3a1ac..3a1b0 insns=2 stmt=0
        // [cov] 3a1b4..3a1b8 insns=2 stmt=0
        // [cov] 3a1bc..3a1e4 insns=11 stmt=0
        // [cov] 3a1e8..3a1e8 insns=1 stmt=0
        // [cov] 3a1ec..3a1ec insns=1 stmt=0
        // [cov] 3a1f0..3a224 insns=14 stmt=1
L_3a1f0:
        Object v2cc4 = le8.a(this.b)
        // [cov] 3a228..3a228 insns=1 stmt=1
        if (v2bb8 == 0) goto L_3a240
        // [cov] 3a22c..3a23c insns=5 stmt=0
        // [cov] 3a240..3a240 insns=1 stmt=1
L_3a240:
        if (v2cc4 == 0) goto L_3acbc
        // [cov] 3a244..3a248 insns=2 stmt=0
        // [cov] 3a24c..3a274 insns=11 stmt=0
        // [cov] 3a278..3a278 insns=1 stmt=0
        // [cov] 3a27c..3a27c insns=1 stmt=0
        // [cov] 3a280..3a2b0 insns=13 stmt=1
L_3a280:
        Object v2d50 = v2cc4.edit()
        // [cov] 3a2b4..3a2c8 insns=6 stmt=1
        if (v2a18 == 0) goto L_3a2e0
        // [cov] 3a2cc..3a2dc insns=5 stmt=0
        // [cov] 3a2e0..3a2fc insns=8 stmt=2
L_3a2e0:
        String v2db0 = "verify_code"
        if (v2d50 == 0) goto L_3acbc
        // [cov] 3a300..3a304 insns=2 stmt=0
        // [cov] 3a308..3a330 insns=11 stmt=0
        // [cov] 3a334..3a334 insns=1 stmt=0
        // [cov] 3a338..3a338 insns=1 stmt=0
        // [cov] 3a33c..3a370 insns=14 stmt=1
L_3a33c:
        Object v2e10 = v2d50.putString(v2db0, v10f0)
        // [cov] 3a374..3a388 insns=6 stmt=1
        if (v2e10 == 0) goto L_3acbc
        // [cov] 3a38c..3a390 insns=2 stmt=0
        // [cov] 3a394..3a3bc insns=11 stmt=0
        // [cov] 3a3c0..3a3c0 insns=1 stmt=0
        // [cov] 3a3c4..3a3c4 insns=1 stmt=0
        // [cov] 3a3c8..3a3f4 insns=12 stmt=1
L_3a3c8:
        v2e10.apply()
        // [cov] 3a3f8..3a3fc insns=2 stmt=0
        // [cov] 3a400..3a428 insns=11 stmt=0
        // [cov] 3a42c..3a42c insns=1 stmt=0
        // [cov] 3a430..3a430 insns=1 stmt=0
        // [cov] 3a434..3a468 insns=14 stmt=1
L_3a434:
        Object v2f08 = le8.a(this.b)
        // [cov] 3a46c..3a480 insns=6 stmt=1
        if (v2f08 == 0) goto L_3acbc
        // [cov] 3a484..3a488 insns=2 stmt=0
        // [cov] 3a48c..3a4b4 insns=11 stmt=0
        // [cov] 3a4b8..3a4b8 insns=1 stmt=0
        // [cov] 3a4bc..3a4bc insns=1 stmt=0
        // [cov] 3a4c0..3a4f0 insns=13 stmt=1
L_3a4c0:
        Object v2f90 = v2f08.edit()
        // [cov] 3a4f4..3a508 insns=6 stmt=1
        if (v2db0 == 0) goto L_3a520
        // [cov] 3a50c..3a51c insns=5 stmt=0
        // [cov] 3a520..3a53c insns=8 stmt=2
L_3a520:
        String v2ff0 = "payment"
        if (v2f90 == 0) goto L_3acbc
        // [cov] 3a540..3a544 insns=2 stmt=0
        // [cov] 3a548..3a570 insns=11 stmt=0
        // [cov] 3a574..3a574 insns=1 stmt=0
        // [cov] 3a578..3a578 insns=1 stmt=0
        // [cov] 3a57c..3a5b0 insns=14 stmt=1
L_3a57c:
        Object v3050 = v2f90.putString(v2ff0, this.c)
        // [cov] 3a5b4..3a5b4 insns=1 stmt=1
        if (this.c == 0) goto L_3a5cc
        // [cov] 3a5b8..3a5c8 insns=5 stmt=0
        // [cov] 3a5cc..3a5cc insns=1 stmt=1
L_3a5cc:
        if (v3050 == 0) goto L_3a890
        // [cov] 3a5d0..3a5d4 insns=2 stmt=0
        // [cov] 3a5d8..3a600 insns=11 stmt=0
        // [cov] 3a604..3a604 insns=1 stmt=0
        // [cov] 3a608..3a60c insns=2 stmt=1
        goto L_3acd4
        // [cov] 3a610..3a610 insns=1 stmt=1
L_3a610:
        if (this.c == 0) goto L_3a628
        // [cov] 3a614..3a624 insns=5 stmt=0
        // [cov] 3a628..3a62c insns=2 stmt=0
L_3a628:
        // [cov] 3a630..3a640 insns=5 stmt=0
        // [cov] 3a644..3a644 insns=1 stmt=0
        // [cov] 3a648..3a648 insns=1 stmt=0
        // [cov] 3a64c..3a674 insns=11 stmt=1
L_3a64c:
        Object v3114 = new c.c.a.c2
        // [cov] 3a678..3a678 insns=1 stmt=1
        if (v3114 == 0) goto L_3acbc
        // [cov] 3a67c..3a680 insns=2 stmt=0
        // [cov] 3a684..3a6ac insns=11 stmt=0
        // [cov] 3a6b0..3a6b0 insns=1 stmt=0
        // [cov] 3a6b4..3a6b4 insns=1 stmt=0
        // [cov] 3a6b8..3a6bc insns=2 stmt=1
L_3a6b8:
        goto L_3aa94
        // [cov] 3a6c0..3a6c0 insns=1 stmt=0
L_3a6c0:
        // [cov] 3a6c4..3a6f0 insns=12 stmt=1
L_3a6c4:
        v3050.apply()
        // [cov] 3a6f4..3a6f8 insns=2 stmt=1
        goto L_3acd4
        // [cov] 3a6fc..3a700 insns=2 stmt=0
L_3a6fc:
        // [cov] 3a704..3a72c insns=11 stmt=0
        // [cov] 3a730..3a730 insns=1 stmt=0
        // [cov] 3a734..3a738 insns=2 stmt=1
        goto L_3acd4
        // [cov] 3a73c..3a73c insns=1 stmt=0
L_3a73c:
        // [cov] 3a740..3a774 insns=14 stmt=1
L_3a740:
        Object v3214 = le8.a(this.b)
        // [cov] 3a778..3a77c insns=2 stmt=1
        goto L_3acd4
        // [cov] 3a780..3a794 insns=6 stmt=1
L_3a780:
        if (v3214 == 0) goto L_3acbc
        // [cov] 3a798..3a79c insns=2 stmt=0
        // [cov] 3a7a0..3a7c8 insns=11 stmt=0
        // [cov] 3a7cc..3a7cc insns=1 stmt=0
        // [cov] 3a7d0..3a7d0 insns=1 stmt=0
        // [cov] 3a7d4..3a804 insns=13 stmt=1
L_3a7d4:
        Object v32a4 = v3214.edit()
        // [cov] 3a808..3a84c insns=18 stmt=2
        String v3300 = "signed_id"
        if (v32a4 == 0) goto L_3a890
        // [cov] 3a850..3a854 insns=2 stmt=0
        // [cov] 3a858..3a880 insns=11 stmt=0
        // [cov] 3a884..3a884 insns=1 stmt=0
        // [cov] 3a888..3a88c insns=2 stmt=1
        goto L_3acd4
        // [cov] 3a890..3a8a4 insns=6 stmt=1
L_3a890:
        throw new NullPointerException()
        // [cov] 3a8a8..3a8ac insns=2 stmt=1
        goto L_3acd4
        // [cov] 3a8b0..3a8b0 insns=1 stmt=0
L_3a8b0:
        // [cov] 3a8b4..3a8e8 insns=14 stmt=1
L_3a8b4:
        Object v3388 = v32a4.remove(v3300)
        // [cov] 3a8ec..3a8f0 insns=2 stmt=1
        goto L_3acd4
        // [cov] 3a8f4..3a908 insns=6 stmt=1
L_3a8f4:
        if (v3388 == 0) goto L_3acbc
        // [cov] 3a90c..3a910 insns=2 stmt=0
        // [cov] 3a914..3a93c insns=11 stmt=0
        // [cov] 3a940..3a940 insns=1 stmt=0
        // [cov] 3a944..3a944 insns=1 stmt=0
        // [cov] 3a948..3a974 insns=12 stmt=1
L_3a948:
        v3388.apply()
        // [cov] 3a978..3a97c insns=2 stmt=0
        // [cov] 3a980..3a9a8 insns=11 stmt=0
        // [cov] 3a9ac..3a9ac insns=1 stmt=0
        // [cov] 3a9b0..3a9b0 insns=1 stmt=0
        // [cov] 3a9b4..3a9e8 insns=14 stmt=1
L_3a9b4:
        this.b.y(v27e4)
        // [cov] 3a9ec..3aa04 insns=7 stmt=0
        // [cov] 3aa08..3aa18 insns=5 stmt=0
        // [cov] 3aa1c..3aa1c insns=1 stmt=0
        // [cov] 3aa20..3aa20 insns=1 stmt=0
        // [cov] 3aa24..3aa4c insns=11 stmt=1
L_3aa24:
        Object v34ec = new c.c.a.t2
        // [cov] 3aa50..3aa50 insns=1 stmt=1
        if (v34ec == 0) goto L_3acbc
        // [cov] 3aa54..3aa58 insns=2 stmt=0
        // [cov] 3aa5c..3aa84 insns=11 stmt=0
        // [cov] 3aa88..3aa88 insns=1 stmt=0
        // [cov] 3aa8c..3aa8c insns=1 stmt=0
        // [cov] 3aa90..3aa90 insns=1 stmt=0
L_3aa90:
        // [cov] 3aa94..3aac0 insns=12 stmt=1
L_3aa94:
        x22.x2()
        // [cov] 3aac4..3aac8 insns=2 stmt=0
        // [cov] 3aacc..3aaf4 insns=11 stmt=0
        // [cov] 3aaf8..3aaf8 insns=1 stmt=0
        // [cov] 3aafc..3aafc insns=1 stmt=0
        // [cov] 3ab00..3ab30 insns=13 stmt=1
L_3ab00:
        this.b.runOnUiThread(x22)
    } catch (java.lang.Exception e) {   // 39da8
        goto L_3acd4;
    }
// [cov] 3ab34..3ab38 insns=2 stmt=1
L_3ab34:
if (v27e4 == 0) goto L_3ab50
// [cov] 3ab3c..3ab4c insns=5 stmt=0
// [cov] 3ab50..3ab68 insns=7 stmt=1
L_3ab50:
if (v1e24 == 0) goto L_3803c
// [cov] 3ab6c..3ab70 insns=2 stmt=0
// [cov] 3ab74..3ab9c insns=11 stmt=0
    try {   // 受检区间 3aba0..3aba4，handler L_3abd8
        // [cov] 3aba0..3aba0 insns=1 stmt=0
    } catch (java.io.IOException e) {   // 3aba0
        goto L_3abd8;
    }
// [cov] 3aba4..3aba4 insns=1 stmt=0
// [cov] 3aba8..3abd4 insns=12 stmt=1
L_3aba8:
v1e24.close()
// [cov] 3abd8..3ac0c insns=14 stmt=1
L_3abd8:
Object v36a0 = exception
// [cov] 3ac10..3ac14 insns=2 stmt=1
if (!v36a0 instanceof java.io.IOException) goto L_3ac9c
// [cov] 3ac18..3ac28 insns=5 stmt=1
if (v36a0 == 0) goto L_3afa8
// [cov] 3ac2c..3ac30 insns=2 stmt=0
// [cov] 3ac34..3ac5c insns=11 stmt=0
// [cov] 3ac60..3ac60 insns=1 stmt=0
// [cov] 3ac64..3ac64 insns=1 stmt=0
// [cov] 3ac68..3ac94 insns=12 stmt=1
L_3ac68:
v36a0.printStackTrace()
// [cov] 3ac98..3ac98 insns=1 stmt=1
goto L_3803c
// [cov] 3ac9c..3acb8 insns=8 stmt=2
L_3ac9c:
throw x22
goto L_3b014
// [cov] 3acbc..3acd0 insns=6 stmt=1
L_3acbc:
throw new NullPointerException()
// [cov] 3acd4..3ad08 insns=14 stmt=1
L_3acd4:
Object v379c = exception
// [cov] 3ad0c..3ad0c insns=1 stmt=1
if (!v379c instanceof java.lang.Exception) goto L_3b048
// [cov] 3ad10..3ad10 insns=1 stmt=1
if (x22 == 0) goto L_3ad28
// [cov] 3ad14..3ad24 insns=5 stmt=0
// [cov] 3ad28..3ad2c insns=2 stmt=1
L_3ad28:
if (? == 0) goto L_3ad44
// [cov] 3ad30..3ad40 insns=5 stmt=0
// [cov] 3ad44..3ad60 insns=8 stmt=1
L_3ad44:
if (v379c != 0) goto L_37d38
// [cov] 3ad64..3ad78 insns=6 stmt=1
L_3ad64:
throw new NullPointerException()
// [cov] 3ad7c..3adb0 insns=14 stmt=1
L_3ad7c:
Object v3844 = exception
// [cov] 3adb4..3adb4 insns=1 stmt=1
if (!v3844 instanceof java.lang.Throwable) goto L_3aff4
// [cov] 3adb8..3adb8 insns=1 stmt=1
if (this.b == 0) goto L_3add0
// [cov] 3adbc..3adcc insns=5 stmt=0
L_3adbc:
// [cov] 3add0..3add0 insns=1 stmt=1
L_3add0:
if (x23 == 0) goto L_3af04
// [cov] 3add4..3add8 insns=2 stmt=0
L_3add4:
// [cov] 3addc..3ae04 insns=11 stmt=0
    try {   // 受检区间 3ae08..3ae0c，handler L_3ae40
        // [cov] 3ae08..3ae08 insns=1 stmt=0
    } catch (java.io.IOException e) {   // 3ae08
        goto L_3ae40;
    }
// [cov] 3ae0c..3ae0c insns=1 stmt=0
// [cov] 3ae10..3ae3c insns=12 stmt=1
L_3ae10:
x23.close()
// [cov] 3ae40..3ae74 insns=14 stmt=1
L_3ae40:
Object v3908 = exception
// [cov] 3ae78..3ae78 insns=1 stmt=1
if (!v3908 instanceof java.io.IOException) goto L_3b020
// [cov] 3ae7c..3ae7c insns=1 stmt=1
if (x22 == 0) goto L_3ae94
// [cov] 3ae80..3ae90 insns=5 stmt=0
// [cov] 3ae94..3ae94 insns=1 stmt=1
L_3ae94:
if (v3908 == 0) goto L_3afa8
// [cov] 3ae98..3ae9c insns=2 stmt=0
// [cov] 3aea0..3aec8 insns=11 stmt=0
// [cov] 3aecc..3aecc insns=1 stmt=0
// [cov] 3aed0..3aed0 insns=1 stmt=0
// [cov] 3aed4..3af00 insns=12 stmt=1
L_3aed4:
v3908.printStackTrace()
// [cov] 3af04..3af04 insns=1 stmt=1
L_3af04:
if (x21 == 0) goto L_3af74
// [cov] 3af08..3af0c insns=2 stmt=0
L_3af08:
// [cov] 3af10..3af38 insns=11 stmt=0
// [cov] 3af3c..3af3c insns=1 stmt=0
// [cov] 3af40..3af40 insns=1 stmt=0
// [cov] 3af44..3af70 insns=12 stmt=1
L_3af44:
x21.disconnect()
// [cov] 3af74..3af74 insns=1 stmt=1
L_3af74:
if (x25 == 0) goto L_3afa8
// [cov] 3af78..3afa0 insns=11 stmt=1
L_3af78:
throw x25
// [cov] 3afa4..3afa4 insns=1 stmt=1
goto L_3afc0
// [cov] 3afa8..3afbc insns=6 stmt=1
L_3afa8:
throw new NullPointerException()
// [cov] 3afc0..3afd0 insns=5 stmt=0
L_3afc0:
// [cov] 3afd4..3aff0 insns=8 stmt=1
return
// [cov] 3aff4..3aff4 insns=1 stmt=0
L_3aff4:
// [cov] 3aff8..3b010 insns=7 stmt=0
L_3aff8:
// [cov] 3b014..3b01c insns=3 stmt=1
L_3b014:
goto L_3afc0
// [cov] 3b020..3b040 insns=9 stmt=2
L_3b020:
throw v3908
goto L_3b014
// [cov] 3b044..3b044 insns=1 stmt=0
L_3b044:
// [cov] 3b048..3b058 insns=5 stmt=0
L_3b048:
// [cov] 3b05c..3b060 insns=2 stmt=1
if (!x25 instanceof java.lang.Throwable) goto L_3aff8
// [cov] 3b064..3b078 insns=6 stmt=1
if (? == 0) goto L_3b090
// [cov] 3b07c..3b08c insns=5 stmt=0
// [cov] 3b090..3b0a8 insns=7 stmt=1
L_3b090:
if (? != 0) goto L_3add4
// [cov] 3b0ac..3b0ac insns=1 stmt=1
goto L_3af04

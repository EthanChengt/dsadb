// Java_c_c_a_m2_run__  3803 insns, 769 blocks, 25 个异常处理块
//   异常 L_37ca8: catch java.lang.Exception
//   异常 L_39774: catch java.lang.Exception, java.lang.Throwable
//   异常 L_3acd4: catch java.lang.Exception, java.lang.Throwable
//   异常 L_3ad7c: catch java.lang.Throwable
L_37668:
L_376d4:
L_37740:
L_377ac:
Object v280 = l78.requireNonNull(this.b)
if (v280 == 0) goto L_377fc
L_377fc:
String v2cc = " "
if (l80 != 0) goto L_37844
goto L_37ca8
L_37840:
L_37844:
Object v30c = new l80
    try {   // 受检区间 37864..37c4c，handler L_37ca8
L_37894:
        Object v35c = new x1
        if (v35c == 0) goto L_37c90
L_37900:
        v35c.<init>()
        if (this.b == 0) goto L_37c90
L_37970:
L_379dc:
        Object v4b0 = v35c.append(this.b.r)
        if (v4b0 == 0) goto L_37a2c
L_37a2c:
        if (this.b.r == 0) goto L_37a44
L_37a44:
        String v514 = "/v"
L_37a9c:
        Object v570 = v35c.append(v514)
        if (v570 == 0) goto L_37aec
L_37aec:
L_37b28:
        Object v5f8 = v35c.toString()
        if (v30c == 0) goto L_37c90
L_37bb0:
        v30c.<init>(v5f8)
L_37c20:
        Object v6f0 = v30c.openConnection()
    } catch (java.lang.Exception e) {   // 37864
        goto L_37ca8;
    }
goto L_37ca8
L_37c90:
throw new NullPointerException()
L_37ca8:
Object v770 = exception
if (!v770 instanceof java.lang.Exception) goto L_38044
if (this.c == 0) goto L_37cfc
L_37cfc:
if (x23 == 0) goto L_37d14
L_37d14:
L_37d2c:
if (x25 == 0) goto L_3ad64
L_37d38:
    try {   // 受检区间 37d6c..37ee8，handler L_3ad7c
L_37d74:
        x22.printStackTrace()
L_37ddc:
        Object v8a4 = new x1
        if (v8a4 == 0) goto L_3ad64
L_37e48:
        v8a4.<init>(this.b)
        if (this.b == 0) goto L_3ad64
L_37ebc:
        this.b.runOnUiThread(v8a4)
    } catch (java.lang.Throwable e) {   // 37d6c
        goto L_3ad7c;
    }
if (x23 == 0) goto L_380ac
L_37f30:
x23.close()
L_37f60:
Object va28 = exception
if (!va28 instanceof java.io.IOException) goto L_3ac9c
if (va28 == 0) goto L_3afa8
L_37ff0:
va28.printStackTrace()
if (bit#0(x10)) goto L_3afc0
if (bit#0(x8)) goto L_3afc0
L_3803c:
if (x21 != 0) goto L_380b0
goto L_3afa8
L_38044:
if (!v770 instanceof java.lang.Throwable) goto L_3aff4
if (this.b == 0) goto L_38074
L_38074:
if (x23 == 0) goto L_3808c
L_3808c:
goto L_3af74
L_380ac:
if (x21 == 0) goto L_3afc0
L_380b0:
L_380ec:
x21.disconnect()
goto L_3afc0
L_38118:
L_3811c:
v6f0 = (javax.net.ssl.HttpsURLConnection) v6f0
goto L_37ca8
L_3813c:
goto L_37ca8
L_3815c:
if (v5f8 == 0) goto L_38174
L_38174:
String vc44 = "POST"
if (v6f0 == 0) goto L_3975c
    try {   // 受检区间 381c8..39750，handler L_39774
L_381d0:
        v6f0.setRequestMethod(vc44)
L_38240:
        v6f0.setConnectTimeout(5000)
L_382b4:
        v6f0.setReadTimeout(5000)
L_38328:
        v6f0.setDoOutput()
L_3839c:
        v6f0.setDoInput()
        if (v514 == 0) goto L_383ec
L_383ec:
        String vebc = "Content-Type"
        String ved8 = "application/x-www-form-urlencoded"
L_38460:
        v6f0.setRequestProperty(vebc, ved8)
L_384d0:
        this.b.z(v6f0)
        if (vebc == 0) goto L_3851c
L_3851c:
L_38540:
        Object v1008 = new x1
        if (v1008 == 0) goto L_3975c
L_385ac:
        v1008.<init>(6)
L_38620:
        Object v10f0 = v1008.toString()
        if (ved8 == 0) goto L_38680
L_38680:
L_386a4:
        Object v116c = new x1
        if (v116c == 0) goto L_3975c
L_38710:
        v116c.<init>()
L_3877c:
        Object v1250 = v116c.append(this.c)
        if (v1250 == 0) goto L_387cc
L_387cc:
L_38808:
        Object v12dc = v116c.append(v2cc)
        if (v12dc == 0) goto L_38858
L_38858:
L_38894:
        Object v1368 = la8.x(this.b)
L_38908:
        Object v13e0 = v116c.append(v1368)
        if (v13e0 == 0) goto L_3895c
L_3895c:
L_38998:
        Object v146c = v116c.append(v2cc)
        if (v146c == 0) goto L_389e8
L_389e8:
L_38a24:
        Object v14f8 = v116c.append(v10f0)
        if (v14f8 == 0) goto L_38a74
L_38a74:
L_38ab0:
        Object v1580 = v116c.toString()
        if (v2cc == 0) goto L_38afc
L_38afc:
L_38b34:
        Object v15fc = new x1
        if (v15fc == 0) goto L_3975c
L_38ba0:
        v15fc.<init>()
        if (v1368 == 0) goto L_38bec
L_38bec:
        String v16bc = "version=10&code=1&msg="
L_38c44:
        Object v171c = v15fc.append(v16bc)
        if (v171c == 0) goto L_38c98
L_38c98:
L_38cd4:
        Object v17a8 = la8.m(v1580)
        if (v1580 == 0) goto L_38d24
L_38d24:
L_38d60:
        Object v1834 = v15fc.append(v17a8)
        if (v1834 == 0) goto L_38db0
L_38db0:
L_38dec:
        Object v18bc = v15fc.toString()
        if (v17a8 == 0) goto L_38e38
L_38e38:
L_38e70:
        Object v1938 = new x1
        if (v16bc == 0) goto L_38eb8
L_38eb8:
L_38edc:
        Object v19a4 = new x1
L_38f44:
        Object v1a14 = v6f0.getOutputStream()
L_38fb4:
        if (v19a4 == 0) goto L_3975c
L_39028:
        v19a4.<init>(v1a14, lc0.UTF_8)
        if (v1938 == 0) goto L_3975c
L_3909c:
        v1938.<init>(v19a4)
L_39110:
        v1938.write(v18bc)
L_39184:
        v1938.flush()
L_391f0:
        v1938.close()
L_3925c:
        int v1d2c = v6f0.getResponseCode()
        if (v1d2c != 200) goto L_39520
L_392d4:
        Object v1da4 = v6f0.getInputStream()
        if (v18bc == 0) goto L_39324
L_39324:
L_3935c:
        Object v1e24 = new x1
L_393c0:
        Object v1e88 = new x1
        if (v1e88 == 0) goto L_3975c
L_39430:
        v1e88.<init>(v1da4)
        if (v1e24 == 0) goto L_3975c
L_394a8:
        v1e24.<init>(v1e88)
        if (v1da4 == 0) goto L_394f8
L_394f8:
        goto L_3acd4
L_39520:
        if (v1d2c != 400) goto L_3960c
        if (this.c == 0) goto L_39540
L_39540:
L_39564:
        Object v202c = new x1
        if (v202c == 0) goto L_3975c
        goto L_396b4
L_395d4:
L_395d8:
        Object v20a0 = new x1
        goto L_3acd4
L_3960c:
        if (this.c == 0) goto L_39624
L_39624:
L_39648:
        Object v2110 = new x1
        if (v2110 == 0) goto L_3975c
L_396b4:
        x22.x2(this.b)
L_39724:
        this.b.runOnUiThread(x22)
    } catch (java.lang.Exception e) {   // 381c8
        goto L_39774;
    }
goto L_3803c
L_3975c:
throw new NullPointerException()
L_39774:
Object v223c = exception
if (!v223c instanceof java.lang.Exception) goto L_397cc
if (x22 == 0) goto L_37d2c
goto L_37d2c
L_397cc:
if (!v223c instanceof java.lang.Throwable) goto L_3aff4
if (this.b != 0) goto L_3adbc
goto L_3add0
L_397f0:
if (v20a0 == 0) goto L_39b80
goto L_3acd4
L_39834:
L_39838:
v20a0.<init>()
goto L_3acd4
L_39870:
goto L_398a0
L_39880:
L_39898:
L_398a0:
    try {   // 受检区间 398cc..39900，handler L_3acd4
L_398d4:
        Object v23a4 = v1e24.readLine()
    } catch (java.lang.Exception e) {   // 398cc
        goto L_3acd4;
    }
if (? == 0) goto L_39924
L_39924:
if (v23a4 == 0) goto L_399b0
L_39964:
Object v2438 = v20a0.append(v23a4)
if (v2438 == 0) goto L_39898
goto L_39880
L_399a8:
goto L_3acd4
L_399b0:
goto L_3acd4
L_399f0:
L_399f4:
Object v24c4 = v20a0.toString()
goto L_3acd4
L_39a30:
if (v24c4 == 0) goto L_39a48
L_39a48:
goto L_3acd4
L_39a70:
L_39a74:
Object v253c = new x1
goto L_3acd4
L_39aa8:
goto L_3acd4
L_39ae8:
L_39aec:
Object v25bc = v20a0.toString()
goto L_3acd4
L_39b28:
if (v253c == 0) goto L_39b80
goto L_3acd4
L_39b80:
throw new NullPointerException()
goto L_3acd4
L_39ba0:
L_39ba4:
v253c.<init>(v25bc)
goto L_3acd4
L_39be0:
if (v25bc == 0) goto L_39bf8
L_39bf8:
String v26c8 = "result_code"
goto L_3acd4
L_39c54:
L_39c58:
int v2730 = v253c.optInt(v26c8)
goto L_3acd4
L_39c9c:
String v2780 = "result"
goto L_3acd4
L_39d0c:
L_39d10:
Object v27e4 = v253c.optString(v2780)
goto L_3acd4
L_39d50:
if (v2730 == 1) goto L_39e2c
if (v2730 != 2) goto L_3ab34
if (this.c == 0) goto L_39d8c
L_39d8c:
    try {   // 受检区间 39da8..3ab2c，handler L_3acd4
L_39db0:
        Object v2878 = new x1
        if (v2878 == 0) goto L_3acbc
L_39e1c:
        goto L_3aa94
L_39e2c:
        if (v26c8 == 0) goto L_39e48
L_39e48:
L_39e6c:
        Object v2934 = new x1
        if (v2934 == 0) goto L_3acbc
L_39ed8:
        v2934.<init>()
L_39f44:
        Object v2a18 = la8.x(this.b)
        if (vc44 == 0) goto L_39f94
L_39f94:
L_39fd0:
        Object v2aa4 = v2934.append(v2a18)
        if (v2aa4 == 0) goto L_3a020
L_3a020:
L_3a05c:
        Object v2b30 = v2934.append(v10f0)
        if (v2b30 == 0) goto L_3a0ac
L_3a0ac:
L_3a0e8:
        Object v2bb8 = v2934.toString()
L_3a16c:
        boolean v2c48 = la8.K(v2bb8, v27e4)
L_3a1f0:
        Object v2cc4 = le8.a(this.b)
        if (v2bb8 == 0) goto L_3a240
L_3a240:
        if (v2cc4 == 0) goto L_3acbc
L_3a280:
        Object v2d50 = v2cc4.edit()
        if (v2a18 == 0) goto L_3a2e0
L_3a2e0:
        String v2db0 = "verify_code"
        if (v2d50 == 0) goto L_3acbc
L_3a33c:
        Object v2e10 = v2d50.putString(v2db0, v10f0)
        if (v2e10 == 0) goto L_3acbc
L_3a3c8:
        v2e10.apply()
L_3a434:
        Object v2f08 = le8.a(this.b)
        if (v2f08 == 0) goto L_3acbc
L_3a4c0:
        Object v2f90 = v2f08.edit()
        if (v2db0 == 0) goto L_3a520
L_3a520:
        String v2ff0 = "payment"
        if (v2f90 == 0) goto L_3acbc
L_3a57c:
        Object v3050 = v2f90.putString(v2ff0, this.c)
        if (this.c == 0) goto L_3a5cc
L_3a5cc:
        if (v3050 == 0) goto L_3a890
        goto L_3acd4
L_3a610:
        if (this.c == 0) goto L_3a628
L_3a628:
L_3a64c:
        Object v3114 = new x1
        if (v3114 == 0) goto L_3acbc
L_3a6b8:
        goto L_3aa94
L_3a6c0:
L_3a6c4:
        v3050.apply()
        goto L_3acd4
L_3a6fc:
        goto L_3acd4
L_3a73c:
L_3a740:
        Object v3214 = le8.a(this.b)
        goto L_3acd4
L_3a780:
        if (v3214 == 0) goto L_3acbc
L_3a7d4:
        Object v32a4 = v3214.edit()
        String v3300 = "signed_id"
        if (v32a4 == 0) goto L_3a890
        goto L_3acd4
L_3a890:
        throw new NullPointerException()
        goto L_3acd4
L_3a8b0:
L_3a8b4:
        Object v3388 = v32a4.remove(v3300)
        goto L_3acd4
L_3a8f4:
        if (v3388 == 0) goto L_3acbc
L_3a948:
        v3388.apply()
L_3a9b4:
        this.b.y(v27e4)
L_3aa24:
        Object v34ec = new x1
        if (v34ec == 0) goto L_3acbc
L_3aa90:
L_3aa94:
        x22.x2()
L_3ab00:
        this.b.runOnUiThread(x22)
    } catch (java.lang.Exception e) {   // 39da8
        goto L_3acd4;
    }
L_3ab34:
if (v27e4 == 0) goto L_3ab50
L_3ab50:
if (v1e24 == 0) goto L_3803c
L_3aba8:
v1e24.close()
L_3abd8:
Object v36a0 = exception
if (!v36a0 instanceof java.io.IOException) goto L_3ac9c
if (v36a0 == 0) goto L_3afa8
L_3ac68:
v36a0.printStackTrace()
goto L_3803c
L_3ac9c:
throw x22
goto L_3b014
L_3acbc:
throw new NullPointerException()
L_3acd4:
Object v379c = exception
if (!v379c instanceof java.lang.Exception) goto L_3b048
if (x22 == 0) goto L_3ad28
L_3ad28:
if (? == 0) goto L_3ad44
L_3ad44:
if (v379c != 0) goto L_37d38
L_3ad64:
throw new NullPointerException()
L_3ad7c:
Object v3844 = exception
if (!v3844 instanceof java.lang.Throwable) goto L_3aff4
if (this.b == 0) goto L_3add0
L_3adbc:
L_3add0:
if (x23 == 0) goto L_3af04
L_3add4:
L_3ae10:
L_3ae40:
if (!x19 instanceof java.io.IOException) goto L_3b020
if (x22 == 0) goto L_3ae94
L_3ae94:
if (x19 == 0) goto L_3afa8
L_3aed4:
L_3af04:
if (x21 == 0) goto L_3af74
L_3af08:
L_3af44:
L_3af74:
if (x25 == 0) goto L_3afa8
L_3af78:
goto L_3afc0
L_3afa8:
throw new NullPointerException()
L_3afc0:
return
L_3aff4:
L_3aff8:
L_3b014:
goto L_3afc0
L_3b020:
goto L_3b014
L_3b044:
L_3b048:
if (!x25 instanceof java.lang.Throwable) goto L_3aff8
if (? == 0) goto L_3b090
L_3b090:
if (x19 != 0) goto L_3add4
goto L_3af04

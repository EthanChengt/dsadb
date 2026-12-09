// Java_c_c_a_d2_run__  4268 insns, 874 blocks, 41 个异常处理块
//   异常 L_24bf8: catch java.lang.Exception, java.lang.Throwable
//   异常 L_25f28: catch java.lang.Exception, java.lang.Throwable
//   异常 L_25fd0: catch java.lang.Throwable
L_22194:
L_22200:
Object v1c4 = l78.requireNonNull(this.b)
if (v1c4 == 0) goto L_22250
L_22250:
String v210 = " "
String v22c = <jstring>
String v248 = "server_url"
L_222e4:
Object v2a8 = l80.a(this.b)
if (v2a8 == 0) goto L_22928
L_22364:
Object v328 = v2a8.getString(v248, v22c)
if (this.b == 0) goto L_22928
L_223f8:
this.b.r = v328
if (v328 == 0) goto L_22928
L_22470:
boolean v430 = v328.isEmpty()
String v484 = "https://didjdk.github.io/adbhelper/pro/10/server_url"
L_22520:
Object v4e4 = this.b.x(v484)
if (v484 == 0) goto L_22578
L_22578:
L_225bc:
Object v580 = la0.j(v4e4)
if (v4e4 == 0) goto L_22614
L_22614:
L_22658:
this.b.r = v580
L_226d4:
Object v698 = l80.a(this.b)
if (v580 == 0) goto L_2272c
L_2272c:
if (v698 == 0) goto L_22f7c
L_22774:
Object v734 = v698.edit()
L_22808:
if (v734 == 0) goto L_22f7c
L_22888:
Object v84c = v734.putString(v248, this.b.r)
if (v248 == 0) goto L_228e4
L_228e4:
if (v84c == 0) goto L_23258
goto L_22944
L_22928:
throw new NullPointerException()
L_22944:
Object v8fc = exception
if (!v8fc instanceof java.lang.Exception) goto L_22cdc
if (v210 == 0) goto L_22998
L_22998:
if (x22 == 0) goto L_229b0
L_229b0:
L_229c8:
if (x24 == 0) goto L_25fb8
L_229d4:
    try {   // 受检区间 22a08..22b84，handler L_25fd0
L_22a10:
        x23.printStackTrace()
L_22a78:
        Object va30 = new x1
        if (va30 == 0) goto L_25fb8
L_22ae4:
        va30.<init>(this.b)
        if (this.b == 0) goto L_25fb8
L_22b58:
        this.b.runOnUiThread(va30)
    } catch (java.lang.Throwable e) {   // 22a08
        goto L_25fd0;
    }
if (x22 == 0) goto L_22dd8
L_22bcc:
x22.close()
L_22bfc:
Object vbb4 = exception
if (!vbb4 instanceof java.io.IOException) goto L_25eec
if (vbb4 == 0) goto L_261fc
L_22c8c:
vbb4.printStackTrace()
if (bit#0(x10)) goto L_26214
if (bit#0(x8)) goto L_26214
L_22cd4:
if (x21 != 0) goto L_22ddc
goto L_261fc
L_22cdc:
if (!v8fc instanceof java.lang.Throwable) goto L_26248
if (this.b == 0) goto L_22d0c
L_22d0c:
if (x22 == 0) goto L_22d24
L_22d24:
goto L_261c8
L_22d44:
if (v248 == 0) goto L_22d74
L_22d58:
L_22d74:
if (lb0 != 0) goto L_22da4
L_22da4:
Object vd5c = new lb0
goto L_22944
L_22dd8:
if (x21 == 0) goto L_26214
L_22ddc:
L_22e18:
x21.disconnect()
goto L_26214
L_22e44:
if (x26 == 0) goto L_22e5c
L_22e5c:
goto L_22944
L_22e84:
L_22e88:
Object ve40 = new x1
goto L_22944
L_22ebc:
if (ve40 == 0) goto L_23238
goto L_22944
L_22f00:
L_22f04:
ve40.<init>()
goto L_22944
L_22f3c:
goto L_22944
L_22f7c:
throw new NullPointerException()
goto L_22944
L_22fa0:
L_22fa4:
goto L_22944
L_22fdc:
if (x27 == 0) goto L_22ff4
L_22ff4:
goto L_22944
L_23034:
L_23038:
Object vffc = ve40.append(this.b.r)
goto L_22944
L_23078:
if (vffc == 0) goto L_23090
L_23090:
if (this.b.r == 0) goto L_230a8
L_230a8:
String v1068 = "/v"
goto L_22944
L_23104:
L_23108:
Object v10cc = ve40.append(v1068)
goto L_22944
L_23148:
if (v10cc == 0) goto L_23160
L_23160:
goto L_22944
L_231a0:
L_231a4:
Object v1164 = ve40.toString()
goto L_22944
L_231e0:
if (vd5c == 0) goto L_23238
goto L_22944
L_23238:
throw new NullPointerException()
goto L_22944
L_23258:
throw new NullPointerException()
goto L_22944
L_23278:
L_2327c:
v84c.apply()
goto L_22d58
L_232b4:
L_232b8:
vd5c.<init>(v1164)
goto L_22944
L_232f4:
goto L_22944
L_23334:
L_23338:
Object v12f8 = vd5c.openConnection()
goto L_22944
L_23374:
L_233ac:
v12f8 = (javax.net.ssl.HttpsURLConnection) v12f8
L_233dc:
goto L_22944
L_233e8:
if (v1164 == 0) goto L_23400
L_23400:
String v13c0 = "POST"
if (v12f8 == 0) goto L_24be0
    try {   // 受检区间 23454..23ec8，handler L_24bf8
L_2345c:
        v12f8.setRequestMethod(v13c0)
L_234cc:
        v12f8.setConnectTimeout(5000)
L_23540:
        v12f8.setReadTimeout(5000)
L_235b4:
        v12f8.setDoOutput()
L_23628:
        v12f8.setDoInput()
        if (v1068 == 0) goto L_23678
L_23678:
        String v1638 = "Content-Type"
        String v1654 = "application/x-www-form-urlencoded"
L_236ec:
        v12f8.setRequestProperty(v1638, v1654)
L_2375c:
        this.b.z(v12f8)
L_237cc:
        Object v1790 = l80.a(this.b)
        if (v1638 == 0) goto L_2381c
L_2381c:
        if (v1654 == 0) goto L_23834
L_23834:
        String v17f4 = "payment"
        if (v1790 == 0) goto L_24be0
L_23890:
        Object v1854 = v1790.getString(v17f4, v22c)
        if (v22c == 0) goto L_238e0
L_238e0:
L_23918:
        Object v18d0 = new x1
        if (v18d0 == 0) goto L_24be0
L_23984:
        v18d0.<init>(6)
L_239f8:
        Object v19b8 = v18d0.toString()
        if (v17f4 == 0) goto L_23a58
L_23a58:
L_23a7c:
        Object v1a34 = new x1
        if (v1a34 == 0) goto L_24be0
L_23ae8:
        v1a34.<init>()
L_23b54:
        Object v1b18 = v1a34.append(v1854)
        if (v1b18 == 0) goto L_23ba4
L_23ba4:
L_23be0:
        Object v1ba4 = v1a34.append(v210)
        if (v1ba4 == 0) goto L_23c30
L_23c30:
L_23c6c:
        Object v1c30 = la0.x(this.b)
        if (v1854 == 0) goto L_23cbc
L_23cbc:
L_23cf8:
        Object v1cbc = v1a34.append(v1c30)
        if (v1cbc == 0) goto L_23d48
L_23d48:
L_23d84:
        Object v1d48 = v1a34.append(v210)
        if (v1d48 == 0) goto L_23dd4
L_23dd4:
L_23e10:
        Object v1dd4 = v1a34.append(v19b8)
        if (v1dd4 == 0) goto L_23e60
L_23e60:
L_23e9c:
        Object v1e5c = v1a34.toString()
    } catch (java.lang.Exception e) {   // 23454
        goto L_24bf8;
    }
if (v210 == 0) goto L_23ee8
L_23ee8:
if (v1c30 == 0) goto L_23f00
L_23f00:
goto L_24bf8
L_23f28:
L_23f2c:
Object v1ee4 = new x1
goto L_24bf8
L_23f60:
if (v1ee4 == 0) goto L_23fa4
goto L_24bf8
L_23fa4:
throw new NullPointerException()
goto L_24bf8
L_23fc4:
L_23fc8:
v1ee4.<init>()
goto L_24bf8
L_24000:
String v1fd4 = "version=10&code=2&msg="
goto L_24bf8
L_24070:
L_24074:
Object v2038 = v1ee4.append(v1fd4)
goto L_24bf8
L_240b4:
if (v2038 == 0) goto L_240cc
L_240cc:
goto L_24bf8
L_2410c:
L_24110:
Object v20d4 = la0.m(v1e5c)
goto L_24bf8
L_24150:
if (v1e5c == 0) goto L_24168
L_24168:
goto L_24bf8
L_241a8:
L_241ac:
Object v2170 = v1ee4.append(v20d4)
goto L_24bf8
L_241ec:
if (v2170 == 0) goto L_24204
L_24204:
goto L_24bf8
L_24244:
L_24248:
Object v2208 = v1ee4.toString()
goto L_24bf8
L_24284:
if (v20d4 == 0) goto L_2429c
L_2429c:
    try {   // 受检区间 242cc..24bd4，handler L_24bf8
L_242d4:
        Object v228c = new x1
        if (v1fd4 == 0) goto L_24318
L_24318:
L_2433c:
        Object v22f4 = new x1
L_243a4:
        Object v2364 = v12f8.getOutputStream()
L_24414:
        if (v22f4 == 0) goto L_24be0
L_24484:
        v22f4.<init>(v2364, le0.UTF_8)
        if (v228c == 0) goto L_24be0
L_24504:
        v228c.<init>(v22f4)
L_24574:
        v228c.write(v2208)
L_245e4:
        v228c.flush()
L_24650:
        v228c.close()
L_246bc:
        int v267c = v12f8.getResponseCode()
        if (v267c != 200) goto L_24984
L_24734:
        Object v26f4 = v12f8.getInputStream()
        if (v2208 == 0) goto L_24780
L_24780:
L_247b8:
        Object v2770 = new x1
L_2481c:
        Object v27d4 = new x1
        if (v27d4 == 0) goto L_24a38
L_2488c:
        v27d4.<init>(v26f4)
        if (v2770 == 0) goto L_24a38
L_24908:
        v2770.<init>(v27d4)
        if (v26f4 == 0) goto L_2495c
L_2495c:
        goto L_25f28
L_24984:
        if (v267c != 400) goto L_24a90
        if (v2208 == 0) goto L_249a4
L_249a4:
L_249c8:
        Object v2980 = new x1
        if (v2980 == 0) goto L_24be0
        goto L_24b38
L_24a38:
        throw new NullPointerException()
L_24a50:
        goto L_24bf8
L_24a58:
L_24a5c:
        Object v2a14 = new x1
        goto L_25f28
L_24a90:
        if (v2208 == 0) goto L_24aa8
L_24aa8:
L_24acc:
        Object v2a84 = new x1
        if (v2a84 == 0) goto L_24be0
L_24b38:
        x23.x2(this.b)
L_24ba8:
        this.b.runOnUiThread(x23)
    } catch (java.lang.Exception e) {   // 242cc
        goto L_24bf8;
    }
goto L_22cd4
L_24be0:
throw new NullPointerException()
L_24bf8:
Object v2bb0 = exception
if (!v2bb0 instanceof java.lang.Exception) goto L_24c50
if (x23 == 0) goto L_229c8
goto L_229c8
L_24c50:
if (!v2bb0 instanceof java.lang.Throwable) goto L_26248
if (this.b != 0) goto L_26010
goto L_26024
L_24c74:
if (v2a14 == 0) goto L_24cbc
goto L_25f28
L_24cbc:
throw new NullPointerException()
goto L_25f24
L_24cdc:
L_24ce0:
v2a14.<init>()
    try {   // 受检区间 24d04..24db0，handler L_25f28
        goto L_24d50
L_24d30:
L_24d48:
L_24d50:
L_24d84:
        Object v2d44 = v2770.readLine()
    } catch (java.lang.Exception e) {   // 24d04
        goto L_25f28;
    }
if (x25 == 0) goto L_24dd0
L_24dd0:
if (v2d44 == 0) goto L_24e54
L_24e08:
Object v2dcc = v2a14.append(v2d44)
if (v2dcc == 0) goto L_24d48
goto L_24d30
L_24e4c:
goto L_25f28
L_24e54:
goto L_25f28
L_24e94:
L_24e98:
Object v2e58 = v2a14.toString()
goto L_25f28
L_24ed4:
if (v2e58 == 0) goto L_24eec
L_24eec:
goto L_25f28
L_24f14:
L_24f18:
Object v2ed0 = new x1
goto L_25f28
L_24f4c:
goto L_25f28
L_24f8c:
L_24f90:
Object v2f50 = v2a14.toString()
goto L_25f28
L_24fcc:
if (v2ed0 == 0) goto L_25060
L_25020:
v2ed0.<init>(v2f50)
L_25054:
goto L_25f28
L_25060:
throw new NullPointerException()
goto L_25f28
L_25084:
if (v2f50 == 0) goto L_2509c
L_2509c:
String v305c = "result_code"
goto L_25f28
L_250f8:
L_250fc:
int v30c4 = v2ed0.optInt(v305c)
goto L_25f28
L_25140:
String v3114 = "result"
goto L_25f28
L_251b0:
L_251b4:
Object v3178 = v2ed0.optString(v3114)
goto L_25f28
L_251f4:
if (v3114 == 0) goto L_25220
L_25220:
    try {   // 受检区间 2523c..25d80，handler L_25f28
L_25244:
        Object v31fc = new x1
L_252ac:
        Object v326c = this.b.getFilesDir()
        if (v2364 == 0) goto L_252fc
L_252fc:
        if (v326c == 0) goto L_25564
L_2533c:
        Object v32fc = v326c.getAbsolutePath()
        if (le0.UTF_8 == 0) goto L_253a0
L_253a0:
        String v3360 = "sign"
        if (v31fc == 0) goto L_25564
L_253fc:
        v31fc.<init>(v32fc, v3360)
L_2546c:
        boolean v342c = v31fc.delete()
        if (v30c4 == 1) goto L_25580
        if (v30c4 != 2) goto L_25d88
        if (v305c == 0) goto L_254c8
L_254c8:
L_254ec:
        Object v34a4 = new x1
        if (v34a4 == 0) goto L_25f0c
L_2555c:
        goto L_25ce4
L_25564:
        throw new NullPointerException()
        goto L_25f28
L_25580:
        if (v305c == 0) goto L_2559c
L_2559c:
L_255c0:
        Object v3578 = new x1
        if (v3578 == 0) goto L_25f0c
L_25630:
        v3578.<init>()
L_2569c:
        Object v3660 = la0.x(this.b)
        if (v13c0 == 0) goto L_256ec
L_256ec:
L_25728:
        Object v36ec = v3578.append(v3660)
        if (v36ec == 0) goto L_25778
L_25778:
L_257b4:
        Object v3778 = v3578.append(v19b8)
        if (v3778 == 0) goto L_25804
L_25804:
L_25840:
        Object v3800 = v3578.toString()
        goto L_25f28
L_258c8:
L_258cc:
        boolean v3890 = la0.K(v3800, v3178)
        goto L_25f28
L_2590c:
        goto L_25f28
L_25954:
        if (v3800 == 0) goto L_2596c
L_2596c:
        goto L_25f28
L_25994:
L_25998:
        Object v395c = l80.a(this.b)
        goto L_25f28
L_259d8:
L_259dc:
        Object v3994 = new x1
        if (v3994 == 0) goto L_25f0c
        goto L_25ce0
L_25a50:
        if (v3800 == 0) goto L_25a68
L_25a68:
        if (v395c == 0) goto L_25f0c
L_25aac:
        Object v3a6c = v395c.edit()
        if (v3178 == 0) goto L_25b0c
L_25b0c:
        String v3acc = "verify_code"
        if (v3a6c == 0) goto L_25f0c
        goto L_25f28
L_25b6c:
L_25b70:
        Object v3b34 = v3a6c.putString(v3acc, v19b8)
        goto L_25f28
L_25bb0:
        if (v3b34 == 0) goto L_25f0c
L_25c08:
        v3b34.apply()
L_25c70:
        Object v3c28 = new x1
        if (v3c28 == 0) goto L_25f0c
L_25ce0:
L_25ce4:
        ?.x2()
L_25d50:
        this.b.runOnUiThread(?)
    } catch (java.lang.Exception e) {   // 2523c
        goto L_25f28;
    }
L_25d88:
if (x25 == 0) goto L_25da0
L_25da0:
if (v2770 == 0) goto L_22cd4
L_25df8:
v2770.close()
L_25e28:
Object v3de0 = exception
if (!v3de0 instanceof java.io.IOException) goto L_25eec
if (v3de0 == 0) goto L_261fc
L_25eb8:
v3de0.printStackTrace()
goto L_22cd4
L_25eec:
throw x22
goto L_26268
L_25f0c:
throw new NullPointerException()
L_25f24:
L_25f28:
Object v3ee0 = exception
if (!v3ee0 instanceof java.lang.Exception) goto L_2629c
if (? == 0) goto L_25f80
L_25f80:
if (x25 == 0) goto L_25f98
L_25f98:
if (v3ee0 != 0) goto L_229d4
L_25fb8:
throw new NullPointerException()
L_25fd0:
Object v3f88 = exception
if (!v3f88 instanceof java.lang.Throwable) goto L_26248
if (this.b == 0) goto L_26024
L_26010:
L_26024:
if (x22 == 0) goto L_26158
L_26028:
L_26064:
x22.close()
L_26094:
Object v404c = exception
if (!v404c instanceof java.io.IOException) goto L_26274
if (x23 == 0) goto L_260e8
L_260e8:
if (v404c == 0) goto L_261fc
L_26128:
v404c.printStackTrace()
L_26158:
if (x21 == 0) goto L_261c8
L_2615c:
L_26198:
x21.disconnect()
L_261c8:
if (x24 == 0) goto L_261fc
L_261cc:
throw x24
goto L_26214
L_261fc:
throw new NullPointerException()
L_26214:
return
L_26248:
L_2624c:
throw x24
L_26268:
goto L_26214
L_26274:
throw v404c
goto L_26268
L_26298:
L_2629c:
if (!x24 instanceof java.lang.Throwable) goto L_2624c
if (x25 == 0) goto L_262e0
L_262e0:
if (? != 0) goto L_26028
goto L_26158

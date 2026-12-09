// Java_com_didjdk_adbhelper_UnlockActivity_z__Ljavax_net_ssl_HttpsURLConnection_2  446 insns, 80 blocks, 1 个异常处理块
NewObjectArray(1, l58)
L_12a87c:
Object vf4 = new x1
if (vf4 == 0) goto L_12ae44
L_12a8e8:
vf4.<init>(this)
SetObjectArrayElement(env, 0)
String v1e8 = "TLS"
L_12a9c0:
Object v244 = l68.getInstance(v1e8)
if (v1e8 == 0) goto L_12aa10
L_12aa10:
L_12aa4c:
if (v244 == 0) goto L_12ae44
L_12aabc:
v244.init()
if (l70.SDK_INT <= 20) goto L_12ace4
L_12ab38:
Object v3b8 = v244.getSocketFactory()
L_12ab80:
if (? == 0) goto L_12ae44
L_12abc0:
?.setSSLSocketFactory(x23)
if (x23 == 0) goto L_12ac0c
L_12ac0c:
L_12ac48:
L_12acb4:
?.setHostnameVerifier(l88.a)
goto L_12ae5c
L_12ace4:
L_12ad1c:
Object v594 = new x1
L_12ad84:
Object v604 = v244.getSocketFactory()
if (v594 == 0) goto L_12ae44
L_12ae0c:
v594.<init>(v604)
goto L_12ab80
L_12ae44:
throw new NullPointerException()
L_12ae5c:
return
L_12ae88:

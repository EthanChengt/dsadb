// Java_com_didjdk_adbhelper_UnlockActivity_z__Ljavax_net_ssl_HttpsURLConnection_2  446 insns, 80 blocks, 1 个异常处理块
// [cov] 12a794..12a818 insns=34 stmt=0
// [cov] 12a81c..12a81c insns=1 stmt=0
// [cov] 12a820..12a854 insns=14 stmt=1
NewObjectArray(1, javax.net.ssl.TrustManager)
// [cov] 12a858..12a85c insns=2 stmt=0
// [cov] 12a860..12a870 insns=5 stmt=0
// [cov] 12a874..12a874 insns=1 stmt=0
// [cov] 12a878..12a878 insns=1 stmt=0
// [cov] 12a87c..12a8a4 insns=11 stmt=1
L_12a87c:
Object vf4 = new com.didjdk.adbhelper.UnlockActivity$a
// [cov] 12a8a8..12a8a8 insns=1 stmt=1
if (vf4 == 0) goto L_12ae44
// [cov] 12a8ac..12a8b0 insns=2 stmt=0
// [cov] 12a8b4..12a8dc insns=11 stmt=0
// [cov] 12a8e0..12a8e0 insns=1 stmt=0
// [cov] 12a8e4..12a8e4 insns=1 stmt=0
// [cov] 12a8e8..12a918 insns=13 stmt=1
L_12a8e8:
vf4.<init>(this)
// [cov] 12a91c..12a91c insns=1 stmt=0
// [cov] 12a920..12a950 insns=13 stmt=1
SetObjectArrayElement(env, 0)
// [cov] 12a954..12a988 insns=14 stmt=1
String v1e8 = "TLS"
// [cov] 12a98c..12a9b4 insns=11 stmt=0
// [cov] 12a9b8..12a9b8 insns=1 stmt=0
// [cov] 12a9bc..12a9bc insns=1 stmt=0
// [cov] 12a9c0..12a9f4 insns=14 stmt=1
L_12a9c0:
Object v244 = l68.getInstance(v1e8)
// [cov] 12a9f8..12a9f8 insns=1 stmt=1
if (v1e8 == 0) goto L_12aa10
// [cov] 12a9fc..12aa0c insns=5 stmt=0
// [cov] 12aa10..12aa14 insns=2 stmt=0
L_12aa10:
// [cov] 12aa18..12aa40 insns=11 stmt=0
// [cov] 12aa44..12aa44 insns=1 stmt=0
// [cov] 12aa48..12aa48 insns=1 stmt=0
// [cov] 12aa4c..12aa78 insns=12 stmt=0
L_12aa4c:
// [cov] 12aa7c..12aa7c insns=1 stmt=1
if (v244 == 0) goto L_12ae44
// [cov] 12aa80..12aa84 insns=2 stmt=0
// [cov] 12aa88..12aab0 insns=11 stmt=0
// [cov] 12aab4..12aab4 insns=1 stmt=0
// [cov] 12aab8..12aab8 insns=1 stmt=0
// [cov] 12aabc..12aaf0 insns=14 stmt=1
L_12aabc:
v244.init()
// [cov] 12aaf4..12aaf8 insns=2 stmt=1
if (l70.SDK_INT <= 20) goto L_12ace4
// [cov] 12aafc..12ab00 insns=2 stmt=0
// [cov] 12ab04..12ab2c insns=11 stmt=0
// [cov] 12ab30..12ab30 insns=1 stmt=0
// [cov] 12ab34..12ab34 insns=1 stmt=0
// [cov] 12ab38..12ab68 insns=13 stmt=1
L_12ab38:
Object v3b8 = v244.getSocketFactory()
// [cov] 12ab6c..12ab7c insns=5 stmt=0
// [cov] 12ab80..12ab80 insns=1 stmt=1
L_12ab80:
if (? == 0) goto L_12ae44
// [cov] 12ab84..12ab88 insns=2 stmt=0
// [cov] 12ab8c..12abb4 insns=11 stmt=0
// [cov] 12abb8..12abb8 insns=1 stmt=0
// [cov] 12abbc..12abbc insns=1 stmt=0
// [cov] 12abc0..12abf0 insns=13 stmt=1
L_12abc0:
?.setSSLSocketFactory(x23)
// [cov] 12abf4..12abf4 insns=1 stmt=1
if (x23 == 0) goto L_12ac0c
// [cov] 12abf8..12ac08 insns=5 stmt=0
// [cov] 12ac0c..12ac10 insns=2 stmt=0
L_12ac0c:
// [cov] 12ac14..12ac3c insns=11 stmt=0
// [cov] 12ac40..12ac40 insns=1 stmt=0
// [cov] 12ac44..12ac44 insns=1 stmt=0
// [cov] 12ac48..12ac74 insns=12 stmt=0
L_12ac48:
// [cov] 12ac78..12ac7c insns=2 stmt=0
// [cov] 12ac80..12aca8 insns=11 stmt=0
// [cov] 12acac..12acac insns=1 stmt=0
// [cov] 12acb0..12acb0 insns=1 stmt=0
// [cov] 12acb4..12ace0 insns=12 stmt=2
L_12acb4:
?.setHostnameVerifier(l88.a)
goto L_12ae5c
// [cov] 12ace4..12acfc insns=7 stmt=0
L_12ace4:
// [cov] 12ad00..12ad10 insns=5 stmt=0
// [cov] 12ad14..12ad14 insns=1 stmt=0
// [cov] 12ad18..12ad18 insns=1 stmt=0
// [cov] 12ad1c..12ad44 insns=11 stmt=1
L_12ad1c:
Object v594 = new c.c.a.z3.h
// [cov] 12ad48..12ad4c insns=2 stmt=0
// [cov] 12ad50..12ad78 insns=11 stmt=0
// [cov] 12ad7c..12ad7c insns=1 stmt=0
// [cov] 12ad80..12ad80 insns=1 stmt=0
// [cov] 12ad84..12adb4 insns=13 stmt=1
L_12ad84:
Object v604 = v244.getSocketFactory()
// [cov] 12adb8..12adcc insns=6 stmt=1
if (v594 == 0) goto L_12ae44
// [cov] 12add0..12add4 insns=2 stmt=0
// [cov] 12add8..12ae00 insns=11 stmt=0
// [cov] 12ae04..12ae04 insns=1 stmt=0
// [cov] 12ae08..12ae08 insns=1 stmt=0
// [cov] 12ae0c..12ae3c insns=13 stmt=1
L_12ae0c:
v594.<init>(v604)
// [cov] 12ae40..12ae40 insns=1 stmt=1
goto L_12ab80
// [cov] 12ae44..12ae58 insns=6 stmt=1
L_12ae44:
throw new NullPointerException()
// [cov] 12ae5c..12ae6c insns=5 stmt=0
L_12ae5c:
// [cov] 12ae70..12ae84 insns=6 stmt=1
return
// [cov] 12ae88..12ae88 insns=1 stmt=0
L_12ae88:

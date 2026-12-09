// Java_com_didjdk_adbhelper_ConnectActivity_B__  503 insns, 97 blocks, 1 个异常处理块
Object v8c = new l70
if (v8c == 0) goto L_7aad0
L_7a430:
v8c.<init>()
L_7a4a0:
if (this.O == 0) goto L_7aad0
L_7a510:
Object v1e0 = this.O.iterator()
if (v1e0 == 0) goto L_7aad0
if (lc8 != 0) goto L_7a5d8
goto L_7a5a8
L_7a58c:
L_7a5a0:
L_7a5a8:
L_7a5d8:
boolean v2a8 = v1e0.x2()
L_7a64c:
Object v31c = v1e0.x2()
if (x23 == 0) goto L_7a698
L_7a698:
L_7a6b8:
v31c = (java.lang.String) v31c
L_7a71c:
Object v3f0 = v8c.append(v31c)
if (v3f0 == 0) goto L_7a76c
L_7a76c:
if (v31c == 0) goto L_7a784
L_7a784:
String v450 = ","
L_7a7d4:
Object v4a8 = v8c.append(v450)
if (v4a8 == 0) goto L_7a5a0
goto L_7a58c
L_7a814:
L_7a850:
if (this.q == 0) goto L_7aad0
L_7a8d4:
Object v5a4 = this.q.edit()
L_7a958:
Object v628 = v8c.toString()
if (x23 == 0) goto L_7a9b8
L_7a9b8:
String v688 = "history"
if (v5a4 == 0) goto L_7aad0
L_7aa14:
Object v6e8 = v5a4.putString(v688, v628)
if (v628 == 0) goto L_7aa64
L_7aa64:
if (v6e8 == 0) goto L_7aad0
L_7aaa4:
v6e8.apply()
goto L_7aae8
L_7aad0:
throw new NullPointerException()
L_7aae8:
return
L_7ab1c:

// Java_com_didjdk_adbhelper_ConnectActivity_C__Ljava_lang_String_2  389 insns, 71 blocks, 1 个异常处理块
Object v9c = new l70
if (v9c == 0) goto L_7cf4c
L_7ca80:
v9c.<init>(this)
L_7caf4:
Object v190 = this.getString(2131820544)
L_7cb70:
v9c.setMessage(v190)
L_7cbe0:
v9c.show()
if (v190 == 0) goto L_7cc28
L_7cc28:
String v2b8 = "."
if (? == 0) goto L_7cf4c
L_7cc84:
int v318 = ?.lastIndexOf(v2b8)
L_7ccf8:
Object v39c = ?.substring()
if (v2b8 == 0) goto L_7cd58
L_7cd58:
L_7cd7c:
Object v404 = new x1
L_7cdcc:
Object v454 = new x1
if (v454 == 0) goto L_7cf4c
L_7ce38:
v454.<init>(this, v39c, ?, v9c)
if (v404 == 0) goto L_7cf4c
L_7ceb0:
v404.<init>(v454)
L_7cf20:
v404.start()
goto L_7cf64
L_7cf4c:
throw new NullPointerException()
L_7cf64:
return
L_7cf94:

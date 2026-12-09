// Java_com_didjdk_adbhelper_ConnectActivity_C__Ljava_lang_String_2  389 insns, 71 blocks, 1 个异常处理块
// [cov] 7c984..7ca08 insns=34 stmt=0
// [cov] 7ca0c..7ca0c insns=1 stmt=0
// [cov] 7ca10..7ca3c insns=12 stmt=1
Object v9c = new android.app.ProgressDialog
// [cov] 7ca40..7ca40 insns=1 stmt=1
if (v9c == 0) goto L_7cf4c
// [cov] 7ca44..7ca48 insns=2 stmt=0
// [cov] 7ca4c..7ca74 insns=11 stmt=0
// [cov] 7ca78..7ca78 insns=1 stmt=0
// [cov] 7ca7c..7ca7c insns=1 stmt=0
// [cov] 7ca80..7cab0 insns=13 stmt=1
L_7ca80:
v9c.<init>(this)
// [cov] 7cab4..7cab4 insns=1 stmt=0
// [cov] 7cab8..7cabc insns=2 stmt=0
// [cov] 7cac0..7cae8 insns=11 stmt=0
// [cov] 7caec..7caec insns=1 stmt=0
// [cov] 7caf0..7caf0 insns=1 stmt=0
// [cov] 7caf4..7cb30 insns=16 stmt=1
L_7caf4:
Object v190 = this.getString(2131820802)
// [cov] 7cb34..7cb38 insns=2 stmt=0
// [cov] 7cb3c..7cb64 insns=11 stmt=0
// [cov] 7cb68..7cb68 insns=1 stmt=0
// [cov] 7cb6c..7cb6c insns=1 stmt=0
// [cov] 7cb70..7cba0 insns=13 stmt=1
L_7cb70:
v9c.setMessage(v190)
// [cov] 7cba4..7cba8 insns=2 stmt=0
// [cov] 7cbac..7cbd4 insns=11 stmt=0
// [cov] 7cbd8..7cbd8 insns=1 stmt=0
// [cov] 7cbdc..7cbdc insns=1 stmt=0
// [cov] 7cbe0..7cc0c insns=12 stmt=1
L_7cbe0:
v9c.show()
// [cov] 7cc10..7cc10 insns=1 stmt=1
if (v190 == 0) goto L_7cc28
// [cov] 7cc14..7cc24 insns=5 stmt=0
// [cov] 7cc28..7cc44 insns=8 stmt=2
L_7cc28:
String v2b8 = "."
if (? == 0) goto L_7cf4c
// [cov] 7cc48..7cc4c insns=2 stmt=0
// [cov] 7cc50..7cc78 insns=11 stmt=0
// [cov] 7cc7c..7cc7c insns=1 stmt=0
// [cov] 7cc80..7cc80 insns=1 stmt=0
// [cov] 7cc84..7ccb8 insns=14 stmt=1
L_7cc84:
int v318 = ?.lastIndexOf(v2b8)
// [cov] 7ccbc..7ccc0 insns=2 stmt=0
// [cov] 7ccc4..7ccec insns=11 stmt=0
// [cov] 7ccf0..7ccf0 insns=1 stmt=0
// [cov] 7ccf4..7ccf4 insns=1 stmt=0
// [cov] 7ccf8..7cd3c insns=18 stmt=1
L_7ccf8:
Object v39c = ?.substring()
// [cov] 7cd40..7cd40 insns=1 stmt=1
if (v2b8 == 0) goto L_7cd58
// [cov] 7cd44..7cd54 insns=5 stmt=0
// [cov] 7cd58..7cd5c insns=2 stmt=0
L_7cd58:
// [cov] 7cd60..7cd70 insns=5 stmt=0
// [cov] 7cd74..7cd74 insns=1 stmt=0
// [cov] 7cd78..7cd78 insns=1 stmt=0
// [cov] 7cd7c..7cda4 insns=11 stmt=1
L_7cd7c:
Object v404 = new java.lang.Thread
// [cov] 7cda8..7cdac insns=2 stmt=0
// [cov] 7cdb0..7cdc0 insns=5 stmt=0
// [cov] 7cdc4..7cdc4 insns=1 stmt=0
// [cov] 7cdc8..7cdc8 insns=1 stmt=0
// [cov] 7cdcc..7cdf4 insns=11 stmt=1
L_7cdcc:
Object v454 = new c.c.a.m
// [cov] 7cdf8..7cdf8 insns=1 stmt=1
if (v454 == 0) goto L_7cf4c
// [cov] 7cdfc..7ce00 insns=2 stmt=0
// [cov] 7ce04..7ce2c insns=11 stmt=0
// [cov] 7ce30..7ce30 insns=1 stmt=0
// [cov] 7ce34..7ce34 insns=1 stmt=0
// [cov] 7ce38..7ce6c insns=14 stmt=1
L_7ce38:
v454.<init>(this, v39c, ?, v9c)
// [cov] 7ce70..7ce70 insns=1 stmt=1
if (v404 == 0) goto L_7cf4c
// [cov] 7ce74..7ce78 insns=2 stmt=0
// [cov] 7ce7c..7cea4 insns=11 stmt=0
// [cov] 7cea8..7cea8 insns=1 stmt=0
// [cov] 7ceac..7ceac insns=1 stmt=0
// [cov] 7ceb0..7cee0 insns=13 stmt=1
L_7ceb0:
v404.<init>(v454)
// [cov] 7cee4..7cee8 insns=2 stmt=0
// [cov] 7ceec..7cf14 insns=11 stmt=0
// [cov] 7cf18..7cf18 insns=1 stmt=0
// [cov] 7cf1c..7cf1c insns=1 stmt=0
// [cov] 7cf20..7cf48 insns=11 stmt=2
L_7cf20:
v404.start()
goto L_7cf64
// [cov] 7cf4c..7cf60 insns=6 stmt=1
L_7cf4c:
throw new NullPointerException()
// [cov] 7cf64..7cf74 insns=5 stmt=0
L_7cf64:
// [cov] 7cf78..7cf90 insns=7 stmt=1
return
// [cov] 7cf94..7cf94 insns=1 stmt=0
L_7cf94:

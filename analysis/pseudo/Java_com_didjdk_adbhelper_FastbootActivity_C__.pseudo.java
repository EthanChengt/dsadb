// Java_com_didjdk_adbhelper_FastbootActivity_C__  407 insns, 74 blocks, 1 个异常处理块
this.t = 0
L_b9384:
this.u = 1
L_b93f0:
this.v = 0
L_b945c:
this.s = 0
L_b94c8:
if (this.c0 == 0) goto L_b989c
L_b9538:
boolean v2c8 = this.c0.sendEmptyMessage()
L_b95a8:
String v378 = "su"
if (this.R == 0) goto L_b989c
L_b9648:
this.R.c(v378)
L_b96b4:
Object v438 = new x1
if (v438 == 0) goto L_b989c
L_b9720:
v438.<init>()
if (v378 == 0) goto L_b9768
L_b9768:
L_b978c:
Object v510 = new x1
if (v510 == 0) goto L_b989c
L_b97f8:
v510.<init>(this)
L_b9868:
boolean v5fc = v438.postDelayed(v510, 200)
goto L_b98b4
L_b989c:
throw new NullPointerException()
L_b98b4:
return
L_b98e0:

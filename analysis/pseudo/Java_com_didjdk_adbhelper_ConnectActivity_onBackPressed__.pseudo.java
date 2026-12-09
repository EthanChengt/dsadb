// Java_com_didjdk_adbhelper_ConnectActivity_onBackPressed__  360 insns, 70 blocks, 1 个异常处理块
L_7f258:
this.B()
L_7f2c4:
if (this.f == 0) goto L_7f6b4
L_7f334:
this.f.a()
L_7f34c:
goto L_7f6cc
L_7f360:
L_7f39c:
this.A = 1
L_7f408:
Object v2d0 = this.getString(2131820544)
L_7f484:
l60.H(this, v2d0)
if (v2d0 == 0) goto L_7f4d0
L_7f4d0:
L_7f4f4:
Object v3a8 = new x1
if (v3a8 == 0) goto L_7f6b4
L_7f560:
v3a8.<init>()
L_7f5b4:
Object v468 = new x1
if (v468 == 0) goto L_7f6b4
L_7f620:
v468.<init>(this)
L_7f690:
boolean v554 = v3a8.postDelayed(v468, 2000)
goto L_7f34c
L_7f6b4:
throw new NullPointerException()
L_7f6cc:
return
L_7f6f4:

// Java_com_didjdk_adbhelper_MainActivity_00024a_onReceive__Landroid_content_Context_2Landroid_content_Intent_2  320 insns, 58 blocks, 1 个异常处理块
if (? == 0) goto L_e6adc
L_e6adc:
if (this.a == 0) goto L_e6e88
L_e6b1c:
if (bit#0(x10)) goto L_e6ea0
if (bit#0(x8)) goto L_e6ea0
L_e6ba0:
Object v1f0 = this.a.getString(2131820544)
if (? == 0) goto L_e6bf8
L_e6bf8:
L_e6c34:
l68.H(this.a, v1f0)
L_e6ca0:
Object v2dc = new x1
if (v2dc == 0) goto L_e6e88
L_e6d0c:
v2dc.<init>()
if (v1f0 == 0) goto L_e6d54
L_e6d54:
L_e6d78:
Object v3b4 = new x1
if (v3b4 == 0) goto L_e6e88
L_e6de4:
v3b4.<init>(this)
L_e6e54:
boolean v4a0 = v2dc.postDelayed(v3b4, 1000)
goto L_e6ea0
L_e6e88:
throw new NullPointerException()
L_e6ea0:
return
L_e6ecc:

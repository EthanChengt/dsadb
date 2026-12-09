// Java_com_didjdk_adbhelper_FastbootActivity_onDestroy__  284 insns, 51 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l38)
L_d2854:
boolean v110 = l40.J(this)
if (bit#0(x10)) goto L_d2ba0
if (bit#0(x8)) goto L_d2ba0
L_d28cc:
Object v17c = new x1
L_d291c:
Object v1cc = new x1
if (v1cc == 0) goto L_d2b88
L_d2988:
v1cc.<init>(this)
if (v17c == 0) goto L_d2b88
L_d29fc:
v17c.<init>(v1cc)
L_d2a6c:
v17c.start()
L_d2ad8:
L_d2b58:
this.unregisterReceiver(this.b0)
goto L_d2ba0
L_d2b88:
throw new NullPointerException()
L_d2ba0:
return
L_d2bc8:

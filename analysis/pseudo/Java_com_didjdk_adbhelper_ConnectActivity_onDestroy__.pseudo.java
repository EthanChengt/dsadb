// Java_com_didjdk_adbhelper_ConnectActivity_onDestroy__  420 insns, 73 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l50)
L_93bc8:
L_93c34:
this.unregisterReceiver(this.T)
if (this.T == 0) goto L_93c80
L_93c80:
L_93ca4:
Object v1f0 = new x1
L_93d0c:
Object v260 = this.getFilesDir()
if (v260 == 0) goto L_94108
L_93d80:
Object v2d4 = v260.getAbsolutePath()
L_93e04:
String v388 = "pWWFjud4"
if (this.t == 0) goto L_94108
L_93e90:
Object v3e8 = this.t.a(v388)
if (v1f0 == 0) goto L_94108
L_93f1c:
v1f0.<init>(v2d4, v3e8)
L_93f8c:
boolean v4e0 = v1f0.delete()
L_93ff8:
l78.c(this)
L_94068:
int v5bc = l80.myPid()
L_940d8:
l80.killProcess(v5bc)
goto L_94120
L_94108:
throw new NullPointerException()
L_94120:
return
L_9414c:

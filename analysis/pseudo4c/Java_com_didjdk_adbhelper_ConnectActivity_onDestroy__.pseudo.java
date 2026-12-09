// Java_com_didjdk_adbhelper_ConnectActivity_onDestroy__  420 insns, 73 blocks, 1 个异常处理块
// [cov] 93ac0..93b20 insns=25 stmt=0
// [cov] 93b24..93b4c insns=11 stmt=0
// [cov] 93b50..93b50 insns=1 stmt=0
// [cov] 93b54..93b88 insns=14 stmt=1
CallNonvirtualVoidMethodA(this, l50)
// [cov] 93b8c..93b90 insns=2 stmt=0
// [cov] 93b94..93bbc insns=11 stmt=0
// [cov] 93bc0..93bc0 insns=1 stmt=0
// [cov] 93bc4..93bc4 insns=1 stmt=0
// [cov] 93bc8..93bf4 insns=12 stmt=0
L_93bc8:
// [cov] 93bf8..93bfc insns=2 stmt=0
// [cov] 93c00..93c28 insns=11 stmt=0
// [cov] 93c2c..93c2c insns=1 stmt=0
// [cov] 93c30..93c30 insns=1 stmt=0
// [cov] 93c34..93c64 insns=13 stmt=1
L_93c34:
this.unregisterReceiver(this.T)
// [cov] 93c68..93c68 insns=1 stmt=1
if (this.T == 0) goto L_93c80
// [cov] 93c6c..93c7c insns=5 stmt=0
// [cov] 93c80..93c84 insns=2 stmt=0
L_93c80:
// [cov] 93c88..93c98 insns=5 stmt=0
// [cov] 93c9c..93c9c insns=1 stmt=0
// [cov] 93ca0..93ca0 insns=1 stmt=0
// [cov] 93ca4..93ccc insns=11 stmt=1
L_93ca4:
Object v1f0 = new java.io.File
// [cov] 93cd0..93cd4 insns=2 stmt=0
// [cov] 93cd8..93d00 insns=11 stmt=0
// [cov] 93d04..93d04 insns=1 stmt=0
// [cov] 93d08..93d08 insns=1 stmt=0
// [cov] 93d0c..93d3c insns=13 stmt=1
L_93d0c:
Object v260 = this.getFilesDir()
// [cov] 93d40..93d40 insns=1 stmt=1
if (v260 == 0) goto L_94108
// [cov] 93d44..93d48 insns=2 stmt=0
// [cov] 93d4c..93d74 insns=11 stmt=0
// [cov] 93d78..93d78 insns=1 stmt=0
// [cov] 93d7c..93d7c insns=1 stmt=0
// [cov] 93d80..93db0 insns=13 stmt=1
L_93d80:
Object v2d4 = v260.getAbsolutePath()
// [cov] 93db4..93dcc insns=7 stmt=0
// [cov] 93dd0..93df8 insns=11 stmt=0
// [cov] 93dfc..93dfc insns=1 stmt=0
// [cov] 93e00..93e00 insns=1 stmt=0
// [cov] 93e04..93e30 insns=12 stmt=0
L_93e04:
// [cov] 93e34..93e50 insns=8 stmt=2
String v388 = "pWWFjud4"
if (this.t == 0) goto L_94108
// [cov] 93e54..93e58 insns=2 stmt=0
// [cov] 93e5c..93e84 insns=11 stmt=0
// [cov] 93e88..93e88 insns=1 stmt=0
// [cov] 93e8c..93e8c insns=1 stmt=0
// [cov] 93e90..93ec4 insns=14 stmt=1
L_93e90:
Object v3e8 = this.t.a(v388)
// [cov] 93ec8..93edc insns=6 stmt=1
if (v1f0 == 0) goto L_94108
// [cov] 93ee0..93ee4 insns=2 stmt=0
// [cov] 93ee8..93f10 insns=11 stmt=0
// [cov] 93f14..93f14 insns=1 stmt=0
// [cov] 93f18..93f18 insns=1 stmt=0
// [cov] 93f1c..93f4c insns=13 stmt=1
L_93f1c:
v1f0.<init>(v2d4, v3e8)
// [cov] 93f50..93f54 insns=2 stmt=0
// [cov] 93f58..93f80 insns=11 stmt=0
// [cov] 93f84..93f84 insns=1 stmt=0
// [cov] 93f88..93f88 insns=1 stmt=0
// [cov] 93f8c..93fb8 insns=12 stmt=1
L_93f8c:
boolean v4e0 = v1f0.delete()
// [cov] 93fbc..93fc0 insns=2 stmt=0
// [cov] 93fc4..93fec insns=11 stmt=0
// [cov] 93ff0..93ff0 insns=1 stmt=0
// [cov] 93ff4..93ff4 insns=1 stmt=0
// [cov] 93ff8..94028 insns=13 stmt=1
L_93ff8:
l78.c(this)
// [cov] 9402c..94030 insns=2 stmt=0
// [cov] 94034..9405c insns=11 stmt=0
// [cov] 94060..94060 insns=1 stmt=0
// [cov] 94064..94064 insns=1 stmt=0
// [cov] 94068..94098 insns=13 stmt=1
L_94068:
int v5bc = l80.myPid()
// [cov] 9409c..940a0 insns=2 stmt=0
// [cov] 940a4..940cc insns=11 stmt=0
// [cov] 940d0..940d0 insns=1 stmt=0
// [cov] 940d4..940d4 insns=1 stmt=0
// [cov] 940d8..94104 insns=12 stmt=2
L_940d8:
l80.killProcess(v5bc)
goto L_94120
// [cov] 94108..9411c insns=6 stmt=1
L_94108:
throw new NullPointerException()
// [cov] 94120..94130 insns=5 stmt=0
L_94120:
// [cov] 94134..94148 insns=6 stmt=1
return
// [cov] 9414c..9414c insns=1 stmt=0
L_9414c:

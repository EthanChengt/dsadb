// Java_com_didjdk_adbhelper_ConnectActivity_00024a_run__  423 insns, 79 blocks, 1 个异常处理块
L_6a150:
L_6a1bc:
L_6a224:
Object v1f0 = l88.requireNonNull(this.c)
if (v1f0 == 0) goto L_6a274
L_6a274:
if (this.b == 0) goto L_6a698
L_6a2b4:
int v27c = this.b.getInterfaceCount()
if (v27c < 1) goto L_6a520
L_6a308:
L_6a348:
Object v314 = this.b.getInterface(0)
if (x23 == 0) goto L_6a398
L_6a398:
if (v314 == 0) goto L_6a698
L_6a3d4:
int v39c = v314.getInterfaceClass()
if (v39c != 255) goto L_6a4f8
L_6a448:
int v410 = v314.getInterfaceSubclass()
if (v410 != 66) goto L_6a4f8
L_6a4bc:
int v484 = v314.getInterfaceProtocol()
if (v484 == 1) goto L_6a524
L_6a4f8:
if (0 < v27c) goto L_6a308
L_6a520:
L_6a524:
L_6a560:
if (this.c == 0) goto L_6a5a8
L_6a5a8:
L_6a5e4:
L_6a664:
boolean v634 = l80.x(this.c, this.b, x23)
goto L_6a6b0
L_6a698:
throw new NullPointerException()
L_6a6b0:
return
L_6a6e4:

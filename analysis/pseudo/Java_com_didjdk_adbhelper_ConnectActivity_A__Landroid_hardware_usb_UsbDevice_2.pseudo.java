// Java_com_didjdk_adbhelper_ConnectActivity_A__Landroid_hardware_usb_UsbDevice_2  223 insns, 40 blocks, 1 个异常处理块
if (? == 0) goto L_79694
int vbc = ?.getInterfaceCount()
if (bit#0(x9)) goto L_79698
L_79480:
L_794bc:
Object v178 = ?.getInterface(0)
if (x28 == 0) goto L_7950c
L_7950c:
if (v178 == 0) goto L_7967c
L_79544:
int v1fc = v178.x2()
if (v1fc != 255) goto L_79660
L_795b4:
int v26c = v178.x2()
if (v26c != 66) goto L_79660
L_79624:
int v2dc = v178.x2()
if (v2dc == 1) goto L_796cc
L_79660:
if (0 < vbc) goto L_79480
goto L_79698
L_7967c:
throw new NullPointerException()
L_79694:
L_79698:
return
L_796cc:
goto L_79698
L_796d4:

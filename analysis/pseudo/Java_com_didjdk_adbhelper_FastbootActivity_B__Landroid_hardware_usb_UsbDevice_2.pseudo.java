// Java_com_didjdk_adbhelper_FastbootActivity_B__Landroid_hardware_usb_UsbDevice_2  294 insns, 55 blocks, 1 个异常处理块
if (? == 0) goto L_b8610
int vbc = ?.getInterfaceCount()
if (vbc != 1) goto L_b8614
L_b82d4:
L_b8314:
Object v170 = ?.getInterface(0)
if (x23 == 0) goto L_b8364
L_b8364:
if (v170 == 0) goto L_b85f8
L_b8398:
int v1f0 = v170.x2()
L_b83fc:
int v254 = v170.x2()
L_b8460:
int v2b8 = v170.x2()
L_b84c0:
int v318 = v170.x2()
if (v318 != 255) goto L_b85dc
L_b8530:
int v388 = v170.x2()
if (v388 != 66) goto L_b85dc
L_b85a0:
int v3f8 = v170.x2()
if (v3f8 == 3) goto L_b8648
L_b85dc:
if (0 < vbc) goto L_b82d4
goto L_b8614
L_b85f8:
throw new NullPointerException()
L_b8610:
L_b8614:
return
L_b8648:
goto L_b8614
L_b8650:

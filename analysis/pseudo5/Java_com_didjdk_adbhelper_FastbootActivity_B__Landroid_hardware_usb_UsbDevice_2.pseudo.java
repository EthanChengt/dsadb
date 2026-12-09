// Java_com_didjdk_adbhelper_FastbootActivity_B__Landroid_hardware_usb_UsbDevice_2  294 insns, 55 blocks, 1 个异常处理块
// [cov] b81bc..b8224 insns=27 stmt=1
if (? == 0) goto L_b8610
// [cov] b8228..b8250 insns=11 stmt=0
// [cov] b8254..b825c insns=3 stmt=0
// [cov] b8260..b82a0 insns=17 stmt=2
int vbc = ?.getInterfaceCount()
if (vbc != 1) goto L_b8614
// [cov] b82a4..b82a8 insns=2 stmt=0
// [cov] b82ac..b82d0 insns=10 stmt=0
// [cov] b82d4..b82dc insns=3 stmt=0
L_b82d4:
// [cov] b82e0..b8308 insns=11 stmt=0
// [cov] b830c..b830c insns=1 stmt=0
// [cov] b8310..b8310 insns=1 stmt=0
// [cov] b8314..b8348 insns=14 stmt=1
L_b8314:
Object v170 = ?.getInterface(0)
// [cov] b834c..b834c insns=1 stmt=1
if (x23 == 0) goto L_b8364
// [cov] b8350..b8360 insns=5 stmt=0
// [cov] b8364..b8364 insns=1 stmt=1
L_b8364:
if (v170 == 0) goto L_b85f8
// [cov] b8368..b836c insns=2 stmt=0
// [cov] b8370..b838c insns=8 stmt=0
// [cov] b8390..b8390 insns=1 stmt=0
// [cov] b8394..b8394 insns=1 stmt=0
// [cov] b8398..b83c4 insns=12 stmt=1
L_b8398:
int v1f0 = v170.x2()
// [cov] b83c8..b83cc insns=2 stmt=0
// [cov] b83d0..b83f0 insns=9 stmt=0
// [cov] b83f4..b83f4 insns=1 stmt=0
// [cov] b83f8..b83f8 insns=1 stmt=0
// [cov] b83fc..b8428 insns=12 stmt=1
L_b83fc:
int v254 = v170.x2()
// [cov] b842c..b8430 insns=2 stmt=0
// [cov] b8434..b8454 insns=9 stmt=0
// [cov] b8458..b8458 insns=1 stmt=0
// [cov] b845c..b845c insns=1 stmt=0
// [cov] b8460..b848c insns=12 stmt=1
L_b8460:
int v2b8 = v170.x2()
// [cov] b8490..b8494 insns=2 stmt=0
// [cov] b8498..b84b4 insns=8 stmt=0
// [cov] b84b8..b84b8 insns=1 stmt=0
// [cov] b84bc..b84bc insns=1 stmt=0
// [cov] b84c0..b84f0 insns=13 stmt=1
L_b84c0:
int v318 = v170.x2()
// [cov] b84f4..b84f8 insns=2 stmt=1
if (v318 != 255) goto L_b85dc
// [cov] b84fc..b8500 insns=2 stmt=0
// [cov] b8504..b8524 insns=9 stmt=0
// [cov] b8528..b8528 insns=1 stmt=0
// [cov] b852c..b852c insns=1 stmt=0
// [cov] b8530..b8560 insns=13 stmt=1
L_b8530:
int v388 = v170.x2()
// [cov] b8564..b8568 insns=2 stmt=1
if (v388 != 66) goto L_b85dc
// [cov] b856c..b8570 insns=2 stmt=0
// [cov] b8574..b8594 insns=9 stmt=0
// [cov] b8598..b8598 insns=1 stmt=0
// [cov] b859c..b859c insns=1 stmt=0
// [cov] b85a0..b85d0 insns=13 stmt=1
L_b85a0:
int v3f8 = v170.x2()
// [cov] b85d4..b85d8 insns=2 stmt=1
if (v3f8 == 3) goto L_b8648
// [cov] b85dc..b85f0 insns=6 stmt=1
L_b85dc:
if (0 < vbc) goto L_b82d4
// [cov] b85f4..b85f4 insns=1 stmt=1
goto L_b8614
// [cov] b85f8..b860c insns=6 stmt=1
L_b85f8:
throw new NullPointerException()
// [cov] b8610..b8610 insns=1 stmt=0
L_b8610:
// [cov] b8614..b8624 insns=5 stmt=0
L_b8614:
// [cov] b8628..b8644 insns=8 stmt=1
return
// [cov] b8648..b864c insns=2 stmt=1
L_b8648:
goto L_b8614
// [cov] b8650..b8650 insns=1 stmt=0
L_b8650:

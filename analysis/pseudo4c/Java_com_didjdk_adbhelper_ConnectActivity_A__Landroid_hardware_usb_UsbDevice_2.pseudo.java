// Java_com_didjdk_adbhelper_ConnectActivity_A__Landroid_hardware_usb_UsbDevice_2  223 insns, 40 blocks, 1 个异常处理块
// [cov] 7935c..793c4 insns=27 stmt=1
if (? == 0) goto L_79694
// [cov] 793c8..793f0 insns=11 stmt=0
// [cov] 793f4..793fc insns=3 stmt=0
// [cov] 79400..7944c insns=20 stmt=2
int vbc = ?.getInterfaceCount()
if (bit#0(x9)) goto L_79698
// [cov] 79450..79454 insns=2 stmt=0
// [cov] 79458..7947c insns=10 stmt=0
// [cov] 79480..79488 insns=3 stmt=0
L_79480:
// [cov] 7948c..794b0 insns=10 stmt=0
// [cov] 794b4..794b4 insns=1 stmt=0
// [cov] 794b8..794b8 insns=1 stmt=0
// [cov] 794bc..794f0 insns=14 stmt=1
L_794bc:
Object v178 = ?.getInterface(0)
// [cov] 794f4..794f4 insns=1 stmt=1
if (x28 == 0) goto L_7950c
// [cov] 794f8..79508 insns=5 stmt=0
// [cov] 7950c..7950c insns=1 stmt=1
L_7950c:
if (v178 == 0) goto L_7967c
// [cov] 79510..79514 insns=2 stmt=0
// [cov] 79518..79538 insns=9 stmt=0
// [cov] 7953c..7953c insns=1 stmt=0
// [cov] 79540..79540 insns=1 stmt=0
// [cov] 79544..79574 insns=13 stmt=1
L_79544:
int v1fc = v178.x2()
// [cov] 79578..7957c insns=2 stmt=1
if (v1fc != 255) goto L_79660
// [cov] 79580..79584 insns=2 stmt=0
// [cov] 79588..795a8 insns=9 stmt=0
// [cov] 795ac..795ac insns=1 stmt=0
// [cov] 795b0..795b0 insns=1 stmt=0
// [cov] 795b4..795e4 insns=13 stmt=1
L_795b4:
int v26c = v178.x2()
// [cov] 795e8..795ec insns=2 stmt=1
if (v26c != 66) goto L_79660
// [cov] 795f0..795f4 insns=2 stmt=0
// [cov] 795f8..79618 insns=9 stmt=0
// [cov] 7961c..7961c insns=1 stmt=0
// [cov] 79620..79620 insns=1 stmt=0
// [cov] 79624..79654 insns=13 stmt=1
L_79624:
int v2dc = v178.x2()
// [cov] 79658..7965c insns=2 stmt=1
if (v2dc == 1) goto L_796cc
// [cov] 79660..79674 insns=6 stmt=1
L_79660:
if (0 < vbc) goto L_79480
// [cov] 79678..79678 insns=1 stmt=1
goto L_79698
// [cov] 7967c..79690 insns=6 stmt=1
L_7967c:
throw new NullPointerException()
// [cov] 79694..79694 insns=1 stmt=0
L_79694:
// [cov] 79698..796a8 insns=5 stmt=0
L_79698:
// [cov] 796ac..796c8 insns=8 stmt=1
return
// [cov] 796cc..796d0 insns=2 stmt=1
L_796cc:
goto L_79698
// [cov] 796d4..796d4 insns=1 stmt=0
L_796d4:

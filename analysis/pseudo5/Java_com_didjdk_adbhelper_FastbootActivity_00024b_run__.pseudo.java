// Java_com_didjdk_adbhelper_FastbootActivity_00024b_run__  859 insns, 161 blocks, 2 个异常处理块
//   异常 L_a6958: catch java.lang.Exception
// [cov] a5ca4..a5d18 insns=30 stmt=0
// [cov] a5d1c..a5d44 insns=11 stmt=0
// [cov] a5d48..a5d48 insns=1 stmt=0
// [cov] a5d4c..a5d7c insns=13 stmt=0
// [cov] a5d80..a5d84 insns=2 stmt=0
// [cov] a5d88..a5db0 insns=11 stmt=0
// [cov] a5db4..a5db4 insns=1 stmt=0
// [cov] a5db8..a5db8 insns=1 stmt=0
// [cov] a5dbc..a5de8 insns=12 stmt=0
L_a5dbc:
// [cov] a5dec..a5df0 insns=2 stmt=0
// [cov] a5df4..a5e1c insns=11 stmt=0
// [cov] a5e20..a5e20 insns=1 stmt=0
// [cov] a5e24..a5e24 insns=1 stmt=0
// [cov] a5e28..a5e50 insns=11 stmt=0
L_a5e28:
// [cov] a5e54..a5e58 insns=2 stmt=0
// [cov] a5e5c..a5e84 insns=11 stmt=0
// [cov] a5e88..a5e88 insns=1 stmt=0
// [cov] a5e8c..a5e8c insns=1 stmt=0
// [cov] a5e90..a5ec4 insns=14 stmt=1
L_a5e90:
Object v204 = l88.requireNonNull(this.c)
// [cov] a5ec8..a5ec8 insns=1 stmt=1
if (v204 == 0) goto L_a5ee0
// [cov] a5ecc..a5edc insns=5 stmt=0
// [cov] a5ee0..a5ee0 insns=1 stmt=1
L_a5ee0:
if (this.b == 0) goto L_a69c0
// [cov] a5ee4..a5ee8 insns=2 stmt=0
// [cov] a5eec..a5f14 insns=11 stmt=0
// [cov] a5f18..a5f18 insns=1 stmt=0
// [cov] a5f1c..a5f1c insns=1 stmt=0
// [cov] a5f20..a5f50 insns=13 stmt=1
L_a5f20:
int v290 = this.b.getInterfaceCount()
// [cov] a5f54..a5f58 insns=2 stmt=1
if (v290 < 1) goto L_a6670
// [cov] a5f5c..a5f68 insns=4 stmt=0
// [cov] a5f6c..a5f70 insns=2 stmt=0
L_a5f6c:
// [cov] a5f74..a5f9c insns=11 stmt=0
// [cov] a5fa0..a5fa0 insns=1 stmt=0
// [cov] a5fa4..a5fa4 insns=1 stmt=0
// [cov] a5fa8..a5fdc insns=14 stmt=1
L_a5fa8:
Object v31c = this.b.getInterface(0)
// [cov] a5fe0..a5fe0 insns=1 stmt=1
if (x23 == 0) goto L_a5ff8
// [cov] a5fe4..a5ff4 insns=5 stmt=0
// [cov] a5ff8..a5ff8 insns=1 stmt=1
L_a5ff8:
if (x26 == 0) goto L_a6010
// [cov] a5ffc..a600c insns=5 stmt=0
// [cov] a6010..a6030 insns=9 stmt=1
L_a6010:
String v380 = "intf.getInterfaceClass()+intf.getInterfaceSubclass()+intf.getInterfaceProtocol()=="
// [cov] a6034..a605c insns=11 stmt=0
// [cov] a6060..a6060 insns=1 stmt=0
// [cov] a6064..a6064 insns=1 stmt=0
// [cov] a6068..a609c insns=14 stmt=1
L_a6068:
Object v3dc = l98.e(v380)
// [cov] a60a0..a60a4 insns=2 stmt=1
if (v380 == 0) goto L_a60bc
// [cov] a60a8..a60b8 insns=5 stmt=0
// [cov] a60bc..a60bc insns=1 stmt=1
L_a60bc:
if (v31c == 0) goto L_a69c0
// [cov] a60c0..a60c4 insns=2 stmt=0
// [cov] a60c8..a60f0 insns=11 stmt=0
// [cov] a60f4..a60f4 insns=1 stmt=0
// [cov] a60f8..a60f8 insns=1 stmt=0
// [cov] a60fc..a612c insns=13 stmt=1
L_a60fc:
int v46c = v31c.getInterfaceClass()
// [cov] a6130..a6130 insns=1 stmt=1
if (v3dc == 0) goto L_a69c0
// [cov] a6134..a6138 insns=2 stmt=0
// [cov] a613c..a6164 insns=11 stmt=0
// [cov] a6168..a6168 insns=1 stmt=0
// [cov] a616c..a616c insns=1 stmt=0
// [cov] a6170..a61a4 insns=14 stmt=1
L_a6170:
Object v4e4 = v3dc.append(v46c)
// [cov] a61a8..a61a8 insns=1 stmt=1
if (v4e4 == 0) goto L_a61c0
// [cov] a61ac..a61bc insns=5 stmt=0
// [cov] a61c0..a61c4 insns=2 stmt=0
L_a61c0:
// [cov] a61c8..a61f0 insns=11 stmt=0
// [cov] a61f4..a61f4 insns=1 stmt=0
// [cov] a61f8..a61f8 insns=1 stmt=0
// [cov] a61fc..a622c insns=13 stmt=1
L_a61fc:
int v56c = v31c.getInterfaceSubclass()
// [cov] a6230..a6234 insns=2 stmt=0
// [cov] a6238..a6260 insns=11 stmt=0
// [cov] a6264..a6264 insns=1 stmt=0
// [cov] a6268..a6268 insns=1 stmt=0
// [cov] a626c..a62a0 insns=14 stmt=1
L_a626c:
Object v5e0 = v3dc.append(v56c)
// [cov] a62a4..a62a4 insns=1 stmt=1
if (v5e0 == 0) goto L_a62bc
// [cov] a62a8..a62b8 insns=5 stmt=0
// [cov] a62bc..a62c0 insns=2 stmt=0
L_a62bc:
// [cov] a62c4..a62ec insns=11 stmt=0
// [cov] a62f0..a62f0 insns=1 stmt=0
// [cov] a62f4..a62f4 insns=1 stmt=0
// [cov] a62f8..a6328 insns=13 stmt=1
L_a62f8:
int v668 = v31c.getInterfaceProtocol()
// [cov] a632c..a6330 insns=2 stmt=0
// [cov] a6334..a635c insns=11 stmt=0
// [cov] a6360..a6360 insns=1 stmt=0
// [cov] a6364..a6364 insns=1 stmt=0
// [cov] a6368..a639c insns=14 stmt=1
L_a6368:
Object v6dc = v3dc.append(v668)
// [cov] a63a0..a63a0 insns=1 stmt=1
if (v6dc == 0) goto L_a63b8
// [cov] a63a4..a63b4 insns=5 stmt=0
// [cov] a63b8..a63bc insns=2 stmt=0
L_a63b8:
// [cov] a63c0..a63e8 insns=11 stmt=0
// [cov] a63ec..a63ec insns=1 stmt=0
// [cov] a63f0..a63f0 insns=1 stmt=0
// [cov] a63f4..a6424 insns=13 stmt=1
L_a63f4:
Object v764 = v3dc.toString()
// [cov] a6428..a6440 insns=7 stmt=1
if (v7c4 == 0) goto L_a6454
// [cov] a6444..a6450 insns=4 stmt=0
// [cov] a6454..a6470 insns=8 stmt=1
L_a6454:
String v7c4 = "cnn"
// [cov] a6474..a64a0 insns=12 stmt=0
// [cov] a64a4..a64a4 insns=1 stmt=0
// [cov] a64a8..a64ac insns=2 stmt=0
// [cov] a64b0..a64e4 insns=14 stmt=1
L_a64b0:
int v828 = lb0.d(v7c4, v764)
// [cov] a64e8..a64ec insns=2 stmt=0
// [cov] a64f0..a6518 insns=11 stmt=0
// [cov] a651c..a651c insns=1 stmt=0
// [cov] a6520..a6520 insns=1 stmt=0
// [cov] a6524..a6554 insns=13 stmt=1
L_a6524:
int v894 = v31c.getInterfaceClass()
// [cov] a6558..a655c insns=2 stmt=1
if (v894 != 255) goto L_a6650
// [cov] a6560..a6564 insns=2 stmt=0
// [cov] a6568..a6590 insns=11 stmt=0
// [cov] a6594..a6594 insns=1 stmt=0
// [cov] a6598..a6598 insns=1 stmt=0
// [cov] a659c..a65cc insns=13 stmt=1
L_a659c:
int v90c = v31c.getInterfaceSubclass()
// [cov] a65d0..a65d4 insns=2 stmt=1
if (v90c != 66) goto L_a6650
// [cov] a65d8..a65dc insns=2 stmt=0
// [cov] a65e0..a6608 insns=11 stmt=0
// [cov] a660c..a660c insns=1 stmt=0
// [cov] a6610..a6610 insns=1 stmt=0
// [cov] a6614..a6644 insns=13 stmt=1
L_a6614:
int v984 = v31c.getInterfaceProtocol()
// [cov] a6648..a664c insns=2 stmt=1
if (v984 == 3) goto L_a67dc
// [cov] a6650..a6668 insns=7 stmt=1
L_a6650:
if (0 < v290) goto L_a5f6c
// [cov] a666c..a666c insns=1 stmt=1
goto L_a6674
// [cov] a6670..a6670 insns=1 stmt=0
L_a6670:
// [cov] a6674..a668c insns=7 stmt=0
L_a6674:
// [cov] a6690..a66a0 insns=5 stmt=0
// [cov] a66a4..a66a4 insns=1 stmt=0
// [cov] a66a8..a66a8 insns=1 stmt=0
// [cov] a66ac..a66d4 insns=11 stmt=1
L_a66ac:
Object va14 = new c.c.a.d0
// [cov] a66d8..a66d8 insns=1 stmt=1
if (va14 == 0) goto L_a69c0
// [cov] a66dc..a66e0 insns=2 stmt=0
// [cov] a66e4..a670c insns=11 stmt=0
// [cov] a6710..a6710 insns=1 stmt=0
// [cov] a6714..a6714 insns=1 stmt=0
// [cov] a6718..a6748 insns=13 stmt=1
L_a6718:
va14.<init>(this.c)
// [cov] a674c..a674c insns=1 stmt=1
if (this.c == 0) goto L_a69c0
// [cov] a6750..a6754 insns=2 stmt=0
// [cov] a6758..a6780 insns=11 stmt=0
// [cov] a6784..a6784 insns=1 stmt=0
// [cov] a6788..a6788 insns=1 stmt=0
// [cov] a678c..a67bc insns=13 stmt=1
L_a678c:
this.c.runOnUiThread(va14)
// [cov] a67c0..a67c0 insns=1 stmt=1
if (x23 == 0) goto L_a67dc
// [cov] a67c4..a67d8 insns=6 stmt=0
// [cov] a67dc..a67e0 insns=2 stmt=0
L_a67dc:
// [cov] a67e4..a680c insns=11 stmt=0
    try {   // 受检区间 a6810..a691c，handler L_a6958
        // [cov] a6810..a6810 insns=1 stmt=0
        // [cov] a6814..a6814 insns=1 stmt=0
        // [cov] a6818..a6844 insns=12 stmt=0
L_a6818:
        // [cov] a6848..a6848 insns=1 stmt=1
        if (this.c == 0) goto L_a6860
        // [cov] a684c..a685c insns=5 stmt=0
        // [cov] a6860..a6864 insns=2 stmt=0
L_a6860:
        // [cov] a6868..a6890 insns=11 stmt=0
        // [cov] a6894..a6894 insns=1 stmt=0
        // [cov] a6898..a6898 insns=1 stmt=0
        // [cov] a689c..a68c8 insns=12 stmt=0
L_a689c:
        // [cov] a68cc..a68cc insns=1 stmt=1
        if (x22 == 0) goto L_a68e4
        // [cov] a68d0..a68e0 insns=5 stmt=0
        // [cov] a68e4..a68e8 insns=2 stmt=0
L_a68e4:
        // [cov] a68ec..a6914 insns=11 stmt=0
        // [cov] a6918..a6918 insns=1 stmt=0
    } catch (java.lang.Exception e) {   // a6810
        goto L_a6958;
    }
// [cov] a691c..a691c insns=1 stmt=0
// [cov] a6920..a6954 insns=14 stmt=1
L_a6920:
boolean vc98 = l80.x(this.c, this.b, x23)
// [cov] a6958..a698c insns=14 stmt=1
L_a6958:
Object vcc0 = exception
// [cov] a6990..a6990 insns=1 stmt=1
if (vcc0 instanceof java.lang.Exception) goto L_a69d8
// [cov] a6994..a69bc insns=11 stmt=2
throw vcc0
goto L_a69d8
// [cov] a69c0..a69d4 insns=6 stmt=1
L_a69c0:
throw new NullPointerException()
// [cov] a69d8..a69e8 insns=5 stmt=0
L_a69d8:
// [cov] a69ec..a6a08 insns=8 stmt=1
return
// [cov] a6a0c..a6a0c insns=1 stmt=0
L_a6a0c:

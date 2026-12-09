// Java_com_didjdk_adbhelper_FastbootActivity_00024b_run__  859 insns, 161 blocks, 2 个异常处理块
//   异常 L_a6958: catch java.lang.Exception
L_a5dbc:
L_a5e28:
L_a5e90:
Object v204 = l88.requireNonNull(this.c)
if (v204 == 0) goto L_a5ee0
L_a5ee0:
if (this.b == 0) goto L_a69c0
L_a5f20:
int v290 = this.b.getInterfaceCount()
if (v290 < 1) goto L_a6670
L_a5f6c:
L_a5fa8:
Object v31c = this.b.getInterface(0)
if (x23 == 0) goto L_a5ff8
L_a5ff8:
if (x26 == 0) goto L_a6010
L_a6010:
String v380 = "intf.getInterfaceClass()+intf.getInterfaceSubclass()+intf.getInterfaceProtocol()=="
L_a6068:
Object v3dc = l98.e(v380)
if (v380 == 0) goto L_a60bc
L_a60bc:
if (v31c == 0) goto L_a69c0
L_a60fc:
int v46c = v31c.getInterfaceClass()
if (v3dc == 0) goto L_a69c0
L_a6170:
Object v4e4 = v3dc.append(v46c)
if (v4e4 == 0) goto L_a61c0
L_a61c0:
L_a61fc:
int v56c = v31c.getInterfaceSubclass()
L_a626c:
Object v5e0 = v3dc.append(v56c)
if (v5e0 == 0) goto L_a62bc
L_a62bc:
L_a62f8:
int v668 = v31c.getInterfaceProtocol()
L_a6368:
Object v6dc = v3dc.append(v668)
if (v6dc == 0) goto L_a63b8
L_a63b8:
L_a63f4:
Object v764 = v3dc.toString()
if (v7c4 == 0) goto L_a6454
L_a6454:
String v7c4 = "cnn"
L_a64b0:
int v828 = lb0.d(v7c4, v764)
L_a6524:
int v894 = v31c.getInterfaceClass()
if (v894 != 255) goto L_a6650
L_a659c:
int v90c = v31c.getInterfaceSubclass()
if (v90c != 66) goto L_a6650
L_a6614:
int v984 = v31c.getInterfaceProtocol()
if (v984 == 3) goto L_a67dc
L_a6650:
if (0 < v290) goto L_a5f6c
goto L_a6674
L_a6670:
L_a6674:
L_a66ac:
Object va14 = new x1
if (va14 == 0) goto L_a69c0
L_a6718:
va14.<init>(this.c)
if (this.c == 0) goto L_a69c0
L_a678c:
this.c.runOnUiThread(va14)
if (x23 == 0) goto L_a67dc
L_a67dc:
    try {   // 受检区间 a6810..a691c，handler L_a6958
L_a6818:
        if (this.c == 0) goto L_a6860
L_a6860:
L_a689c:
        if (x22 == 0) goto L_a68e4
L_a68e4:
    } catch (java.lang.Exception e) {   // a6810
        goto L_a6958;
    }
L_a6920:
boolean vc98 = l80.x(this.c, this.b, x23)
L_a6958:
Object vcc0 = exception
if (vcc0 instanceof java.lang.Exception) goto L_a69d8
throw vcc0
goto L_a69d8
L_a69c0:
throw new NullPointerException()
L_a69d8:
return
L_a6a0c:

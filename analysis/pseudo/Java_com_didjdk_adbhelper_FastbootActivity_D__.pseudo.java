// Java_com_didjdk_adbhelper_FastbootActivity_D__  1487 insns, 277 blocks, 1 个异常处理块
this.t = 0
String vfc = " 2>&1;echo "
L_baea8:
Object v158 = l80.e(vfc)
if (vfc == 0) goto L_baef8
L_baef8:
L_baf34:
String v210 = "$(whoami)"
L_bafbc:
Object v270 = l80.q(v158, this.q, v210)
if (v158 == 0) goto L_bb010
L_bb010:
L_bb04c:
this.U = v270
if (v270 == 0) goto L_bb094
L_bb094:
L_bb0b8:
Object v35c = new x1
if (v35c == 0) goto L_bc454
L_bb124:
v35c.<init>(this)
L_bb198:
this.R = v35c
L_bb204:
v35c.h = 1
L_bb258:
Object v4fc = new x1
if (v4fc == 0) goto L_bc454
L_bb2c4:
v4fc.<init>()
L_bb330:
this.S = v4fc
L_bb39c:
L_bb418:
Object v6bc = new x1
if (this.q == 0) goto L_bb45c
L_bb45c:
L_bb480:
Object v724 = new x1
if (v724 == 0) goto L_bc454
L_bb4ec:
v724.<init>(this)
if (v6bc == 0) goto L_bc454
L_bb560:
v6bc.<init>(v724)
if (this.R == 0) goto L_bc454
L_bb5d4:
this.R.j = v6bc
L_bb640:
String v944 = "chmod 755 "
L_bb6f0:
Object v9a0 = l80.e(v944)
if (v944 == 0) goto L_bb740
L_bb740:
L_bb77c:
Object va28 = this.getFilesDir()
if (va28 == 0) goto L_bc454
L_bb804:
Object vab0 = va28.getAbsolutePath()
if (v9a0 == 0) goto L_bc454
L_bb88c:
Object vb3c = v9a0.append(vab0)
if (vb3c == 0) goto L_bb8dc
L_bb8dc:
if (vab0 == 0) goto L_bb8f4
L_bb8f4:
String vba0 = "/fastboot"
L_bb94c:
Object vbfc = v9a0.append(vba0)
if (vbfc == 0) goto L_bb99c
L_bb99c:
L_bb9d8:
Object vc84 = v9a0.toString()
if (this.R == 0) goto L_bc454
L_bba60:
this.R.c(vc84)
L_bbad0:
L_bbb44:
L_bbb54:
x1.x2()
goto L_bc46c
L_bbb70:
L_bbbac:
boolean ve5c = lb8.J(this)
if (bit#0(x10)) goto L_bc46c
if (bit#0(x8)) goto L_bc46c
L_bbc3c:
if (vc84 == 0) goto L_bbc98
L_bbc98:
String vf44 = "alias fastboot='"
L_bbcf0:
Object vfa0 = l80.e(vf44)
if (vf44 == 0) goto L_bbd40
L_bbd40:
L_bbd7c:
Object v1028 = this.getFilesDir()
if (vba0 == 0) goto L_bbdc8
L_bbdc8:
if (v1028 == 0) goto L_bc454
L_bbe08:
Object v10b4 = v1028.getAbsolutePath()
if (vfa0 == 0) goto L_bc454
L_bbe90:
Object v1140 = vfa0.append(v10b4)
if (v1140 == 0) goto L_bbee0
L_bbee0:
if (v10b4 == 0) goto L_bbef8
L_bbef8:
String v11a4 = "/fastboot -s tcp:localhost:5007'"
L_bbf50:
Object v1200 = vfa0.append(v11a4)
if (v1200 == 0) goto L_bbfa0
L_bbfa0:
L_bbfdc:
Object v1288 = vfa0.toString()
if (this.R == 0) goto L_bc454
L_bc064:
this.R.c(v1288)
L_bc0d4:
if (v1288 == 0) goto L_bc130
L_bc130:
String v13dc = "echo "
L_bc188:
Object v1438 = l80.e(v13dc)
if (v13dc == 0) goto L_bc1d8
L_bc1d8:
L_bc214:
if (v11a4 == 0) goto L_bc25c
L_bc25c:
if (v1438 == 0) goto L_bc454
L_bc29c:
Object v154c = v1438.append(this.q)
if (v154c == 0) goto L_bc2ec
L_bc2ec:
L_bc328:
Object v15d8 = v1438.append(v210)
if (v15d8 == 0) goto L_bc378
L_bc378:
L_bc3b4:
Object v1660 = v1438.toString()
if (this.R == 0) goto L_bc454
L_bc43c:
goto L_bbb54
L_bc454:
throw new NullPointerException()
L_bc46c:
return
L_bc4a0:

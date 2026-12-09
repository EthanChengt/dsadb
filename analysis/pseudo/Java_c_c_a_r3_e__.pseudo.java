// Java_c_c_a_r3_e__  1105 insns, 209 blocks, 1 个异常处理块
if (this.i == 0) goto L_4eed8
L_4dedc:
Object v110 = this.i.getFilesDir()
if (v110 == 0) goto L_4eed8
L_4df64:
Object v198 = v110.getParent()
L_4dfe8:
if (this.i == 0) goto L_4eed8
L_4e058:
Object v28c = this.i.getFilesDir()
if (v28c == 0) goto L_4eed8
L_4e0e0:
Object v314 = v28c.getAbsolutePath()
L_4e14c:
Object v378 = new x1
if (v378 == 0) goto L_4eed8
L_4e1b8:
v378.<init>()
String v41c = "chmod 755 "
L_4e240:
Object v478 = v378.append(v41c)
if (v478 == 0) goto L_4e290
L_4e290:
L_4e2cc:
Object v504 = v378.append(v314)
if (v504 == 0) goto L_4e31c
L_4e31c:
if (v41c == 0) goto L_4e334
L_4e334:
String v568 = "/adb 2>/dev/null"
L_4e38c:
Object v5c4 = v378.append(v568)
if (v5c4 == 0) goto L_4e3dc
L_4e3dc:
L_4e418:
Object v64c = v378.toString()
L_4e49c:
this.c(v64c)
if (v64c == 0) goto L_4e4e8
L_4e4e8:
L_4e50c:
Object v738 = new x1
if (v738 == 0) goto L_4eed8
L_4e578:
v738.<init>()
if (v568 == 0) goto L_4e5c0
L_4e5c0:
String v7f4 = "alias adb="
L_4e618:
Object v850 = v738.append(v7f4)
if (v850 == 0) goto L_4e668
L_4e668:
L_4e6a4:
Object v8dc = v738.append(v314)
if (v8dc == 0) goto L_4e6f4
L_4e6f4:
if (v314 == 0) goto L_4e70c
L_4e70c:
String v940 = "/adb"
L_4e764:
Object v99c = v738.append(v940)
if (v99c == 0) goto L_4e7b4
L_4e7b4:
L_4e7f0:
Object va24 = v738.toString()
if (v940 == 0) goto L_4e83c
L_4e83c:
L_4e878:
this.c(va24)
if (va24 == 0) goto L_4e8c4
L_4e8c4:
L_4e8e8:
Object vb14 = new x1
if (vb14 == 0) goto L_4eed8
L_4e954:
vb14.<init>()
String vbcc = "export HOME="
L_4e9f0:
Object vc28 = vb14.append(vbcc)
if (vc28 == 0) goto L_4ea40
L_4ea40:
L_4ea7c:
Object vcb4 = vb14.append(v198)
if (vcb4 == 0) goto L_4eacc
L_4eacc:
L_4eb08:
Object vd3c = vb14.toString()
L_4eb8c:
this.c(vd3c)
if (vd3c == 0) goto L_4ebd8
L_4ebd8:
L_4ebfc:
Object ve28 = new x1
if (ve28 == 0) goto L_4eed8
L_4ec68:
ve28.<init>()
if (vbcc == 0) goto L_4ecb0
L_4ecb0:
String vee4 = "export TMPDIR="
L_4ed08:
Object vf40 = ve28.append(vee4)
if (vf40 == 0) goto L_4ed58
L_4ed58:
L_4ed94:
Object vfcc = ve28.append(v198)
if (vfcc == 0) goto L_4ede4
L_4ede4:
L_4ee20:
Object v1054 = ve28.toString()
if (v198 == 0) goto L_4ee6c
L_4ee6c:
L_4eea8:
this.c(v1054)
goto L_4eef0
L_4eed8:
throw new NullPointerException()
L_4eef0:
return
L_4ef20:

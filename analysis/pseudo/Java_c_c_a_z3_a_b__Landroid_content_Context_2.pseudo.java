// Java_c_c_a_z3_a_b__Landroid_content_Context_2  461 insns, 83 blocks, 1 个异常处理块
if (? == 0) goto L_59248
Object vc8 = ?.getPackageName()
if (vc8 == 0) goto L_59248
L_58cb0:
Object v15c = vc8.substring()
L_58d40:
if (v15c == 0) goto L_59248
L_58db0:
Object v254 = v15c.getBytes(l78.UTF_8)
if (l78.UTF_8 == 0) goto L_58e14
L_58e14:
L_58e38:
Object v2d0 = new x1
String v304 = "AES"
if (v2d0 == 0) goto L_59248
L_58ec0:
v2d0.<init>(v254, v304)
L_58f34:
if (v254 == 0) goto L_58f7c
L_58f7c:
L_58fb8:
L_5900c:
Object v4a4 = new x1
L_59074:
if (this.a == 0) goto L_59248
L_590e4:
int v584 = this.a.getBlockSize()
if (bit#31(x25)) goto L_59294
byte[] v5cc = new byte[v584]
if (v4a4 == 0) goto L_59248
L_591a0:
v4a4.<init>(v5cc)
if (this.a == 0) goto L_59248
L_59214:
this.a.init(this.b, v2d0, v4a4)
goto L_59260
L_59248:
L_59258:
throw new x2()
L_59260:
return
L_59290:
L_59294:
goto L_59258

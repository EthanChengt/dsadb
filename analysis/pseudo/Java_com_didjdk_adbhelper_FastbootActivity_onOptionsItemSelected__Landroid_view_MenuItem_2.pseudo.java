// Java_com_didjdk_adbhelper_FastbootActivity_onOptionsItemSelected__Landroid_view_MenuItem_2  1652 insns, 298 blocks, 1 个异常处理块
if (? == 0) goto L_d5a40
int v104 = ?.getItemId()
if (v104 != 16908288) goto L_d4270
L_d423c:
L_d424c:
x1.x2()
goto L_d5a5c
L_d4270:
String v1c4 = <jstring>
if (v104 == 2131296256) goto L_d4610
if (v104 == 2131296256) goto L_d43c0
if (v104 != 2131296256) goto L_d4b9c
L_d42f8:
boolean v250 = l68.J(this)
L_d4380:
goto L_d5a5c
L_d43c0:
L_d4408:
if (this.N == 0) goto L_d5a40
L_d4494:
this.N.setText(v1c4)
L_d450c:
if (this.R == 0) goto L_d45c8
L_d4598:
this.R.d()
L_d45c8:
goto L_d423c
L_d4610:
L_d4658:
L_d46d4:
if (this.N == 0) goto L_d5a40
L_d4760:
this.N.setText(v1c4)
L_d47d8:
if (v1c4 == 0) goto L_d4834
L_d4834:
String v788 = "echo "
L_d488c:
Object v7e4 = lb8.e(v788)
if (v788 == 0) goto L_d48dc
L_d48dc:
L_d4920:
if (v7e4 == 0) goto L_d5a40
L_d4998:
Object v8f0 = v7e4.append(this.q)
if (v8f0 == 0) goto L_d49e8
L_d49e8:
if (this.q == 0) goto L_d4a00
L_d4a00:
String v954 = "$(whoami)"
L_d4a60:
Object v9b8 = v7e4.append(v954)
if (v9b8 == 0) goto L_d4ab0
L_d4ab0:
L_d4af4:
Object va48 = v7e4.toString()
if (this.R == 0) goto L_d5a40
L_d4b84:
goto L_d424c
L_d4b9c:
goto L_d5a5c
L_d4ba4:
L_d4bdc:
Object vb28 = new x1
if (vb28 == 0) goto L_d5a40
L_d4c50:
vb28.<init>(this)
L_d4cc8:
if (vb28.b == 0) goto L_d5a40
L_d4d40:
vb28.b.setVisibility()
L_d4dbc:
String vd54 = "您还没有解锁高级功能，只能以root权限运行fastboot命令。"
if (vb28.b == 0) goto L_d5a40
L_d4e64:
vb28.b.setText(vd54)
String ve00 = "取消"
L_d4f0c:
vb28.c(ve00)
if (ve00 == 0) goto L_d4f58
L_d4f58:
L_d4f7c:
Object vec8 = new x1
if (vec8 == 0) goto L_d5a40
L_d4ff0:
vec8.<init>(this, vb28)
L_d5068:
if (vd54 == 0) goto L_d50b0
L_d50b0:
if (vb28.f == 0) goto L_d5a40
L_d50f8:
vb28.f.setVisibility()
L_d5174:
if (v1c4 == 0) goto L_d51bc
L_d51bc:
String v1124 = "解锁"
if (vb28.f == 0) goto L_d5a40
L_d5234:
vb28.f.setText(v1124)
L_d52ac:
if (vb28.f == 0) goto L_d5a40
L_d5338:
goto L_d5948
L_d5350:
goto L_d5a5c
L_d5358:
L_d5390:
Object v12dc = new x1
if (v12dc == 0) goto L_d5a40
L_d5404:
v12dc.<init>(this)
L_d547c:
if (v12dc.b == 0) goto L_d5a40
L_d54f4:
v12dc.b.setVisibility()
L_d5570:
if (v1c4 == 0) goto L_d55b8
L_d55b8:
String v1520 = "要使用ROOT权限运行吗？"
if (v12dc.b == 0) goto L_d5a40
L_d5630:
v12dc.b.setText(v1520)
L_d56a8:
Object v160c = this.getString(2131820682)
if (v1520 == 0) goto L_d5718
L_d5718:
L_d573c:
Object v1688 = new x1
if (v1688 == 0) goto L_d5a40
L_d57b0:
v1688.<init>(this, v12dc)
L_d5828:
v12dc.d(v160c, v1688)
L_d58a0:
Object v17f8 = this.getString(2131820544)
if (v160c == 0) goto L_d58f0
L_d58f0:
L_d5934:
L_d5948:
x1.x2()
if (x21 == 0) goto L_d5a40
L_d59b0:
if (x21.a == 0) goto L_d5a40
goto L_d423c
L_d5a40:
throw new NullPointerException()
L_d5a58:
L_d5a5c:
return
L_d5a8c:

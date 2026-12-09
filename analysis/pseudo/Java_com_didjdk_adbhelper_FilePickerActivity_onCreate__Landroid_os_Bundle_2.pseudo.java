// Java_com_didjdk_adbhelper_FilePickerActivity_onCreate__Landroid_os_Bundle_2  1484 insns, 279 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l68)
L_e0e9c:
this.setContentView(2131492864)
L_e0f14:
Object v1ec = this.getIntent()
if (? == 0) goto L_e0f60
L_e0f60:
String v238 = "picker_mode"
if (v1ec == 0) goto L_e23b8
L_e0fbc:
int v29c = v1ec.getIntExtra(v238)
L_e1034:
this.q = v29c
L_e10a0:
Object v37c = l90.a(this)
if (v238 == 0) goto L_e1104
L_e1104:
String v3dc = "last_used_directory"
L_e115c:
Object v438 = l98.e(v3dc)
if (v3dc == 0) goto L_e11ac
L_e11ac:
L_e11e8:
if (v438 == 0) goto L_e23b8
L_e1258:
Object v534 = v438.append(this.q)
if (v534 == 0) goto L_e12a8
L_e12a8:
L_e12e4:
Object v5bc = v438.toString()
L_e1368:
Object v640 = la8.getExternalStorageDirectory()
if (v640 == 0) goto L_e23b8
L_e13dc:
Object v6b4 = v640.getAbsolutePath()
if (v37c == 0) goto L_e23b8
L_e1464:
Object v740 = v37c.getString(v5bc, v6b4)
L_e14ec:
this.w = v740
L_e1558:
Object v83c = this.findViewById(2131296256)
if (v740 == 0) goto L_e15b0
L_e15b0:
L_e15d4:
v83c = (androidx.appcompat.widget.Toolbar) v83c
L_e1640:
this.w(v83c)
L_e16b0:
Object v988 = this.r()
if (v83c == 0) goto L_e16fc
L_e16fc:
if (v988 == 0) goto L_e23b8
L_e173c:
v988.m()
L_e17b0:
Object va90 = this.findViewById(2131296307)
L_e1824:
va90 = (android.widget.TextView) va90
if (va90 == 0) goto L_e23b8
L_e1894:
va90.setOnClickListener(this)
L_e1904:
if (this.q > 4) goto L_e1aec
L_e1998:
L_e1a08:
if (? != 0) goto L_e21d0
goto L_e23b8
L_e1a98:
if (? != 0) goto L_e21d0
goto L_e23b8
L_e1aec:
L_e1af0:
L_e1b2c:
Object ve0c = this.findViewById(2131296306)
L_e1ba0:
ve0c = (android.widget.TextView) ve0c
L_e1c0c:
this.s = ve0c
L_e1c78:
Object vf58 = this.findViewById(2131296313)
if (ve0c == 0) goto L_e1ccc
L_e1ccc:
L_e1cf0:
vf58 = (android.widget.TextView) vf58
if (vf58 == 0) goto L_e23b8
L_e1d60:
vf58.setOnClickListener(this)
L_e1dd0:
if (ld8.SDK_INT < 23) goto L_e2404
String v10f4 = "android.permission.READ_EXTERNAL_STORAGE"
if (v6b4 == 0) goto L_e1e50
L_e1e50:
String v1128 = "android.permission.WRITE_EXTERNAL_STORAGE"
if (le0 != 0) goto L_e1e90
L_e1e90:
NewObjectArray(2, le0)
Object[] v118c = new Object[]{}
if (v10f4 == 0) goto L_e1efc
L_e1efc:
GetObjectArrayElement(env, 0)
L_e1f70:
int v124c = le8.a(this, env)
if (v124c == 0) goto L_e2404
GetObjectArrayElement(env, 1)
L_e1ff8:
L_e2034:
int v1310 = le8.a(this, env)
if (v1310 == 0) goto L_e2404
L_e20ac:
goto L_e2454
L_e210c:
L_e2180:
if (? == 0) goto L_e23b8
L_e21d0:
L_e220c:
L_e2210:
goto L_e1af0
L_e2280:
L_e22f4:
if (? == 0) goto L_e2354
L_e2354:
if (? == 0) goto L_e23b8
L_e23b0:
goto L_e2210
L_e23b8:
throw new NullPointerException()
L_e23d0:
return
L_e2400:
L_e2404:
L_e2440:
L_e2454:
goto L_e23d0

// Java_com_didjdk_adbhelper_FilePickerActivity_onCreate__Landroid_os_Bundle_2  1484 insns, 279 blocks, 1 个异常处理块
// [cov] e0d3c..e0df0 insns=46 stmt=0
// [cov] e0df4..e0e1c insns=11 stmt=0
// [cov] e0e20..e0e20 insns=1 stmt=0
// [cov] e0e24..e0e5c insns=15 stmt=1
CallNonvirtualVoidMethodA(this, l68)
// [cov] e0e60..e0e64 insns=2 stmt=0
// [cov] e0e68..e0e90 insns=11 stmt=0
// [cov] e0e94..e0e94 insns=1 stmt=0
// [cov] e0e98..e0e98 insns=1 stmt=0
// [cov] e0e9c..e0ed4 insns=15 stmt=1
L_e0e9c:
this.setContentView(2131492897)
// [cov] e0ed8..e0edc insns=2 stmt=0
// [cov] e0ee0..e0f08 insns=11 stmt=0
// [cov] e0f0c..e0f0c insns=1 stmt=0
// [cov] e0f10..e0f10 insns=1 stmt=0
// [cov] e0f14..e0f44 insns=13 stmt=1
L_e0f14:
Object v1ec = this.getIntent()
// [cov] e0f48..e0f48 insns=1 stmt=1
if (? == 0) goto L_e0f60
// [cov] e0f4c..e0f5c insns=5 stmt=0
// [cov] e0f60..e0f7c insns=8 stmt=2
L_e0f60:
String v238 = "picker_mode"
if (v1ec == 0) goto L_e23b8
// [cov] e0f80..e0f84 insns=2 stmt=0
// [cov] e0f88..e0fb0 insns=11 stmt=0
// [cov] e0fb4..e0fb4 insns=1 stmt=0
// [cov] e0fb8..e0fb8 insns=1 stmt=0
// [cov] e0fbc..e0ff4 insns=15 stmt=1
L_e0fbc:
int v29c = v1ec.getIntExtra(v238)
// [cov] e0ff8..e0ffc insns=2 stmt=0
// [cov] e1000..e1028 insns=11 stmt=0
// [cov] e102c..e102c insns=1 stmt=0
// [cov] e1030..e1030 insns=1 stmt=0
// [cov] e1034..e1060 insns=12 stmt=1
L_e1034:
this.q = v29c
// [cov] e1064..e1068 insns=2 stmt=0
// [cov] e106c..e1094 insns=11 stmt=0
// [cov] e1098..e1098 insns=1 stmt=0
// [cov] e109c..e109c insns=1 stmt=0
// [cov] e10a0..e10d4 insns=14 stmt=1
L_e10a0:
Object v37c = l90.a(this)
// [cov] e10d8..e10ec insns=6 stmt=1
if (v238 == 0) goto L_e1104
// [cov] e10f0..e1100 insns=5 stmt=0
// [cov] e1104..e1124 insns=9 stmt=1
L_e1104:
String v3dc = "last_used_directory"
// [cov] e1128..e1150 insns=11 stmt=0
// [cov] e1154..e1154 insns=1 stmt=0
// [cov] e1158..e1158 insns=1 stmt=0
// [cov] e115c..e1190 insns=14 stmt=1
L_e115c:
Object v438 = l98.e(v3dc)
// [cov] e1194..e1194 insns=1 stmt=1
if (v3dc == 0) goto L_e11ac
// [cov] e1198..e11a8 insns=5 stmt=0
// [cov] e11ac..e11b0 insns=2 stmt=0
L_e11ac:
// [cov] e11b4..e11dc insns=11 stmt=0
// [cov] e11e0..e11e0 insns=1 stmt=0
// [cov] e11e4..e11e4 insns=1 stmt=0
// [cov] e11e8..e1214 insns=12 stmt=0
L_e11e8:
// [cov] e1218..e1218 insns=1 stmt=1
if (v438 == 0) goto L_e23b8
// [cov] e121c..e1220 insns=2 stmt=0
// [cov] e1224..e124c insns=11 stmt=0
// [cov] e1250..e1250 insns=1 stmt=0
// [cov] e1254..e1254 insns=1 stmt=0
// [cov] e1258..e128c insns=14 stmt=1
L_e1258:
Object v534 = v438.append(this.q)
// [cov] e1290..e1290 insns=1 stmt=1
if (v534 == 0) goto L_e12a8
// [cov] e1294..e12a4 insns=5 stmt=0
// [cov] e12a8..e12ac insns=2 stmt=0
L_e12a8:
// [cov] e12b0..e12d8 insns=11 stmt=0
// [cov] e12dc..e12dc insns=1 stmt=0
// [cov] e12e0..e12e0 insns=1 stmt=0
// [cov] e12e4..e1314 insns=13 stmt=1
L_e12e4:
Object v5bc = v438.toString()
// [cov] e1318..e1330 insns=7 stmt=0
// [cov] e1334..e135c insns=11 stmt=0
// [cov] e1360..e1360 insns=1 stmt=0
// [cov] e1364..e1364 insns=1 stmt=0
// [cov] e1368..e1398 insns=13 stmt=1
L_e1368:
Object v640 = la8.getExternalStorageDirectory()
// [cov] e139c..e139c insns=1 stmt=1
if (v640 == 0) goto L_e23b8
// [cov] e13a0..e13a4 insns=2 stmt=0
// [cov] e13a8..e13d0 insns=11 stmt=0
// [cov] e13d4..e13d4 insns=1 stmt=0
// [cov] e13d8..e13d8 insns=1 stmt=0
// [cov] e13dc..e140c insns=13 stmt=1
L_e13dc:
Object v6b4 = v640.getAbsolutePath()
// [cov] e1410..e1424 insns=6 stmt=1
if (v37c == 0) goto L_e23b8
// [cov] e1428..e142c insns=2 stmt=0
// [cov] e1430..e1458 insns=11 stmt=0
// [cov] e145c..e145c insns=1 stmt=0
// [cov] e1460..e1460 insns=1 stmt=0
// [cov] e1464..e1498 insns=14 stmt=1
L_e1464:
Object v740 = v37c.getString(v5bc, v6b4)
// [cov] e149c..e14b4 insns=7 stmt=0
// [cov] e14b8..e14e0 insns=11 stmt=0
// [cov] e14e4..e14e4 insns=1 stmt=0
// [cov] e14e8..e14e8 insns=1 stmt=0
// [cov] e14ec..e1518 insns=12 stmt=1
L_e14ec:
this.w = v740
// [cov] e151c..e1520 insns=2 stmt=0
// [cov] e1524..e154c insns=11 stmt=0
// [cov] e1550..e1550 insns=1 stmt=0
// [cov] e1554..e1554 insns=1 stmt=0
// [cov] e1558..e1594 insns=16 stmt=1
L_e1558:
Object v83c = this.findViewById(2131296850)
// [cov] e1598..e1598 insns=1 stmt=1
if (v740 == 0) goto L_e15b0
// [cov] e159c..e15ac insns=5 stmt=0
// [cov] e15b0..e15b4 insns=2 stmt=0
L_e15b0:
// [cov] e15b8..e15c8 insns=5 stmt=0
// [cov] e15cc..e15cc insns=1 stmt=0
// [cov] e15d0..e15d0 insns=1 stmt=0
// [cov] e15d4..e15e4 insns=5 stmt=1
L_e15d4:
v83c = (androidx.appcompat.widget.Toolbar) v83c
// [cov] e15e8..e15e8 insns=1 stmt=0
// [cov] e15ec..e1600 insns=6 stmt=0
// [cov] e1604..e1608 insns=2 stmt=0
// [cov] e160c..e1634 insns=11 stmt=0
// [cov] e1638..e1638 insns=1 stmt=0
// [cov] e163c..e163c insns=1 stmt=0
// [cov] e1640..e1670 insns=13 stmt=1
L_e1640:
this.w(v83c)
// [cov] e1674..e1678 insns=2 stmt=0
// [cov] e167c..e16a4 insns=11 stmt=0
// [cov] e16a8..e16a8 insns=1 stmt=0
// [cov] e16ac..e16ac insns=1 stmt=0
// [cov] e16b0..e16e0 insns=13 stmt=1
L_e16b0:
Object v988 = this.r()
// [cov] e16e4..e16e4 insns=1 stmt=1
if (v83c == 0) goto L_e16fc
// [cov] e16e8..e16f8 insns=5 stmt=0
// [cov] e16fc..e16fc insns=1 stmt=1
L_e16fc:
if (v988 == 0) goto L_e23b8
// [cov] e1700..e1704 insns=2 stmt=0
// [cov] e1708..e1730 insns=11 stmt=0
// [cov] e1734..e1734 insns=1 stmt=0
// [cov] e1738..e1738 insns=1 stmt=0
// [cov] e173c..e1770 insns=14 stmt=1
L_e173c:
v988.m()
// [cov] e1774..e1778 insns=2 stmt=0
// [cov] e177c..e17a4 insns=11 stmt=0
// [cov] e17a8..e17a8 insns=1 stmt=0
// [cov] e17ac..e17ac insns=1 stmt=0
// [cov] e17b0..e17e8 insns=15 stmt=1
L_e17b0:
Object va90 = this.findViewById(2131296901)
// [cov] e17ec..e1804 insns=7 stmt=0
// [cov] e1808..e1818 insns=5 stmt=0
// [cov] e181c..e181c insns=1 stmt=0
// [cov] e1820..e1820 insns=1 stmt=0
// [cov] e1824..e1834 insns=5 stmt=1
L_e1824:
va90 = (android.widget.TextView) va90
// [cov] e1838..e1838 insns=1 stmt=0
// [cov] e183c..e1850 insns=6 stmt=0
// [cov] e1854..e1854 insns=1 stmt=1
if (va90 == 0) goto L_e23b8
// [cov] e1858..e185c insns=2 stmt=0
// [cov] e1860..e1888 insns=11 stmt=0
// [cov] e188c..e188c insns=1 stmt=0
// [cov] e1890..e1890 insns=1 stmt=0
// [cov] e1894..e18c4 insns=13 stmt=1
L_e1894:
va90.setOnClickListener(this)
// [cov] e18c8..e18cc insns=2 stmt=0
// [cov] e18d0..e18f8 insns=11 stmt=0
// [cov] e18fc..e18fc insns=1 stmt=0
// [cov] e1900..e1900 insns=1 stmt=0
// [cov] e1904..e1930 insns=12 stmt=0
L_e1904:
// [cov] e1934..e1938 insns=2 stmt=1
if (this.q > 4) goto L_e1aec
// [cov] e193c..e1958 insns=8 stmt=0
// [cov] e195c..e1960 insns=2 stmt=0
L_e195c:
// [cov] e1964..e198c insns=11 stmt=0
// [cov] e1990..e1990 insns=1 stmt=0
// [cov] e1994..e1994 insns=1 stmt=0
// [cov] e1998..e19c8 insns=13 stmt=1
L_e1998:
va90.setText(2131820763)
// [cov] e19cc..e19d0 insns=2 stmt=0
// [cov] e19d4..e19fc insns=11 stmt=0
// [cov] e1a00..e1a00 insns=1 stmt=0
// [cov] e1a04..e1a04 insns=1 stmt=0
// [cov] e1a08..e1a38 insns=13 stmt=1
L_e1a08:
Object vce0 = this.r()
// [cov] e1a3c..e1a54 insns=7 stmt=1
if (vce0 != 0) goto L_e21d0
// [cov] e1a58..e1a58 insns=1 stmt=1
goto L_e23b8
// [cov] e1a5c..e1a60 insns=2 stmt=0
L_e1a5c:
// [cov] e1a64..e1a8c insns=11 stmt=0
// [cov] e1a90..e1a90 insns=1 stmt=0
// [cov] e1a94..e1a94 insns=1 stmt=0
// [cov] e1a98..e1ac8 insns=13 stmt=1
L_e1a98:
Object vd70 = this.r()
// [cov] e1acc..e1ae4 insns=7 stmt=1
if (vd70 != 0) goto L_e21d0
// [cov] e1ae8..e1ae8 insns=1 stmt=1
goto L_e23b8
// [cov] e1aec..e1aec insns=1 stmt=0
L_e1aec:
// [cov] e1af0..e1af4 insns=2 stmt=0
L_e1af0:
// [cov] e1af8..e1b20 insns=11 stmt=0
// [cov] e1b24..e1b24 insns=1 stmt=0
// [cov] e1b28..e1b28 insns=1 stmt=0
// [cov] e1b2c..e1b64 insns=15 stmt=1
L_e1b2c:
Object ve0c = this.findViewById(2131296900)
// [cov] e1b68..e1b80 insns=7 stmt=0
// [cov] e1b84..e1b94 insns=5 stmt=0
// [cov] e1b98..e1b98 insns=1 stmt=0
// [cov] e1b9c..e1b9c insns=1 stmt=0
// [cov] e1ba0..e1bb0 insns=5 stmt=1
L_e1ba0:
ve0c = (android.widget.TextView) ve0c
// [cov] e1bb4..e1bb4 insns=1 stmt=0
// [cov] e1bb8..e1bcc insns=6 stmt=0
// [cov] e1bd0..e1bd4 insns=2 stmt=0
// [cov] e1bd8..e1c00 insns=11 stmt=0
// [cov] e1c04..e1c04 insns=1 stmt=0
// [cov] e1c08..e1c08 insns=1 stmt=0
// [cov] e1c0c..e1c38 insns=12 stmt=1
L_e1c0c:
this.s = ve0c
// [cov] e1c3c..e1c40 insns=2 stmt=0
// [cov] e1c44..e1c6c insns=11 stmt=0
// [cov] e1c70..e1c70 insns=1 stmt=0
// [cov] e1c74..e1c74 insns=1 stmt=0
// [cov] e1c78..e1cb0 insns=15 stmt=1
L_e1c78:
Object vf58 = this.findViewById(2131296907)
// [cov] e1cb4..e1cb4 insns=1 stmt=1
if (ve0c == 0) goto L_e1ccc
// [cov] e1cb8..e1cc8 insns=5 stmt=0
// [cov] e1ccc..e1cd0 insns=2 stmt=0
L_e1ccc:
// [cov] e1cd4..e1ce4 insns=5 stmt=0
// [cov] e1ce8..e1ce8 insns=1 stmt=0
// [cov] e1cec..e1cec insns=1 stmt=0
// [cov] e1cf0..e1d00 insns=5 stmt=1
L_e1cf0:
vf58 = (android.widget.TextView) vf58
// [cov] e1d04..e1d04 insns=1 stmt=0
// [cov] e1d08..e1d1c insns=6 stmt=0
// [cov] e1d20..e1d20 insns=1 stmt=1
if (vf58 == 0) goto L_e23b8
// [cov] e1d24..e1d28 insns=2 stmt=0
// [cov] e1d2c..e1d54 insns=11 stmt=0
// [cov] e1d58..e1d58 insns=1 stmt=0
// [cov] e1d5c..e1d5c insns=1 stmt=0
// [cov] e1d60..e1d90 insns=13 stmt=1
L_e1d60:
vf58.setOnClickListener(this)
// [cov] e1d94..e1d98 insns=2 stmt=0
// [cov] e1d9c..e1dc4 insns=11 stmt=0
// [cov] e1dc8..e1dc8 insns=1 stmt=0
// [cov] e1dcc..e1dcc insns=1 stmt=0
// [cov] e1dd0..e1dfc insns=12 stmt=0
L_e1dd0:
// [cov] e1e00..e1e04 insns=2 stmt=1
if (ld8.SDK_INT < 23) goto L_e2404
// [cov] e1e08..e1e38 insns=13 stmt=2
String v10f4 = "android.permission.READ_EXTERNAL_STORAGE"
if (x21 == 0) goto L_e1e50
// [cov] e1e3c..e1e4c insns=5 stmt=0
// [cov] e1e50..e1e70 insns=9 stmt=1
L_e1e50:
String v1128 = "android.permission.WRITE_EXTERNAL_STORAGE"
// [cov] e1e74..e1e84 insns=5 stmt=0
// [cov] e1e88..e1e88 insns=1 stmt=0
// [cov] e1e8c..e1e8c insns=1 stmt=0
// [cov] e1e90..e1ec8 insns=15 stmt=2
L_e1e90:
NewObjectArray(2, java.lang.String)
Object[] v118c = new Object[]{}
// [cov] e1ecc..e1ee0 insns=6 stmt=0
// [cov] e1ee4..e1ee4 insns=1 stmt=1
if (v10f4 == 0) goto L_e1efc
// [cov] e1ee8..e1ef8 insns=5 stmt=0
// [cov] e1efc..e1efc insns=1 stmt=0
L_e1efc:
// [cov] e1f00..e1f30 insns=13 stmt=1
GetObjectArrayElement(env, 0)
// [cov] e1f34..e1f38 insns=2 stmt=0
// [cov] e1f3c..e1f64 insns=11 stmt=0
// [cov] e1f68..e1f68 insns=1 stmt=0
// [cov] e1f6c..e1f6c insns=1 stmt=0
// [cov] e1f70..e1fa4 insns=14 stmt=1
L_e1f70:
int v124c = le8.a(this, env)
// [cov] e1fa8..e1fa8 insns=1 stmt=1
if (v124c == 0) goto L_e2404
// [cov] e1fac..e1fdc insns=13 stmt=1
GetObjectArrayElement(env, 1)
// [cov] e1fe0..e1fe0 insns=1 stmt=0
// [cov] e1fe4..e1ff4 insns=5 stmt=0
// [cov] e1ff8..e1ffc insns=2 stmt=0
L_e1ff8:
// [cov] e2000..e2028 insns=11 stmt=0
// [cov] e202c..e202c insns=1 stmt=0
// [cov] e2030..e2030 insns=1 stmt=0
// [cov] e2034..e2068 insns=14 stmt=1
L_e2034:
int v1310 = le8.a(this, env)
// [cov] e206c..e206c insns=1 stmt=1
if (v1310 == 0) goto L_e2404
// [cov] e2070..e2074 insns=2 stmt=0
// [cov] e2078..e20a0 insns=11 stmt=0
// [cov] e20a4..e20a4 insns=1 stmt=0
// [cov] e20a8..e20a8 insns=1 stmt=0
// [cov] e20ac..e20cc insns=9 stmt=1
L_e20ac:
goto L_e2454
// [cov] e20d0..e20d4 insns=2 stmt=0
L_e20d0:
// [cov] e20d8..e2100 insns=11 stmt=0
// [cov] e2104..e2104 insns=1 stmt=0
// [cov] e2108..e2108 insns=1 stmt=0
// [cov] e210c..e2140 insns=14 stmt=1
L_e210c:
va90.setVisibility(8)
// [cov] e2144..e2148 insns=2 stmt=0
// [cov] e214c..e2174 insns=11 stmt=0
// [cov] e2178..e2178 insns=1 stmt=0
// [cov] e217c..e217c insns=1 stmt=0
// [cov] e2180..e21b0 insns=13 stmt=1
L_e2180:
Object v1458 = this.r()
// [cov] e21b4..e21cc insns=7 stmt=1
if (v1458 == 0) goto L_e23b8
// [cov] e21d0..e21d4 insns=2 stmt=0
L_e21d0:
// [cov] e21d8..e2200 insns=11 stmt=0
// [cov] e2204..e2204 insns=1 stmt=0
// [cov] e2208..e2208 insns=1 stmt=0
// [cov] e220c..e220c insns=1 stmt=0
L_e220c:
// [cov] e2210..e223c insns=12 stmt=1
L_e2210:
x23.x2()
// [cov] e2240..e2240 insns=1 stmt=1
goto L_e1af0
// [cov] e2244..e2248 insns=2 stmt=0
L_e2244:
// [cov] e224c..e2274 insns=11 stmt=0
// [cov] e2278..e2278 insns=1 stmt=0
// [cov] e227c..e227c insns=1 stmt=0
// [cov] e2280..e22b4 insns=14 stmt=1
L_e2280:
va90.setVisibility(8)
// [cov] e22b8..e22bc insns=2 stmt=0
// [cov] e22c0..e22e8 insns=11 stmt=0
// [cov] e22ec..e22ec insns=1 stmt=0
// [cov] e22f0..e22f0 insns=1 stmt=0
// [cov] e22f4..e2324 insns=13 stmt=1
L_e22f4:
Object v15cc = this.r()
// [cov] e2328..e233c insns=6 stmt=1
if (v6b4 == 0) goto L_e2354
// [cov] e2340..e2350 insns=5 stmt=0
// [cov] e2354..e2370 insns=8 stmt=2
L_e2354:
String v162c = "请选择文件"
if (v15cc == 0) goto L_e23b8
// [cov] e2374..e2378 insns=2 stmt=0
// [cov] e237c..e23a4 insns=11 stmt=0
// [cov] e23a8..e23a8 insns=1 stmt=0
// [cov] e23ac..e23ac insns=1 stmt=0
// [cov] e23b0..e23b4 insns=2 stmt=1
L_e23b0:
goto L_e2210
// [cov] e23b8..e23cc insns=6 stmt=1
L_e23b8:
throw new NullPointerException()
// [cov] e23d0..e23e0 insns=5 stmt=0
L_e23d0:
// [cov] e23e4..e23fc insns=7 stmt=1
return
// [cov] e2400..e2400 insns=1 stmt=0
L_e2400:
// [cov] e2404..e2408 insns=2 stmt=0
L_e2404:
// [cov] e240c..e2434 insns=11 stmt=0
// [cov] e2438..e2438 insns=1 stmt=0
// [cov] e243c..e243c insns=1 stmt=0
// [cov] e2440..e2450 insns=5 stmt=0
L_e2440:
// [cov] e2454..e2468 insns=6 stmt=2
L_e2454:
x1.x2()
goto L_e23d0

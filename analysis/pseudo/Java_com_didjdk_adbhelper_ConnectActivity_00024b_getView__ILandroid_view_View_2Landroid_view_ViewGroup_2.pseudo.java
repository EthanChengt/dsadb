// Java_com_didjdk_adbhelper_ConnectActivity_00024b_getView__ILandroid_view_View_2Landroid_view_ViewGroup_2  779 insns, 154 blocks, 2 个异常处理块
Object vf8 = this.getItem(?)
L_6c0ec:
goto L_6cba8
L_6c0f4:
L_6c118:
vf8 = (c.c.a.w3.a) vf8
L_6c184:
Object v1c4 = this.getContext()
if (? == 0) goto L_6c1d0
L_6c1d0:
L_6c20c:
Object v250 = l88.from(v1c4)
if (v1c4 == 0) goto L_6c25c
L_6c25c:
L_6c298:
if (v250 == 0) goto L_6cbe0
L_6c308:
Object v358 = v250.inflate(this.b, ?)
if (v358 == 0) goto L_6cb90
L_6c3a0:
Object v3ec = v358.findViewById(2131296256)
if (? == 0) goto L_6c3f8
L_6c3f8:
L_6c41c:
v3ec = (android.widget.ImageView) v3ec
if (vf8 == 0) goto L_6cbe0
L_6c48c:
L_6c4f8:
if (this.c == 0) goto L_6cbe0
L_6c568:
if (vf8.a == 0) goto L_6cbe0
L_6c5ec:
boolean v630 = vf8.a.equals(this.c.r)
if (v3ec == 0) goto L_6cbe0
L_6c66c:
v3ec.setImageResource(2131230720)
L_6c6a8:
L_6c6e4:
Object v72c = v358.findViewById(2131296616)
if (v3ec == 0) goto L_6c738
L_6c738:
L_6c75c:
v72c = (android.widget.TextView) v72c
L_6c7c8:
Object v810 = v358.findViewById(2131296615)
if (this.c.r == 0) goto L_6c81c
L_6c81c:
L_6c840:
v810 = (android.widget.TextView) v810
L_6c8ac:
if (v72c == 0) goto L_6cbe0
L_6c930:
v72c.setText(vf8.c)
L_6c9a0:
if (vf8.c == 0) goto L_6c9e8
L_6c9e8:
if (this.c == 0) goto L_6cbe0
L_6ca28:
L_6caa8:
boolean vaec = vf8.a.equals(this.c.r)
String vb3c = "USB"
L_6cb18:
if (v810 == 0) goto L_6cbe0
L_6cb58:
v810.setText(x22)
goto L_6cba8
L_6cb90:
throw new NullPointerException()
L_6cba8:
return
L_6cbe0:
throw new NullPointerException()
goto L_6c0ec
L_6cbfc:

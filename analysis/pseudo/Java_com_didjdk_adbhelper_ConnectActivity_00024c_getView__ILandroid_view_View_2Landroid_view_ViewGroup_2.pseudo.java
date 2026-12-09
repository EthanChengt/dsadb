// Java_com_didjdk_adbhelper_ConnectActivity_00024c_getView__ILandroid_view_View_2Landroid_view_ViewGroup_2  473 insns, 94 blocks, 1 个异常处理块
Object vec = this.getItem(?)
L_6f148:
vec = (java.lang.String) vec
L_6f1b4:
Object v1b0 = this.getContext()
if (? == 0) goto L_6f200
L_6f200:
L_6f23c:
Object v23c = l78.from(v1b0)
if (v1b0 == 0) goto L_6f28c
L_6f28c:
L_6f2c8:
if (v23c == 0) goto L_6f70c
L_6f338:
Object v344 = v23c.inflate(this.b, ?)
if (v344 == 0) goto L_6f75c
L_6f3d0:
Object v3dc = v344.findViewById(2131296600)
if (? == 0) goto L_6f42c
L_6f42c:
L_6f450:
v3dc = (android.widget.TextView) v3dc
if (v3dc == 0) goto L_6f70c
L_6f4c0:
v3dc.setText(vec)
L_6f530:
Object v530 = v344.findViewById(2131296256)
L_6f5a0:
v530 = (android.widget.ImageView) v530
L_6f5f4:
Object v5e8 = new x1
if (v5e8 == 0) goto L_6f70c
L_6f660:
v5e8.<init>(this, vec)
if (v530 == 0) goto L_6f70c
L_6f6d4:
v530.setOnClickListener(v5e8)
goto L_6f728
L_6f70c:
throw new NullPointerException()
L_6f724:
L_6f728:
return
L_6f75c:
throw new NullPointerException()
goto L_6f728
L_6f778:

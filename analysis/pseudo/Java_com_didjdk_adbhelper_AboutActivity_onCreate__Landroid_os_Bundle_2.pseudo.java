// Java_com_didjdk_adbhelper_AboutActivity_onCreate__Landroid_os_Bundle_2  500 insns, 92 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l48)
L_64dc0:
this.setContentView(2131492864)
L_64e38:
Object v1b0 = this.r()
if (? == 0) goto L_64e84
L_64e84:
if (v1b0 == 0) goto L_64efc
L_64ec4:
v1b0.m()
L_64efc:
L_64f38:
Object v2c0 = this.findViewById(2131296258)
if (v1b0 == 0) goto L_64f94
L_64f94:
L_64fb8:
v2c0 = (android.widget.TextView) v2c0
String v360 = "1.2.9"
if (v2c0 == 0) goto L_65424
L_65044:
v2c0.setText(v360)
L_650b4:
Object v434 = this.findViewById(2131296257)
if (v360 == 0) goto L_6511c
L_6511c:
L_65140:
Object v4b0 = new x1
if (v4b0 == 0) goto L_65424
L_651ac:
v4b0.<init>(this)
if (v434 == 0) goto L_65424
L_65220:
v434.setOnClickListener(v4b0)
L_65290:
Object v60c = this.findViewById(2131296256)
L_65314:
Object v684 = new x1
if (v684 == 0) goto L_65424
L_65380:
v684.<init>(this)
if (v60c == 0) goto L_65424
L_653f4:
v60c.setOnClickListener(v684)
goto L_6543c
L_65424:
throw new NullPointerException()
L_6543c:
return
L_65468:

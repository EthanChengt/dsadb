// Java_com_didjdk_adbhelper_FastbootActivity_onActivityResult__IILandroid_content_Intent_2  179 insns, 30 blocks, 1 个异常处理块
if (? != 4) goto L_c13ec
String v8c = "selectedFile_return"
if (? == 0) goto L_c1460
Object ve4 = ?.getStringExtra(v8c)
if (v8c == 0) goto L_c12fc
L_c12fc:
L_c133c:
if (this.E == 0) goto L_c1460
L_c13ac:
this.E.setText(ve4)
goto L_c13f0
L_c13ec:
L_c13f0:
L_c1424:
CallNonvirtualVoidMethodA(this, l80)
goto L_c1478
L_c1460:
throw new NullPointerException()
L_c1478:
return
L_c14a8:

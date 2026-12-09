// Java_com_didjdk_adbhelper_MainActivity_onSaveInstanceState__Landroid_os_Bundle_2  347 insns, 57 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l50)
L_1050e4:
String v15c = "FragmentIndex"
if (? == 0) goto L_1054f0
L_105170:
?.putInt(v15c, this.z)
L_1051e4:
if (v15c == 0) goto L_10522c
L_10522c:
String v274 = "deviceFromUSB"
L_105284:
?.putBoolean(v274)
L_1052f8:
if (v274 == 0) goto L_105340
L_105340:
String v388 = "ADB"
L_105398:
?.putString(v388, this.u)
L_105408:
if (this.u == 0) goto L_105450
L_105450:
if (v388 == 0) goto L_105468
L_105468:
String v4b0 = "API_LEVEL"
L_1054c0:
?.putString(v4b0, this.y)
goto L_105508
L_1054f0:
throw new NullPointerException()
L_105508:
return
L_105534:

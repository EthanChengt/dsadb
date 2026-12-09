// Java_com_didjdk_adbhelper_MainActivity_onSaveInstanceState__Landroid_os_Bundle_2  347 insns, 57 blocks, 1 个异常处理块
// [cov] 104fcc..105038 insns=28 stmt=0
// [cov] 10503c..105064 insns=11 stmt=0
// [cov] 105068..105068 insns=1 stmt=0
// [cov] 10506c..1050a4 insns=15 stmt=1
CallNonvirtualVoidMethodA(this, l50)
// [cov] 1050a8..1050ac insns=2 stmt=0
// [cov] 1050b0..1050d8 insns=11 stmt=0
// [cov] 1050dc..1050dc insns=1 stmt=0
// [cov] 1050e0..1050e0 insns=1 stmt=0
// [cov] 1050e4..105110 insns=12 stmt=0
L_1050e4:
// [cov] 105114..105130 insns=8 stmt=2
String v15c = "FragmentIndex"
if (? == 0) goto L_1054f0
// [cov] 105134..105138 insns=2 stmt=0
// [cov] 10513c..105164 insns=11 stmt=0
// [cov] 105168..105168 insns=1 stmt=0
// [cov] 10516c..10516c insns=1 stmt=0
// [cov] 105170..1051a4 insns=14 stmt=1
L_105170:
?.putInt(v15c, this.z)
// [cov] 1051a8..1051ac insns=2 stmt=0
// [cov] 1051b0..1051d8 insns=11 stmt=0
// [cov] 1051dc..1051dc insns=1 stmt=0
// [cov] 1051e0..1051e0 insns=1 stmt=0
// [cov] 1051e4..105210 insns=12 stmt=0
L_1051e4:
// [cov] 105214..105214 insns=1 stmt=1
if (v15c == 0) goto L_10522c
// [cov] 105218..105228 insns=5 stmt=0
// [cov] 10522c..10524c insns=9 stmt=1
L_10522c:
String v274 = "deviceFromUSB"
// [cov] 105250..105278 insns=11 stmt=0
// [cov] 10527c..10527c insns=1 stmt=0
// [cov] 105280..105280 insns=1 stmt=0
// [cov] 105284..1052b8 insns=14 stmt=1
L_105284:
?.putBoolean(v274)
// [cov] 1052bc..1052c0 insns=2 stmt=0
// [cov] 1052c4..1052ec insns=11 stmt=0
// [cov] 1052f0..1052f0 insns=1 stmt=0
// [cov] 1052f4..1052f4 insns=1 stmt=0
// [cov] 1052f8..105324 insns=12 stmt=0
L_1052f8:
// [cov] 105328..105328 insns=1 stmt=1
if (v274 == 0) goto L_105340
// [cov] 10532c..10533c insns=5 stmt=0
// [cov] 105340..105360 insns=9 stmt=1
L_105340:
String v388 = "ADB"
// [cov] 105364..10538c insns=11 stmt=0
// [cov] 105390..105390 insns=1 stmt=0
// [cov] 105394..105394 insns=1 stmt=0
// [cov] 105398..1053c8 insns=13 stmt=1
L_105398:
?.putString(v388, this.u)
// [cov] 1053cc..1053d0 insns=2 stmt=0
// [cov] 1053d4..1053fc insns=11 stmt=0
// [cov] 105400..105400 insns=1 stmt=0
// [cov] 105404..105404 insns=1 stmt=0
// [cov] 105408..105434 insns=12 stmt=0
L_105408:
// [cov] 105438..105438 insns=1 stmt=1
if (this.u == 0) goto L_105450
// [cov] 10543c..10544c insns=5 stmt=0
// [cov] 105450..105450 insns=1 stmt=1
L_105450:
if (v388 == 0) goto L_105468
// [cov] 105454..105464 insns=5 stmt=0
// [cov] 105468..105488 insns=9 stmt=1
L_105468:
String v4b0 = "API_LEVEL"
// [cov] 10548c..1054b4 insns=11 stmt=0
// [cov] 1054b8..1054b8 insns=1 stmt=0
// [cov] 1054bc..1054bc insns=1 stmt=0
// [cov] 1054c0..1054ec insns=12 stmt=2
L_1054c0:
?.putString(v4b0, this.y)
goto L_105508
// [cov] 1054f0..105504 insns=6 stmt=1
L_1054f0:
throw new NullPointerException()
// [cov] 105508..105518 insns=5 stmt=0
L_105508:
// [cov] 10551c..105530 insns=6 stmt=1
return
// [cov] 105534..105534 insns=1 stmt=0
L_105534:

// Java_com_didjdk_adbhelper_FeedbackActivity_onCreate__Landroid_os_Bundle_2  279 insns, 50 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l38)
L_df508:
this.setContentView(2131492864)
L_df580:
Object v1a0 = this.r()
if (? == 0) goto L_df5cc
L_df5cc:
if (v1a0 == 0) goto L_df644
L_df60c:
v1a0.m()
L_df644:
L_df680:
Object v2ac = this.findViewById(2131296256)
if (v1a0 == 0) goto L_df6d8
L_df6d8:
L_df6fc:
Object v314 = new x1
if (v314 == 0) goto L_df80c
L_df768:
v314.<init>(this)
if (v2ac == 0) goto L_df80c
L_df7dc:
v2ac.setOnClickListener(v314)
goto L_df824
L_df80c:
throw new NullPointerException()
L_df824:
return
L_df84c:

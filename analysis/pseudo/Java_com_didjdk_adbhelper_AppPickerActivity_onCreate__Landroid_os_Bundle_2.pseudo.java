// Java_com_didjdk_adbhelper_AppPickerActivity_onCreate__Landroid_os_Bundle_2  751 insns, 147 blocks, 1 个异常处理块
CallNonvirtualVoidMethodA(this, l50)
L_670c8:
this.setContentView(2131492864)
L_67140:
Object v1c0 = this.r()
if (? == 0) goto L_6718c
L_6718c:
if (v1c0 == 0) goto L_67204
L_671cc:
v1c0.m()
L_67204:
L_67240:
Object v2cc = this.findViewById(2131296256)
if (v1c0 == 0) goto L_67298
L_67298:
L_672bc:
v2cc = (android.widget.ProgressBar) v2cc
L_67328:
this.t = v2cc
L_67394:
Object v41c = this.findViewById(2131296270)
if (v2cc == 0) goto L_673e8
L_673e8:
L_6740c:
v41c = (androidx.recyclerview.widget.RecyclerView) v41c
L_67478:
this.q = v41c
if (v41c == 0) goto L_674c0
L_674c0:
L_674e4:
Object v55c = new x1
if (v55c == 0) goto L_67b08
L_67550:
v55c.<init>(1)
L_675c8:
if (this.q == 0) goto L_67b08
L_67638:
this.q.setLayoutManager(v55c)
L_676a4:
Object v71c = new x1
if (v71c == 0) goto L_67b08
L_67710:
v71c.<init>(this)
L_67780:
this.r = v71c
L_677e8:
Object v860 = new x1
if (v860 == 0) goto L_67b08
L_67854:
v860.<init>()
L_678c0:
this.s = v860
L_67928:
Object v9a0 = new x1
L_6798c:
Object va04 = new x1
if (va04 == 0) goto L_67b08
L_679f8:
va04.<init>(this)
if (v9a0 == 0) goto L_67b08
L_67a6c:
v9a0.<init>(va04)
L_67adc:
v9a0.start()
goto L_67b20
L_67b08:
throw new NullPointerException()
L_67b20:
return
L_67b4c:

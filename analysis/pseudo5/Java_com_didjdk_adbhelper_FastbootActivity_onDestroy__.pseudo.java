// Java_com_didjdk_adbhelper_FastbootActivity_onDestroy__  284 insns, 51 blocks, 1 个异常处理块
// [cov] d275c..d27ac insns=21 stmt=0
// [cov] d27b0..d27d8 insns=11 stmt=0
// [cov] d27dc..d27dc insns=1 stmt=0
// [cov] d27e0..d2814 insns=14 stmt=1
CallNonvirtualVoidMethodA(this, l38)
// [cov] d2818..d281c insns=2 stmt=0
// [cov] d2820..d2848 insns=11 stmt=0
// [cov] d284c..d284c insns=1 stmt=0
// [cov] d2850..d2850 insns=1 stmt=0
// [cov] d2854..d2898 insns=18 stmt=2
L_d2854:
boolean v110 = l40.J(this)
if (bit#0(x10)) goto L_d2ba0
// [cov] d289c..d28a4 insns=3 stmt=1
if (bit#0(x8)) goto L_d2ba0
// [cov] d28a8..d28ac insns=2 stmt=0
// [cov] d28b0..d28c0 insns=5 stmt=0
// [cov] d28c4..d28c4 insns=1 stmt=0
// [cov] d28c8..d28c8 insns=1 stmt=0
// [cov] d28cc..d28f4 insns=11 stmt=1
L_d28cc:
Object v17c = new java.lang.Thread
// [cov] d28f8..d28fc insns=2 stmt=0
// [cov] d2900..d2910 insns=5 stmt=0
// [cov] d2914..d2914 insns=1 stmt=0
// [cov] d2918..d2918 insns=1 stmt=0
// [cov] d291c..d2944 insns=11 stmt=1
L_d291c:
Object v1cc = new com.didjdk.adbhelper.FastbootActivity$a
// [cov] d2948..d2948 insns=1 stmt=1
if (v1cc == 0) goto L_d2b88
// [cov] d294c..d2950 insns=2 stmt=0
// [cov] d2954..d297c insns=11 stmt=0
// [cov] d2980..d2980 insns=1 stmt=0
// [cov] d2984..d2984 insns=1 stmt=0
// [cov] d2988..d29b8 insns=13 stmt=1
L_d2988:
v1cc.<init>(this)
// [cov] d29bc..d29bc insns=1 stmt=1
if (v17c == 0) goto L_d2b88
// [cov] d29c0..d29c4 insns=2 stmt=0
// [cov] d29c8..d29f0 insns=11 stmt=0
// [cov] d29f4..d29f4 insns=1 stmt=0
// [cov] d29f8..d29f8 insns=1 stmt=0
// [cov] d29fc..d2a2c insns=13 stmt=1
L_d29fc:
v17c.<init>(v1cc)
// [cov] d2a30..d2a34 insns=2 stmt=0
// [cov] d2a38..d2a60 insns=11 stmt=0
// [cov] d2a64..d2a64 insns=1 stmt=0
// [cov] d2a68..d2a68 insns=1 stmt=0
// [cov] d2a6c..d2a98 insns=12 stmt=1
L_d2a6c:
v17c.start()
// [cov] d2a9c..d2aa0 insns=2 stmt=0
// [cov] d2aa4..d2acc insns=11 stmt=0
// [cov] d2ad0..d2ad0 insns=1 stmt=0
// [cov] d2ad4..d2ad4 insns=1 stmt=0
// [cov] d2ad8..d2b04 insns=12 stmt=0
L_d2ad8:
// [cov] d2b08..d2b20 insns=7 stmt=0
// [cov] d2b24..d2b4c insns=11 stmt=0
// [cov] d2b50..d2b50 insns=1 stmt=0
// [cov] d2b54..d2b54 insns=1 stmt=0
// [cov] d2b58..d2b84 insns=12 stmt=2
L_d2b58:
this.unregisterReceiver(this.b0)
goto L_d2ba0
// [cov] d2b88..d2b9c insns=6 stmt=1
L_d2b88:
throw new NullPointerException()
// [cov] d2ba0..d2bb0 insns=5 stmt=0
L_d2ba0:
// [cov] d2bb4..d2bc4 insns=5 stmt=1
return
// [cov] d2bc8..d2bc8 insns=1 stmt=0
L_d2bc8:

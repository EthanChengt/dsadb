// Java_com_didjdk_adbhelper_FastbootActivity_z__Ljava_lang_String_2I  272 insns, 55 blocks, 2 个异常处理块
// [cov] ddcf8..ddd68 insns=29 stmt=0
// [cov] ddd6c..ddd70 insns=2 stmt=0
// [cov] ddd74..ddda0 insns=12 stmt=1
Object v8c = new android.text.SpannableString
// [cov] ddda4..ddda4 insns=1 stmt=0
L_ddda4:
// [cov] ddda8..dddb8 insns=5 stmt=0
L_ddda8:
// [cov] dddbc..dddd0 insns=6 stmt=1
return
// [cov] dddd4..dddd4 insns=1 stmt=1
L_dddd4:
if (x20 == 0) goto L_dde78
// [cov] dddd8..ddddc insns=2 stmt=0
// [cov] ddde0..dde08 insns=11 stmt=0
// [cov] dde0c..dde0c insns=1 stmt=0
// [cov] dde10..dde10 insns=1 stmt=0
// [cov] dde14..dde44 insns=13 stmt=1
L_dde14:
x20.<init>(?)
// [cov] dde48..dde48 insns=1 stmt=1
if (? == 0) goto L_dde94
// [cov] dde4c..dde50 insns=2 stmt=1
if (? != 2) goto L_ddeb8
// [cov] dde54..dde54 insns=1 stmt=1
if (? == 0) goto L_dde6c
// [cov] dde58..dde68 insns=5 stmt=0
// [cov] dde6c..dde74 insns=3 stmt=1
L_dde6c:
goto L_dded8
// [cov] dde78..dde8c insns=6 stmt=1
L_dde78:
throw new NullPointerException()
// [cov] dde90..dde90 insns=1 stmt=1
goto L_ddda8
// [cov] dde94..dde94 insns=1 stmt=1
L_dde94:
if (? == 0) goto L_ddeac
// [cov] dde98..ddea8 insns=5 stmt=0
// [cov] ddeac..ddeb4 insns=3 stmt=1
L_ddeac:
goto L_dded8
// [cov] ddeb8..ddeb8 insns=1 stmt=1
L_ddeb8:
if (? == 0) goto L_dded0
// [cov] ddebc..ddecc insns=5 stmt=0
// [cov] dded0..dded4 insns=2 stmt=0
L_dded0:
// [cov] dded8..ddef0 insns=7 stmt=1
L_dded8:
String v1ec = <jstring>
// [cov] ddef4..ddf04 insns=5 stmt=0
// [cov] ddf08..ddf08 insns=1 stmt=0
// [cov] ddf0c..ddf0c insns=1 stmt=0
// [cov] ddf10..ddf38 insns=11 stmt=1
L_ddf10:
Object v224 = new android.text.style.ForegroundColorSpan
// [cov] ddf3c..ddf40 insns=2 stmt=0
// [cov] ddf44..ddf6c insns=11 stmt=0
// [cov] ddf70..ddf70 insns=1 stmt=0
// [cov] ddf74..ddf74 insns=1 stmt=0
// [cov] ddf78..ddfac insns=14 stmt=1
L_ddf78:
int v298 = l60.parseColor(v1ec)
// [cov] ddfb0..ddfb0 insns=1 stmt=1
if (v224 == 0) goto L_de118
// [cov] ddfb4..ddfb8 insns=2 stmt=0
// [cov] ddfbc..ddfe4 insns=11 stmt=0
// [cov] ddfe8..ddfe8 insns=1 stmt=0
// [cov] ddfec..ddfec insns=1 stmt=0
// [cov] ddff0..de020 insns=13 stmt=1
L_ddff0:
v224.<init>(v298)
// [cov] de024..de028 insns=2 stmt=0
// [cov] de02c..de054 insns=11 stmt=0
// [cov] de058..de058 insns=1 stmt=0
// [cov] de05c..de05c insns=1 stmt=0
// [cov] de060..de090 insns=13 stmt=1
L_de060:
int v37c = x20.length()
// [cov] de094..de098 insns=2 stmt=0
// [cov] de09c..de0c4 insns=11 stmt=0
// [cov] de0c8..de0c8 insns=1 stmt=0
// [cov] de0cc..de0cc insns=1 stmt=0
// [cov] de0d0..de110 insns=17 stmt=1
L_de0d0:
x20.setSpan(v224)
// [cov] de114..de114 insns=1 stmt=1
goto L_ddda8
// [cov] de118..de12c insns=6 stmt=1
L_de118:
throw new NullPointerException()
// [cov] de130..de130 insns=1 stmt=1
goto L_ddda4
// [cov] de134..de134 insns=1 stmt=0
L_de134:

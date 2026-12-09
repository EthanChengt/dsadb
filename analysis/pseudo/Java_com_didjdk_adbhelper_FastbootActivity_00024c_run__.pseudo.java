// Java_com_didjdk_adbhelper_FastbootActivity_00024c_run__  345 insns, 60 blocks, 1 个异常处理块
if (this.b == 0) goto L_a9ee8
L_a9ac8:
String v154 = "echo "
L_a9b64:
Object v1b0 = l58.e(v154)
if (v154 == 0) goto L_a9bb4
L_a9bb4:
L_a9bf0:
if (this.b == 0) goto L_a9ee8
L_a9c60:
if (v1b0 == 0) goto L_a9ee8
L_a9ce4:
Object v330 = v1b0.append(this.b.q)
if (v330 == 0) goto L_a9d34
L_a9d34:
if (this.b.q == 0) goto L_a9d4c
L_a9d4c:
String v394 = "$(whoami)"
L_a9da4:
Object v3f0 = v1b0.append(v394)
if (v3f0 == 0) goto L_a9df4
L_a9df4:
L_a9e30:
Object v478 = v1b0.toString()
if (this.b.R == 0) goto L_a9ee8
L_a9eb8:
this.b.R.c(v478)
goto L_a9f00
L_a9ee8:
throw new NullPointerException()
L_a9f00:
return
L_a9f2c:

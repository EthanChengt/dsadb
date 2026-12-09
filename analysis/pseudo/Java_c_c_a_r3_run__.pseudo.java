// Java_c_c_a_r3_run__  416 insns, 86 blocks, 6 个异常处理块
//   异常 L_51020: catch java.lang.InterruptedException, java.io.IOException
l68.sleep(100)
L_50c28:
    try {   // 受检区间 50c54..50fcc，handler L_51020
L_50c5c:
L_50cd0:
        l68.sleep(10)
L_50d38:
        if (x21 == 0) goto L_50d80
L_50d80:
        if (this.x2 == 0) goto L_51004
L_50db8:
        int v2a4 = this.x2.x2()
        if (v2a4 <= 0) goto L_50e04
        goto L_50ef8
L_50e04:
L_50e38:
        if (this.x2 == 0) goto L_51180
L_50eb4:
        int v3a0 = this.x2.x2()
        if (v3a0 < 1) goto L_50c28
L_50ef8:
L_50f24:
        goto L_50fd0
L_50f98:
    } catch (java.lang.InterruptedException e) {   // 50c54
        goto L_51020;
    }
L_50fd0:
this.x2()
goto L_51020
L_51004:
throw new NullPointerException()
L_5101c:
L_51020:
Object v504 = exception
if (!v504 instanceof java.lang.InterruptedException) goto L_51064
if (x21 != 0) goto L_51080
goto L_51094
L_51064:
if (!v504 instanceof java.io.IOException) goto L_5111c
if (x21 == 0) goto L_51094
L_51080:
L_51094:
if (v504 == 0) goto L_51100
L_510d4:
v504.printStackTrace()
goto L_51144
L_51100:
throw new NullPointerException()
goto L_51144
L_5111c:
throw v504
L_51144:
return
L_51178:
goto L_51020
L_51180:
throw new NullPointerException()
goto L_51020
L_5119c:
goto L_51020
L_511a4:

// Java_c_c_a_z3_a_a__Ljava_lang_String_2  304 insns, 59 blocks, 3 个异常处理块
//   异常 L_57618: catch java.lang.Exception
//   异常 L_5761c: catch java.lang.Exception
Object vc4 = l50.decode(?)
if (? == 0) goto L_573b8
L_573b8:
    try {   // 受检区间 573d4..574e8，handler L_57618
L_573dc:
        Object v12c = new x1
L_57448:
        if (this.a == 0) goto L_57600
L_574b8:
        Object v214 = this.a.doFinal(vc4)
    } catch (java.lang.Exception e) {   // 573d4
        goto L_57618;
    }
if (vc4 == 0) goto L_57508
L_57508:
    try {   // 受检区间 57550..575f4，handler L_5761c
L_57558:
        if (v12c == 0) goto L_5775c
L_575c8:
        v12c.<init>(v214, l70.UTF_8)
    } catch (java.lang.Exception e) {   // 57550
        goto L_5761c;
    }
goto L_57710
L_57600:
throw new NullPointerException()
L_57618:
L_5761c:
Object v36c = exception
if (!v36c instanceof java.lang.Exception) goto L_576e4
if (x21 == 0) goto L_57670
L_57670:
if (v36c == 0) goto L_57740
L_576b0:
v36c.printStackTrace()
goto L_576f8
L_576e4:
throw v36c
L_576f8:
L_5770c:
L_57710:
return
L_57740:
throw new NullPointerException()
goto L_57710
L_5775c:
throw new NullPointerException()
goto L_5761c
L_57778:

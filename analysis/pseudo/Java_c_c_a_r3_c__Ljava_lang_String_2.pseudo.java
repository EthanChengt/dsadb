// Java_c_c_a_r3_c__Ljava_lang_String_2  481 insns, 95 blocks, 7 个异常处理块
//   异常 L_4a998: catch java.io.IOException
    try {   // 受检区间 4a964..4aca8，handler L_4a998
        Object v98 = new l48
L_4a998:
        Object vc4 = exception
        if (!vc4 instanceof java.io.IOException) goto L_4aa58
        if (x21 == 0) goto L_4a9ec
L_4a9ec:
        if (vc4 == 0) goto L_4ad0c
L_4aa2c:
        vc4.printStackTrace()
        goto L_4ad24
L_4aa58:
        throw vc4
        goto L_4ad24
L_4aa84:
        if (v98 == 0) goto L_4b044
L_4aac4:
        v98.<init>()
L_4ab30:
        Object v268 = v98.append(?)
        if (v268 == 0) goto L_4ab80
L_4ab80:
        if (? == 0) goto L_4ab98
L_4ab98:
        String v2cc = "
"
L_4abf0:
        Object v328 = v98.append(v2cc)
        if (v328 == 0) goto L_4ac40
L_4ac40:
L_4ac7c:
        Object v3b0 = v98.toString()
    } catch (java.io.IOException e) {   // 4a964
        goto L_4a998;
    }
if (v2cc == 0) goto L_4acc8
L_4acc8:
goto L_4a998
L_4ad0c:
throw new NullPointerException()
L_4ad24:
return
L_4ad50:
throw new NullPointerException()
goto L_4a998
L_4ad70:
L_4ad74:
goto L_4a998
L_4adac:
String v4f4 = "utf-8"
if (v3b0 == 0) goto L_4ae20
goto L_4a998
L_4ae20:
throw new NullPointerException()
goto L_4a998
L_4ae40:
L_4ae44:
Object v57c = v3b0.getBytes(v4f4)
goto L_4a998
L_4ae84:
if (this.b == 0) goto L_4aedc
goto L_4a998
L_4aedc:
throw new NullPointerException()
goto L_4a998
L_4aefc:
L_4af00:
this.b.write(v57c)
goto L_4a998
L_4af3c:
goto L_4a998
L_4af7c:
L_4af80:
goto L_4a998
L_4afb8:
if (v57c == 0) goto L_4afd0
L_4afd0:
if (this.b == 0) goto L_4b044
    try {   // 受检区间 4b008..4b038，handler L_4a998
L_4b010:
        this.b.flush()
    } catch (java.io.IOException e) {   // 4b008
        goto L_4a998;
    }
goto L_4ad24
L_4b044:
throw new NullPointerException()
goto L_4a998
L_4b060:

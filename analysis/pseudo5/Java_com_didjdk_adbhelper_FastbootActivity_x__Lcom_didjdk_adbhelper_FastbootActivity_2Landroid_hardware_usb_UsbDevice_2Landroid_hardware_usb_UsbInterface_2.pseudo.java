// Java_com_didjdk_adbhelper_FastbootActivity_x__Lcom_didjdk_adbhelper_FastbootActivity_2Landroid_hardware_usb_UsbDevice_2Landroid_hardware_usb_UsbInterface_2  793 insns, 145 blocks, 4 个异常处理块
//   异常 L_dad50: catch java.lang.Throwable
// [cov] da184..da220 insns=40 stmt=1
if (? == 0) goto L_dacb8
// [cov] da224..da24c insns=11 stmt=0
// [cov] da250..da264 insns=6 stmt=1
if (? == 0) goto L_daadc
// [cov] da268..da26c insns=2 stmt=1
if (bit#0(x8)) goto L_daadc
// [cov] da270..da298 insns=11 stmt=0
    try {   // 受检区间 da29c..dab40，handler L_dad50
        // [cov] da29c..da29c insns=1 stmt=0
        // [cov] da2a0..da2d0 insns=13 stmt=0
        // [cov] da2d4..da2d4 insns=1 stmt=1
        if (?.W == 0) goto L_da9cc
        // [cov] da2d8..da2dc insns=2 stmt=0
        // [cov] da2e0..da308 insns=11 stmt=0
        // [cov] da30c..da30c insns=1 stmt=0
        // [cov] da310..da310 insns=1 stmt=0
        // [cov] da314..da348 insns=14 stmt=1
L_da314:
        Object v1a8 = ?.W.openDevice(?)
        // [cov] da34c..da364 insns=7 stmt=0
        // [cov] da368..da390 insns=11 stmt=0
        // [cov] da394..da394 insns=1 stmt=0
        // [cov] da398..da398 insns=1 stmt=0
        // [cov] da39c..da3c8 insns=12 stmt=1
L_da39c:
        ?.X = v1a8
        // [cov] da3cc..da3cc insns=1 stmt=1
        if (v1a8 == 0) goto L_daadc
        // [cov] da3d0..da3d4 insns=2 stmt=0
        // [cov] da3d8..da400 insns=11 stmt=0
        // [cov] da404..da404 insns=1 stmt=0
        // [cov] da408..da408 insns=1 stmt=0
        // [cov] da40c..da444 insns=15 stmt=1
L_da40c:
        boolean v2a4 = v1a8.claimInterface(?)
        // [cov] da448..da44c insns=2 stmt=0
        // [cov] da450..da454 insns=2 stmt=0
        // [cov] da458..da480 insns=11 stmt=0
        // [cov] da484..da484 insns=1 stmt=0
        // [cov] da488..da488 insns=1 stmt=0
        // [cov] da48c..da4b8 insns=12 stmt=0
L_da48c:
        // [cov] da4bc..da4bc insns=1 stmt=1
        if (?.c0 == 0) goto L_da9cc
        // [cov] da4c0..da4c4 insns=2 stmt=0
        // [cov] da4c8..da4f0 insns=11 stmt=0
        // [cov] da4f4..da4f4 insns=1 stmt=0
        // [cov] da4f8..da4f8 insns=1 stmt=0
        // [cov] da4fc..da530 insns=14 stmt=1
L_da4fc:
        boolean v394 = ?.c0.sendEmptyMessage(1)
        // [cov] da534..da54c insns=7 stmt=0
        // [cov] da550..da560 insns=5 stmt=0
        // [cov] da564..da564 insns=1 stmt=0
        // [cov] da568..da568 insns=1 stmt=0
        // [cov] da56c..da594 insns=11 stmt=1
L_da56c:
        Object v3f4 = new c.c.a.v3
        // [cov] da598..da59c insns=2 stmt=0
        // [cov] da5a0..da5c8 insns=11 stmt=0
        // [cov] da5cc..da5cc insns=1 stmt=0
        // [cov] da5d0..da5d0 insns=1 stmt=0
        // [cov] da5d4..da600 insns=12 stmt=0
L_da5d4:
        // [cov] da604..da604 insns=1 stmt=1
        if (v3f4 == 0) goto L_da9cc
        // [cov] da608..da60c insns=2 stmt=0
        // [cov] da610..da638 insns=11 stmt=0
        // [cov] da63c..da63c insns=1 stmt=0
        // [cov] da640..da640 insns=1 stmt=0
        // [cov] da644..da674 insns=13 stmt=1
L_da644:
        v3f4.<init>(?.X, ?)
        // [cov] da678..da67c insns=2 stmt=0
        // [cov] da680..da6a8 insns=11 stmt=0
        // [cov] da6ac..da6ac insns=1 stmt=0
        // [cov] da6b0..da6b0 insns=1 stmt=0
        // [cov] da6b4..da6e0 insns=12 stmt=1
L_da6b4:
        ?.Y = v3f4
        // [cov] da6e4..da6e8 insns=2 stmt=0
        // [cov] da6ec..da714 insns=11 stmt=0
        // [cov] da718..da718 insns=1 stmt=0
        // [cov] da71c..da71c insns=1 stmt=0
        // [cov] da720..da74c insns=12 stmt=1
L_da720:
        ?.V = ?
        // [cov] da750..da754 insns=2 stmt=0
        // [cov] da758..da780 insns=11 stmt=0
        // [cov] da784..da784 insns=1 stmt=0
        // [cov] da788..da788 insns=1 stmt=0
        // [cov] da78c..da7b8 insns=12 stmt=0
L_da78c:
        // [cov] da7bc..da7d0 insns=6 stmt=1
        if (?.c0 == 0) goto L_dac28
        // [cov] da7d4..da7d8 insns=2 stmt=0
        // [cov] da7dc..da804 insns=11 stmt=0
        // [cov] da808..da808 insns=1 stmt=0
        // [cov] da80c..da80c insns=1 stmt=0
        // [cov] da810..da844 insns=14 stmt=1
L_da810:
        boolean v6a8 = ?.c0.sendEmptyMessage(2)
        // [cov] da848..da860 insns=7 stmt=0
        // [cov] da864..da874 insns=5 stmt=0
        // [cov] da878..da87c insns=2 stmt=0
        // [cov] da880..da880 insns=1 stmt=0
        // [cov] da884..da8ac insns=11 stmt=1
L_da884:
        Object v70c = new c.c.a.j3
        // [cov] da8b0..da8b0 insns=1 stmt=1
        if (v70c == 0) goto L_da9cc
        // [cov] da8b4..da8b8 insns=2 stmt=0
        // [cov] da8bc..da8e4 insns=11 stmt=0
        // [cov] da8e8..da8e8 insns=1 stmt=0
        // [cov] da8ec..da8ec insns=1 stmt=0
        // [cov] da8f0..da920 insns=13 stmt=1
L_da8f0:
        v70c.<init>(?)
        // [cov] da924..da928 insns=2 stmt=0
        // [cov] da92c..da954 insns=11 stmt=0
        // [cov] da958..da958 insns=1 stmt=0
        // [cov] da95c..da95c insns=1 stmt=0
        // [cov] da960..da990 insns=13 stmt=1
L_da960:
        ?.runOnUiThread(v70c)
        // [cov] da994..da9a8 insns=6 stmt=0
        // [cov] da9ac..da9c0 insns=6 stmt=0
        // [cov] da9c4..da9c8 insns=2 stmt=1
        goto L_dadb8
        // [cov] da9cc..da9e0 insns=6 stmt=1
L_da9cc:
        throw new NullPointerException()
        // [cov] da9e4..da9e4 insns=1 stmt=1
        goto L_dad50
        // [cov] da9e8..da9ec insns=2 stmt=0
L_da9e8:
        // [cov] da9f0..daa18 insns=11 stmt=0
        // [cov] daa1c..daa1c insns=1 stmt=0
        // [cov] daa20..daa20 insns=1 stmt=0
        // [cov] daa24..daa50 insns=12 stmt=0
L_daa24:
        // [cov] daa54..daa68 insns=6 stmt=1
        if (?.X == 0) goto L_dac28
        // [cov] daa6c..daa70 insns=2 stmt=0
        // [cov] daa74..daa9c insns=11 stmt=0
        // [cov] daaa0..daaa0 insns=1 stmt=0
        // [cov] daaa4..daaa4 insns=1 stmt=0
        // [cov] daaa8..daad8 insns=13 stmt=1
L_daaa8:
        ?.X.close()
        // [cov] daadc..daae0 insns=2 stmt=0
L_daadc:
        // [cov] daae4..dab0c insns=11 stmt=0
        // [cov] dab10..dab10 insns=1 stmt=0
        // [cov] dab14..dab14 insns=1 stmt=0
        // [cov] dab18..dab44 insns=12 stmt=0
L_dab18:
    } catch (java.lang.Throwable e) {   // da29c
        goto L_dad50;
    }
// [cov] dab48..dab48 insns=1 stmt=1
if (x21 == 0) goto L_dab60
// [cov] dab4c..dab5c insns=5 stmt=0
// [cov] dab60..dab60 insns=1 stmt=1
L_dab60:
if (?.c0 == 0) goto L_dac28
// [cov] dab64..dab68 insns=2 stmt=0
// [cov] dab6c..dab94 insns=11 stmt=0
// [cov] dab98..dab98 insns=1 stmt=0
// [cov] dab9c..dab9c insns=1 stmt=0
// [cov] daba0..dabd0 insns=13 stmt=1
L_daba0:
boolean va34 = ?.c0.sendEmptyMessage()
// [cov] dabd4..dabec insns=7 stmt=0
// [cov] dabf0..dac18 insns=11 stmt=0
// [cov] dac1c..dac1c insns=1 stmt=0
// [cov] dac20..dac24 insns=2 stmt=1
goto L_dad50
// [cov] dac28..dac3c insns=6 stmt=1
L_dac28:
throw new NullPointerException()
// [cov] dac40..dac44 insns=2 stmt=1
goto L_dad50
// [cov] dac48..dac48 insns=1 stmt=0
L_dac48:
// [cov] dac4c..dac7c insns=13 stmt=1
L_dac4c:
?.V = 0
// [cov] dac80..dac94 insns=6 stmt=0
// [cov] dac98..dacac insns=6 stmt=1
goto L_dadb4
// [cov] dacb0..dacb4 insns=2 stmt=1
L_dacb0:
goto L_dadb8
// [cov] dacb8..daccc insns=6 stmt=1
L_dacb8:
throw new NullPointerException()
// [cov] dacd0..dacd0 insns=1 stmt=1
goto L_dadb4
// [cov] dacd4..dacd4 insns=1 stmt=0
L_dacd4:
// [cov] dacd8..dace8 insns=5 stmt=0
// [cov] dacec..dad00 insns=6 stmt=0
L_dacec:
// [cov] dad04..dad18 insns=6 stmt=0
// [cov] dad1c..dad1c insns=1 stmt=1
L_dad1c:
if (vbd8 == 0) goto L_dacb8
// [cov] dad20..dad48 insns=11 stmt=1
throw vbd8
// [cov] dad4c..dad4c insns=1 stmt=0
L_dad4c:
// [cov] dad50..dad84 insns=14 stmt=1
L_dad50:
Object vbd8 = exception
// [cov] dad88..dad88 insns=1 stmt=1
if (vbd8 instanceof java.lang.Throwable) goto L_dacd4
// [cov] dad8c..dadb0 insns=10 stmt=1
throw vbd8
// [cov] dadb4..dadb4 insns=1 stmt=0
L_dadb4:
// [cov] dadb8..dadc8 insns=5 stmt=0
L_dadb8:
// [cov] dadcc..dade0 insns=6 stmt=1
return
// [cov] dade4..dade4 insns=1 stmt=0
L_dade4:

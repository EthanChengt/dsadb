package c.c.a;

import android.os.Looper;

/* loaded from: classes.dex */
public class f3 extends Thread {
    public f3(g3 g3Var) {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        Looper.loop();
    }
}

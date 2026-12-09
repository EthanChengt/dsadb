package c.b.a.m.u;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1485a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f1486b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((w) message.obj).e();
            return true;
        }
    }

    public synchronized void a(w<?> wVar, boolean z) {
        if (!this.f1485a && !z) {
            this.f1485a = true;
            wVar.e();
            this.f1485a = false;
        }
        this.f1486b.obtainMessage(1, wVar).sendToTarget();
    }
}

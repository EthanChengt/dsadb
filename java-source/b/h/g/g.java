package b.h.g;

import android.os.Handler;
import b.h.g.f;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class g implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callable f793b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Handler f794c;
    public final /* synthetic */ f.c d;

    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f795b;

        public a(Object obj) {
            this.f795b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.d.a(this.f795b);
        }
    }

    public g(f fVar, Callable callable, Handler handler, f.c cVar) {
        this.f793b = callable;
        this.f794c = handler;
        this.d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        try {
            obj = this.f793b.call();
        } catch (Exception unused) {
            obj = null;
        }
        this.f794c.post(new a(obj));
    }
}

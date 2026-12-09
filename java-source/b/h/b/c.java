package b.h.b;

import android.app.Application;
import b.h.b.e;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Application f720b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e.a f721c;

    public c(Application application, e.a aVar) {
        this.f720b = application;
        this.f721c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f720b.unregisterActivityLifecycleCallbacks(this.f721c);
    }
}

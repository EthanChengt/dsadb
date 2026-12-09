package b.h.b;

import b.h.b.e;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.a f718b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f719c;

    public b(e.a aVar, Object obj) {
        this.f718b = aVar;
        this.f719c = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f718b.f727a = this.f719c;
    }
}

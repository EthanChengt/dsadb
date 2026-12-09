package b.m.b;

import androidx.fragment.app.Fragment;
import b.m.b.h0;
import b.m.b.r;

/* loaded from: classes.dex */
public final class b0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0.a f912b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f913c;
    public final /* synthetic */ b.h.f.a d;

    public b0(h0.a aVar, Fragment fragment, b.h.f.a aVar2) {
        this.f912b = aVar;
        this.f913c = fragment;
        this.d = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((r.b) this.f912b).a(this.f913c, this.d);
    }
}

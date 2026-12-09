package b.m.b;

import androidx.fragment.app.Fragment;
import b.m.b.h0;
import b.m.b.r;

/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0.a f919b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f920c;
    public final /* synthetic */ b.h.f.a d;

    public d0(h0.a aVar, Fragment fragment, b.h.f.a aVar2) {
        this.f919b = aVar;
        this.f920c = fragment;
        this.d = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((r.b) this.f919b).a(this.f920c, this.d);
    }
}

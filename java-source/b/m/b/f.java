package b.m.b;

import android.view.View;
import androidx.fragment.app.Fragment;
import b.h.f.a;

/* loaded from: classes.dex */
public final class f implements a.InterfaceC0024a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f923a;

    public f(Fragment fragment) {
        this.f923a = fragment;
    }

    public void a() {
        if (this.f923a.i() != null) {
            View i = this.f923a.i();
            this.f923a.t0(null);
            i.clearAnimation();
        }
        this.f923a.u0(null);
    }
}

package b.b.c;

import android.view.View;

/* loaded from: classes.dex */
public class r extends b.h.j.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f328a;

    public r(m mVar) {
        this.f328a = mVar;
    }

    @Override // b.h.j.s
    public void a(View view) {
        this.f328a.p.setAlpha(1.0f);
        this.f328a.s.d(null);
        this.f328a.s = null;
    }

    @Override // b.h.j.t, b.h.j.s
    public void b(View view) {
        this.f328a.p.setVisibility(0);
        this.f328a.p.sendAccessibilityEvent(32);
        if (this.f328a.p.getParent() instanceof View) {
            b.h.j.m.s((View) this.f328a.p.getParent());
        }
    }
}

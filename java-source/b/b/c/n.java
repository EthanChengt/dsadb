package b.b.c;

import android.view.View;

/* loaded from: classes.dex */
public class n implements b.h.j.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f323a;

    public n(m mVar) {
        this.f323a = mVar;
    }

    @Override // b.h.j.j
    public b.h.j.v a(View view, b.h.j.v vVar) {
        int d = vVar.d();
        int W = this.f323a.W(d);
        if (d != W) {
            vVar = vVar.f(vVar.b(), W, vVar.c(), vVar.a());
        }
        return b.h.j.m.p(view, vVar);
    }
}

package c.d.a.a.m;

import android.view.View;

/* loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f2325b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2326c;

    public l(g gVar, v vVar) {
        this.f2326c = gVar;
        this.f2325b = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i1 = this.f2326c.G0().i1() + 1;
        if (i1 < this.f2326c.d0.getAdapter().a()) {
            this.f2326c.I0(this.f2325b.i(i1));
        }
    }
}

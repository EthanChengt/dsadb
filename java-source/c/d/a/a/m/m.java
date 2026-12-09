package c.d.a.a.m;

import android.view.View;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f2327b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2328c;

    public m(g gVar, v vVar) {
        this.f2328c = gVar;
        this.f2327b = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int k1 = this.f2328c.G0().k1() - 1;
        if (k1 >= 0) {
            this.f2328c.I0(this.f2327b.i(k1));
        }
    }
}

package c.d.a.a.m;

import android.view.View;
import c.d.a.a.m.g;

/* loaded from: classes.dex */
public class z implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2341b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f2342c;

    public z(a0 a0Var, int i) {
        this.f2342c = a0Var;
        this.f2341b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f2342c.f2303c.I0(s.k(this.f2341b, this.f2342c.f2303c.Z.d));
        this.f2342c.f2303c.J0(g.e.DAY);
    }
}

package c.d.a.a.d;

import android.view.View;
import b.h.j.m;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final View f2265a;

    /* renamed from: b, reason: collision with root package name */
    public int f2266b;

    /* renamed from: c, reason: collision with root package name */
    public int f2267c;
    public int d;
    public int e;

    public g(View view) {
        this.f2265a = view;
    }

    public void a() {
        View view = this.f2265a;
        m.o(view, this.d - (view.getTop() - this.f2266b));
        View view2 = this.f2265a;
        m.n(view2, this.e - (view2.getLeft() - this.f2267c));
    }
}

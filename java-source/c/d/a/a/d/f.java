package c.d.a.a.d;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class f<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    public g f2263a;

    /* renamed from: b, reason: collision with root package name */
    public int f2264b;

    public f() {
        this.f2264b = 0;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2264b = 0;
    }

    public int B() {
        g gVar = this.f2263a;
        if (gVar != null) {
            return gVar.d;
        }
        return 0;
    }

    public void C(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.s(v, i);
    }

    public boolean D(int i) {
        g gVar = this.f2263a;
        if (gVar == null) {
            this.f2264b = i;
            return false;
        }
        if (gVar.d == i) {
            return false;
        }
        gVar.d = i;
        gVar.a();
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, int i) {
        C(coordinatorLayout, v, i);
        if (this.f2263a == null) {
            this.f2263a = new g(v);
        }
        g gVar = this.f2263a;
        gVar.f2266b = gVar.f2265a.getTop();
        gVar.f2267c = gVar.f2265a.getLeft();
        this.f2263a.a();
        int i2 = this.f2264b;
        if (i2 == 0) {
            return true;
        }
        g gVar2 = this.f2263a;
        if (gVar2.d != i2) {
            gVar2.d = i2;
            gVar2.a();
        }
        this.f2264b = 0;
        return true;
    }
}

package b.z.a;

import android.graphics.Rect;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import b.h.j.j;
import b.h.j.m;
import b.h.j.v;

/* loaded from: classes.dex */
public class b implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f1250a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager f1251b;

    public b(ViewPager viewPager) {
        this.f1251b = viewPager;
    }

    @Override // b.h.j.j
    public v a(View view, v vVar) {
        v p = m.p(view, vVar);
        if (p.e()) {
            return p;
        }
        Rect rect = this.f1250a;
        rect.left = p.b();
        rect.top = p.d();
        rect.right = p.c();
        rect.bottom = p.a();
        int childCount = this.f1251b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            v d = m.d(this.f1251b.getChildAt(i), p);
            rect.left = Math.min(d.b(), rect.left);
            rect.top = Math.min(d.d(), rect.top);
            rect.right = Math.min(d.c(), rect.right);
            rect.bottom = Math.min(d.a(), rect.bottom);
        }
        return p.f(rect.left, rect.top, rect.right, rect.bottom);
    }
}

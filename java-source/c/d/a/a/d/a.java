package c.d.a.a.d;

import android.view.View;
import b.h.j.j;
import b.h.j.m;
import b.h.j.v;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f2254a;

    public a(AppBarLayout appBarLayout) {
        this.f2254a = appBarLayout;
    }

    @Override // b.h.j.j
    public v a(View view, v vVar) {
        AppBarLayout appBarLayout = this.f2254a;
        Objects.requireNonNull(appBarLayout);
        WeakHashMap<View, String> weakHashMap = m.f833a;
        v vVar2 = appBarLayout.getFitsSystemWindows() ? vVar : null;
        if (!Objects.equals(appBarLayout.h, vVar2)) {
            appBarLayout.h = vVar2;
            appBarLayout.f();
            appBarLayout.requestLayout();
        }
        return vVar;
    }
}

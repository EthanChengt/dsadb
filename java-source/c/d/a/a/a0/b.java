package c.d.a.a.a0;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public class b implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f2199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout.i f2200b;

    public b(TabLayout.i iVar, View view) {
        this.f2200b = iVar;
        this.f2199a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.f2199a.getVisibility() == 0) {
            TabLayout.i iVar = this.f2200b;
            View view2 = this.f2199a;
            int i9 = TabLayout.i.m;
            iVar.f(view2);
        }
    }
}

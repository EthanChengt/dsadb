package b.m.b;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class f0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f924b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f925c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ b.e.a e;
    public final /* synthetic */ View f;
    public final /* synthetic */ m0 g;
    public final /* synthetic */ Rect h;

    public f0(Fragment fragment, Fragment fragment2, boolean z, b.e.a aVar, View view, m0 m0Var, Rect rect) {
        this.f924b = fragment;
        this.f925c = fragment2;
        this.d = z;
        this.e = aVar;
        this.f = view;
        this.g = m0Var;
        this.h = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0.c(this.f924b, this.f925c, this.d, this.e, false);
        View view = this.f;
        if (view != null) {
            this.g.j(view, this.h);
        }
    }
}

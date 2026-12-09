package b.m.b;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import b.m.b.h0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f930b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.e.a f931c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ h0.b e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ View g;
    public final /* synthetic */ Fragment h;
    public final /* synthetic */ Fragment i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ ArrayList k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Rect m;

    public g0(m0 m0Var, b.e.a aVar, Object obj, h0.b bVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f930b = m0Var;
        this.f931c = aVar;
        this.d = obj;
        this.e = bVar;
        this.f = arrayList;
        this.g = view;
        this.h = fragment;
        this.i = fragment2;
        this.j = z;
        this.k = arrayList2;
        this.l = obj2;
        this.m = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.e.a<String, View> e = h0.e(this.f930b, this.f931c, this.d, this.e);
        if (e != null) {
            this.f.addAll(e.values());
            this.f.add(this.g);
        }
        h0.c(this.h, this.i, this.j, e, false);
        Object obj = this.d;
        if (obj != null) {
            this.f930b.u(obj, this.k, this.f);
            View k = h0.k(e, this.e, this.l, this.j);
            if (k != null) {
                this.f930b.j(k, this.m);
            }
        }
    }
}

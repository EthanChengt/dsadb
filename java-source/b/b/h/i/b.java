package b.b.h.i;

import android.content.Context;
import android.view.LayoutInflater;
import b.b.h.i.m;

/* loaded from: classes.dex */
public abstract class b implements m {

    /* renamed from: b, reason: collision with root package name */
    public Context f407b;

    /* renamed from: c, reason: collision with root package name */
    public Context f408c;
    public g d;
    public LayoutInflater e;
    public m.a f;
    public int g;
    public int h;
    public n i;
    public int j;

    public b(Context context, int i, int i2) {
        this.f407b = context;
        this.e = LayoutInflater.from(context);
        this.g = i;
        this.h = i2;
    }

    @Override // b.b.h.i.m
    public int c() {
        return this.j;
    }

    @Override // b.b.h.i.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public boolean j(g gVar, i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public void l(m.a aVar) {
        this.f = aVar;
    }
}

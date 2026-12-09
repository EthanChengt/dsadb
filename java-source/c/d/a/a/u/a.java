package c.d.a.a.u;

import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    public final Typeface f2406a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0086a f2407b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2408c;

    /* renamed from: c.d.a.a.u.a$a, reason: collision with other inner class name */
    public interface InterfaceC0086a {
    }

    public a(InterfaceC0086a interfaceC0086a, Typeface typeface) {
        this.f2406a = typeface;
        this.f2407b = interfaceC0086a;
    }

    @Override // c.d.a.a.u.d
    public void a(int i) {
        c(this.f2406a);
    }

    @Override // c.d.a.a.u.d
    public void b(Typeface typeface, boolean z) {
        c(typeface);
    }

    public final void c(Typeface typeface) {
        if (this.f2408c) {
            return;
        }
        c.d.a.a.r.c cVar = ((c.d.a.a.r.b) this.f2407b).f2371a;
        a aVar = cVar.v;
        boolean z = true;
        if (aVar != null) {
            aVar.f2408c = true;
        }
        if (cVar.s != typeface) {
            cVar.s = typeface;
        } else {
            z = false;
        }
        if (z) {
            cVar.k();
        }
    }
}

package c.b.a.m.w.g;

import c.b.a.l.a;

/* loaded from: classes.dex */
public final class b implements a.InterfaceC0050a {

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1647a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.u.c0.b f1648b;

    public b(c.b.a.m.u.c0.d dVar, c.b.a.m.u.c0.b bVar) {
        this.f1647a = dVar;
        this.f1648b = bVar;
    }

    public byte[] a(int i) {
        c.b.a.m.u.c0.b bVar = this.f1648b;
        return bVar == null ? new byte[i] : (byte[]) bVar.e(i, byte[].class);
    }
}

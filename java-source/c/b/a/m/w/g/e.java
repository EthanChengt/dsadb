package c.b.a.m.w.g;

import android.graphics.Bitmap;
import c.b.a.m.u.s;
import c.b.a.m.w.g.g;

/* loaded from: classes.dex */
public class e extends c.b.a.m.w.e.b<c> implements s {
    public e(c cVar) {
        super(cVar);
    }

    @Override // c.b.a.m.w.e.b, c.b.a.m.u.s
    public void a() {
        ((c) this.f1640b).b().prepareToDraw();
    }

    @Override // c.b.a.m.u.w
    public int c() {
        g gVar = ((c) this.f1640b).f1649b.f1651a;
        return gVar.f1653a.b() + gVar.o;
    }

    @Override // c.b.a.m.u.w
    public Class<c> d() {
        return c.class;
    }

    @Override // c.b.a.m.u.w
    public void e() {
        ((c) this.f1640b).stop();
        c cVar = (c) this.f1640b;
        cVar.e = true;
        g gVar = cVar.f1649b.f1651a;
        gVar.f1655c.clear();
        Bitmap bitmap = gVar.l;
        if (bitmap != null) {
            gVar.e.e(bitmap);
            gVar.l = null;
        }
        gVar.f = false;
        g.a aVar = gVar.i;
        if (aVar != null) {
            gVar.d.m(aVar);
            gVar.i = null;
        }
        g.a aVar2 = gVar.k;
        if (aVar2 != null) {
            gVar.d.m(aVar2);
            gVar.k = null;
        }
        g.a aVar3 = gVar.n;
        if (aVar3 != null) {
            gVar.d.m(aVar3);
            gVar.n = null;
        }
        gVar.f1653a.clear();
        gVar.j = true;
    }
}

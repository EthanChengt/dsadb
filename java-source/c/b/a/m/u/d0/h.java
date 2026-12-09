package c.b.a.m.u.d0;

import c.b.a.m.m;
import c.b.a.m.u.d0.i;
import c.b.a.m.u.l;
import c.b.a.m.u.w;

/* loaded from: classes.dex */
public class h extends c.b.a.s.g<m, w<?>> implements i {
    public i.a d;

    public h(long j) {
        super(j);
    }

    @Override // c.b.a.s.g
    public int b(w<?> wVar) {
        w<?> wVar2 = wVar;
        if (wVar2 == null) {
            return 1;
        }
        return wVar2.c();
    }

    @Override // c.b.a.s.g
    public void c(m mVar, w<?> wVar) {
        w<?> wVar2 = wVar;
        i.a aVar = this.d;
        if (aVar == null || wVar2 == null) {
            return;
        }
        ((l) aVar).e.a(wVar2, true);
    }
}

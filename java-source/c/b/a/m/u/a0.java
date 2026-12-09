package c.b.a.m.u;

import c.b.a.m.t.d;
import c.b.a.m.u.g;
import c.b.a.m.v.n;

/* loaded from: classes.dex */
public class a0 implements d.a<Object> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n.a f1352b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f1353c;

    public a0(b0 b0Var, n.a aVar) {
        this.f1353c = b0Var;
        this.f1352b = aVar;
    }

    @Override // c.b.a.m.t.d.a
    public void d(Exception exc) {
        b0 b0Var = this.f1353c;
        n.a<?> aVar = this.f1352b;
        n.a<?> aVar2 = b0Var.g;
        if (aVar2 != null && aVar2 == aVar) {
            b0 b0Var2 = this.f1353c;
            n.a aVar3 = this.f1352b;
            g.a aVar4 = b0Var2.f1356c;
            c.b.a.m.m mVar = b0Var2.h;
            c.b.a.m.t.d<Data> dVar = aVar3.f1522c;
            aVar4.d(mVar, exc, dVar, dVar.c());
        }
    }

    @Override // c.b.a.m.t.d.a
    public void f(Object obj) {
        b0 b0Var = this.f1353c;
        n.a<?> aVar = this.f1352b;
        n.a<?> aVar2 = b0Var.g;
        if (aVar2 != null && aVar2 == aVar) {
            b0 b0Var2 = this.f1353c;
            n.a aVar3 = this.f1352b;
            k kVar = b0Var2.f1355b.p;
            if (obj != null && kVar.c(aVar3.f1522c.c())) {
                b0Var2.f = obj;
                b0Var2.f1356c.b();
            } else {
                g.a aVar4 = b0Var2.f1356c;
                c.b.a.m.m mVar = aVar3.f1520a;
                c.b.a.m.t.d<Data> dVar = aVar3.f1522c;
                aVar4.c(mVar, obj, dVar, dVar.c(), b0Var2.h);
            }
        }
    }
}

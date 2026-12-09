package androidx.lifecycle;

import b.o.c;
import b.o.d;
import b.o.e;
import b.o.g;
import b.o.k;

/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements e {

    /* renamed from: a, reason: collision with root package name */
    public final c[] f146a;

    public CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        this.f146a = cVarArr;
    }

    @Override // b.o.e
    public void d(g gVar, d.a aVar) {
        k kVar = new k();
        for (c cVar : this.f146a) {
            cVar.a(gVar, aVar, false, kVar);
        }
        for (c cVar2 : this.f146a) {
            cVar2.a(gVar, aVar, true, kVar);
        }
    }
}

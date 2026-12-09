package c.b.a.m.u;

import c.b.a.m.u.i;
import c.b.a.m.u.l;
import c.b.a.m.v.n;
import c.b.a.m.w.h.f;
import c.b.a.p.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class h<Transcode> {

    /* renamed from: a, reason: collision with root package name */
    public final List<n.a<?>> f1418a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final List<c.b.a.m.m> f1419b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public c.b.a.d f1420c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public i.d h;
    public c.b.a.m.o i;
    public Map<Class<?>, c.b.a.m.s<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public c.b.a.m.m n;
    public c.b.a.f o;
    public k p;
    public boolean q;
    public boolean r;

    public List<c.b.a.m.m> a() {
        if (!this.m) {
            this.m = true;
            this.f1419b.clear();
            List<n.a<?>> c2 = c();
            int size = c2.size();
            for (int i = 0; i < size; i++) {
                n.a<?> aVar = c2.get(i);
                if (!this.f1419b.contains(aVar.f1520a)) {
                    this.f1419b.add(aVar.f1520a);
                }
                for (int i2 = 0; i2 < aVar.f1521b.size(); i2++) {
                    if (!this.f1419b.contains(aVar.f1521b.get(i2))) {
                        this.f1419b.add(aVar.f1521b.get(i2));
                    }
                }
            }
        }
        return this.f1419b;
    }

    public c.b.a.m.u.d0.a b() {
        return ((l.c) this.h).a();
    }

    public List<n.a<?>> c() {
        if (!this.l) {
            this.l = true;
            this.f1418a.clear();
            List f = this.f1420c.f1258b.f(this.d);
            int size = f.size();
            for (int i = 0; i < size; i++) {
                n.a<?> a2 = ((c.b.a.m.v.n) f.get(i)).a(this.d, this.e, this.f, this.i);
                if (a2 != null) {
                    this.f1418a.add(a2);
                }
            }
        }
        return this.f1418a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <Data> u<Data, ?, Transcode> d(Class<Data> cls) {
        u<Data, ?, Transcode> uVar;
        ArrayList arrayList;
        c.b.a.m.w.h.e eVar;
        c.b.a.m.w.h.e eVar2;
        c.b.a.g gVar = this.f1420c.f1258b;
        Class<?> cls2 = this.g;
        Class<Transcode> cls3 = this.k;
        c.b.a.p.c cVar = gVar.i;
        c.b.a.s.i andSet = cVar.f1697b.getAndSet(null);
        if (andSet == null) {
            andSet = new c.b.a.s.i();
        }
        andSet.f1758a = cls;
        andSet.f1759b = cls2;
        andSet.f1760c = cls3;
        synchronized (cVar.f1696a) {
            uVar = (u) cVar.f1696a.getOrDefault(andSet, null);
        }
        cVar.f1697b.set(andSet);
        Objects.requireNonNull(gVar.i);
        if (c.b.a.p.c.f1695c.equals(uVar)) {
            return null;
        }
        if (uVar != null) {
            return uVar;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) gVar.f1266c.b(cls, cls2)).iterator();
        while (it.hasNext()) {
            Class<?> cls4 = (Class) it.next();
            Iterator it2 = ((ArrayList) gVar.f.a(cls4, cls3)).iterator();
            while (it2.hasNext()) {
                Class<?> cls5 = (Class) it2.next();
                c.b.a.p.e eVar3 = gVar.f1266c;
                synchronized (eVar3) {
                    arrayList = new ArrayList();
                    Iterator<String> it3 = eVar3.f1700a.iterator();
                    while (it3.hasNext()) {
                        List<e.a<?, ?>> list = eVar3.f1701b.get(it3.next());
                        if (list != null) {
                            for (e.a<?, ?> aVar : list) {
                                if (aVar.a(cls, cls4)) {
                                    arrayList.add(aVar.f1704c);
                                }
                            }
                        }
                    }
                }
                c.b.a.m.w.h.f fVar = gVar.f;
                synchronized (fVar) {
                    if (!cls5.isAssignableFrom(cls4)) {
                        for (f.a<?, ?> aVar2 : fVar.f1669a) {
                            if (aVar2.a(cls4, cls5)) {
                                eVar = aVar2.f1672c;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                    }
                    eVar = c.b.a.m.w.h.g.f1673a;
                    eVar2 = eVar;
                }
                arrayList2.add(new j(cls, cls4, cls5, arrayList, eVar2, gVar.j));
            }
        }
        u<Data, ?, Transcode> uVar2 = arrayList2.isEmpty() ? null : new u<>(cls, cls2, cls3, arrayList2, gVar.j);
        c.b.a.p.c cVar2 = gVar.i;
        synchronized (cVar2.f1696a) {
            cVar2.f1696a.put(new c.b.a.s.i(cls, cls2, cls3), uVar2 != null ? uVar2 : c.b.a.p.c.f1695c);
        }
        return uVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r1 = (c.b.a.m.d<X>) r3.f1693b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <X> c.b.a.m.d<X> e(X r6) {
        /*
            r5 = this;
            c.b.a.d r0 = r5.f1420c
            c.b.a.g r0 = r0.f1258b
            c.b.a.p.a r0 = r0.f1265b
            java.lang.Class r1 = r6.getClass()
            monitor-enter(r0)
            java.util.List<c.b.a.p.a$a<?>> r2 = r0.f1691a     // Catch: java.lang.Throwable -> L37
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L37
        L11:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L37
            if (r3 == 0) goto L28
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L37
            c.b.a.p.a$a r3 = (c.b.a.p.a.C0069a) r3     // Catch: java.lang.Throwable -> L37
            java.lang.Class<T> r4 = r3.f1692a     // Catch: java.lang.Throwable -> L37
            boolean r4 = r4.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L11
            c.b.a.m.d<T> r1 = r3.f1693b     // Catch: java.lang.Throwable -> L37
            goto L29
        L28:
            r1 = 0
        L29:
            monitor-exit(r0)
            if (r1 == 0) goto L2d
            return r1
        L2d:
            c.b.a.g$e r0 = new c.b.a.g$e
            java.lang.Class r6 = r6.getClass()
            r0.<init>(r6)
            throw r0
        L37:
            r6 = move-exception
            monitor-exit(r0)
            goto L3b
        L3a:
            throw r6
        L3b:
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.u.h.e(java.lang.Object):c.b.a.m.d");
    }

    public <Z> c.b.a.m.s<Z> f(Class<Z> cls) {
        c.b.a.m.s<Z> sVar = (c.b.a.m.s) this.j.get(cls);
        if (sVar == null) {
            Iterator<Map.Entry<Class<?>, c.b.a.m.s<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, c.b.a.m.s<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    sVar = (c.b.a.m.s) next.getValue();
                    break;
                }
            }
        }
        if (sVar != null) {
            return sVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return (c.b.a.m.w.b) c.b.a.m.w.b.f1574b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean g(Class<?> cls) {
        return d(cls) != null;
    }
}

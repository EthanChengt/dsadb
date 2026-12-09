package c.b.a.m.u;

import c.b.a.m.t.d;
import c.b.a.m.u.g;
import c.b.a.m.v.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class x implements g, d.a<Object> {

    /* renamed from: b, reason: collision with root package name */
    public final g.a f1481b;

    /* renamed from: c, reason: collision with root package name */
    public final h<?> f1482c;
    public int d;
    public int e = -1;
    public c.b.a.m.m f;
    public List<c.b.a.m.v.n<File, ?>> g;
    public int h;
    public volatile n.a<?> i;
    public File j;
    public y k;

    public x(h<?> hVar, g.a aVar) {
        this.f1482c = hVar;
        this.f1481b = aVar;
    }

    @Override // c.b.a.m.u.g
    public boolean a() {
        List<Class<?>> orDefault;
        List<Class<?>> d;
        List<c.b.a.m.m> a2 = this.f1482c.a();
        if (a2.isEmpty()) {
            return false;
        }
        h<?> hVar = this.f1482c;
        c.b.a.g gVar = hVar.f1420c.f1258b;
        Class<?> cls = hVar.d.getClass();
        Class<?> cls2 = hVar.g;
        Class<?> cls3 = hVar.k;
        c.b.a.p.d dVar = gVar.h;
        c.b.a.s.i andSet = dVar.f1698a.getAndSet(null);
        if (andSet == null) {
            andSet = new c.b.a.s.i(cls, cls2, cls3);
        } else {
            andSet.f1758a = cls;
            andSet.f1759b = cls2;
            andSet.f1760c = cls3;
        }
        synchronized (dVar.f1699b) {
            orDefault = dVar.f1699b.getOrDefault(andSet, null);
        }
        dVar.f1698a.set(andSet);
        List<Class<?>> list = orDefault;
        if (orDefault == null) {
            ArrayList arrayList = new ArrayList();
            c.b.a.m.v.p pVar = gVar.f1264a;
            synchronized (pVar) {
                d = pVar.f1523a.d(cls);
            }
            Iterator it = ((ArrayList) d).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ArrayList) gVar.f1266c.b((Class) it.next(), cls2)).iterator();
                while (it2.hasNext()) {
                    Class cls4 = (Class) it2.next();
                    if (!((ArrayList) gVar.f.a(cls4, cls3)).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            c.b.a.p.d dVar2 = gVar.h;
            List<Class<?>> unmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (dVar2.f1699b) {
                dVar2.f1699b.put(new c.b.a.s.i(cls, cls2, cls3), unmodifiableList);
            }
            list = arrayList;
        }
        if (list.isEmpty()) {
            if (File.class.equals(this.f1482c.k)) {
                return false;
            }
            StringBuilder e = c.a.a.a.a.e("Failed to find any load path from ");
            e.append(this.f1482c.d.getClass());
            e.append(" to ");
            e.append(this.f1482c.k);
            throw new IllegalStateException(e.toString());
        }
        while (true) {
            List<c.b.a.m.v.n<File, ?>> list2 = this.g;
            if (list2 != null) {
                if (this.h < list2.size()) {
                    this.i = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.h < this.g.size())) {
                            break;
                        }
                        List<c.b.a.m.v.n<File, ?>> list3 = this.g;
                        int i = this.h;
                        this.h = i + 1;
                        c.b.a.m.v.n<File, ?> nVar = list3.get(i);
                        File file = this.j;
                        h<?> hVar2 = this.f1482c;
                        this.i = nVar.a(file, hVar2.e, hVar2.f, hVar2.i);
                        if (this.i != null && this.f1482c.g(this.i.f1522c.a())) {
                            this.i.f1522c.e(this.f1482c.o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i2 = this.e + 1;
            this.e = i2;
            if (i2 >= list.size()) {
                int i3 = this.d + 1;
                this.d = i3;
                if (i3 >= a2.size()) {
                    return false;
                }
                this.e = 0;
            }
            c.b.a.m.m mVar = a2.get(this.d);
            Class<?> cls5 = list.get(this.e);
            c.b.a.m.s<Z> f = this.f1482c.f(cls5);
            h<?> hVar3 = this.f1482c;
            this.k = new y(hVar3.f1420c.f1257a, mVar, hVar3.n, hVar3.e, hVar3.f, f, cls5, hVar3.i);
            File b2 = hVar3.b().b(this.k);
            this.j = b2;
            if (b2 != null) {
                this.f = mVar;
                this.g = this.f1482c.f1420c.f1258b.f(b2);
                this.h = 0;
            }
        }
    }

    @Override // c.b.a.m.u.g
    public void cancel() {
        n.a<?> aVar = this.i;
        if (aVar != null) {
            aVar.f1522c.cancel();
        }
    }

    @Override // c.b.a.m.t.d.a
    public void d(Exception exc) {
        this.f1481b.d(this.k, exc, this.i.f1522c, c.b.a.m.a.RESOURCE_DISK_CACHE);
    }

    @Override // c.b.a.m.t.d.a
    public void f(Object obj) {
        this.f1481b.c(this.f, obj, this.i.f1522c, c.b.a.m.a.RESOURCE_DISK_CACHE, this.k);
    }
}

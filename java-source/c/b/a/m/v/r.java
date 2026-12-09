package c.b.a.m.v;

import c.b.a.g;
import c.b.a.m.v.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public class r {
    public static final c e = new c();
    public static final n<Object, Object> f = new a();

    /* renamed from: a, reason: collision with root package name */
    public final List<b<?, ?>> f1531a;

    /* renamed from: b, reason: collision with root package name */
    public final c f1532b;

    /* renamed from: c, reason: collision with root package name */
    public final Set<b<?, ?>> f1533c;
    public final b.h.i.c<List<Throwable>> d;

    public static class a implements n<Object, Object> {
        @Override // c.b.a.m.v.n
        public n.a<Object> a(Object obj, int i, int i2, c.b.a.m.o oVar) {
            return null;
        }

        @Override // c.b.a.m.v.n
        public boolean b(Object obj) {
            return false;
        }
    }

    public static class b<Model, Data> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<Model> f1534a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<Data> f1535b;

        /* renamed from: c, reason: collision with root package name */
        public final o<? extends Model, ? extends Data> f1536c;

        public b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
            this.f1534a = cls;
            this.f1535b = cls2;
            this.f1536c = oVar;
        }
    }

    public static class c {
    }

    public r(b.h.i.c<List<Throwable>> cVar) {
        c cVar2 = e;
        this.f1531a = new ArrayList();
        this.f1533c = new HashSet();
        this.d = cVar;
        this.f1532b = cVar2;
    }

    public final <Model, Data> n<Model, Data> a(b<?, ?> bVar) {
        n<Model, Data> nVar = (n<Model, Data>) bVar.f1536c.b(this);
        Objects.requireNonNull(nVar, "Argument must not be null");
        return nVar;
    }

    public synchronized <Model, Data> n<Model, Data> b(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.f1531a) {
                if (this.f1533c.contains(bVar)) {
                    z = true;
                } else if (bVar.f1534a.isAssignableFrom(cls) && bVar.f1535b.isAssignableFrom(cls2)) {
                    this.f1533c.add(bVar);
                    arrayList.add(a(bVar));
                    this.f1533c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.f1532b;
                b.h.i.c<List<Throwable>> cVar2 = this.d;
                Objects.requireNonNull(cVar);
                return new q(arrayList, cVar2);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (z) {
                return (n<Model, Data>) f;
            }
            throw new g.c((Class<?>) cls, (Class<?>) cls2);
        } catch (Throwable th) {
            this.f1533c.clear();
            throw th;
        }
    }

    public synchronized <Model> List<n<Model, ?>> c(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f1531a) {
                if (!this.f1533c.contains(bVar) && bVar.f1534a.isAssignableFrom(cls)) {
                    this.f1533c.add(bVar);
                    n<? extends Object, ? extends Object> b2 = bVar.f1536c.b(this);
                    Objects.requireNonNull(b2, "Argument must not be null");
                    arrayList.add(b2);
                    this.f1533c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f1533c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized List<Class<?>> d(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f1531a) {
            if (!arrayList.contains(bVar.f1535b) && bVar.f1534a.isAssignableFrom(cls)) {
                arrayList.add(bVar.f1535b);
            }
        }
        return arrayList;
    }
}

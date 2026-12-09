package c.b.a.m.v;

import c.b.a.m.t.d;
import c.b.a.m.v.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class q<Model, Data> implements n<Model, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final List<n<Model, Data>> f1527a;

    /* renamed from: b, reason: collision with root package name */
    public final b.h.i.c<List<Throwable>> f1528b;

    public static class a<Data> implements c.b.a.m.t.d<Data>, d.a<Data> {

        /* renamed from: b, reason: collision with root package name */
        public final List<c.b.a.m.t.d<Data>> f1529b;

        /* renamed from: c, reason: collision with root package name */
        public final b.h.i.c<List<Throwable>> f1530c;
        public int d;
        public c.b.a.f e;
        public d.a<? super Data> f;
        public List<Throwable> g;
        public boolean h;

        public a(List<c.b.a.m.t.d<Data>> list, b.h.i.c<List<Throwable>> cVar) {
            this.f1530c = cVar;
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Must not be empty.");
            }
            this.f1529b = list;
            this.d = 0;
        }

        @Override // c.b.a.m.t.d
        public Class<Data> a() {
            return this.f1529b.get(0).a();
        }

        @Override // c.b.a.m.t.d
        public void b() {
            List<Throwable> list = this.g;
            if (list != null) {
                this.f1530c.a(list);
            }
            this.g = null;
            Iterator<c.b.a.m.t.d<Data>> it = this.f1529b.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // c.b.a.m.t.d
        public c.b.a.m.a c() {
            return this.f1529b.get(0).c();
        }

        @Override // c.b.a.m.t.d
        public void cancel() {
            this.h = true;
            Iterator<c.b.a.m.t.d<Data>> it = this.f1529b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // c.b.a.m.t.d.a
        public void d(Exception exc) {
            List<Throwable> list = this.g;
            Objects.requireNonNull(list, "Argument must not be null");
            list.add(exc);
            g();
        }

        @Override // c.b.a.m.t.d
        public void e(c.b.a.f fVar, d.a<? super Data> aVar) {
            this.e = fVar;
            this.f = aVar;
            this.g = this.f1530c.b();
            this.f1529b.get(this.d).e(fVar, this);
            if (this.h) {
                cancel();
            }
        }

        @Override // c.b.a.m.t.d.a
        public void f(Data data) {
            if (data != null) {
                this.f.f(data);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.h) {
                return;
            }
            if (this.d < this.f1529b.size() - 1) {
                this.d++;
                e(this.e, this.f);
            } else {
                Objects.requireNonNull(this.g, "Argument must not be null");
                this.f.d(new c.b.a.m.u.r("Fetch failed", new ArrayList(this.g)));
            }
        }
    }

    public q(List<n<Model, Data>> list, b.h.i.c<List<Throwable>> cVar) {
        this.f1527a = list;
        this.f1528b = cVar;
    }

    @Override // c.b.a.m.v.n
    public n.a<Data> a(Model model, int i, int i2, c.b.a.m.o oVar) {
        n.a<Data> a2;
        int size = this.f1527a.size();
        ArrayList arrayList = new ArrayList(size);
        c.b.a.m.m mVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            n<Model, Data> nVar = this.f1527a.get(i3);
            if (nVar.b(model) && (a2 = nVar.a(model, i, i2, oVar)) != null) {
                mVar = a2.f1520a;
                arrayList.add(a2.f1522c);
            }
        }
        if (arrayList.isEmpty() || mVar == null) {
            return null;
        }
        return new n.a<>(mVar, new a(arrayList, this.f1528b));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Model model) {
        Iterator<n<Model, Data>> it = this.f1527a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("MultiModelLoader{modelLoaders=");
        e.append(Arrays.toString(this.f1527a.toArray()));
        e.append('}');
        return e.toString();
    }
}

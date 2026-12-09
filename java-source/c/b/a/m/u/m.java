package c.b.a.m.u;

import c.b.a.m.u.i;
import c.b.a.m.u.q;
import c.b.a.s.k.a;
import c.b.a.s.k.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class m<R> implements i.a<R>, a.d {
    public static final c A = new c();

    /* renamed from: b, reason: collision with root package name */
    public final e f1457b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.s.k.d f1458c;
    public final q.a d;
    public final b.h.i.c<m<?>> e;
    public final c f;
    public final n g;
    public final c.b.a.m.u.e0.a h;
    public final c.b.a.m.u.e0.a i;
    public final c.b.a.m.u.e0.a j;
    public final c.b.a.m.u.e0.a k;
    public final AtomicInteger l;
    public c.b.a.m.m m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public w<?> r;
    public c.b.a.m.a s;
    public boolean t;
    public r u;
    public boolean v;
    public q<?> w;
    public i<R> x;
    public volatile boolean y;
    public boolean z;

    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final c.b.a.q.g f1459b;

        public a(c.b.a.q.g gVar) {
            this.f1459b = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b.a.q.h hVar = (c.b.a.q.h) this.f1459b;
            hVar.f1716b.a();
            synchronized (hVar.f1717c) {
                synchronized (m.this) {
                    if (m.this.f1457b.f1465b.contains(new d(this.f1459b, c.b.a.s.e.f1749b))) {
                        m mVar = m.this;
                        c.b.a.q.g gVar = this.f1459b;
                        Objects.requireNonNull(mVar);
                        try {
                            ((c.b.a.q.h) gVar).o(mVar.u, 5);
                        } catch (Throwable th) {
                            throw new c.b.a.m.u.c(th);
                        }
                    }
                    m.this.d();
                }
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final c.b.a.q.g f1461b;

        public b(c.b.a.q.g gVar) {
            this.f1461b = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b.a.q.h hVar = (c.b.a.q.h) this.f1461b;
            hVar.f1716b.a();
            synchronized (hVar.f1717c) {
                synchronized (m.this) {
                    if (m.this.f1457b.f1465b.contains(new d(this.f1461b, c.b.a.s.e.f1749b))) {
                        m.this.w.a();
                        m mVar = m.this;
                        c.b.a.q.g gVar = this.f1461b;
                        Objects.requireNonNull(mVar);
                        try {
                            ((c.b.a.q.h) gVar).p(mVar.w, mVar.s, mVar.z);
                            m.this.h(this.f1461b);
                        } catch (Throwable th) {
                            throw new c.b.a.m.u.c(th);
                        }
                    }
                    m.this.d();
                }
            }
        }
    }

    public static class c {
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.q.g f1463a;

        /* renamed from: b, reason: collision with root package name */
        public final Executor f1464b;

        public d(c.b.a.q.g gVar, Executor executor) {
            this.f1463a = gVar;
            this.f1464b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f1463a.equals(((d) obj).f1463a);
            }
            return false;
        }

        public int hashCode() {
            return this.f1463a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {

        /* renamed from: b, reason: collision with root package name */
        public final List<d> f1465b = new ArrayList(2);

        public boolean isEmpty() {
            return this.f1465b.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f1465b.iterator();
        }
    }

    public m(c.b.a.m.u.e0.a aVar, c.b.a.m.u.e0.a aVar2, c.b.a.m.u.e0.a aVar3, c.b.a.m.u.e0.a aVar4, n nVar, q.a aVar5, b.h.i.c<m<?>> cVar) {
        c cVar2 = A;
        this.f1457b = new e();
        this.f1458c = new d.b();
        this.l = new AtomicInteger();
        this.h = aVar;
        this.i = aVar2;
        this.j = aVar3;
        this.k = aVar4;
        this.g = nVar;
        this.d = aVar5;
        this.e = cVar;
        this.f = cVar2;
    }

    @Override // c.b.a.s.k.a.d
    public c.b.a.s.k.d a() {
        return this.f1458c;
    }

    public synchronized void b(c.b.a.q.g gVar, Executor executor) {
        Runnable aVar;
        this.f1458c.a();
        this.f1457b.f1465b.add(new d(gVar, executor));
        boolean z = true;
        if (this.t) {
            e(1);
            aVar = new b(gVar);
        } else if (this.v) {
            e(1);
            aVar = new a(gVar);
        } else {
            if (this.y) {
                z = false;
            }
            b.s.m.b(z, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(aVar);
    }

    public void c() {
        if (f()) {
            return;
        }
        this.y = true;
        i<R> iVar = this.x;
        iVar.F = true;
        g gVar = iVar.D;
        if (gVar != null) {
            gVar.cancel();
        }
        n nVar = this.g;
        c.b.a.m.m mVar = this.m;
        l lVar = (l) nVar;
        synchronized (lVar) {
            t tVar = lVar.f1441a;
            Objects.requireNonNull(tVar);
            Map<c.b.a.m.m, m<?>> a2 = tVar.a(this.q);
            if (equals(a2.get(mVar))) {
                a2.remove(mVar);
            }
        }
    }

    public void d() {
        q<?> qVar;
        synchronized (this) {
            this.f1458c.a();
            b.s.m.b(f(), "Not yet complete!");
            int decrementAndGet = this.l.decrementAndGet();
            b.s.m.b(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                qVar = this.w;
                g();
            } else {
                qVar = null;
            }
        }
        if (qVar != null) {
            qVar.f();
        }
    }

    public synchronized void e(int i) {
        q<?> qVar;
        b.s.m.b(f(), "Not yet complete!");
        if (this.l.getAndAdd(i) == 0 && (qVar = this.w) != null) {
            qVar.a();
        }
    }

    public final boolean f() {
        return this.v || this.t || this.y;
    }

    public final synchronized void g() {
        boolean a2;
        if (this.m == null) {
            throw new IllegalArgumentException();
        }
        this.f1457b.f1465b.clear();
        this.m = null;
        this.w = null;
        this.r = null;
        this.v = false;
        this.y = false;
        this.t = false;
        this.z = false;
        i<R> iVar = this.x;
        i.e eVar = iVar.h;
        synchronized (eVar) {
            eVar.f1428a = true;
            a2 = eVar.a(false);
        }
        if (a2) {
            iVar.l();
        }
        this.x = null;
        this.u = null;
        this.s = null;
        this.e.a(this);
    }

    public synchronized void h(c.b.a.q.g gVar) {
        boolean z;
        this.f1458c.a();
        this.f1457b.f1465b.remove(new d(gVar, c.b.a.s.e.f1749b));
        if (this.f1457b.isEmpty()) {
            c();
            if (!this.t && !this.v) {
                z = false;
                if (z && this.l.get() == 0) {
                    g();
                }
            }
            z = true;
            if (z) {
                g();
            }
        }
    }

    public void i(i<?> iVar) {
        (this.o ? this.j : this.p ? this.k : this.i).f1408a.execute(iVar);
    }
}

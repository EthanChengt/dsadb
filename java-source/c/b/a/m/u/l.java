package c.b.a.m.u;

import android.os.SystemClock;
import android.util.Log;
import c.b.a.m.u.a;
import c.b.a.m.u.d0.a;
import c.b.a.m.u.d0.i;
import c.b.a.m.u.i;
import c.b.a.m.u.q;
import c.b.a.s.g;
import c.b.a.s.k.a;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class l implements n, i.a, q.a {
    public static final boolean i = Log.isLoggable("Engine", 2);

    /* renamed from: a, reason: collision with root package name */
    public final t f1441a;

    /* renamed from: b, reason: collision with root package name */
    public final p f1442b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.u.d0.i f1443c;
    public final b d;
    public final z e;
    public final c f;
    public final a g;
    public final c.b.a.m.u.a h;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final i.d f1444a;

        /* renamed from: b, reason: collision with root package name */
        public final b.h.i.c<i<?>> f1445b = c.b.a.s.k.a.a(150, new C0058a());

        /* renamed from: c, reason: collision with root package name */
        public int f1446c;

        /* renamed from: c.b.a.m.u.l$a$a, reason: collision with other inner class name */
        public class C0058a implements a.b<i<?>> {
            public C0058a() {
            }

            @Override // c.b.a.s.k.a.b
            public i<?> a() {
                a aVar = a.this;
                return new i<>(aVar.f1444a, aVar.f1445b);
            }
        }

        public a(i.d dVar) {
            this.f1444a = dVar;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.m.u.e0.a f1448a;

        /* renamed from: b, reason: collision with root package name */
        public final c.b.a.m.u.e0.a f1449b;

        /* renamed from: c, reason: collision with root package name */
        public final c.b.a.m.u.e0.a f1450c;
        public final c.b.a.m.u.e0.a d;
        public final n e;
        public final q.a f;
        public final b.h.i.c<m<?>> g = c.b.a.s.k.a.a(150, new a());

        public class a implements a.b<m<?>> {
            public a() {
            }

            @Override // c.b.a.s.k.a.b
            public m<?> a() {
                b bVar = b.this;
                return new m<>(bVar.f1448a, bVar.f1449b, bVar.f1450c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(c.b.a.m.u.e0.a aVar, c.b.a.m.u.e0.a aVar2, c.b.a.m.u.e0.a aVar3, c.b.a.m.u.e0.a aVar4, n nVar, q.a aVar5) {
            this.f1448a = aVar;
            this.f1449b = aVar2;
            this.f1450c = aVar3;
            this.d = aVar4;
            this.e = nVar;
            this.f = aVar5;
        }
    }

    public static class c implements i.d {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0054a f1452a;

        /* renamed from: b, reason: collision with root package name */
        public volatile c.b.a.m.u.d0.a f1453b;

        public c(a.InterfaceC0054a interfaceC0054a) {
            this.f1452a = interfaceC0054a;
        }

        public c.b.a.m.u.d0.a a() {
            if (this.f1453b == null) {
                synchronized (this) {
                    if (this.f1453b == null) {
                        c.b.a.m.u.d0.d dVar = (c.b.a.m.u.d0.d) this.f1452a;
                        c.b.a.m.u.d0.f fVar = (c.b.a.m.u.d0.f) dVar.f1387b;
                        File cacheDir = fVar.f1391a.getCacheDir();
                        c.b.a.m.u.d0.e eVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else if (fVar.f1392b != null) {
                            cacheDir = new File(cacheDir, fVar.f1392b);
                        }
                        if (cacheDir != null && (cacheDir.isDirectory() || cacheDir.mkdirs())) {
                            eVar = new c.b.a.m.u.d0.e(cacheDir, dVar.f1386a);
                        }
                        this.f1453b = eVar;
                    }
                    if (this.f1453b == null) {
                        this.f1453b = new c.b.a.m.u.d0.b();
                    }
                }
            }
            return this.f1453b;
        }
    }

    public class d {

        /* renamed from: a, reason: collision with root package name */
        public final m<?> f1454a;

        /* renamed from: b, reason: collision with root package name */
        public final c.b.a.q.g f1455b;

        public d(c.b.a.q.g gVar, m<?> mVar) {
            this.f1455b = gVar;
            this.f1454a = mVar;
        }
    }

    public l(c.b.a.m.u.d0.i iVar, a.InterfaceC0054a interfaceC0054a, c.b.a.m.u.e0.a aVar, c.b.a.m.u.e0.a aVar2, c.b.a.m.u.e0.a aVar3, c.b.a.m.u.e0.a aVar4, boolean z) {
        this.f1443c = iVar;
        c cVar = new c(interfaceC0054a);
        this.f = cVar;
        c.b.a.m.u.a aVar5 = new c.b.a.m.u.a(z);
        this.h = aVar5;
        synchronized (this) {
            synchronized (aVar5) {
                aVar5.d = this;
            }
        }
        this.f1442b = new p();
        this.f1441a = new t();
        this.d = new b(aVar, aVar2, aVar3, aVar4, this, this);
        this.g = new a(cVar);
        this.e = new z();
        ((c.b.a.m.u.d0.h) iVar).d = this;
    }

    public static void d(String str, long j, c.b.a.m.m mVar) {
        Log.v("Engine", str + " in " + c.b.a.s.f.a(j) + "ms, key: " + mVar);
    }

    @Override // c.b.a.m.u.q.a
    public void a(c.b.a.m.m mVar, q<?> qVar) {
        c.b.a.m.u.a aVar = this.h;
        synchronized (aVar) {
            a.b remove = aVar.f1346b.remove(mVar);
            if (remove != null) {
                remove.f1351c = null;
                remove.clear();
            }
        }
        if (qVar.f1468b) {
            ((c.b.a.m.u.d0.h) this.f1443c).d(mVar, qVar);
        } else {
            this.e.a(qVar, false);
        }
    }

    public <R> d b(c.b.a.d dVar, Object obj, c.b.a.m.m mVar, int i2, int i3, Class<?> cls, Class<R> cls2, c.b.a.f fVar, k kVar, Map<Class<?>, c.b.a.m.s<?>> map, boolean z, boolean z2, c.b.a.m.o oVar, boolean z3, boolean z4, boolean z5, boolean z6, c.b.a.q.g gVar, Executor executor) {
        long j;
        if (i) {
            int i4 = c.b.a.s.f.f1751b;
            j = SystemClock.elapsedRealtimeNanos();
        } else {
            j = 0;
        }
        long j2 = j;
        Objects.requireNonNull(this.f1442b);
        o oVar2 = new o(obj, mVar, i2, i3, map, cls, cls2, oVar);
        synchronized (this) {
            q<?> c2 = c(oVar2, z3, j2);
            if (c2 == null) {
                return g(dVar, obj, mVar, i2, i3, cls, cls2, fVar, kVar, map, z, z2, oVar, z3, z4, z5, z6, gVar, executor, oVar2, j2);
            }
            ((c.b.a.q.h) gVar).p(c2, c.b.a.m.a.MEMORY_CACHE, false);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final q<?> c(o oVar, boolean z, long j) {
        q<?> qVar;
        w wVar;
        if (!z) {
            return null;
        }
        c.b.a.m.u.a aVar = this.h;
        synchronized (aVar) {
            a.b bVar = aVar.f1346b.get(oVar);
            if (bVar == null) {
                qVar = null;
            } else {
                qVar = bVar.get();
                if (qVar == null) {
                    aVar.b(bVar);
                }
            }
        }
        if (qVar != null) {
            qVar.a();
        }
        if (qVar != null) {
            if (i) {
                d("Loaded resource from active resources", j, oVar);
            }
            return qVar;
        }
        c.b.a.m.u.d0.h hVar = (c.b.a.m.u.d0.h) this.f1443c;
        synchronized (hVar) {
            g.a aVar2 = (g.a) hVar.f1752a.remove(oVar);
            if (aVar2 == null) {
                wVar = null;
            } else {
                hVar.f1754c -= aVar2.f1756b;
                wVar = aVar2.f1755a;
            }
        }
        w wVar2 = wVar;
        q<?> qVar2 = wVar2 == null ? null : wVar2 instanceof q ? (q) wVar2 : new q<>(wVar2, true, true, oVar, this);
        if (qVar2 != null) {
            qVar2.a();
            this.h.a(oVar, qVar2);
        }
        if (qVar2 == null) {
            return null;
        }
        if (i) {
            d("Loaded resource from cache", j, oVar);
        }
        return qVar2;
    }

    public synchronized void e(m<?> mVar, c.b.a.m.m mVar2, q<?> qVar) {
        if (qVar != null) {
            if (qVar.f1468b) {
                this.h.a(mVar2, qVar);
            }
        }
        t tVar = this.f1441a;
        Objects.requireNonNull(tVar);
        Map<c.b.a.m.m, m<?>> a2 = tVar.a(mVar.q);
        if (mVar.equals(a2.get(mVar2))) {
            a2.remove(mVar2);
        }
    }

    public void f(w<?> wVar) {
        if (!(wVar instanceof q)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((q) wVar).f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9 A[Catch: all -> 0x0113, TryCatch #0 {, blocks: (B:20:0x00d3, B:22:0x00df, B:27:0x00e9, B:28:0x00fc, B:36:0x00ec, B:38:0x00f0, B:39:0x00f3, B:41:0x00f7, B:42:0x00fa), top: B:19:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec A[Catch: all -> 0x0113, TryCatch #0 {, blocks: (B:20:0x00d3, B:22:0x00df, B:27:0x00e9, B:28:0x00fc, B:36:0x00ec, B:38:0x00f0, B:39:0x00f3, B:41:0x00f7, B:42:0x00fa), top: B:19:0x00d3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <R> c.b.a.m.u.l.d g(c.b.a.d r17, java.lang.Object r18, c.b.a.m.m r19, int r20, int r21, java.lang.Class<?> r22, java.lang.Class<R> r23, c.b.a.f r24, c.b.a.m.u.k r25, java.util.Map<java.lang.Class<?>, c.b.a.m.s<?>> r26, boolean r27, boolean r28, c.b.a.m.o r29, boolean r30, boolean r31, boolean r32, boolean r33, c.b.a.q.g r34, java.util.concurrent.Executor r35, c.b.a.m.u.o r36, long r37) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.u.l.g(c.b.a.d, java.lang.Object, c.b.a.m.m, int, int, java.lang.Class, java.lang.Class, c.b.a.f, c.b.a.m.u.k, java.util.Map, boolean, boolean, c.b.a.m.o, boolean, boolean, boolean, boolean, c.b.a.q.g, java.util.concurrent.Executor, c.b.a.m.u.o, long):c.b.a.m.u.l$d");
    }
}

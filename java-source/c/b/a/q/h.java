package c.b.a.q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import c.b.a.c;
import c.b.a.m.u.l;
import c.b.a.m.u.r;
import c.b.a.m.u.w;
import c.b.a.s.j;
import c.b.a.s.k.d;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class h<R> implements c, c.b.a.q.j.g, g {
    public static final boolean D = Log.isLoggable("Request", 2);
    public int A;
    public boolean B;
    public RuntimeException C;

    /* renamed from: a, reason: collision with root package name */
    public final String f1715a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.s.k.d f1716b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1717c;
    public final e<R> d;
    public final d e;
    public final Context f;
    public final c.b.a.d g;
    public final Object h;
    public final Class<R> i;
    public final c.b.a.q.a<?> j;
    public final int k;
    public final int l;
    public final c.b.a.f m;
    public final c.b.a.q.j.h<R> n;
    public final List<e<R>> o;
    public final c.b.a.q.k.c<? super R> p;
    public final Executor q;
    public w<R> r;
    public l.d s;
    public long t;
    public volatile l u;
    public a v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public int z;

    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public h(Context context, c.b.a.d dVar, Object obj, Object obj2, Class<R> cls, c.b.a.q.a<?> aVar, int i, int i2, c.b.a.f fVar, c.b.a.q.j.h<R> hVar, e<R> eVar, List<e<R>> list, d dVar2, l lVar, c.b.a.q.k.c<? super R> cVar, Executor executor) {
        this.f1715a = D ? String.valueOf(hashCode()) : null;
        this.f1716b = new d.b();
        this.f1717c = obj;
        this.f = context;
        this.g = dVar;
        this.h = obj2;
        this.i = cls;
        this.j = aVar;
        this.k = i;
        this.l = i2;
        this.m = fVar;
        this.n = hVar;
        this.d = eVar;
        this.o = list;
        this.e = dVar2;
        this.u = lVar;
        this.p = cVar;
        this.q = executor;
        this.v = a.PENDING;
        if (this.C == null && dVar.h.f1260a.containsKey(c.C0048c.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // c.b.a.q.c
    public boolean a() {
        boolean z;
        synchronized (this.f1717c) {
            z = this.v == a.COMPLETE;
        }
        return z;
    }

    @Override // c.b.a.q.j.g
    public void b(int i, int i2) {
        Object obj;
        int i3 = i;
        this.f1716b.a();
        Object obj2 = this.f1717c;
        synchronized (obj2) {
            try {
                boolean z = D;
                if (z) {
                    n("Got onSizeReady in " + c.b.a.s.f.a(this.t));
                }
                if (this.v == a.WAITING_FOR_SIZE) {
                    a aVar = a.RUNNING;
                    this.v = aVar;
                    float f = this.j.f1709c;
                    if (i3 != Integer.MIN_VALUE) {
                        i3 = Math.round(i3 * f);
                    }
                    this.z = i3;
                    this.A = i2 == Integer.MIN_VALUE ? i2 : Math.round(f * i2);
                    if (z) {
                        n("finished setup for calling load in " + c.b.a.s.f.a(this.t));
                    }
                    l lVar = this.u;
                    c.b.a.d dVar = this.g;
                    Object obj3 = this.h;
                    c.b.a.q.a<?> aVar2 = this.j;
                    try {
                        obj = obj2;
                        try {
                            try {
                                this.s = lVar.b(dVar, obj3, aVar2.m, this.z, this.A, aVar2.t, this.i, this.m, aVar2.d, aVar2.s, aVar2.n, aVar2.z, aVar2.r, aVar2.j, aVar2.x, aVar2.A, aVar2.y, this, this.q);
                                if (this.v != aVar) {
                                    this.s = null;
                                }
                                if (z) {
                                    n("finished onSizeReady in " + c.b.a.s.f.a(this.t));
                                }
                            } catch (Throwable th) {
                                th = th;
                                while (true) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
    }

    public final void c() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0011, B:9:0x0013, B:11:0x001b, B:12:0x001f, B:14:0x0023, B:19:0x002f, B:20:0x0038, B:21:0x003a), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // c.b.a.q.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f1717c
            monitor-enter(r0)
            r5.c()     // Catch: java.lang.Throwable -> L43
            c.b.a.s.k.d r1 = r5.f1716b     // Catch: java.lang.Throwable -> L43
            r1.a()     // Catch: java.lang.Throwable -> L43
            c.b.a.q.h$a r1 = r5.v     // Catch: java.lang.Throwable -> L43
            c.b.a.q.h$a r2 = c.b.a.q.h.a.CLEARED     // Catch: java.lang.Throwable -> L43
            if (r1 != r2) goto L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            return
        L13:
            r5.d()     // Catch: java.lang.Throwable -> L43
            c.b.a.m.u.w<R> r1 = r5.r     // Catch: java.lang.Throwable -> L43
            r3 = 0
            if (r1 == 0) goto L1e
            r5.r = r3     // Catch: java.lang.Throwable -> L43
            goto L1f
        L1e:
            r1 = r3
        L1f:
            c.b.a.q.d r3 = r5.e     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L2c
            boolean r3 = r3.l(r5)     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L2a
            goto L2c
        L2a:
            r3 = 0
            goto L2d
        L2c:
            r3 = 1
        L2d:
            if (r3 == 0) goto L38
            c.b.a.q.j.h<R> r3 = r5.n     // Catch: java.lang.Throwable -> L43
            android.graphics.drawable.Drawable r4 = r5.k()     // Catch: java.lang.Throwable -> L43
            r3.g(r4)     // Catch: java.lang.Throwable -> L43
        L38:
            r5.v = r2     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L42
            c.b.a.m.u.l r0 = r5.u
            r0.f(r1)
        L42:
            return
        L43:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.q.h.clear():void");
    }

    public final void d() {
        c();
        this.f1716b.a();
        this.n.a(this);
        l.d dVar = this.s;
        if (dVar != null) {
            synchronized (l.this) {
                dVar.f1454a.h(dVar.f1455b);
            }
            this.s = null;
        }
    }

    @Override // c.b.a.q.c
    public void e() {
        synchronized (this.f1717c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    @Override // c.b.a.q.c
    public void f() {
        synchronized (this.f1717c) {
            c();
            this.f1716b.a();
            int i = c.b.a.s.f.f1751b;
            this.t = SystemClock.elapsedRealtimeNanos();
            if (this.h == null) {
                if (j.j(this.k, this.l)) {
                    this.z = this.k;
                    this.A = this.l;
                }
                o(new r("Received null model"), g() == null ? 5 : 3);
                return;
            }
            a aVar = this.v;
            a aVar2 = a.RUNNING;
            if (aVar == aVar2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (aVar == a.COMPLETE) {
                p(this.r, c.b.a.m.a.MEMORY_CACHE, false);
                return;
            }
            a aVar3 = a.WAITING_FOR_SIZE;
            this.v = aVar3;
            if (j.j(this.k, this.l)) {
                b(this.k, this.l);
            } else {
                this.n.h(this);
            }
            a aVar4 = this.v;
            if (aVar4 == aVar2 || aVar4 == aVar3) {
                d dVar = this.e;
                if (dVar == null || dVar.k(this)) {
                    this.n.b(k());
                }
            }
            if (D) {
                n("finished run method in " + c.b.a.s.f.a(this.t));
            }
        }
    }

    public final Drawable g() {
        int i;
        if (this.y == null) {
            c.b.a.q.a<?> aVar = this.j;
            Drawable drawable = aVar.p;
            this.y = drawable;
            if (drawable == null && (i = aVar.q) > 0) {
                this.y = m(i);
            }
        }
        return this.y;
    }

    @Override // c.b.a.q.c
    public boolean h(c cVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        c.b.a.q.a<?> aVar;
        c.b.a.f fVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        c.b.a.q.a<?> aVar2;
        c.b.a.f fVar2;
        int size2;
        if (!(cVar instanceof h)) {
            return false;
        }
        synchronized (this.f1717c) {
            i = this.k;
            i2 = this.l;
            obj = this.h;
            cls = this.i;
            aVar = this.j;
            fVar = this.m;
            List<e<R>> list = this.o;
            size = list != null ? list.size() : 0;
        }
        h hVar = (h) cVar;
        synchronized (hVar.f1717c) {
            i3 = hVar.k;
            i4 = hVar.l;
            obj2 = hVar.h;
            cls2 = hVar.i;
            aVar2 = hVar.j;
            fVar2 = hVar.m;
            List<e<R>> list2 = hVar.o;
            size2 = list2 != null ? list2.size() : 0;
        }
        if (i == i3 && i2 == i4) {
            char[] cArr = j.f1761a;
            if ((obj == null ? obj2 == null : obj instanceof c.b.a.m.v.l ? ((c.b.a.m.v.l) obj).a(obj2) : obj.equals(obj2)) && cls.equals(cls2) && aVar.equals(aVar2) && fVar == fVar2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    @Override // c.b.a.q.c
    public boolean i() {
        boolean z;
        synchronized (this.f1717c) {
            z = this.v == a.COMPLETE;
        }
        return z;
    }

    @Override // c.b.a.q.c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f1717c) {
            a aVar = this.v;
            z = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
        }
        return z;
    }

    @Override // c.b.a.q.c
    public boolean j() {
        boolean z;
        synchronized (this.f1717c) {
            z = this.v == a.CLEARED;
        }
        return z;
    }

    public final Drawable k() {
        int i;
        if (this.x == null) {
            c.b.a.q.a<?> aVar = this.j;
            Drawable drawable = aVar.h;
            this.x = drawable;
            if (drawable == null && (i = aVar.i) > 0) {
                this.x = m(i);
            }
        }
        return this.x;
    }

    public final boolean l() {
        d dVar = this.e;
        return dVar == null || !dVar.c().a();
    }

    public final Drawable m(int i) {
        Resources.Theme theme = this.j.v;
        if (theme == null) {
            theme = this.f.getTheme();
        }
        c.b.a.d dVar = this.g;
        return c.b.a.m.w.e.a.a(dVar, dVar, i, theme);
    }

    public final void n(String str) {
        Log.v("Request", str + " this: " + this.f1715a);
    }

    public final void o(r rVar, int i) {
        boolean z;
        this.f1716b.a();
        synchronized (this.f1717c) {
            Objects.requireNonNull(rVar);
            int i2 = this.g.i;
            if (i2 <= i) {
                Log.w("Glide", "Load failed for " + this.h + " with size [" + this.z + "x" + this.A + "]", rVar);
                if (i2 <= 4) {
                    rVar.e("Glide");
                }
            }
            this.s = null;
            this.v = a.FAILED;
            boolean z2 = true;
            this.B = true;
            try {
                List<e<R>> list = this.o;
                if (list != null) {
                    Iterator<e<R>> it = list.iterator();
                    z = false;
                    while (it.hasNext()) {
                        z |= it.next().b(rVar, this.h, this.n, l());
                    }
                } else {
                    z = false;
                }
                e<R> eVar = this.d;
                if (eVar == null || !eVar.b(rVar, this.h, this.n, l())) {
                    z2 = false;
                }
                if (!(z | z2)) {
                    r();
                }
                this.B = false;
                d dVar = this.e;
                if (dVar != null) {
                    dVar.d(this);
                }
            } catch (Throwable th) {
                this.B = false;
                throw th;
            }
        }
    }

    public void p(w<?> wVar, c.b.a.m.a aVar, boolean z) {
        this.f1716b.a();
        w<?> wVar2 = null;
        try {
            synchronized (this.f1717c) {
                try {
                    this.s = null;
                    if (wVar == null) {
                        o(new r("Expected to receive a Resource<R> with an object of " + this.i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object b2 = wVar.b();
                    try {
                        if (b2 != null && this.i.isAssignableFrom(b2.getClass())) {
                            d dVar = this.e;
                            if (dVar == null || dVar.b(this)) {
                                q(wVar, b2, aVar);
                                return;
                            }
                            this.r = null;
                            this.v = a.COMPLETE;
                            this.u.f(wVar);
                            return;
                        }
                        this.r = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.i);
                        sb.append(" but instead got ");
                        sb.append(b2 != null ? b2.getClass() : "");
                        sb.append("{");
                        sb.append(b2);
                        sb.append("} inside Resource{");
                        sb.append(wVar);
                        sb.append("}.");
                        sb.append(b2 != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        o(new r(sb.toString()), 5);
                        this.u.f(wVar);
                    } catch (Throwable th) {
                        wVar2 = wVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (wVar2 != null) {
                this.u.f(wVar2);
            }
            throw th3;
        }
    }

    public final void q(w wVar, Object obj, c.b.a.m.a aVar) {
        boolean z;
        boolean l = l();
        this.v = a.COMPLETE;
        this.r = wVar;
        if (this.g.i <= 3) {
            StringBuilder e = c.a.a.a.a.e("Finished loading ");
            e.append(obj.getClass().getSimpleName());
            e.append(" from ");
            e.append(aVar);
            e.append(" for ");
            e.append(this.h);
            e.append(" with size [");
            e.append(this.z);
            e.append("x");
            e.append(this.A);
            e.append("] in ");
            e.append(c.b.a.s.f.a(this.t));
            e.append(" ms");
            Log.d("Glide", e.toString());
        }
        boolean z2 = true;
        this.B = true;
        try {
            List<e<R>> list = this.o;
            if (list != null) {
                Iterator<e<R>> it = list.iterator();
                z = false;
                while (it.hasNext()) {
                    z |= it.next().a(obj, this.h, this.n, aVar, l);
                }
            } else {
                z = false;
            }
            e<R> eVar = this.d;
            if (eVar == null || !eVar.a(obj, this.h, this.n, aVar, l)) {
                z2 = false;
            }
            if (!(z2 | z)) {
                Objects.requireNonNull(this.p);
                this.n.c(obj, c.b.a.q.k.a.f1731a);
            }
            this.B = false;
            d dVar = this.e;
            if (dVar != null) {
                dVar.g(this);
            }
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    public final void r() {
        int i;
        d dVar = this.e;
        if (dVar == null || dVar.k(this)) {
            Drawable g = this.h == null ? g() : null;
            if (g == null) {
                if (this.w == null) {
                    c.b.a.q.a<?> aVar = this.j;
                    Drawable drawable = aVar.f;
                    this.w = drawable;
                    if (drawable == null && (i = aVar.g) > 0) {
                        this.w = m(i);
                    }
                }
                g = this.w;
            }
            if (g == null) {
                g = k();
            }
            this.n.d(g);
        }
    }
}

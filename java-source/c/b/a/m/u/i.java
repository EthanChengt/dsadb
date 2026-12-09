package c.b.a.m.u;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import c.b.a.m.t.e;
import c.b.a.m.u.g;
import c.b.a.m.u.j;
import c.b.a.m.u.l;
import c.b.a.m.u.m;
import c.b.a.m.u.q;
import c.b.a.s.k.a;
import c.b.a.s.k.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class i<R> implements g.a, Runnable, Comparable<i<?>>, a.d {
    public Object A;
    public c.b.a.m.a B;
    public c.b.a.m.t.d<?> C;
    public volatile c.b.a.m.u.g D;
    public volatile boolean E;
    public volatile boolean F;
    public boolean G;
    public final d e;
    public final b.h.i.c<i<?>> f;
    public c.b.a.d i;
    public c.b.a.m.m j;
    public c.b.a.f k;
    public o l;
    public int m;
    public int n;
    public k o;
    public c.b.a.m.o p;
    public a<R> q;
    public int r;
    public g s;
    public f t;
    public long u;
    public boolean v;
    public Object w;
    public Thread x;
    public c.b.a.m.m y;
    public c.b.a.m.m z;

    /* renamed from: b, reason: collision with root package name */
    public final h<R> f1421b = new h<>();

    /* renamed from: c, reason: collision with root package name */
    public final List<Throwable> f1422c = new ArrayList();
    public final c.b.a.s.k.d d = new d.b();
    public final c<?> g = new c<>();
    public final e h = new e();

    public interface a<R> {
    }

    public final class b<Z> implements j.a<Z> {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.m.a f1423a;

        public b(c.b.a.m.a aVar) {
            this.f1423a = aVar;
        }
    }

    public static class c<Z> {

        /* renamed from: a, reason: collision with root package name */
        public c.b.a.m.m f1425a;

        /* renamed from: b, reason: collision with root package name */
        public c.b.a.m.r<Z> f1426b;

        /* renamed from: c, reason: collision with root package name */
        public v<Z> f1427c;
    }

    public interface d {
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public boolean f1428a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f1429b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f1430c;

        public final boolean a(boolean z) {
            return (this.f1430c || z || this.f1429b) && this.f1428a;
        }
    }

    public enum f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public i(d dVar, b.h.i.c<i<?>> cVar) {
        this.e = dVar;
        this.f = cVar;
    }

    @Override // c.b.a.s.k.a.d
    public c.b.a.s.k.d a() {
        return this.d;
    }

    @Override // c.b.a.m.u.g.a
    public void b() {
        this.t = f.SWITCH_TO_SOURCE_SERVICE;
        ((m) this.q).i(this);
    }

    @Override // c.b.a.m.u.g.a
    public void c(c.b.a.m.m mVar, Object obj, c.b.a.m.t.d<?> dVar, c.b.a.m.a aVar, c.b.a.m.m mVar2) {
        this.y = mVar;
        this.A = obj;
        this.C = dVar;
        this.B = aVar;
        this.z = mVar2;
        this.G = mVar != this.f1421b.a().get(0);
        if (Thread.currentThread() == this.x) {
            g();
        } else {
            this.t = f.DECODE_DATA;
            ((m) this.q).i(this);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(i<?> iVar) {
        i<?> iVar2 = iVar;
        int ordinal = this.k.ordinal() - iVar2.k.ordinal();
        return ordinal == 0 ? this.r - iVar2.r : ordinal;
    }

    @Override // c.b.a.m.u.g.a
    public void d(c.b.a.m.m mVar, Exception exc, c.b.a.m.t.d<?> dVar, c.b.a.m.a aVar) {
        dVar.b();
        r rVar = new r("Fetching data failed", exc);
        Class<?> a2 = dVar.a();
        rVar.f1471c = mVar;
        rVar.d = aVar;
        rVar.e = a2;
        this.f1422c.add(rVar);
        if (Thread.currentThread() == this.x) {
            m();
        } else {
            this.t = f.SWITCH_TO_SOURCE_SERVICE;
            ((m) this.q).i(this);
        }
    }

    public final <Data> w<R> e(c.b.a.m.t.d<?> dVar, Data data, c.b.a.m.a aVar) {
        if (data == null) {
            return null;
        }
        try {
            int i = c.b.a.s.f.f1751b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            w<R> f2 = f(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                j("Decoded result " + f2, elapsedRealtimeNanos, null);
            }
            return f2;
        } finally {
            dVar.b();
        }
    }

    public final <Data> w<R> f(Data data, c.b.a.m.a aVar) {
        c.b.a.m.t.e<Data> b2;
        u<Data, ?, R> d2 = this.f1421b.d(data.getClass());
        c.b.a.m.o oVar = this.p;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = aVar == c.b.a.m.a.RESOURCE_DISK_CACHE || this.f1421b.r;
            c.b.a.m.n<Boolean> nVar = c.b.a.m.w.c.m.i;
            Boolean bool = (Boolean) oVar.c(nVar);
            if (bool == null || (bool.booleanValue() && !z)) {
                oVar = new c.b.a.m.o();
                oVar.d(this.p);
                oVar.f1318b.put(nVar, Boolean.valueOf(z));
            }
        }
        c.b.a.m.o oVar2 = oVar;
        c.b.a.m.t.f fVar = this.i.f1258b.e;
        synchronized (fVar) {
            e.a<?> aVar2 = fVar.f1326a.get(data.getClass());
            if (aVar2 == null) {
                Iterator<e.a<?>> it = fVar.f1326a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    e.a<?> next = it.next();
                    if (next.a().isAssignableFrom(data.getClass())) {
                        aVar2 = next;
                        break;
                    }
                }
            }
            if (aVar2 == null) {
                aVar2 = c.b.a.m.t.f.f1325b;
            }
            b2 = aVar2.b(data);
        }
        try {
            return d2.a(b2, oVar2, this.m, this.n, new b(aVar));
        } finally {
            b2.b();
        }
    }

    public final void g() {
        v vVar;
        boolean a2;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.u;
            StringBuilder e2 = c.a.a.a.a.e("data: ");
            e2.append(this.A);
            e2.append(", cache key: ");
            e2.append(this.y);
            e2.append(", fetcher: ");
            e2.append(this.C);
            j("Retrieved data", j, e2.toString());
        }
        v vVar2 = null;
        try {
            vVar = e(this.C, this.A, this.B);
        } catch (r e3) {
            c.b.a.m.m mVar = this.z;
            c.b.a.m.a aVar = this.B;
            e3.f1471c = mVar;
            e3.d = aVar;
            e3.e = null;
            this.f1422c.add(e3);
            vVar = null;
        }
        if (vVar == null) {
            m();
            return;
        }
        c.b.a.m.a aVar2 = this.B;
        boolean z = this.G;
        if (vVar instanceof s) {
            ((s) vVar).a();
        }
        if (this.g.f1427c != null) {
            vVar2 = v.f(vVar);
            vVar = vVar2;
        }
        o();
        m<?> mVar2 = (m) this.q;
        synchronized (mVar2) {
            mVar2.r = vVar;
            mVar2.s = aVar2;
            mVar2.z = z;
        }
        synchronized (mVar2) {
            mVar2.f1458c.a();
            if (mVar2.y) {
                mVar2.r.e();
                mVar2.g();
            } else {
                if (mVar2.f1457b.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (mVar2.t) {
                    throw new IllegalStateException("Already have resource");
                }
                m.c cVar = mVar2.f;
                w<?> wVar = mVar2.r;
                boolean z2 = mVar2.n;
                c.b.a.m.m mVar3 = mVar2.m;
                q.a aVar3 = mVar2.d;
                Objects.requireNonNull(cVar);
                mVar2.w = new q<>(wVar, z2, true, mVar3, aVar3);
                mVar2.t = true;
                m.e eVar = mVar2.f1457b;
                Objects.requireNonNull(eVar);
                ArrayList arrayList = new ArrayList(eVar.f1465b);
                mVar2.e(arrayList.size() + 1);
                ((l) mVar2.g).e(mVar2, mVar2.m, mVar2.w);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m.d dVar = (m.d) it.next();
                    dVar.f1464b.execute(new m.b(dVar.f1463a));
                }
                mVar2.d();
            }
        }
        this.s = g.ENCODE;
        try {
            c<?> cVar2 = this.g;
            if (cVar2.f1427c != null) {
                try {
                    ((l.c) this.e).a().a(cVar2.f1425a, new c.b.a.m.u.f(cVar2.f1426b, cVar2.f1427c, this.p));
                    cVar2.f1427c.g();
                } catch (Throwable th) {
                    cVar2.f1427c.g();
                    throw th;
                }
            }
            e eVar2 = this.h;
            synchronized (eVar2) {
                eVar2.f1429b = true;
                a2 = eVar2.a(false);
            }
            if (a2) {
                l();
            }
        } finally {
            if (vVar2 != null) {
                vVar2.g();
            }
        }
    }

    public final c.b.a.m.u.g h() {
        int ordinal = this.s.ordinal();
        if (ordinal == 1) {
            return new x(this.f1421b, this);
        }
        if (ordinal == 2) {
            return new c.b.a.m.u.d(this.f1421b, this);
        }
        if (ordinal == 3) {
            return new b0(this.f1421b, this);
        }
        if (ordinal == 5) {
            return null;
        }
        StringBuilder e2 = c.a.a.a.a.e("Unrecognized stage: ");
        e2.append(this.s);
        throw new IllegalStateException(e2.toString());
    }

    public final g i(g gVar) {
        g gVar2 = g.RESOURCE_CACHE;
        g gVar3 = g.DATA_CACHE;
        g gVar4 = g.FINISHED;
        int ordinal = gVar.ordinal();
        if (ordinal == 0) {
            return this.o.b() ? gVar2 : i(gVar2);
        }
        if (ordinal == 1) {
            return this.o.a() ? gVar3 : i(gVar3);
        }
        if (ordinal == 2) {
            return this.v ? gVar4 : g.SOURCE;
        }
        if (ordinal == 3 || ordinal == 5) {
            return gVar4;
        }
        throw new IllegalArgumentException("Unrecognized stage: " + gVar);
    }

    public final void j(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(c.b.a.s.f.a(j));
        sb.append(", load key: ");
        sb.append(this.l);
        sb.append(str2 != null ? c.a.a.a.a.o(", ", str2) : "");
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    public final void k() {
        boolean a2;
        o();
        r rVar = new r("Failed to load resource", new ArrayList(this.f1422c));
        m<?> mVar = (m) this.q;
        synchronized (mVar) {
            mVar.u = rVar;
        }
        synchronized (mVar) {
            mVar.f1458c.a();
            if (mVar.y) {
                mVar.g();
            } else {
                if (mVar.f1457b.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (mVar.v) {
                    throw new IllegalStateException("Already failed once");
                }
                mVar.v = true;
                c.b.a.m.m mVar2 = mVar.m;
                m.e eVar = mVar.f1457b;
                Objects.requireNonNull(eVar);
                ArrayList arrayList = new ArrayList(eVar.f1465b);
                mVar.e(arrayList.size() + 1);
                ((l) mVar.g).e(mVar, mVar2, null);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m.d dVar = (m.d) it.next();
                    dVar.f1464b.execute(new m.a(dVar.f1463a));
                }
                mVar.d();
            }
        }
        e eVar2 = this.h;
        synchronized (eVar2) {
            eVar2.f1430c = true;
            a2 = eVar2.a(false);
        }
        if (a2) {
            l();
        }
    }

    public final void l() {
        e eVar = this.h;
        synchronized (eVar) {
            eVar.f1429b = false;
            eVar.f1428a = false;
            eVar.f1430c = false;
        }
        c<?> cVar = this.g;
        cVar.f1425a = null;
        cVar.f1426b = null;
        cVar.f1427c = null;
        h<R> hVar = this.f1421b;
        hVar.f1420c = null;
        hVar.d = null;
        hVar.n = null;
        hVar.g = null;
        hVar.k = null;
        hVar.i = null;
        hVar.o = null;
        hVar.j = null;
        hVar.p = null;
        hVar.f1418a.clear();
        hVar.l = false;
        hVar.f1419b.clear();
        hVar.m = false;
        this.E = false;
        this.i = null;
        this.j = null;
        this.p = null;
        this.k = null;
        this.l = null;
        this.q = null;
        this.s = null;
        this.D = null;
        this.x = null;
        this.y = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.u = 0L;
        this.F = false;
        this.w = null;
        this.f1422c.clear();
        this.f.a(this);
    }

    public final void m() {
        this.x = Thread.currentThread();
        int i = c.b.a.s.f.f1751b;
        this.u = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        while (!this.F && this.D != null && !(z = this.D.a())) {
            this.s = i(this.s);
            this.D = h();
            if (this.s == g.SOURCE) {
                this.t = f.SWITCH_TO_SOURCE_SERVICE;
                ((m) this.q).i(this);
                return;
            }
        }
        if ((this.s == g.FINISHED || this.F) && !z) {
            k();
        }
    }

    public final void n() {
        int ordinal = this.t.ordinal();
        if (ordinal == 0) {
            this.s = i(g.INITIALIZE);
            this.D = h();
        } else if (ordinal != 1) {
            if (ordinal == 2) {
                g();
                return;
            } else {
                StringBuilder e2 = c.a.a.a.a.e("Unrecognized run reason: ");
                e2.append(this.t);
                throw new IllegalStateException(e2.toString());
            }
        }
        m();
    }

    public final void o() {
        Throwable th;
        this.d.a();
        if (!this.E) {
            this.E = true;
            return;
        }
        if (this.f1422c.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f1422c;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    @Override // java.lang.Runnable
    public void run() {
        c.b.a.m.t.d<?> dVar = this.C;
        try {
            try {
                if (this.F) {
                    k();
                } else {
                    n();
                    if (dVar != null) {
                        dVar.b();
                    }
                }
            } finally {
                if (dVar != null) {
                    dVar.b();
                }
            }
        } catch (c.b.a.m.u.c e2) {
            throw e2;
        } catch (Throwable th) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.F + ", stage: " + this.s, th);
            }
            if (this.s != g.ENCODE) {
                this.f1422c.add(th);
                k();
            }
            if (!this.F) {
                throw th;
            }
            throw th;
        }
    }
}

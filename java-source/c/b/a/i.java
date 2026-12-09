package c.b.a;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import c.b.a.c;
import c.b.a.m.u.k;
import c.b.a.n.c;
import c.b.a.n.l;
import c.b.a.n.m;
import c.b.a.n.n;
import c.b.a.n.q;
import c.b.a.n.r;
import c.b.a.n.t;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<c.b.a.h<android.graphics.drawable.Drawable>>] */
/* loaded from: classes.dex */
public class i implements ComponentCallbacks2, m {
    public static final c.b.a.q.f l;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.b f1269b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f1270c;
    public final l d;
    public final r e;
    public final q f;
    public final t g;
    public final Runnable h;
    public final c.b.a.n.c i;
    public final CopyOnWriteArrayList<c.b.a.q.e<Object>> j;
    public c.b.a.q.f k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.d.a(iVar);
        }
    }

    public class b implements c.a {

        /* renamed from: a, reason: collision with root package name */
        public final r f1272a;

        public b(r rVar) {
            this.f1272a = rVar;
        }
    }

    static {
        c.b.a.q.f c2 = new c.b.a.q.f().c(Bitmap.class);
        c2.u = true;
        l = c2;
        new c.b.a.q.f().c(c.b.a.m.w.g.c.class).u = true;
        c.b.a.q.f.r(k.f1439b).j(f.LOW).n(true);
    }

    public i(c.b.a.b bVar, l lVar, q qVar, Context context) {
        c.b.a.q.f fVar;
        r rVar = new r();
        c.b.a.n.d dVar = bVar.h;
        this.g = new t();
        a aVar = new a();
        this.h = aVar;
        this.f1269b = bVar;
        this.d = lVar;
        this.f = qVar;
        this.e = rVar;
        this.f1270c = context;
        Context applicationContext = context.getApplicationContext();
        b bVar2 = new b(rVar);
        Objects.requireNonNull((c.b.a.n.f) dVar);
        boolean z = b.h.c.a.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        c.b.a.n.c eVar = z ? new c.b.a.n.e(applicationContext, bVar2) : new n();
        this.i = eVar;
        if (c.b.a.s.j.h()) {
            c.b.a.s.j.f().post(aVar);
        } else {
            lVar.a(this);
        }
        lVar.a(eVar);
        this.j = new CopyOnWriteArrayList<>(bVar.d.e);
        d dVar2 = bVar.d;
        synchronized (dVar2) {
            if (dVar2.j == null) {
                Objects.requireNonNull((c.a) dVar2.d);
                c.b.a.q.f fVar2 = new c.b.a.q.f();
                fVar2.u = true;
                dVar2.j = fVar2;
            }
            fVar = dVar2.j;
        }
        synchronized (this) {
            c.b.a.q.f clone = fVar.clone();
            if (clone.u && !clone.w) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            clone.w = true;
            clone.u = true;
            this.k = clone;
        }
        synchronized (bVar.i) {
            if (bVar.i.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            bVar.i.add(this);
        }
    }

    @Override // c.b.a.n.m
    public synchronized void e() {
        p();
        this.g.e();
    }

    @Override // c.b.a.n.m
    public synchronized void i() {
        q();
        this.g.i();
    }

    @Override // c.b.a.n.m
    public synchronized void k() {
        this.g.k();
        Iterator it = c.b.a.s.j.e(this.g.f1690b).iterator();
        while (it.hasNext()) {
            m((c.b.a.q.j.h) it.next());
        }
        this.g.f1690b.clear();
        r rVar = this.e;
        Iterator it2 = ((ArrayList) c.b.a.s.j.e(rVar.f1686a)).iterator();
        while (it2.hasNext()) {
            rVar.a((c.b.a.q.c) it2.next());
        }
        rVar.f1687b.clear();
        this.d.b(this);
        this.d.b(this.i);
        c.b.a.s.j.f().removeCallbacks(this.h);
        c.b.a.b bVar = this.f1269b;
        synchronized (bVar.i) {
            if (!bVar.i.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            bVar.i.remove(this);
        }
    }

    public h<Drawable> l() {
        return new h<>(this.f1269b, this, Drawable.class, this.f1270c);
    }

    public void m(c.b.a.q.j.h<?> hVar) {
        boolean z;
        if (hVar == null) {
            return;
        }
        boolean r = r(hVar);
        c.b.a.q.c f = hVar.f();
        if (r) {
            return;
        }
        c.b.a.b bVar = this.f1269b;
        synchronized (bVar.i) {
            Iterator<i> it = bVar.i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (it.next().r(hVar)) {
                    z = true;
                    break;
                }
            }
        }
        if (z || f == null) {
            return;
        }
        hVar.j(null);
        f.clear();
    }

    public h<Drawable> n(File file) {
        return l().y(file);
    }

    public h<Drawable> o(Integer num) {
        PackageInfo packageInfo;
        h<Drawable> l2 = l();
        h<Drawable> y = l2.y(num);
        Context context = l2.B;
        int i = c.b.a.r.a.d;
        ConcurrentMap<String, c.b.a.m.m> concurrentMap = c.b.a.r.b.f1735a;
        String packageName = context.getPackageName();
        c.b.a.m.m mVar = c.b.a.r.b.f1735a.get(packageName);
        if (mVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                StringBuilder e2 = c.a.a.a.a.e("Cannot resolve info for");
                e2.append(context.getPackageName());
                Log.e("AppVersionSignature", e2.toString(), e);
                packageInfo = null;
            }
            c.b.a.r.d dVar = new c.b.a.r.d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            mVar = c.b.a.r.b.f1735a.putIfAbsent(packageName, dVar);
            if (mVar == null) {
                mVar = dVar;
            }
        }
        return y.a(new c.b.a.q.f().m(new c.b.a.r.a(context.getResources().getConfiguration().uiMode & 48, mVar)));
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
    }

    public synchronized void p() {
        r rVar = this.e;
        rVar.f1688c = true;
        Iterator it = ((ArrayList) c.b.a.s.j.e(rVar.f1686a)).iterator();
        while (it.hasNext()) {
            c.b.a.q.c cVar = (c.b.a.q.c) it.next();
            if (cVar.isRunning()) {
                cVar.e();
                rVar.f1687b.add(cVar);
            }
        }
    }

    public synchronized void q() {
        r rVar = this.e;
        rVar.f1688c = false;
        Iterator it = ((ArrayList) c.b.a.s.j.e(rVar.f1686a)).iterator();
        while (it.hasNext()) {
            c.b.a.q.c cVar = (c.b.a.q.c) it.next();
            if (!cVar.i() && !cVar.isRunning()) {
                cVar.f();
            }
        }
        rVar.f1687b.clear();
    }

    public synchronized boolean r(c.b.a.q.j.h<?> hVar) {
        c.b.a.q.c f = hVar.f();
        if (f == null) {
            return true;
        }
        if (!this.e.a(f)) {
            return false;
        }
        this.g.f1690b.remove(hVar);
        hVar.j(null);
        return true;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.e + ", treeNode=" + this.f + "}";
    }
}

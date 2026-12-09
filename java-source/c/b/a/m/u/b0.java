package c.b.a.m.u;

import android.os.SystemClock;
import android.util.Log;
import c.b.a.m.u.g;
import c.b.a.m.v.n;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class b0 implements g, g.a {

    /* renamed from: b, reason: collision with root package name */
    public final h<?> f1355b;

    /* renamed from: c, reason: collision with root package name */
    public final g.a f1356c;
    public int d;
    public d e;
    public Object f;
    public volatile n.a<?> g;
    public e h;

    public b0(h<?> hVar, g.a aVar) {
        this.f1355b = hVar;
        this.f1356c = aVar;
    }

    @Override // c.b.a.m.u.g
    public boolean a() {
        Object obj = this.f;
        if (obj != null) {
            this.f = null;
            int i = c.b.a.s.f.f1751b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                c.b.a.m.d<X> e = this.f1355b.e(obj);
                f fVar = new f(e, obj, this.f1355b.i);
                c.b.a.m.m mVar = this.g.f1520a;
                h<?> hVar = this.f1355b;
                this.h = new e(mVar, hVar.n);
                hVar.b().a(this.h, fVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.h + ", data: " + obj + ", encoder: " + e + ", duration: " + c.b.a.s.f.a(elapsedRealtimeNanos));
                }
                this.g.f1522c.b();
                this.e = new d(Collections.singletonList(this.g.f1520a), this.f1355b, this);
            } catch (Throwable th) {
                this.g.f1522c.b();
                throw th;
            }
        }
        d dVar = this.e;
        if (dVar != null && dVar.a()) {
            return true;
        }
        this.e = null;
        this.g = null;
        boolean z = false;
        while (!z) {
            if (!(this.d < this.f1355b.c().size())) {
                break;
            }
            List<n.a<?>> c2 = this.f1355b.c();
            int i2 = this.d;
            this.d = i2 + 1;
            this.g = c2.get(i2);
            if (this.g != null && (this.f1355b.p.c(this.g.f1522c.c()) || this.f1355b.g(this.g.f1522c.a()))) {
                this.g.f1522c.e(this.f1355b.o, new a0(this, this.g));
                z = true;
            }
        }
        return z;
    }

    @Override // c.b.a.m.u.g.a
    public void b() {
        throw new UnsupportedOperationException();
    }

    @Override // c.b.a.m.u.g.a
    public void c(c.b.a.m.m mVar, Object obj, c.b.a.m.t.d<?> dVar, c.b.a.m.a aVar, c.b.a.m.m mVar2) {
        this.f1356c.c(mVar, obj, dVar, this.g.f1522c.c(), mVar);
    }

    @Override // c.b.a.m.u.g
    public void cancel() {
        n.a<?> aVar = this.g;
        if (aVar != null) {
            aVar.f1522c.cancel();
        }
    }

    @Override // c.b.a.m.u.g.a
    public void d(c.b.a.m.m mVar, Exception exc, c.b.a.m.t.d<?> dVar, c.b.a.m.a aVar) {
        this.f1356c.d(mVar, exc, dVar, this.g.f1522c.c());
    }
}

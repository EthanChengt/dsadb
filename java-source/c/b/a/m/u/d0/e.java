package c.b.a.m.u.d0;

import android.util.Log;
import c.b.a.k.a;
import c.b.a.m.m;
import c.b.a.m.u.d0.a;
import c.b.a.m.u.d0.c;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class e implements a {

    /* renamed from: b, reason: collision with root package name */
    public final File f1389b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1390c;
    public c.b.a.k.a e;
    public final c d = new c();

    /* renamed from: a, reason: collision with root package name */
    public final k f1388a = new k();

    @Deprecated
    public e(File file, long j) {
        this.f1389b = file;
        this.f1390c = j;
    }

    @Override // c.b.a.m.u.d0.a
    public void a(m mVar, a.b bVar) {
        c.a aVar;
        boolean z;
        String a2 = this.f1388a.a(mVar);
        c cVar = this.d;
        synchronized (cVar) {
            aVar = cVar.f1381a.get(a2);
            if (aVar == null) {
                c.b bVar2 = cVar.f1382b;
                synchronized (bVar2.f1385a) {
                    aVar = bVar2.f1385a.poll();
                }
                if (aVar == null) {
                    aVar = new c.a();
                }
                cVar.f1381a.put(a2, aVar);
            }
            aVar.f1384b++;
        }
        aVar.f1383a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + a2 + " for for Key: " + mVar);
            }
            try {
                c.b.a.k.a c2 = c();
                if (c2.g(a2) == null) {
                    a.c e = c2.e(a2);
                    if (e == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + a2);
                    }
                    try {
                        c.b.a.m.u.f fVar = (c.b.a.m.u.f) bVar;
                        if (fVar.f1415a.a(fVar.f1416b, e.b(0), fVar.f1417c)) {
                            c.b.a.k.a.a(c.b.a.k.a.this, e, true);
                            e.f1279c = true;
                        }
                        if (!z) {
                            try {
                                e.a();
                            } catch (IOException unused) {
                            }
                        }
                    } finally {
                        if (!e.f1279c) {
                            try {
                                e.a();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
        } finally {
            this.d.a(a2);
        }
    }

    @Override // c.b.a.m.u.d0.a
    public File b(m mVar) {
        String a2 = this.f1388a.a(mVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + a2 + " for for Key: " + mVar);
        }
        try {
            a.e g = c().g(a2);
            if (g != null) {
                return g.f1283a[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    public final synchronized c.b.a.k.a c() {
        if (this.e == null) {
            this.e = c.b.a.k.a.i(this.f1389b, 1, 1, this.f1390c);
        }
        return this.e;
    }
}

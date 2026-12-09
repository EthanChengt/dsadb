package c.b.a.m.u;

import java.util.Objects;

/* loaded from: classes.dex */
public class q<Z> implements w<Z> {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1468b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1469c;
    public final w<Z> d;
    public final a e;
    public final c.b.a.m.m f;
    public int g;
    public boolean h;

    public interface a {
        void a(c.b.a.m.m mVar, q<?> qVar);
    }

    public q(w<Z> wVar, boolean z, boolean z2, c.b.a.m.m mVar, a aVar) {
        Objects.requireNonNull(wVar, "Argument must not be null");
        this.d = wVar;
        this.f1468b = z;
        this.f1469c = z2;
        this.f = mVar;
        Objects.requireNonNull(aVar, "Argument must not be null");
        this.e = aVar;
    }

    public synchronized void a() {
        if (this.h) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.g++;
    }

    @Override // c.b.a.m.u.w
    public Z b() {
        return this.d.b();
    }

    @Override // c.b.a.m.u.w
    public int c() {
        return this.d.c();
    }

    @Override // c.b.a.m.u.w
    public Class<Z> d() {
        return this.d.d();
    }

    @Override // c.b.a.m.u.w
    public synchronized void e() {
        if (this.g > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.h) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.h = true;
        if (this.f1469c) {
            this.d.e();
        }
    }

    public void f() {
        boolean z;
        synchronized (this) {
            int i = this.g;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.g = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.e.a(this.f, this);
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f1468b + ", listener=" + this.e + ", key=" + this.f + ", acquired=" + this.g + ", isRecycled=" + this.h + ", resource=" + this.d + '}';
    }
}

package c.b.a.m.u;

import c.b.a.s.k.a;
import c.b.a.s.k.d;
import java.util.Objects;

/* loaded from: classes.dex */
public final class v<Z> implements w<Z>, a.d {
    public static final b.h.i.c<v<?>> f = c.b.a.s.k.a.a(20, new a());

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.s.k.d f1479b = new d.b();

    /* renamed from: c, reason: collision with root package name */
    public w<Z> f1480c;
    public boolean d;
    public boolean e;

    public class a implements a.b<v<?>> {
        @Override // c.b.a.s.k.a.b
        public v<?> a() {
            return new v<>();
        }
    }

    public static <Z> v<Z> f(w<Z> wVar) {
        v<Z> vVar = (v) f.b();
        Objects.requireNonNull(vVar, "Argument must not be null");
        vVar.e = false;
        vVar.d = true;
        vVar.f1480c = wVar;
        return vVar;
    }

    @Override // c.b.a.s.k.a.d
    public c.b.a.s.k.d a() {
        return this.f1479b;
    }

    @Override // c.b.a.m.u.w
    public Z b() {
        return this.f1480c.b();
    }

    @Override // c.b.a.m.u.w
    public int c() {
        return this.f1480c.c();
    }

    @Override // c.b.a.m.u.w
    public Class<Z> d() {
        return this.f1480c.d();
    }

    @Override // c.b.a.m.u.w
    public synchronized void e() {
        this.f1479b.a();
        this.e = true;
        if (!this.d) {
            this.f1480c.e();
            this.f1480c = null;
            f.a(this);
        }
    }

    public synchronized void g() {
        this.f1479b.a();
        if (!this.d) {
            throw new IllegalStateException("Already unlocked");
        }
        this.d = false;
        if (this.e) {
            e();
        }
    }
}

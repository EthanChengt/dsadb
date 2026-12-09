package c.b.a.q;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import c.b.a.m.m;
import c.b.a.m.n;
import c.b.a.m.o;
import c.b.a.m.s;
import c.b.a.m.u.k;
import c.b.a.m.w.c.l;
import c.b.a.q.a;
import c.b.a.s.j;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    public boolean A;

    /* renamed from: b, reason: collision with root package name */
    public int f1708b;
    public Drawable f;
    public int g;
    public Drawable h;
    public int i;
    public m m;
    public boolean n;
    public boolean o;
    public Drawable p;
    public int q;
    public o r;
    public Map<Class<?>, s<?>> s;
    public Class<?> t;
    public boolean u;
    public Resources.Theme v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* renamed from: c, reason: collision with root package name */
    public float f1709c = 1.0f;
    public k d = k.f1440c;
    public c.b.a.f e = c.b.a.f.NORMAL;
    public boolean j = true;
    public int k = -1;
    public int l = -1;

    public a() {
        c.b.a.r.c cVar = c.b.a.r.c.f1736b;
        this.m = c.b.a.r.c.f1736b;
        this.o = true;
        this.r = new o();
        this.s = new c.b.a.s.b();
        this.t = Object.class;
        this.z = true;
    }

    public static boolean f(int i, int i2) {
        return (i & i2) != 0;
    }

    public T a(a<?> aVar) {
        if (this.w) {
            return (T) clone().a(aVar);
        }
        if (f(aVar.f1708b, 2)) {
            this.f1709c = aVar.f1709c;
        }
        if (f(aVar.f1708b, 262144)) {
            this.x = aVar.x;
        }
        if (f(aVar.f1708b, 1048576)) {
            this.A = aVar.A;
        }
        if (f(aVar.f1708b, 4)) {
            this.d = aVar.d;
        }
        if (f(aVar.f1708b, 8)) {
            this.e = aVar.e;
        }
        if (f(aVar.f1708b, 16)) {
            this.f = aVar.f;
            this.g = 0;
            this.f1708b &= -33;
        }
        if (f(aVar.f1708b, 32)) {
            this.g = aVar.g;
            this.f = null;
            this.f1708b &= -17;
        }
        if (f(aVar.f1708b, 64)) {
            this.h = aVar.h;
            this.i = 0;
            this.f1708b &= -129;
        }
        if (f(aVar.f1708b, 128)) {
            this.i = aVar.i;
            this.h = null;
            this.f1708b &= -65;
        }
        if (f(aVar.f1708b, 256)) {
            this.j = aVar.j;
        }
        if (f(aVar.f1708b, 512)) {
            this.l = aVar.l;
            this.k = aVar.k;
        }
        if (f(aVar.f1708b, 1024)) {
            this.m = aVar.m;
        }
        if (f(aVar.f1708b, 4096)) {
            this.t = aVar.t;
        }
        if (f(aVar.f1708b, 8192)) {
            this.p = aVar.p;
            this.q = 0;
            this.f1708b &= -16385;
        }
        if (f(aVar.f1708b, 16384)) {
            this.q = aVar.q;
            this.p = null;
            this.f1708b &= -8193;
        }
        if (f(aVar.f1708b, 32768)) {
            this.v = aVar.v;
        }
        if (f(aVar.f1708b, 65536)) {
            this.o = aVar.o;
        }
        if (f(aVar.f1708b, 131072)) {
            this.n = aVar.n;
        }
        if (f(aVar.f1708b, 2048)) {
            this.s.putAll(aVar.s);
            this.z = aVar.z;
        }
        if (f(aVar.f1708b, 524288)) {
            this.y = aVar.y;
        }
        if (!this.o) {
            this.s.clear();
            int i = this.f1708b & (-2049);
            this.f1708b = i;
            this.n = false;
            this.f1708b = i & (-131073);
            this.z = true;
        }
        this.f1708b |= aVar.f1708b;
        this.r.d(aVar.r);
        k();
        return this;
    }

    @Override // 
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            o oVar = new o();
            t.r = oVar;
            oVar.d(this.r);
            c.b.a.s.b bVar = new c.b.a.s.b();
            t.s = bVar;
            bVar.putAll(this.s);
            t.u = false;
            t.w = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public T c(Class<?> cls) {
        if (this.w) {
            return (T) clone().c(cls);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        this.t = cls;
        this.f1708b |= 4096;
        k();
        return this;
    }

    public T d(k kVar) {
        if (this.w) {
            return (T) clone().d(kVar);
        }
        Objects.requireNonNull(kVar, "Argument must not be null");
        this.d = kVar;
        this.f1708b |= 4;
        k();
        return this;
    }

    public T e(int i) {
        if (this.w) {
            return (T) clone().e(i);
        }
        this.g = i;
        int i2 = this.f1708b | 32;
        this.f1708b = i2;
        this.f = null;
        this.f1708b = i2 & (-17);
        k();
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.f1709c, this.f1709c) == 0 && this.g == aVar.g && j.b(this.f, aVar.f) && this.i == aVar.i && j.b(this.h, aVar.h) && this.q == aVar.q && j.b(this.p, aVar.p) && this.j == aVar.j && this.k == aVar.k && this.l == aVar.l && this.n == aVar.n && this.o == aVar.o && this.x == aVar.x && this.y == aVar.y && this.d.equals(aVar.d) && this.e == aVar.e && this.r.equals(aVar.r) && this.s.equals(aVar.s) && this.t.equals(aVar.t) && j.b(this.m, aVar.m) && j.b(this.v, aVar.v);
    }

    public final T g(l lVar, s<Bitmap> sVar) {
        if (this.w) {
            return (T) clone().g(lVar, sVar);
        }
        n nVar = l.f;
        Objects.requireNonNull(lVar, "Argument must not be null");
        l(nVar, lVar);
        return o(sVar, false);
    }

    public T h(int i, int i2) {
        if (this.w) {
            return (T) clone().h(i, i2);
        }
        this.l = i;
        this.k = i2;
        this.f1708b |= 512;
        k();
        return this;
    }

    public int hashCode() {
        float f = this.f1709c;
        char[] cArr = j.f1761a;
        return j.g(this.v, j.g(this.m, j.g(this.t, j.g(this.s, j.g(this.r, j.g(this.e, j.g(this.d, (((((((((((((j.g(this.p, (j.g(this.h, (j.g(this.f, ((Float.floatToIntBits(f) + 527) * 31) + this.g) * 31) + this.i) * 31) + this.q) * 31) + (this.j ? 1 : 0)) * 31) + this.k) * 31) + this.l) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31) + (this.y ? 1 : 0))))))));
    }

    public T i(Drawable drawable) {
        if (this.w) {
            return (T) clone().i(drawable);
        }
        this.h = drawable;
        int i = this.f1708b | 64;
        this.f1708b = i;
        this.i = 0;
        this.f1708b = i & (-129);
        k();
        return this;
    }

    public T j(c.b.a.f fVar) {
        if (this.w) {
            return (T) clone().j(fVar);
        }
        Objects.requireNonNull(fVar, "Argument must not be null");
        this.e = fVar;
        this.f1708b |= 8;
        k();
        return this;
    }

    public final T k() {
        if (this.u) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return this;
    }

    public <Y> T l(n<Y> nVar, Y y) {
        if (this.w) {
            return (T) clone().l(nVar, y);
        }
        Objects.requireNonNull(nVar, "Argument must not be null");
        Objects.requireNonNull(y, "Argument must not be null");
        this.r.f1318b.put(nVar, y);
        k();
        return this;
    }

    public T m(m mVar) {
        if (this.w) {
            return (T) clone().m(mVar);
        }
        Objects.requireNonNull(mVar, "Argument must not be null");
        this.m = mVar;
        this.f1708b |= 1024;
        k();
        return this;
    }

    public T n(boolean z) {
        if (this.w) {
            return (T) clone().n(true);
        }
        this.j = !z;
        this.f1708b |= 256;
        k();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T o(s<Bitmap> sVar, boolean z) {
        if (this.w) {
            return (T) clone().o(sVar, z);
        }
        c.b.a.m.w.c.o oVar = new c.b.a.m.w.c.o(sVar, z);
        p(Bitmap.class, sVar, z);
        p(Drawable.class, oVar, z);
        p(BitmapDrawable.class, oVar, z);
        p(c.b.a.m.w.g.c.class, new c.b.a.m.w.g.f(sVar), z);
        k();
        return this;
    }

    public <Y> T p(Class<Y> cls, s<Y> sVar, boolean z) {
        if (this.w) {
            return (T) clone().p(cls, sVar, z);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.s.put(cls, sVar);
        int i = this.f1708b | 2048;
        this.f1708b = i;
        this.o = true;
        int i2 = i | 65536;
        this.f1708b = i2;
        this.z = false;
        if (z) {
            this.f1708b = i2 | 131072;
            this.n = true;
        }
        k();
        return this;
    }

    public T q(boolean z) {
        if (this.w) {
            return (T) clone().q(z);
        }
        this.A = z;
        this.f1708b |= 1048576;
        k();
        return this;
    }
}

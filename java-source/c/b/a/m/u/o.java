package c.b.a.m.u;

import java.security.MessageDigest;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class o implements c.b.a.m.m {

    /* renamed from: b, reason: collision with root package name */
    public final Object f1466b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1467c;
    public final int d;
    public final Class<?> e;
    public final Class<?> f;
    public final c.b.a.m.m g;
    public final Map<Class<?>, c.b.a.m.s<?>> h;
    public final c.b.a.m.o i;
    public int j;

    public o(Object obj, c.b.a.m.m mVar, int i, int i2, Map<Class<?>, c.b.a.m.s<?>> map, Class<?> cls, Class<?> cls2, c.b.a.m.o oVar) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f1466b = obj;
        Objects.requireNonNull(mVar, "Signature must not be null");
        this.g = mVar;
        this.f1467c = i;
        this.d = i2;
        Objects.requireNonNull(map, "Argument must not be null");
        this.h = map;
        Objects.requireNonNull(cls, "Resource class must not be null");
        this.e = cls;
        Objects.requireNonNull(cls2, "Transcode class must not be null");
        this.f = cls2;
        Objects.requireNonNull(oVar, "Argument must not be null");
        this.i = oVar;
    }

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f1466b.equals(oVar.f1466b) && this.g.equals(oVar.g) && this.d == oVar.d && this.f1467c == oVar.f1467c && this.h.equals(oVar.h) && this.e.equals(oVar.e) && this.f.equals(oVar.f) && this.i.equals(oVar.i);
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        if (this.j == 0) {
            int hashCode = this.f1466b.hashCode();
            this.j = hashCode;
            int hashCode2 = this.g.hashCode() + (hashCode * 31);
            this.j = hashCode2;
            int i = (hashCode2 * 31) + this.f1467c;
            this.j = i;
            int i2 = (i * 31) + this.d;
            this.j = i2;
            int hashCode3 = this.h.hashCode() + (i2 * 31);
            this.j = hashCode3;
            int hashCode4 = this.e.hashCode() + (hashCode3 * 31);
            this.j = hashCode4;
            int hashCode5 = this.f.hashCode() + (hashCode4 * 31);
            this.j = hashCode5;
            this.j = this.i.hashCode() + (hashCode5 * 31);
        }
        return this.j;
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("EngineKey{model=");
        e.append(this.f1466b);
        e.append(", width=");
        e.append(this.f1467c);
        e.append(", height=");
        e.append(this.d);
        e.append(", resourceClass=");
        e.append(this.e);
        e.append(", transcodeClass=");
        e.append(this.f);
        e.append(", signature=");
        e.append(this.g);
        e.append(", hashCode=");
        e.append(this.j);
        e.append(", transformations=");
        e.append(this.h);
        e.append(", options=");
        e.append(this.i);
        e.append('}');
        return e.toString();
    }
}

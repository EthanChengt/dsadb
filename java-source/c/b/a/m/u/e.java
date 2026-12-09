package c.b.a.m.u;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class e implements c.b.a.m.m {

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.m f1404b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.m f1405c;

    public e(c.b.a.m.m mVar, c.b.a.m.m mVar2) {
        this.f1404b = mVar;
        this.f1405c = mVar2;
    }

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        this.f1404b.a(messageDigest);
        this.f1405c.a(messageDigest);
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1404b.equals(eVar.f1404b) && this.f1405c.equals(eVar.f1405c);
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return this.f1405c.hashCode() + (this.f1404b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("DataCacheKey{sourceKey=");
        e.append(this.f1404b);
        e.append(", signature=");
        e.append(this.f1405c);
        e.append('}');
        return e.toString();
    }
}

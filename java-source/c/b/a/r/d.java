package c.b.a.r;

import c.b.a.m.m;
import java.security.MessageDigest;
import java.util.Objects;

/* loaded from: classes.dex */
public final class d implements m {

    /* renamed from: b, reason: collision with root package name */
    public final Object f1737b;

    public d(Object obj) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f1737b = obj;
    }

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f1737b.toString().getBytes(m.f1314a));
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f1737b.equals(((d) obj).f1737b);
        }
        return false;
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return this.f1737b.hashCode();
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("ObjectKey{object=");
        e.append(this.f1737b);
        e.append('}');
        return e.toString();
    }
}

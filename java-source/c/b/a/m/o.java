package c.b.a.m;

import c.b.a.m.n;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class o implements m {

    /* renamed from: b, reason: collision with root package name */
    public final b.e.a<n<?>, Object> f1318b = new c.b.a.s.b();

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            b.e.a<n<?>, Object> aVar = this.f1318b;
            if (i >= aVar.d) {
                return;
            }
            n<?> h = aVar.h(i);
            Object l = this.f1318b.l(i);
            n.b<?> bVar = h.f1316b;
            if (h.d == null) {
                h.d = h.f1317c.getBytes(m.f1314a);
            }
            bVar.a(h.d, l, messageDigest);
            i++;
        }
    }

    public <T> T c(n<T> nVar) {
        return this.f1318b.e(nVar) >= 0 ? (T) this.f1318b.getOrDefault(nVar, null) : nVar.f1315a;
    }

    public void d(o oVar) {
        this.f1318b.i(oVar.f1318b);
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f1318b.equals(((o) obj).f1318b);
        }
        return false;
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return this.f1318b.hashCode();
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("Options{values=");
        e.append(this.f1318b);
        e.append('}');
        return e.toString();
    }
}

package c.b.a.s;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public Class<?> f1758a;

    /* renamed from: b, reason: collision with root package name */
    public Class<?> f1759b;

    /* renamed from: c, reason: collision with root package name */
    public Class<?> f1760c;

    public i() {
    }

    public i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f1758a = cls;
        this.f1759b = cls2;
        this.f1760c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f1758a.equals(iVar.f1758a) && this.f1759b.equals(iVar.f1759b) && j.b(this.f1760c, iVar.f1760c);
    }

    public int hashCode() {
        int hashCode = (this.f1759b.hashCode() + (this.f1758a.hashCode() * 31)) * 31;
        Class<?> cls = this.f1760c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("MultiClassKey{first=");
        e.append(this.f1758a);
        e.append(", second=");
        e.append(this.f1759b);
        e.append('}');
        return e.toString();
    }
}

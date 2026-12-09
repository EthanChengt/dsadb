package c.c.a.z3;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public Class f2184a;

    /* renamed from: b, reason: collision with root package name */
    public int f2185b;

    public b(String str) {
        try {
            this.f2184a = Class.forName(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        int length = new f().toString().length() - 2;
        this.f2185b = length;
        this.f2185b = length * length;
    }

    public e a(String str, Class<?>... clsArr) {
        return new e(this.f2184a, str, clsArr);
    }
}

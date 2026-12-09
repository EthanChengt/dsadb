package b.c.a.a;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: c, reason: collision with root package name */
    public static volatile a f598c;

    /* renamed from: a, reason: collision with root package name */
    public c f599a;

    /* renamed from: b, reason: collision with root package name */
    public c f600b;

    public a() {
        b bVar = new b();
        this.f600b = bVar;
        this.f599a = bVar;
    }

    public static a b() {
        if (f598c != null) {
            return f598c;
        }
        synchronized (a.class) {
            if (f598c == null) {
                f598c = new a();
            }
        }
        return f598c;
    }

    @Override // b.c.a.a.c
    public boolean a() {
        return this.f599a.a();
    }
}

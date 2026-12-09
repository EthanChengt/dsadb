package c.b.a.q;

/* loaded from: classes.dex */
public interface d {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* renamed from: b, reason: collision with root package name */
        public final boolean f1714b;

        a(boolean z) {
            this.f1714b = z;
        }
    }

    boolean a();

    boolean b(c cVar);

    d c();

    void d(c cVar);

    void g(c cVar);

    boolean k(c cVar);

    boolean l(c cVar);
}

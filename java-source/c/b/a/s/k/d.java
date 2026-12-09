package c.b.a.s.k;

/* loaded from: classes.dex */
public abstract class d {

    public static class b extends d {

        /* renamed from: a, reason: collision with root package name */
        public volatile boolean f1769a;

        public b() {
            super(null);
        }

        @Override // c.b.a.s.k.d
        public void a() {
            if (this.f1769a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public d(a aVar) {
    }

    public abstract void a();
}

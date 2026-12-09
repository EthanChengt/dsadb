package c.b.a.m.w.c;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f1601a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final l f1602b = new a();

    /* renamed from: c, reason: collision with root package name */
    public static final l f1603c;
    public static final l d;
    public static final l e;
    public static final c.b.a.m.n<l> f;
    public static final boolean g;

    public static class a extends l {
        @Override // c.b.a.m.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            e eVar = e.QUALITY;
            return (b(i, i2, i3, i4) == 1.0f || l.g) ? eVar : e.MEMORY;
        }

        @Override // c.b.a.m.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, l.f1601a.b(i, i2, i3, i4));
        }
    }

    public static class b extends l {
        @Override // c.b.a.m.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // c.b.a.m.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    public static class c extends l {
        @Override // c.b.a.m.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return l.g ? e.QUALITY : e.MEMORY;
        }

        @Override // c.b.a.m.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            if (l.g) {
                return Math.min(i3 / i, i4 / i2);
            }
            if (Math.max(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    public static class d extends l {
        @Override // c.b.a.m.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // c.b.a.m.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    public enum e {
        MEMORY,
        QUALITY
    }

    static {
        b bVar = new b();
        f1603c = bVar;
        d = new d();
        e = bVar;
        f = c.b.a.m.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", bVar);
        g = true;
    }

    public abstract e a(int i, int i2, int i3, int i4);

    public abstract float b(int i, int i2, int i3, int i4);
}

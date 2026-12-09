package c.b.a.m.w.c;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class a0 implements c.b.a.m.q<Bitmap, Bitmap> {

    public static final class a implements c.b.a.m.u.w<Bitmap> {

        /* renamed from: b, reason: collision with root package name */
        public final Bitmap f1577b;

        public a(Bitmap bitmap) {
            this.f1577b = bitmap;
        }

        @Override // c.b.a.m.u.w
        public Bitmap b() {
            return this.f1577b;
        }

        @Override // c.b.a.m.u.w
        public int c() {
            return c.b.a.s.j.d(this.f1577b);
        }

        @Override // c.b.a.m.u.w
        public Class<Bitmap> d() {
            return Bitmap.class;
        }

        @Override // c.b.a.m.u.w
        public void e() {
        }
    }

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(Bitmap bitmap, int i, int i2, c.b.a.m.o oVar) {
        return new a(bitmap);
    }

    @Override // c.b.a.m.q
    public /* bridge */ /* synthetic */ boolean b(Bitmap bitmap, c.b.a.m.o oVar) {
        return true;
    }
}

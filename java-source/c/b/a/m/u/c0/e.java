package c.b.a.m.u.c0;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public class e implements d {
    @Override // c.b.a.m.u.c0.d
    public void a(int i) {
    }

    @Override // c.b.a.m.u.c0.d
    public void b() {
    }

    @Override // c.b.a.m.u.c0.d
    public Bitmap c(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // c.b.a.m.u.c0.d
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // c.b.a.m.u.c0.d
    public void e(Bitmap bitmap) {
        bitmap.recycle();
    }
}

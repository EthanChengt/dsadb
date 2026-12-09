package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class i extends f {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f1594b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(c.b.a.m.m.f1314a);

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f1594b);
    }

    @Override // c.b.a.m.w.c.f
    public Bitmap c(c.b.a.m.u.c0.d dVar, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        Paint paint = z.f1634a;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            f = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (f + 0.5f), (int) (height + 0.5f));
        Bitmap d = dVar.d(i, i2, z.c(bitmap));
        d.setHasAlpha(bitmap.hasAlpha());
        z.a(bitmap, d, matrix);
        return d;
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return -599754482;
    }
}

package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class j extends f {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f1595b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(c.b.a.m.m.f1314a);

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f1595b);
    }

    @Override // c.b.a.m.w.c.f
    public Bitmap c(c.b.a.m.u.c0.d dVar, Bitmap bitmap, int i, int i2) {
        Paint paint = z.f1634a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return z.b(dVar, bitmap, i, i2);
        }
        if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        }
        Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        return bitmap;
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return -670243078;
    }
}

package c.b.a.m.w.c;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class q extends f {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f1612b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(c.b.a.m.m.f1314a);

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f1612b);
    }

    @Override // c.b.a.m.w.c.f
    public Bitmap c(c.b.a.m.u.c0.d dVar, Bitmap bitmap, int i, int i2) {
        return z.b(dVar, bitmap, i, i2);
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        return obj instanceof q;
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return 1572326941;
    }
}

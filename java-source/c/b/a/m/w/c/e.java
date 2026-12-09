package c.b.a.m.w.c;

import android.graphics.Bitmap;
import java.util.Objects;

/* loaded from: classes.dex */
public class e implements c.b.a.m.u.w<Bitmap>, c.b.a.m.u.s {

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f1590b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1591c;

    public e(Bitmap bitmap, c.b.a.m.u.c0.d dVar) {
        Objects.requireNonNull(bitmap, "Bitmap must not be null");
        this.f1590b = bitmap;
        Objects.requireNonNull(dVar, "BitmapPool must not be null");
        this.f1591c = dVar;
    }

    public static e f(Bitmap bitmap, c.b.a.m.u.c0.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // c.b.a.m.u.s
    public void a() {
        this.f1590b.prepareToDraw();
    }

    @Override // c.b.a.m.u.w
    public Bitmap b() {
        return this.f1590b;
    }

    @Override // c.b.a.m.u.w
    public int c() {
        return c.b.a.s.j.d(this.f1590b);
    }

    @Override // c.b.a.m.u.w
    public Class<Bitmap> d() {
        return Bitmap.class;
    }

    @Override // c.b.a.m.u.w
    public void e() {
        this.f1591c.e(this.f1590b);
    }
}

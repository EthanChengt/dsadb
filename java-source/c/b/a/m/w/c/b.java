package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* loaded from: classes.dex */
public class b implements c.b.a.m.r<BitmapDrawable> {

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1578a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.r<Bitmap> f1579b;

    public b(c.b.a.m.u.c0.d dVar, c.b.a.m.r<Bitmap> rVar) {
        this.f1578a = dVar;
        this.f1579b = rVar;
    }

    @Override // c.b.a.m.d
    public boolean a(Object obj, File file, c.b.a.m.o oVar) {
        return this.f1579b.a(new e(((BitmapDrawable) ((c.b.a.m.u.w) obj).b()).getBitmap(), this.f1578a), file, oVar);
    }

    @Override // c.b.a.m.r
    public c.b.a.m.c b(c.b.a.m.o oVar) {
        return this.f1579b.b(oVar);
    }
}

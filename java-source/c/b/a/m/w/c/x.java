package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* loaded from: classes.dex */
public class x implements c.b.a.m.q<Uri, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.m.w.e.d f1628a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1629b;

    public x(c.b.a.m.w.e.d dVar, c.b.a.m.u.c0.d dVar2) {
        this.f1628a = dVar;
        this.f1629b = dVar2;
    }

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(Uri uri, int i, int i2, c.b.a.m.o oVar) {
        c.b.a.m.u.w c2 = this.f1628a.c(uri);
        if (c2 == null) {
            return null;
        }
        return n.a(this.f1629b, (Drawable) ((c.b.a.m.w.e.b) c2).b(), i, i2);
    }

    @Override // c.b.a.m.q
    public boolean b(Uri uri, c.b.a.m.o oVar) {
        return "android.resource".equals(uri.getScheme());
    }
}

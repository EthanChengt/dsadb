package c.b.a.m.w.h;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import c.b.a.m.o;
import c.b.a.m.u.w;

/* loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1666a;

    /* renamed from: b, reason: collision with root package name */
    public final e<Bitmap, byte[]> f1667b;

    /* renamed from: c, reason: collision with root package name */
    public final e<c.b.a.m.w.g.c, byte[]> f1668c;

    public c(c.b.a.m.u.c0.d dVar, e<Bitmap, byte[]> eVar, e<c.b.a.m.w.g.c, byte[]> eVar2) {
        this.f1666a = dVar;
        this.f1667b = eVar;
        this.f1668c = eVar2;
    }

    @Override // c.b.a.m.w.h.e
    public w<byte[]> a(w<Drawable> wVar, o oVar) {
        Drawable b2 = wVar.b();
        if (b2 instanceof BitmapDrawable) {
            return this.f1667b.a(c.b.a.m.w.c.e.f(((BitmapDrawable) b2).getBitmap(), this.f1666a), oVar);
        }
        if (b2 instanceof c.b.a.m.w.g.c) {
            return this.f1668c.a(wVar, oVar);
        }
        return null;
    }
}

package c.b.a.m.w.c;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes.dex */
public abstract class f implements c.b.a.m.s<Bitmap> {
    @Override // c.b.a.m.s
    public final c.b.a.m.u.w<Bitmap> b(Context context, c.b.a.m.u.w<Bitmap> wVar, int i, int i2) {
        if (!c.b.a.s.j.j(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        c.b.a.m.u.c0.d dVar = c.b.a.b.b(context).f1252b;
        Bitmap b2 = wVar.b();
        if (i == Integer.MIN_VALUE) {
            i = b2.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = b2.getHeight();
        }
        Bitmap c2 = c(dVar, b2, i, i2);
        return b2.equals(c2) ? wVar : e.f(c2, dVar);
    }

    public abstract Bitmap c(c.b.a.m.u.c0.d dVar, Bitmap bitmap, int i, int i2);
}

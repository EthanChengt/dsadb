package c.b.a.m.w.e;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import c.b.a.m.u.s;
import c.b.a.m.u.w;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class b<T extends Drawable> implements w<T>, s {

    /* renamed from: b, reason: collision with root package name */
    public final T f1640b;

    public b(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f1640b = t;
    }

    @Override // c.b.a.m.u.s
    public void a() {
        Bitmap b2;
        T t = this.f1640b;
        if (t instanceof BitmapDrawable) {
            b2 = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof c.b.a.m.w.g.c)) {
            return;
        } else {
            b2 = ((c.b.a.m.w.g.c) t).b();
        }
        b2.prepareToDraw();
    }

    @Override // c.b.a.m.u.w
    public Object b() {
        Drawable.ConstantState constantState = this.f1640b.getConstantState();
        return constantState == null ? this.f1640b : constantState.newDrawable();
    }
}

package c.b.a.m.w.c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class u implements c.b.a.m.u.w<BitmapDrawable>, c.b.a.m.u.s {

    /* renamed from: b, reason: collision with root package name */
    public final Resources f1623b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.u.w<Bitmap> f1624c;

    public u(Resources resources, c.b.a.m.u.w<Bitmap> wVar) {
        Objects.requireNonNull(resources, "Argument must not be null");
        this.f1623b = resources;
        this.f1624c = wVar;
    }

    public static c.b.a.m.u.w<BitmapDrawable> f(Resources resources, c.b.a.m.u.w<Bitmap> wVar) {
        if (wVar == null) {
            return null;
        }
        return new u(resources, wVar);
    }

    @Override // c.b.a.m.u.s
    public void a() {
        c.b.a.m.u.w<Bitmap> wVar = this.f1624c;
        if (wVar instanceof c.b.a.m.u.s) {
            ((c.b.a.m.u.s) wVar).a();
        }
    }

    @Override // c.b.a.m.u.w
    public BitmapDrawable b() {
        return new BitmapDrawable(this.f1623b, this.f1624c.b());
    }

    @Override // c.b.a.m.u.w
    public int c() {
        return this.f1624c.c();
    }

    @Override // c.b.a.m.u.w
    public Class<BitmapDrawable> d() {
        return BitmapDrawable.class;
    }

    @Override // c.b.a.m.u.w
    public void e() {
        this.f1624c.e();
    }
}

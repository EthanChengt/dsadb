package c.b.a.m.w.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class o implements c.b.a.m.s<Drawable> {

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.s<Bitmap> f1610b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1611c;

    public o(c.b.a.m.s<Bitmap> sVar, boolean z) {
        this.f1610b = sVar;
        this.f1611c = z;
    }

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        this.f1610b.a(messageDigest);
    }

    @Override // c.b.a.m.s
    public c.b.a.m.u.w<Drawable> b(Context context, c.b.a.m.u.w<Drawable> wVar, int i, int i2) {
        c.b.a.m.u.c0.d dVar = c.b.a.b.b(context).f1252b;
        Drawable b2 = wVar.b();
        c.b.a.m.u.w<Bitmap> a2 = n.a(dVar, b2, i, i2);
        if (a2 != null) {
            c.b.a.m.u.w<Bitmap> b3 = this.f1610b.b(context, a2, i, i2);
            if (!b3.equals(a2)) {
                return u.f(context.getResources(), b3);
            }
            b3.e();
            return wVar;
        }
        if (!this.f1611c) {
            return wVar;
        }
        throw new IllegalArgumentException("Unable to convert " + b2 + " to a Bitmap");
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f1610b.equals(((o) obj).f1610b);
        }
        return false;
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return this.f1610b.hashCode();
    }
}

package c.b.a.m.w.g;

import android.content.Context;
import android.graphics.Bitmap;
import c.b.a.m.s;
import c.b.a.m.u.w;
import java.security.MessageDigest;
import java.util.Objects;

/* loaded from: classes.dex */
public class f implements s<c> {

    /* renamed from: b, reason: collision with root package name */
    public final s<Bitmap> f1652b;

    public f(s<Bitmap> sVar) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.f1652b = sVar;
    }

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        this.f1652b.a(messageDigest);
    }

    @Override // c.b.a.m.s
    public w<c> b(Context context, w<c> wVar, int i, int i2) {
        c b2 = wVar.b();
        w<Bitmap> eVar = new c.b.a.m.w.c.e(b2.b(), c.b.a.b.b(context).f1252b);
        w<Bitmap> b3 = this.f1652b.b(context, eVar, i, i2);
        if (!eVar.equals(b3)) {
            eVar.e();
        }
        Bitmap b4 = b3.b();
        b2.f1649b.f1651a.c(this.f1652b, b4);
        return wVar;
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f1652b.equals(((f) obj).f1652b);
        }
        return false;
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return this.f1652b.hashCode();
    }
}

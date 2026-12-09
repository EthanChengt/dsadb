package c.b.a.m.w.h;

import android.graphics.Bitmap;
import c.b.a.m.o;
import c.b.a.m.u.w;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap.CompressFormat f1663a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b, reason: collision with root package name */
    public final int f1664b = 100;

    @Override // c.b.a.m.w.h.e
    public w<byte[]> a(w<Bitmap> wVar, o oVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wVar.b().compress(this.f1663a, this.f1664b, byteArrayOutputStream);
        wVar.e();
        return new c.b.a.m.w.d.b(byteArrayOutputStream.toByteArray());
    }
}

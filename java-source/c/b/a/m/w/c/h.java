package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class h implements c.b.a.m.q<ByteBuffer, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final d f1593a = new d();

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, c.b.a.m.o oVar) {
        return this.f1593a.a(ImageDecoder.createSource(byteBuffer), i, i2, oVar);
    }

    @Override // c.b.a.m.q
    public /* bridge */ /* synthetic */ boolean b(ByteBuffer byteBuffer, c.b.a.m.o oVar) {
        return true;
    }
}

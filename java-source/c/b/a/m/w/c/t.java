package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class t implements c.b.a.m.q<InputStream, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final d f1622a = new d();

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(InputStream inputStream, int i, int i2, c.b.a.m.o oVar) {
        InputStream inputStream2 = inputStream;
        AtomicReference<byte[]> atomicReference = c.b.a.s.a.f1738a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = c.b.a.s.a.f1738a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int read = inputStream2.read(andSet);
            if (read < 0) {
                c.b.a.s.a.f1738a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return this.f1622a.a(ImageDecoder.createSource((ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0)), i, i2, oVar);
            }
            byteArrayOutputStream.write(andSet, 0, read);
        }
    }

    @Override // c.b.a.m.q
    public /* bridge */ /* synthetic */ boolean b(InputStream inputStream, c.b.a.m.o oVar) {
        return true;
    }
}

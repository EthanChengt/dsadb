package c.b.a.m.w.c;

import android.graphics.Bitmap;
import c.b.a.s.a;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class g implements c.b.a.m.q<ByteBuffer, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final m f1592a;

    public g(m mVar) {
        this.f1592a = mVar;
    }

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, c.b.a.m.o oVar) {
        AtomicReference<byte[]> atomicReference = c.b.a.s.a.f1738a;
        return this.f1592a.b(new a.C0072a(byteBuffer), i, i2, oVar, m.k);
    }

    @Override // c.b.a.m.q
    public boolean b(ByteBuffer byteBuffer, c.b.a.m.o oVar) {
        Objects.requireNonNull(this.f1592a);
        return true;
    }
}

package c.b.a.m.w.h;

import c.b.a.m.o;
import c.b.a.m.u.w;
import c.b.a.s.a;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class d implements e<c.b.a.m.w.g.c, byte[]> {
    @Override // c.b.a.m.w.h.e
    public w<byte[]> a(w<c.b.a.m.w.g.c> wVar, o oVar) {
        byte[] bArr;
        ByteBuffer asReadOnlyBuffer = wVar.b().f1649b.f1651a.f1653a.g().asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = c.b.a.s.a.f1738a;
        a.b bVar = (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) ? null : new a.b(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
        if (bVar != null && bVar.f1741a == 0 && bVar.f1742b == bVar.f1743c.length) {
            bArr = asReadOnlyBuffer.array();
        } else {
            ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
            asReadOnlyBuffer2.position(0);
            asReadOnlyBuffer2.get(bArr2);
            bArr = bArr2;
        }
        return new c.b.a.m.w.d.b(bArr);
    }
}

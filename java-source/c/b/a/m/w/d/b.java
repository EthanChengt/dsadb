package c.b.a.m.w.d;

import c.b.a.m.u.w;
import java.util.Objects;

/* loaded from: classes.dex */
public class b implements w<byte[]> {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f1638b;

    public b(byte[] bArr) {
        Objects.requireNonNull(bArr, "Argument must not be null");
        this.f1638b = bArr;
    }

    @Override // c.b.a.m.u.w
    public byte[] b() {
        return this.f1638b;
    }

    @Override // c.b.a.m.u.w
    public int c() {
        return this.f1638b.length;
    }

    @Override // c.b.a.m.u.w
    public Class<byte[]> d() {
        return byte[].class;
    }

    @Override // c.b.a.m.u.w
    public void e() {
    }
}

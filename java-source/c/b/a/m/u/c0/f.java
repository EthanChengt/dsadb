package c.b.a.m.u.c0;

/* loaded from: classes.dex */
public final class f implements a<byte[]> {
    @Override // c.b.a.m.u.c0.a
    public String a() {
        return "ByteArrayPool";
    }

    @Override // c.b.a.m.u.c0.a
    public int b(byte[] bArr) {
        return bArr.length;
    }

    @Override // c.b.a.m.u.c0.a
    public int c() {
        return 1;
    }

    @Override // c.b.a.m.u.c0.a
    public byte[] newArray(int i) {
        return new byte[i];
    }
}

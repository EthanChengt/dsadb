package c.b.a.r;

import c.b.a.m.m;
import c.b.a.s.j;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class a implements m {
    public static final /* synthetic */ int d = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f1733b;

    /* renamed from: c, reason: collision with root package name */
    public final m f1734c;

    public a(int i, m mVar) {
        this.f1733b = i;
        this.f1734c = mVar;
    }

    @Override // c.b.a.m.m
    public void a(MessageDigest messageDigest) {
        this.f1734c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f1733b).array());
    }

    @Override // c.b.a.m.m
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1733b == aVar.f1733b && this.f1734c.equals(aVar.f1734c);
    }

    @Override // c.b.a.m.m
    public int hashCode() {
        return j.g(this.f1734c, this.f1733b);
    }
}

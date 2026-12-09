package c.b.a.m.w.d;

import c.b.a.m.t.e;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class a implements e<ByteBuffer> {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f1637a;

    /* renamed from: c.b.a.m.w.d.a$a, reason: collision with other inner class name */
    public static class C0067a implements e.a<ByteBuffer> {
        @Override // c.b.a.m.t.e.a
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // c.b.a.m.t.e.a
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f1637a = byteBuffer;
    }

    @Override // c.b.a.m.t.e
    public ByteBuffer a() {
        this.f1637a.position(0);
        return this.f1637a;
    }

    @Override // c.b.a.m.t.e
    public void b() {
    }
}

package c.b.a.m.v;

import c.b.a.m.t.d;
import c.b.a.m.v.n;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class b<Data> implements n<byte[], Data> {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0061b<Data> f1491a;

    public static class a implements o<byte[], ByteBuffer> {

        /* renamed from: c.b.a.m.v.b$a$a, reason: collision with other inner class name */
        public class C0060a implements InterfaceC0061b<ByteBuffer> {
            public C0060a(a aVar) {
            }

            @Override // c.b.a.m.v.b.InterfaceC0061b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // c.b.a.m.v.b.InterfaceC0061b
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // c.b.a.m.v.o
        public n<byte[], ByteBuffer> b(r rVar) {
            return new b(new C0060a(this));
        }
    }

    /* renamed from: c.b.a.m.v.b$b, reason: collision with other inner class name */
    public interface InterfaceC0061b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public static class c<Data> implements c.b.a.m.t.d<Data> {

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f1492b;

        /* renamed from: c, reason: collision with root package name */
        public final InterfaceC0061b<Data> f1493c;

        public c(byte[] bArr, InterfaceC0061b<Data> interfaceC0061b) {
            this.f1492b = bArr;
            this.f1493c = interfaceC0061b;
        }

        @Override // c.b.a.m.t.d
        public Class<Data> a() {
            return this.f1493c.a();
        }

        @Override // c.b.a.m.t.d
        public void b() {
        }

        @Override // c.b.a.m.t.d
        public c.b.a.m.a c() {
            return c.b.a.m.a.LOCAL;
        }

        @Override // c.b.a.m.t.d
        public void cancel() {
        }

        @Override // c.b.a.m.t.d
        public void e(c.b.a.f fVar, d.a<? super Data> aVar) {
            aVar.f(this.f1493c.b(this.f1492b));
        }
    }

    public static class d implements o<byte[], InputStream> {

        public class a implements InterfaceC0061b<InputStream> {
            public a(d dVar) {
            }

            @Override // c.b.a.m.v.b.InterfaceC0061b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // c.b.a.m.v.b.InterfaceC0061b
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // c.b.a.m.v.o
        public n<byte[], InputStream> b(r rVar) {
            return new b(new a(this));
        }
    }

    public b(InterfaceC0061b<Data> interfaceC0061b) {
        this.f1491a = interfaceC0061b;
    }

    @Override // c.b.a.m.v.n
    public n.a a(byte[] bArr, int i, int i2, c.b.a.m.o oVar) {
        byte[] bArr2 = bArr;
        return new n.a(new c.b.a.r.d(bArr2), new c(bArr2, this.f1491a));
    }

    @Override // c.b.a.m.v.n
    public /* bridge */ /* synthetic */ boolean b(byte[] bArr) {
        return true;
    }
}

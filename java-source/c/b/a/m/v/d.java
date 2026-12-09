package c.b.a.m.v;

import android.util.Log;
import c.b.a.m.t.d;
import c.b.a.m.v.n;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class d implements n<File, ByteBuffer> {

    public static final class a implements c.b.a.m.t.d<ByteBuffer> {

        /* renamed from: b, reason: collision with root package name */
        public final File f1494b;

        public a(File file) {
            this.f1494b = file;
        }

        @Override // c.b.a.m.t.d
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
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
        public void e(c.b.a.f fVar, d.a<? super ByteBuffer> aVar) {
            try {
                aVar.f(c.b.a.s.a.a(this.f1494b));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                aVar.d(e);
            }
        }
    }

    public static class b implements o<File, ByteBuffer> {
        @Override // c.b.a.m.v.o
        public n<File, ByteBuffer> b(r rVar) {
            return new d();
        }
    }

    @Override // c.b.a.m.v.n
    public n.a<ByteBuffer> a(File file, int i, int i2, c.b.a.m.o oVar) {
        File file2 = file;
        return new n.a<>(new c.b.a.r.d(file2), new a(file2));
    }

    @Override // c.b.a.m.v.n
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}

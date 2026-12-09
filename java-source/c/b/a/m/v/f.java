package c.b.a.m.v;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import c.b.a.m.t.d;
import c.b.a.m.v.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class f<Data> implements n<File, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final d<Data> f1499a;

    public static class a<Data> implements o<File, Data> {

        /* renamed from: a, reason: collision with root package name */
        public final d<Data> f1500a;

        public a(d<Data> dVar) {
            this.f1500a = dVar;
        }

        @Override // c.b.a.m.v.o
        public final n<File, Data> b(r rVar) {
            return new f(this.f1500a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // c.b.a.m.v.f.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // c.b.a.m.v.f.d
            public ParcelFileDescriptor b(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // c.b.a.m.v.f.d
            public void c(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements c.b.a.m.t.d<Data> {

        /* renamed from: b, reason: collision with root package name */
        public final File f1501b;

        /* renamed from: c, reason: collision with root package name */
        public final d<Data> f1502c;
        public Data d;

        public c(File file, d<Data> dVar) {
            this.f1501b = file;
            this.f1502c = dVar;
        }

        @Override // c.b.a.m.t.d
        public Class<Data> a() {
            return this.f1502c.a();
        }

        @Override // c.b.a.m.t.d
        public void b() {
            Data data = this.d;
            if (data != null) {
                try {
                    this.f1502c.c(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // c.b.a.m.t.d
        public c.b.a.m.a c() {
            return c.b.a.m.a.LOCAL;
        }

        @Override // c.b.a.m.t.d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // c.b.a.m.t.d
        public void e(c.b.a.f fVar, d.a<? super Data> aVar) {
            try {
                Data b2 = this.f1502c.b(this.f1501b);
                this.d = b2;
                aVar.f(b2);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.d(e);
            }
        }
    }

    public interface d<Data> {
        Class<Data> a();

        Data b(File file);

        void c(Data data);
    }

    public static class e extends a<InputStream> {

        public class a implements d<InputStream> {
            @Override // c.b.a.m.v.f.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // c.b.a.m.v.f.d
            public InputStream b(File file) {
                return new FileInputStream(file);
            }

            @Override // c.b.a.m.v.f.d
            public void c(InputStream inputStream) {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    public f(d<Data> dVar) {
        this.f1499a = dVar;
    }

    @Override // c.b.a.m.v.n
    public n.a a(File file, int i, int i2, c.b.a.m.o oVar) {
        File file2 = file;
        return new n.a(new c.b.a.r.d(file2), new c(file2, this.f1499a));
    }

    @Override // c.b.a.m.v.n
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}

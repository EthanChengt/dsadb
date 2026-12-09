package c.b.a.m.v;

import android.util.Base64;
import c.b.a.m.t.d;
import c.b.a.m.v.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final a<Data> f1495a;

    public interface a<Data> {
    }

    public static final class b<Data> implements c.b.a.m.t.d<Data> {

        /* renamed from: b, reason: collision with root package name */
        public final String f1496b;

        /* renamed from: c, reason: collision with root package name */
        public final a<Data> f1497c;
        public Data d;

        public b(String str, a<Data> aVar) {
            this.f1496b = str;
            this.f1497c = aVar;
        }

        @Override // c.b.a.m.t.d
        public Class<Data> a() {
            Objects.requireNonNull((c.a) this.f1497c);
            return InputStream.class;
        }

        @Override // c.b.a.m.t.d
        public void b() {
            try {
                a<Data> aVar = this.f1497c;
                Data data = this.d;
                Objects.requireNonNull((c.a) aVar);
                ((InputStream) data).close();
            } catch (IOException unused) {
            }
        }

        @Override // c.b.a.m.t.d
        public c.b.a.m.a c() {
            return c.b.a.m.a.LOCAL;
        }

        @Override // c.b.a.m.t.d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [Data, java.lang.Object] */
        @Override // c.b.a.m.t.d
        public void e(c.b.a.f fVar, d.a<? super Data> aVar) {
            try {
                ?? r2 = (Data) ((c.a) this.f1497c).a(this.f1496b);
                this.d = r2;
                aVar.f(r2);
            } catch (IllegalArgumentException e) {
                aVar.d(e);
            }
        }
    }

    public static final class c<Model> implements o<Model, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final a<InputStream> f1498a = new a(this);

        public class a implements a<InputStream> {
            public a(c cVar) {
            }

            public Object a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int indexOf = str.indexOf(44);
                if (indexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, indexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // c.b.a.m.v.o
        public n<Model, InputStream> b(r rVar) {
            return new e(this.f1498a);
        }
    }

    public e(a<Data> aVar) {
        this.f1495a = aVar;
    }

    @Override // c.b.a.m.v.n
    public n.a<Data> a(Model model, int i, int i2, c.b.a.m.o oVar) {
        return new n.a<>(new c.b.a.r.d(model), new b(model.toString(), this.f1495a));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Model model) {
        return model.toString().startsWith("data:image");
    }
}

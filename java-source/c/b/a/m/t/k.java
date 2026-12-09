package c.b.a.m.t;

import c.b.a.m.t.e;
import c.b.a.m.w.c.w;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final w f1332a;

    public static final class a implements e.a<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.m.u.c0.b f1333a;

        public a(c.b.a.m.u.c0.b bVar) {
            this.f1333a = bVar;
        }

        @Override // c.b.a.m.t.e.a
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // c.b.a.m.t.e.a
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f1333a);
        }
    }

    public k(InputStream inputStream, c.b.a.m.u.c0.b bVar) {
        w wVar = new w(inputStream, bVar);
        this.f1332a = wVar;
        wVar.mark(5242880);
    }

    @Override // c.b.a.m.t.e
    public void b() {
        this.f1332a.b();
    }

    @Override // c.b.a.m.t.e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InputStream a() {
        this.f1332a.reset();
        return this.f1332a;
    }
}

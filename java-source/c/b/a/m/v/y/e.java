package c.b.a.m.v.y;

import c.b.a.m.v.g;
import c.b.a.m.v.n;
import c.b.a.m.v.o;
import c.b.a.m.v.r;
import java.io.InputStream;
import java.net.URL;

/* loaded from: classes.dex */
public class e implements n<URL, InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final n<g, InputStream> f1569a;

    public static class a implements o<URL, InputStream> {
        @Override // c.b.a.m.v.o
        public n<URL, InputStream> b(r rVar) {
            return new e(rVar.b(g.class, InputStream.class));
        }
    }

    public e(n<g, InputStream> nVar) {
        this.f1569a = nVar;
    }

    @Override // c.b.a.m.v.n
    public n.a<InputStream> a(URL url, int i, int i2, c.b.a.m.o oVar) {
        return this.f1569a.a(new g(url), i, i2, oVar);
    }

    @Override // c.b.a.m.v.n
    public /* bridge */ /* synthetic */ boolean b(URL url) {
        return true;
    }
}

package c.b.a.m.v;

import android.net.Uri;
import c.b.a.m.v.n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class x<Data> implements n<Uri, Data> {

    /* renamed from: b, reason: collision with root package name */
    public static final Set<String> f1553b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a, reason: collision with root package name */
    public final n<g, Data> f1554a;

    public static class a implements o<Uri, InputStream> {
        @Override // c.b.a.m.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new x(rVar.b(g.class, InputStream.class));
        }
    }

    public x(n<g, Data> nVar) {
        this.f1554a = nVar;
    }

    @Override // c.b.a.m.v.n
    public n.a a(Uri uri, int i, int i2, c.b.a.m.o oVar) {
        return this.f1554a.a(new g(uri.toString()), i, i2, oVar);
    }

    @Override // c.b.a.m.v.n
    public boolean b(Uri uri) {
        return f1553b.contains(uri.getScheme());
    }
}

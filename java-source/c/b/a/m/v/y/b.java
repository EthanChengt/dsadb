package c.b.a.m.v.y;

import android.content.Context;
import android.net.Uri;
import b.s.m;
import c.b.a.m.t.o.b;
import c.b.a.m.v.n;
import c.b.a.m.v.o;
import c.b.a.m.v.r;
import java.io.InputStream;

/* loaded from: classes.dex */
public class b implements n<Uri, InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1558a;

    public static class a implements o<Uri, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final Context f1559a;

        public a(Context context) {
            this.f1559a = context;
        }

        @Override // c.b.a.m.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new b(this.f1559a);
        }
    }

    public b(Context context) {
        this.f1558a = context.getApplicationContext();
    }

    @Override // c.b.a.m.v.n
    public n.a<InputStream> a(Uri uri, int i, int i2, c.b.a.m.o oVar) {
        Uri uri2 = uri;
        if (!m.A(i, i2)) {
            return null;
        }
        c.b.a.r.d dVar = new c.b.a.r.d(uri2);
        Context context = this.f1558a;
        return new n.a<>(dVar, c.b.a.m.t.o.b.d(context, uri2, new b.a(context.getContentResolver())));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return m.z(uri2) && !uri2.getPathSegments().contains("video");
    }
}

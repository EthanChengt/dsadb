package c.b.a.m.v;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import c.b.a.m.t.d;
import c.b.a.m.v.n;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: classes.dex */
public final class k implements n<Uri, File> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1512a;

    public static final class a implements o<Uri, File> {

        /* renamed from: a, reason: collision with root package name */
        public final Context f1513a;

        public a(Context context) {
            this.f1513a = context;
        }

        @Override // c.b.a.m.v.o
        public n<Uri, File> b(r rVar) {
            return new k(this.f1513a);
        }
    }

    public static class b implements c.b.a.m.t.d<File> {
        public static final String[] d = {"_data"};

        /* renamed from: b, reason: collision with root package name */
        public final Context f1514b;

        /* renamed from: c, reason: collision with root package name */
        public final Uri f1515c;

        public b(Context context, Uri uri) {
            this.f1514b = context;
            this.f1515c = uri;
        }

        @Override // c.b.a.m.t.d
        public Class<File> a() {
            return File.class;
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
        public void e(c.b.a.f fVar, d.a<? super File> aVar) {
            Cursor query = this.f1514b.getContentResolver().query(this.f1515c, d, null, null, null);
            if (query != null) {
                try {
                    r0 = query.moveToFirst() ? query.getString(query.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    query.close();
                }
            }
            if (!TextUtils.isEmpty(r0)) {
                aVar.f(new File(r0));
                return;
            }
            StringBuilder e = c.a.a.a.a.e("Failed to find file path for: ");
            e.append(this.f1515c);
            aVar.d(new FileNotFoundException(e.toString()));
        }
    }

    public k(Context context) {
        this.f1512a = context;
    }

    @Override // c.b.a.m.v.n
    public n.a<File> a(Uri uri, int i, int i2, c.b.a.m.o oVar) {
        Uri uri2 = uri;
        return new n.a<>(new c.b.a.r.d(uri2), new b(this.f1512a, uri2));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Uri uri) {
        return b.s.m.z(uri);
    }
}

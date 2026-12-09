package c.b.a.m.v.y;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import b.s.m;
import c.b.a.f;
import c.b.a.m.t.d;
import c.b.a.m.v.n;
import c.b.a.m.v.o;
import c.b.a.m.v.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class d<DataT> implements n<Uri, DataT> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1562a;

    /* renamed from: b, reason: collision with root package name */
    public final n<File, DataT> f1563b;

    /* renamed from: c, reason: collision with root package name */
    public final n<Uri, DataT> f1564c;
    public final Class<DataT> d;

    public static abstract class a<DataT> implements o<Uri, DataT> {

        /* renamed from: a, reason: collision with root package name */
        public final Context f1565a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<DataT> f1566b;

        public a(Context context, Class<DataT> cls) {
            this.f1565a = context;
            this.f1566b = cls;
        }

        @Override // c.b.a.m.v.o
        public final n<Uri, DataT> b(r rVar) {
            return new d(this.f1565a, rVar.b(File.class, this.f1566b), rVar.b(Uri.class, this.f1566b), this.f1566b);
        }
    }

    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* renamed from: c.b.a.m.v.y.d$d, reason: collision with other inner class name */
    public static final class C0064d<DataT> implements c.b.a.m.t.d<DataT> {
        public static final String[] l = {"_data"};

        /* renamed from: b, reason: collision with root package name */
        public final Context f1567b;

        /* renamed from: c, reason: collision with root package name */
        public final n<File, DataT> f1568c;
        public final n<Uri, DataT> d;
        public final Uri e;
        public final int f;
        public final int g;
        public final c.b.a.m.o h;
        public final Class<DataT> i;
        public volatile boolean j;
        public volatile c.b.a.m.t.d<DataT> k;

        public C0064d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i, int i2, c.b.a.m.o oVar, Class<DataT> cls) {
            this.f1567b = context.getApplicationContext();
            this.f1568c = nVar;
            this.d = nVar2;
            this.e = uri;
            this.f = i;
            this.g = i2;
            this.h = oVar;
            this.i = cls;
        }

        @Override // c.b.a.m.t.d
        public Class<DataT> a() {
            return this.i;
        }

        @Override // c.b.a.m.t.d
        public void b() {
            c.b.a.m.t.d<DataT> dVar = this.k;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // c.b.a.m.t.d
        public c.b.a.m.a c() {
            return c.b.a.m.a.LOCAL;
        }

        @Override // c.b.a.m.t.d
        public void cancel() {
            this.j = true;
            c.b.a.m.t.d<DataT> dVar = this.k;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        public final c.b.a.m.t.d<DataT> d() {
            n.a<DataT> a2;
            Cursor cursor = null;
            if (Environment.isExternalStorageLegacy()) {
                n<File, DataT> nVar = this.f1568c;
                Uri uri = this.e;
                try {
                    Cursor query = this.f1567b.getContentResolver().query(uri, l, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                                if (TextUtils.isEmpty(string)) {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                                File file = new File(string);
                                query.close();
                                a2 = nVar.a(file, this.f, this.g, this.h);
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = query;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                a2 = this.d.a(this.f1567b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0 ? MediaStore.setRequireOriginal(this.e) : this.e, this.f, this.g, this.h);
            }
            if (a2 != null) {
                return a2.f1522c;
            }
            return null;
        }

        @Override // c.b.a.m.t.d
        public void e(f fVar, d.a<? super DataT> aVar) {
            try {
                c.b.a.m.t.d<DataT> d = d();
                if (d == null) {
                    aVar.d(new IllegalArgumentException("Failed to build fetcher for: " + this.e));
                    return;
                }
                this.k = d;
                if (this.j) {
                    cancel();
                } else {
                    d.e(fVar, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.d(e);
            }
        }
    }

    public d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f1562a = context.getApplicationContext();
        this.f1563b = nVar;
        this.f1564c = nVar2;
        this.d = cls;
    }

    @Override // c.b.a.m.v.n
    public n.a a(Uri uri, int i, int i2, c.b.a.m.o oVar) {
        Uri uri2 = uri;
        return new n.a(new c.b.a.r.d(uri2), new C0064d(this.f1562a, this.f1563b, this.f1564c, uri2, i, i2, oVar, this.d));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && m.z(uri);
    }
}

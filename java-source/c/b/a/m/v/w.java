package c.b.a.m.v;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import c.b.a.m.v.n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {

    /* renamed from: b, reason: collision with root package name */
    public static final Set<String> f1548b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: a, reason: collision with root package name */
    public final c<Data> f1549a;

    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f1550a;

        public a(ContentResolver contentResolver) {
            this.f1550a = contentResolver;
        }

        @Override // c.b.a.m.v.w.c
        public c.b.a.m.t.d<AssetFileDescriptor> a(Uri uri) {
            return new c.b.a.m.t.a(this.f1550a, uri);
        }

        @Override // c.b.a.m.v.o
        public n<Uri, AssetFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f1551a;

        public b(ContentResolver contentResolver) {
            this.f1551a = contentResolver;
        }

        @Override // c.b.a.m.v.w.c
        public c.b.a.m.t.d<ParcelFileDescriptor> a(Uri uri) {
            return new c.b.a.m.t.i(this.f1551a, uri);
        }

        @Override // c.b.a.m.v.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public interface c<Data> {
        c.b.a.m.t.d<Data> a(Uri uri);
    }

    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f1552a;

        public d(ContentResolver contentResolver) {
            this.f1552a = contentResolver;
        }

        @Override // c.b.a.m.v.w.c
        public c.b.a.m.t.d<InputStream> a(Uri uri) {
            return new c.b.a.m.t.n(this.f1552a, uri);
        }

        @Override // c.b.a.m.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new w(this);
        }
    }

    public w(c<Data> cVar) {
        this.f1549a = cVar;
    }

    @Override // c.b.a.m.v.n
    public n.a a(Uri uri, int i, int i2, c.b.a.m.o oVar) {
        Uri uri2 = uri;
        return new n.a(new c.b.a.r.d(uri2), this.f1549a.a(uri2));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Uri uri) {
        return f1548b.contains(uri.getScheme());
    }
}

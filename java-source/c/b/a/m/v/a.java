package c.b.a.m.v;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import c.b.a.m.v.n;
import java.io.InputStream;

/* loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final AssetManager f1487a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0059a<Data> f1488b;

    /* renamed from: c.b.a.m.v.a$a, reason: collision with other inner class name */
    public interface InterfaceC0059a<Data> {
        c.b.a.m.t.d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, InterfaceC0059a<ParcelFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final AssetManager f1489a;

        public b(AssetManager assetManager) {
            this.f1489a = assetManager;
        }

        @Override // c.b.a.m.v.a.InterfaceC0059a
        public c.b.a.m.t.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new c.b.a.m.t.h(assetManager, str);
        }

        @Override // c.b.a.m.v.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.f1489a, this);
        }
    }

    public static class c implements o<Uri, InputStream>, InterfaceC0059a<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final AssetManager f1490a;

        public c(AssetManager assetManager) {
            this.f1490a = assetManager;
        }

        @Override // c.b.a.m.v.a.InterfaceC0059a
        public c.b.a.m.t.d<InputStream> a(AssetManager assetManager, String str) {
            return new c.b.a.m.t.m(assetManager, str);
        }

        @Override // c.b.a.m.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new a(this.f1490a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0059a<Data> interfaceC0059a) {
        this.f1487a = assetManager;
        this.f1488b = interfaceC0059a;
    }

    @Override // c.b.a.m.v.n
    public n.a a(Uri uri, int i, int i2, c.b.a.m.o oVar) {
        Uri uri2 = uri;
        return new n.a(new c.b.a.r.d(uri2), this.f1488b.a(this.f1487a, uri2.toString().substring(22)));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }
}

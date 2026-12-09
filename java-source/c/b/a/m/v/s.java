package c.b.a.m.v;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import c.b.a.m.v.n;
import java.io.InputStream;

/* loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final n<Uri, Data> f1537a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f1538b;

    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f1539a;

        public a(Resources resources) {
            this.f1539a = resources;
        }

        @Override // c.b.a.m.v.o
        public n<Integer, AssetFileDescriptor> b(r rVar) {
            return new s(this.f1539a, rVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f1540a;

        public b(Resources resources) {
            this.f1540a = resources;
        }

        @Override // c.b.a.m.v.o
        public n<Integer, ParcelFileDescriptor> b(r rVar) {
            return new s(this.f1540a, rVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<Integer, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f1541a;

        public c(Resources resources) {
            this.f1541a = resources;
        }

        @Override // c.b.a.m.v.o
        public n<Integer, InputStream> b(r rVar) {
            return new s(this.f1541a, rVar.b(Uri.class, InputStream.class));
        }
    }

    public static class d implements o<Integer, Uri> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f1542a;

        public d(Resources resources) {
            this.f1542a = resources;
        }

        @Override // c.b.a.m.v.o
        public n<Integer, Uri> b(r rVar) {
            return new s(this.f1542a, v.f1545a);
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f1538b = resources;
        this.f1537a = nVar;
    }

    @Override // c.b.a.m.v.n
    public n.a a(Integer num, int i, int i2, c.b.a.m.o oVar) {
        Uri uri;
        Integer num2 = num;
        try {
            uri = Uri.parse("android.resource://" + this.f1538b.getResourcePackageName(num2.intValue()) + '/' + this.f1538b.getResourceTypeName(num2.intValue()) + '/' + this.f1538b.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException e) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f1537a.a(uri, i, i2, oVar);
    }

    @Override // c.b.a.m.v.n
    public /* bridge */ /* synthetic */ boolean b(Integer num) {
        return true;
    }
}

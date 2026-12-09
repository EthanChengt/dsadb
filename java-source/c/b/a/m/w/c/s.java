package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public interface s {

    public static final class a implements s {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.m.t.k f1616a;

        /* renamed from: b, reason: collision with root package name */
        public final c.b.a.m.u.c0.b f1617b;

        /* renamed from: c, reason: collision with root package name */
        public final List<ImageHeaderParser> f1618c;

        public a(InputStream inputStream, List<ImageHeaderParser> list, c.b.a.m.u.c0.b bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.f1617b = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.f1618c = list;
            this.f1616a = new c.b.a.m.t.k(inputStream, bVar);
        }

        @Override // c.b.a.m.w.c.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f1616a.a(), null, options);
        }

        @Override // c.b.a.m.w.c.s
        public ImageHeaderParser.ImageType b() {
            return b.s.m.v(this.f1618c, this.f1616a.a(), this.f1617b);
        }

        @Override // c.b.a.m.w.c.s
        public void c() {
            w wVar = this.f1616a.f1332a;
            synchronized (wVar) {
                wVar.d = wVar.f1626b.length;
            }
        }

        @Override // c.b.a.m.w.c.s
        public int d() {
            return b.s.m.q(this.f1618c, this.f1616a.a(), this.f1617b);
        }
    }

    public static final class b implements s {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.m.u.c0.b f1619a;

        /* renamed from: b, reason: collision with root package name */
        public final List<ImageHeaderParser> f1620b;

        /* renamed from: c, reason: collision with root package name */
        public final ParcelFileDescriptorRewinder f1621c;

        public b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, c.b.a.m.u.c0.b bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.f1619a = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.f1620b = list;
            this.f1621c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // c.b.a.m.w.c.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f1621c.a().getFileDescriptor(), null, options);
        }

        @Override // c.b.a.m.w.c.s
        public ImageHeaderParser.ImageType b() {
            return b.s.m.w(this.f1620b, new c.b.a.m.h(this.f1621c, this.f1619a));
        }

        @Override // c.b.a.m.w.c.s
        public void c() {
        }

        @Override // c.b.a.m.w.c.s
        public int d() {
            return b.s.m.r(this.f1620b, new c.b.a.m.j(this.f1621c, this.f1619a));
        }
    }

    Bitmap a(BitmapFactory.Options options);

    ImageHeaderParser.ImageType b();

    void c();

    int d();
}

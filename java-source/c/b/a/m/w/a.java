package c.b.a.m.w;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import c.b.a.m.n;
import c.b.a.m.o;
import c.b.a.m.p;
import c.b.a.m.q;
import c.b.a.m.u.w;
import c.b.a.m.w.c.d;
import c.b.a.m.w.c.e;
import c.b.a.m.w.c.l;
import c.b.a.m.w.c.m;
import c.b.a.m.w.c.r;

/* loaded from: classes.dex */
public abstract class a<T> implements q<ImageDecoder.Source, T> {

    /* renamed from: a, reason: collision with root package name */
    public final r f1570a = r.a();

    /* renamed from: c.b.a.m.w.a$a, reason: collision with other inner class name */
    public class C0065a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1571a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f1572b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f1573c;
        public final /* synthetic */ c.b.a.m.b d;
        public final /* synthetic */ l e;
        public final /* synthetic */ p f;

        /* renamed from: c.b.a.m.w.a$a$a, reason: collision with other inner class name */
        public class C0066a implements ImageDecoder.OnPartialImageListener {
            public C0066a(C0065a c0065a) {
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        public C0065a(int i, int i2, boolean z, c.b.a.m.b bVar, l lVar, p pVar) {
            this.f1571a = i;
            this.f1572b = i2;
            this.f1573c = z;
            this.d = bVar;
            this.e = lVar;
            this.f = pVar;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            ColorSpace.Named named;
            boolean z = false;
            if (a.this.f1570a.b(this.f1571a, this.f1572b, this.f1573c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.d == c.b.a.m.b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C0066a(this));
            Size size = imageInfo.getSize();
            int i = this.f1571a;
            if (i == Integer.MIN_VALUE) {
                i = size.getWidth();
            }
            int i2 = this.f1572b;
            if (i2 == Integer.MIN_VALUE) {
                i2 = size.getHeight();
            }
            float b2 = this.e.b(size.getWidth(), size.getHeight(), i, i2);
            int round = Math.round(size.getWidth() * b2);
            int round2 = Math.round(size.getHeight() * b2);
            if (Log.isLoggable("ImageDecoder", 2)) {
                StringBuilder e = c.a.a.a.a.e("Resizing from [");
                e.append(size.getWidth());
                e.append("x");
                e.append(size.getHeight());
                e.append("] to [");
                e.append(round);
                e.append("x");
                e.append(round2);
                e.append("] scaleFactor: ");
                e.append(b2);
                Log.v("ImageDecoder", e.toString());
            }
            imageDecoder.setTargetSize(round, round2);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                if (this.f == p.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    z = true;
                }
                if (z) {
                    named = ColorSpace.Named.DISPLAY_P3;
                    imageDecoder.setTargetColorSpace(ColorSpace.get(named));
                }
            } else if (i3 < 26) {
                return;
            }
            named = ColorSpace.Named.SRGB;
            imageDecoder.setTargetColorSpace(ColorSpace.get(named));
        }
    }

    @Override // c.b.a.m.q
    public /* bridge */ /* synthetic */ boolean b(ImageDecoder.Source source, o oVar) {
        return true;
    }

    @Override // c.b.a.m.q
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final w<T> a(ImageDecoder.Source source, int i, int i2, o oVar) {
        c.b.a.m.b bVar = (c.b.a.m.b) oVar.c(m.f);
        l lVar = (l) oVar.c(l.f);
        n<Boolean> nVar = m.i;
        d dVar = (d) this;
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new C0065a(i, i2, oVar.c(nVar) != null && ((Boolean) oVar.c(nVar)).booleanValue(), bVar, lVar, (p) oVar.c(m.g)));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            StringBuilder e = c.a.a.a.a.e("Decoded [");
            e.append(decodeBitmap.getWidth());
            e.append("x");
            e.append(decodeBitmap.getHeight());
            e.append("] for [");
            e.append(i);
            e.append("x");
            e.append(i2);
            e.append("]");
            Log.v("BitmapImageDecoder", e.toString());
        }
        return new e(decodeBitmap, dVar.f1589b);
    }
}

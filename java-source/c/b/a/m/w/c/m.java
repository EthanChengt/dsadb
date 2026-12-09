package c.b.a.m.w.c;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import c.b.a.m.w.c.s;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* loaded from: classes.dex */
public final class m {
    public static final c.b.a.m.n<c.b.a.m.b> f = c.b.a.m.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", c.b.a.m.b.PREFER_ARGB_8888);
    public static final c.b.a.m.n<c.b.a.m.p> g = c.b.a.m.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", c.b.a.m.p.SRGB);
    public static final c.b.a.m.n<Boolean> h;
    public static final c.b.a.m.n<Boolean> i;
    public static final Set<String> j;
    public static final b k;
    public static final Set<ImageHeaderParser.ImageType> l;
    public static final Queue<BitmapFactory.Options> m;

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1606a;

    /* renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f1607b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.u.c0.b f1608c;
    public final List<ImageHeaderParser> d;
    public final r e = r.a();

    public class a implements b {
        @Override // c.b.a.m.w.c.m.b
        public void a(c.b.a.m.u.c0.d dVar, Bitmap bitmap) {
        }

        @Override // c.b.a.m.w.c.m.b
        public void b() {
        }
    }

    public interface b {
        void a(c.b.a.m.u.c0.d dVar, Bitmap bitmap);

        void b();
    }

    static {
        c.b.a.m.n<l> nVar = l.f;
        Boolean bool = Boolean.FALSE;
        h = c.b.a.m.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        i = c.b.a.m.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        k = new a();
        l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = c.b.a.s.j.f1761a;
        m = new ArrayDeque(0);
    }

    public m(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, c.b.a.m.u.c0.d dVar, c.b.a.m.u.c0.b bVar) {
        this.d = list;
        Objects.requireNonNull(displayMetrics, "Argument must not be null");
        this.f1607b = displayMetrics;
        Objects.requireNonNull(dVar, "Argument must not be null");
        this.f1606a = dVar;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.f1608c = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap d(c.b.a.m.w.c.s r5, android.graphics.BitmapFactory.Options r6, c.b.a.m.w.c.m.b r7, c.b.a.m.u.c0.d r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.b()
            r5.c()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = c.b.a.m.w.c.z.d
            r4.lock()
            android.graphics.Bitmap r5 = r5.a(r6)     // Catch: java.lang.Throwable -> L1f java.lang.IllegalArgumentException -> L21
            r4.unlock()
            return r5
        L1f:
            r5 = move-exception
            goto L48
        L21:
            r4 = move-exception
            java.io.IOException r1 = i(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L1f
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L1f
            if (r2 == 0) goto L32
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L1f
        L32:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L47
            r8.e(r0)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L46
            r0 = 0
            r6.inBitmap = r0     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L46
            android.graphics.Bitmap r5 = d(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L46
            java.util.concurrent.locks.Lock r6 = c.b.a.m.w.c.z.d
            r6.unlock()
            return r5
        L46:
            throw r1     // Catch: java.lang.Throwable -> L1f
        L47:
            throw r1     // Catch: java.lang.Throwable -> L1f
        L48:
            java.util.concurrent.locks.Lock r6 = c.b.a.m.w.c.z.d
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.w.c.m.d(c.b.a.m.w.c.s, android.graphics.BitmapFactory$Options, c.b.a.m.w.c.m$b, c.b.a.m.u.c0.d):android.graphics.Bitmap");
    }

    @TargetApi(19)
    public static String e(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        StringBuilder e = c.a.a.a.a.e(" (");
        e.append(bitmap.getAllocationByteCount());
        e.append(")");
        String sb = e.toString();
        StringBuilder e2 = c.a.a.a.a.e("[");
        e2.append(bitmap.getWidth());
        e2.append("x");
        e2.append(bitmap.getHeight());
        e2.append("] ");
        e2.append(bitmap.getConfig());
        e2.append(sb);
        return e2.toString();
    }

    public static int f(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    public static int[] g(s sVar, BitmapFactory.Options options, b bVar, c.b.a.m.u.c0.d dVar) {
        options.inJustDecodeBounds = true;
        d(sVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static boolean h(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static IOException i(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + e(options.inBitmap), illegalArgumentException);
    }

    public static void j(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int k(double d) {
        return (int) (d + 0.5d);
    }

    public final c.b.a.m.u.w<Bitmap> a(s sVar, int i2, int i3, c.b.a.m.o oVar, b bVar) {
        Queue<BitmapFactory.Options> queue;
        BitmapFactory.Options poll;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f1608c.e(65536, byte[].class);
        synchronized (m.class) {
            queue = m;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                j(poll);
            }
            options = poll;
        }
        options.inTempStorage = bArr;
        c.b.a.m.b bVar2 = (c.b.a.m.b) oVar.c(f);
        c.b.a.m.p pVar = (c.b.a.m.p) oVar.c(g);
        l lVar = (l) oVar.c(l.f);
        boolean booleanValue = ((Boolean) oVar.c(h)).booleanValue();
        c.b.a.m.n<Boolean> nVar = i;
        try {
            e f2 = e.f(c(sVar, options, lVar, bVar2, pVar, oVar.c(nVar) != null && ((Boolean) oVar.c(nVar)).booleanValue(), i2, i3, booleanValue, bVar), this.f1606a);
            j(options);
            synchronized (queue) {
                queue.offer(options);
            }
            this.f1608c.d(bArr);
            return f2;
        } catch (Throwable th) {
            j(options);
            Queue<BitmapFactory.Options> queue2 = m;
            synchronized (queue2) {
                queue2.offer(options);
                this.f1608c.d(bArr);
                throw th;
            }
        }
    }

    public c.b.a.m.u.w<Bitmap> b(InputStream inputStream, int i2, int i3, c.b.a.m.o oVar, b bVar) {
        return a(new s.a(inputStream, this.d, this.f1608c), i2, i3, oVar, bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x043f, code lost:
    
        if (r11 >= 26) goto L171;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0572 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0382  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap c(c.b.a.m.w.c.s r33, android.graphics.BitmapFactory.Options r34, c.b.a.m.w.c.l r35, c.b.a.m.b r36, c.b.a.m.p r37, boolean r38, int r39, int r40, boolean r41, c.b.a.m.w.c.m.b r42) {
        /*
            Method dump skipped, instructions count: 1466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.w.c.m.c(c.b.a.m.w.c.s, android.graphics.BitmapFactory$Options, c.b.a.m.w.c.l, c.b.a.m.b, c.b.a.m.p, boolean, int, int, boolean, c.b.a.m.w.c.m$b):android.graphics.Bitmap");
    }
}

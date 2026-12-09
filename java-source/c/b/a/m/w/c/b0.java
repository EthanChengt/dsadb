package c.b.a.m.w.c;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import c.b.a.m.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Objects;

/* loaded from: classes.dex */
public class b0<T> implements c.b.a.m.q<T, Bitmap> {
    public static final c.b.a.m.n<Long> d = new c.b.a.m.n<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());
    public static final c.b.a.m.n<Integer> e = new c.b.a.m.n<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());
    public static final e f = new e();

    /* renamed from: a, reason: collision with root package name */
    public final f<T> f1580a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1581b;

    /* renamed from: c, reason: collision with root package name */
    public final e f1582c;

    public class a implements n.b<Long> {

        /* renamed from: a, reason: collision with root package name */
        public final ByteBuffer f1583a = ByteBuffer.allocate(8);

        @Override // c.b.a.m.n.b
        public void a(byte[] bArr, Long l, MessageDigest messageDigest) {
            Long l2 = l;
            messageDigest.update(bArr);
            synchronized (this.f1583a) {
                this.f1583a.position(0);
                messageDigest.update(this.f1583a.putLong(l2.longValue()).array());
            }
        }
    }

    public class b implements n.b<Integer> {

        /* renamed from: a, reason: collision with root package name */
        public final ByteBuffer f1584a = ByteBuffer.allocate(4);

        @Override // c.b.a.m.n.b
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f1584a) {
                this.f1584a.position(0);
                messageDigest.update(this.f1584a.putInt(num2.intValue()).array());
            }
        }
    }

    public static final class c implements f<AssetFileDescriptor> {
        public c(a aVar) {
        }

        @Override // c.b.a.m.w.c.b0.f
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    public static final class d implements f<ByteBuffer> {
        @Override // c.b.a.m.w.c.b0.f
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new c0(this, byteBuffer));
        }
    }

    public static class e {
    }

    public interface f<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    public static final class g implements f<ParcelFileDescriptor> {
        @Override // c.b.a.m.w.c.b0.f
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    public static final class h extends RuntimeException {
        public h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public b0(c.b.a.m.u.c0.d dVar, f<T> fVar) {
        e eVar = f;
        this.f1581b = dVar;
        this.f1580a = fVar;
        this.f1582c = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(android.media.MediaMetadataRetriever r9, long r10, int r12, int r13, int r14, c.b.a.m.w.c.l r15) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 27
            if (r0 < r1) goto L62
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r13 == r0) goto L62
            if (r14 == r0) goto L62
            c.b.a.m.w.c.l r0 = c.b.a.m.w.c.l.d
            if (r15 == r0) goto L62
            r0 = 18
            java.lang.String r0 = r9.extractMetadata(r0)     // Catch: java.lang.Throwable -> L53
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L53
            r1 = 19
            java.lang.String r1 = r9.extractMetadata(r1)     // Catch: java.lang.Throwable -> L53
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L53
            r2 = 24
            java.lang.String r2 = r9.extractMetadata(r2)     // Catch: java.lang.Throwable -> L53
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L53
            r3 = 90
            if (r2 == r3) goto L36
            r3 = 270(0x10e, float:3.78E-43)
            if (r2 != r3) goto L39
        L36:
            r8 = r1
            r1 = r0
            r0 = r8
        L39:
            float r13 = r15.b(r0, r1, r13, r14)     // Catch: java.lang.Throwable -> L53
            float r14 = (float) r0     // Catch: java.lang.Throwable -> L53
            float r14 = r14 * r13
            int r6 = java.lang.Math.round(r14)     // Catch: java.lang.Throwable -> L53
            float r14 = (float) r1     // Catch: java.lang.Throwable -> L53
            float r13 = r13 * r14
            int r7 = java.lang.Math.round(r13)     // Catch: java.lang.Throwable -> L53
            r2 = r9
            r3 = r10
            r5 = r12
            android.graphics.Bitmap r13 = r2.getScaledFrameAtTime(r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L53
            goto L63
        L53:
            r13 = move-exception
            r14 = 3
            java.lang.String r15 = "VideoDecoder"
            boolean r14 = android.util.Log.isLoggable(r15, r14)
            if (r14 == 0) goto L62
            java.lang.String r14 = "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame"
            android.util.Log.d(r15, r14, r13)
        L62:
            r13 = 0
        L63:
            if (r13 != 0) goto L69
            android.graphics.Bitmap r13 = r9.getFrameAtTime(r10, r12)
        L69:
            if (r13 == 0) goto L6c
            return r13
        L6c:
            c.b.a.m.w.c.b0$h r9 = new c.b.a.m.w.c.b0$h
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.w.c.b0.c(android.media.MediaMetadataRetriever, long, int, int, int, c.b.a.m.w.c.l):android.graphics.Bitmap");
    }

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(T t, int i, int i2, c.b.a.m.o oVar) {
        long longValue = ((Long) oVar.c(d)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
        Integer num = (Integer) oVar.c(e);
        if (num == null) {
            num = 2;
        }
        l lVar = (l) oVar.c(l.f);
        if (lVar == null) {
            lVar = l.e;
        }
        l lVar2 = lVar;
        Objects.requireNonNull(this.f1582c);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.f1580a.a(mediaMetadataRetriever, t);
            Bitmap c2 = c(mediaMetadataRetriever, longValue, num.intValue(), i, i2, lVar2);
            mediaMetadataRetriever.release();
            return c.b.a.m.w.c.e.f(c2, this.f1581b);
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    @Override // c.b.a.m.q
    public boolean b(T t, c.b.a.m.o oVar) {
        return true;
    }
}

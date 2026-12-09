package c.b.a.m.w.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import b.s.m;
import c.b.a.m.o;
import c.b.a.m.q;
import c.b.a.m.u.w;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

/* loaded from: classes.dex */
public class a implements q<ByteBuffer, c> {
    public static final C0068a f = new C0068a();
    public static final b g = new b();

    /* renamed from: a, reason: collision with root package name */
    public final Context f1643a;

    /* renamed from: b, reason: collision with root package name */
    public final List<ImageHeaderParser> f1644b;

    /* renamed from: c, reason: collision with root package name */
    public final b f1645c;
    public final C0068a d;
    public final c.b.a.m.w.g.b e;

    /* renamed from: c.b.a.m.w.g.a$a, reason: collision with other inner class name */
    public static class C0068a {
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final Queue<c.b.a.l.d> f1646a;

        public b() {
            char[] cArr = c.b.a.s.j.f1761a;
            this.f1646a = new ArrayDeque(0);
        }

        public synchronized void a(c.b.a.l.d dVar) {
            dVar.f1295b = null;
            dVar.f1296c = null;
            this.f1646a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, c.b.a.m.u.c0.d dVar, c.b.a.m.u.c0.b bVar) {
        b bVar2 = g;
        C0068a c0068a = f;
        this.f1643a = context.getApplicationContext();
        this.f1644b = list;
        this.d = c0068a;
        this.e = new c.b.a.m.w.g.b(dVar, bVar);
        this.f1645c = bVar2;
    }

    public static int d(c.b.a.l.c cVar, int i, int i2) {
        int min = Math.min(cVar.g / i2, cVar.f / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.f + "x" + cVar.g + "]");
        }
        return max;
    }

    @Override // c.b.a.m.q
    public w<c> a(ByteBuffer byteBuffer, int i, int i2, o oVar) {
        c.b.a.l.d dVar;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.f1645c;
        synchronized (bVar) {
            c.b.a.l.d poll = bVar.f1646a.poll();
            if (poll == null) {
                poll = new c.b.a.l.d();
            }
            dVar = poll;
            dVar.f1295b = null;
            Arrays.fill(dVar.f1294a, (byte) 0);
            dVar.f1296c = new c.b.a.l.c();
            dVar.d = 0;
            ByteBuffer asReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            dVar.f1295b = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            dVar.f1295b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            return c(byteBuffer2, i, i2, dVar, oVar);
        } finally {
            this.f1645c.a(dVar);
        }
    }

    @Override // c.b.a.m.q
    public boolean b(ByteBuffer byteBuffer, o oVar) {
        ByteBuffer byteBuffer2 = byteBuffer;
        if (!((Boolean) oVar.c(i.f1659b)).booleanValue()) {
            if ((byteBuffer2 == null ? ImageHeaderParser.ImageType.UNKNOWN : m.w(this.f1644b, new c.b.a.m.g(byteBuffer2))) == ImageHeaderParser.ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    public final e c(ByteBuffer byteBuffer, int i, int i2, c.b.a.l.d dVar, o oVar) {
        int i3 = c.b.a.s.f.f1751b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            c.b.a.l.c b2 = dVar.b();
            if (b2.f1293c > 0 && b2.f1292b == 0) {
                Bitmap.Config config = oVar.c(i.f1658a) == c.b.a.m.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int d = d(b2, i, i2);
                C0068a c0068a = this.d;
                c.b.a.m.w.g.b bVar = this.e;
                Objects.requireNonNull(c0068a);
                c.b.a.l.e eVar = new c.b.a.l.e(bVar, b2, byteBuffer, d);
                eVar.i(config);
                eVar.k = (eVar.k + 1) % eVar.l.f1293c;
                Bitmap c2 = eVar.c();
                if (c2 == null) {
                    return null;
                }
                e eVar2 = new e(new c(this.f1643a, eVar, (c.b.a.m.w.b) c.b.a.m.w.b.f1574b, i, i2, c2));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    StringBuilder e = c.a.a.a.a.e("Decoded GIF from stream in ");
                    e.append(c.b.a.s.f.a(elapsedRealtimeNanos));
                    Log.v("BufferGifDecoder", e.toString());
                }
                return eVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder e2 = c.a.a.a.a.e("Decoded GIF from stream in ");
                e2.append(c.b.a.s.f.a(elapsedRealtimeNanos));
                Log.v("BufferGifDecoder", e2.toString());
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder e3 = c.a.a.a.a.e("Decoded GIF from stream in ");
                e3.append(c.b.a.s.f.a(elapsedRealtimeNanos));
                Log.v("BufferGifDecoder", e3.toString());
            }
        }
    }
}

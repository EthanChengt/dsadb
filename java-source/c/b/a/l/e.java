package c.b.a.l;

import android.graphics.Bitmap;
import android.util.Log;
import c.b.a.l.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* loaded from: classes.dex */
public class e implements a {
    public static final String u = "e";

    /* renamed from: a, reason: collision with root package name */
    public int[] f1297a;

    /* renamed from: c, reason: collision with root package name */
    public final a.InterfaceC0050a f1299c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public int[] j;
    public int k;
    public c l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Boolean s;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f1298b = new int[256];
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public e(a.InterfaceC0050a interfaceC0050a, c cVar, ByteBuffer byteBuffer, int i) {
        this.f1299c = interfaceC0050a;
        this.l = new c();
        synchronized (this) {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int highestOneBit = Integer.highestOneBit(i);
            this.o = 0;
            this.l = cVar;
            this.k = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.d = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator<b> it = cVar.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = highestOneBit;
            int i2 = cVar.f;
            this.r = i2 / highestOneBit;
            int i3 = cVar.g;
            this.q = i3 / highestOneBit;
            this.i = ((c.b.a.m.w.g.b) this.f1299c).a(i2 * i3);
            a.InterfaceC0050a interfaceC0050a2 = this.f1299c;
            int i4 = this.r * this.q;
            c.b.a.m.u.c0.b bVar = ((c.b.a.m.w.g.b) interfaceC0050a2).f1648b;
            this.j = bVar == null ? new int[i4] : (int[]) bVar.e(i4, int[].class);
        }
    }

    @Override // c.b.a.l.a
    public int a() {
        return this.k;
    }

    @Override // c.b.a.l.a
    public int b() {
        return (this.j.length * 4) + this.d.limit() + this.i.length;
    }

    @Override // c.b.a.l.a
    public synchronized Bitmap c() {
        if (this.l.f1293c <= 0 || this.k < 0) {
            String str = u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.l.f1293c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i = this.o;
        if (i != 1 && i != 2) {
            this.o = 0;
            if (this.e == null) {
                this.e = ((c.b.a.m.w.g.b) this.f1299c).a(255);
            }
            b bVar = this.l.e.get(this.k);
            int i2 = this.k - 1;
            b bVar2 = i2 >= 0 ? this.l.e.get(i2) : null;
            int[] iArr = bVar.k;
            if (iArr == null) {
                iArr = this.l.f1291a;
            }
            this.f1297a = iArr;
            if (iArr == null) {
                String str2 = u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.k);
                }
                this.o = 1;
                return null;
            }
            if (bVar.f) {
                System.arraycopy(iArr, 0, this.f1298b, 0, iArr.length);
                int[] iArr2 = this.f1298b;
                this.f1297a = iArr2;
                iArr2[bVar.h] = 0;
                if (bVar.g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return j(bVar, bVar2);
        }
        String str3 = u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // c.b.a.l.a
    public void clear() {
        c.b.a.m.u.c0.b bVar;
        c.b.a.m.u.c0.b bVar2;
        c.b.a.m.u.c0.b bVar3;
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null && (bVar3 = ((c.b.a.m.w.g.b) this.f1299c).f1648b) != null) {
            bVar3.d(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null && (bVar2 = ((c.b.a.m.w.g.b) this.f1299c).f1648b) != null) {
            bVar2.d(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            ((c.b.a.m.w.g.b) this.f1299c).f1647a.e(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 == null || (bVar = ((c.b.a.m.w.g.b) this.f1299c).f1648b) == null) {
            return;
        }
        bVar.d(bArr2);
    }

    @Override // c.b.a.l.a
    public void d() {
        this.k = (this.k + 1) % this.l.f1293c;
    }

    @Override // c.b.a.l.a
    public int e() {
        return this.l.f1293c;
    }

    @Override // c.b.a.l.a
    public int f() {
        int i;
        c cVar = this.l;
        int i2 = cVar.f1293c;
        if (i2 <= 0 || (i = this.k) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return cVar.e.get(i).i;
    }

    @Override // c.b.a.l.a
    public ByteBuffer g() {
        return this.d;
    }

    public final Bitmap h() {
        Boolean bool = this.s;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t;
        Bitmap c2 = ((c.b.a.m.w.g.b) this.f1299c).f1647a.c(this.r, this.q, config);
        c2.setHasAlpha(true);
        return c2;
    }

    public void i(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if (r3.j == r36.h) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap j(c.b.a.l.b r36, c.b.a.l.b r37) {
        /*
            Method dump skipped, instructions count: 1079
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.l.e.j(c.b.a.l.b, c.b.a.l.b):android.graphics.Bitmap");
    }
}

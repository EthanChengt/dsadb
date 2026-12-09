package c.b.a.l;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f1295b;

    /* renamed from: c, reason: collision with root package name */
    public c f1296c;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f1294a = new byte[256];
    public int d = 0;

    public final boolean a() {
        return this.f1296c.f1292b != 0;
    }

    public c b() {
        if (this.f1295b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f1296c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) c());
        }
        if (sb.toString().startsWith("GIF")) {
            this.f1296c.f = f();
            this.f1296c.g = f();
            int c2 = c();
            c cVar = this.f1296c;
            cVar.h = (c2 & 128) != 0;
            cVar.i = (int) Math.pow(2.0d, (c2 & 7) + 1);
            this.f1296c.j = c();
            c cVar2 = this.f1296c;
            c();
            Objects.requireNonNull(cVar2);
            if (this.f1296c.h && !a()) {
                c cVar3 = this.f1296c;
                cVar3.f1291a = e(cVar3.i);
                c cVar4 = this.f1296c;
                cVar4.k = cVar4.f1291a[cVar4.j];
            }
        } else {
            this.f1296c.f1292b = 1;
        }
        if (!a()) {
            boolean z = false;
            while (!z && !a() && this.f1296c.f1293c <= Integer.MAX_VALUE) {
                int c3 = c();
                if (c3 == 33) {
                    int c4 = c();
                    if (c4 != 1) {
                        if (c4 == 249) {
                            this.f1296c.d = new b();
                            c();
                            int c5 = c();
                            b bVar = this.f1296c.d;
                            int i2 = (c5 & 28) >> 2;
                            bVar.g = i2;
                            if (i2 == 0) {
                                bVar.g = 1;
                            }
                            bVar.f = (c5 & 1) != 0;
                            int f = f();
                            if (f < 2) {
                                f = 10;
                            }
                            b bVar2 = this.f1296c.d;
                            bVar2.i = f * 10;
                            bVar2.h = c();
                            c();
                        } else if (c4 != 254 && c4 == 255) {
                            d();
                            StringBuilder sb2 = new StringBuilder();
                            for (int i3 = 0; i3 < 11; i3++) {
                                sb2.append((char) this.f1294a[i3]);
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    d();
                                    byte[] bArr = this.f1294a;
                                    if (bArr[0] == 1) {
                                        byte b2 = bArr[1];
                                        byte b3 = bArr[2];
                                        Objects.requireNonNull(this.f1296c);
                                    }
                                    if (this.d > 0) {
                                    }
                                } while (!a());
                            }
                        }
                    }
                    g();
                } else if (c3 == 44) {
                    c cVar5 = this.f1296c;
                    if (cVar5.d == null) {
                        cVar5.d = new b();
                    }
                    cVar5.d.f1288a = f();
                    this.f1296c.d.f1289b = f();
                    this.f1296c.d.f1290c = f();
                    this.f1296c.d.d = f();
                    int c6 = c();
                    boolean z2 = (c6 & 128) != 0;
                    int pow = (int) Math.pow(2.0d, (c6 & 7) + 1);
                    b bVar3 = this.f1296c.d;
                    bVar3.e = (c6 & 64) != 0;
                    if (z2) {
                        bVar3.k = e(pow);
                    } else {
                        bVar3.k = null;
                    }
                    this.f1296c.d.j = this.f1295b.position();
                    c();
                    g();
                    if (!a()) {
                        c cVar6 = this.f1296c;
                        cVar6.f1293c++;
                        cVar6.e.add(cVar6.d);
                    }
                } else if (c3 != 59) {
                    this.f1296c.f1292b = 1;
                } else {
                    z = true;
                }
            }
            c cVar7 = this.f1296c;
            if (cVar7.f1293c < 0) {
                cVar7.f1292b = 1;
            }
        }
        return this.f1296c;
    }

    public final int c() {
        try {
            return this.f1295b.get() & 255;
        } catch (Exception unused) {
            this.f1296c.f1292b = 1;
            return 0;
        }
    }

    public final void d() {
        int c2 = c();
        this.d = c2;
        if (c2 <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.d;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.f1295b.get(this.f1294a, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.d, e);
                }
                this.f1296c.f1292b = 1;
                return;
            }
        }
    }

    public final int[] e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f1295b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f1296c.f1292b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.f1295b.getShort();
    }

    public final void g() {
        int c2;
        do {
            c2 = c();
            this.f1295b.position(Math.min(this.f1295b.position() + c2, this.f1295b.limit()));
        } while (c2 > 0);
    }
}

package c.b.a.m.t;

import java.io.OutputStream;

/* loaded from: classes.dex */
public final class c extends OutputStream {

    /* renamed from: b, reason: collision with root package name */
    public final OutputStream f1323b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f1324c;
    public c.b.a.m.u.c0.b d;
    public int e;

    public c(OutputStream outputStream, c.b.a.m.u.c0.b bVar) {
        this.f1323b = outputStream;
        this.d = bVar;
        this.f1324c = (byte[]) bVar.e(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f1323b.close();
            byte[] bArr = this.f1324c;
            if (bArr != null) {
                this.d.d(bArr);
                this.f1324c = null;
            }
        } catch (Throwable th) {
            this.f1323b.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        int i = this.e;
        if (i > 0) {
            this.f1323b.write(this.f1324c, 0, i);
            this.e = 0;
        }
        this.f1323b.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.f1324c;
        int i2 = this.e;
        int i3 = i2 + 1;
        this.e = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.f1323b.write(bArr, 0, i3);
        this.e = 0;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.e;
            if (i6 == 0 && i4 >= this.f1324c.length) {
                this.f1323b.write(bArr, i5, i4);
                return;
            }
            int min = Math.min(i4, this.f1324c.length - i6);
            System.arraycopy(bArr, i5, this.f1324c, this.e, min);
            int i7 = this.e + min;
            this.e = i7;
            i3 += min;
            byte[] bArr2 = this.f1324c;
            if (i7 == bArr2.length && i7 > 0) {
                this.f1323b.write(bArr2, 0, i7);
                this.e = 0;
            }
        } while (i3 < i2);
    }
}

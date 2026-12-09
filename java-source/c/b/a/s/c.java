package c.b.a.s;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* renamed from: b, reason: collision with root package name */
    public final long f1744b;

    /* renamed from: c, reason: collision with root package name */
    public int f1745c;

    public c(InputStream inputStream, long j) {
        super(inputStream);
        this.f1744b = j;
    }

    public final int a(int i) {
        if (i >= 0) {
            this.f1745c += i;
        } else if (this.f1744b - this.f1745c > 0) {
            StringBuilder e = c.a.a.a.a.e("Failed to read all expected data, expected: ");
            e.append(this.f1744b);
            e.append(", but read: ");
            e.append(this.f1745c);
            throw new IOException(e.toString());
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f1744b - this.f1745c, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int read;
        read = super.read(bArr, i, i2);
        a(read);
        return read;
    }
}

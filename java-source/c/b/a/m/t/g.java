package c.b.a.m.t;

import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class g extends FilterInputStream {
    public static final byte[] d;
    public static final int e;
    public static final int f;

    /* renamed from: b, reason: collision with root package name */
    public final byte f1328b;

    /* renamed from: c, reason: collision with root package name */
    public int f1329c;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        d = bArr;
        int length = bArr.length;
        e = length;
        f = length + 2;
    }

    public g(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            throw new IllegalArgumentException(c.a.a.a.a.l("Cannot add invalid orientation: ", i));
        }
        this.f1328b = (byte) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i;
        int i2 = this.f1329c;
        int read = (i2 < 2 || i2 > (i = f)) ? super.read() : i2 == i ? this.f1328b : d[i2 - 2] & 255;
        if (read != -1) {
            this.f1329c++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = this.f1329c;
        int i5 = f;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f1328b;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int min = Math.min(i5 - i4, i2);
            System.arraycopy(d, this.f1329c - 2, bArr, i, min);
            i3 = min;
        }
        if (i3 > 0) {
            this.f1329c += i3;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long skip = super.skip(j);
        if (skip > 0) {
            this.f1329c = (int) (this.f1329c + skip);
        }
        return skip;
    }
}

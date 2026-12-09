package c.b.a.k;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class b implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    public final InputStream f1284b;

    /* renamed from: c, reason: collision with root package name */
    public final Charset f1285c;
    public byte[] d;
    public int e;
    public int f;

    public class a extends ByteArrayOutputStream {
        public a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, b.this.f1285c.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(c.f1287a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f1284b = inputStream;
        this.f1285c = charset;
        this.d = new byte[8192];
    }

    public final void a() {
        InputStream inputStream = this.f1284b;
        byte[] bArr = this.d;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read == -1) {
            throw new EOFException();
        }
        this.e = 0;
        this.f = read;
    }

    public String b() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f1284b) {
            if (this.d == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.e >= this.f) {
                a();
            }
            for (int i3 = this.e; i3 != this.f; i3++) {
                byte[] bArr2 = this.d;
                if (bArr2[i3] == 10) {
                    if (i3 != this.e) {
                        i2 = i3 - 1;
                        if (bArr2[i2] == 13) {
                            byte[] bArr3 = this.d;
                            int i4 = this.e;
                            String str = new String(bArr3, i4, i2 - i4, this.f1285c.name());
                            this.e = i3 + 1;
                            return str;
                        }
                    }
                    i2 = i3;
                    byte[] bArr32 = this.d;
                    int i42 = this.e;
                    String str2 = new String(bArr32, i42, i2 - i42, this.f1285c.name());
                    this.e = i3 + 1;
                    return str2;
                }
            }
            a aVar = new a((this.f - this.e) + 80);
            loop1: while (true) {
                byte[] bArr4 = this.d;
                int i5 = this.e;
                aVar.write(bArr4, i5, this.f - i5);
                this.f = -1;
                a();
                i = this.e;
                while (i != this.f) {
                    bArr = this.d;
                    if (bArr[i] == 10) {
                        break loop1;
                    }
                    i++;
                }
            }
            int i6 = this.e;
            if (i != i6) {
                aVar.write(bArr, i6, i - i6);
            }
            this.e = i + 1;
            return aVar.toString();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f1284b) {
            if (this.d != null) {
                this.d = null;
                this.f1284b.close();
            }
        }
    }
}

package c.b.a.s;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes.dex */
public final class d extends InputStream {
    public static final Queue<d> d;

    /* renamed from: b, reason: collision with root package name */
    public InputStream f1746b;

    /* renamed from: c, reason: collision with root package name */
    public IOException f1747c;

    static {
        char[] cArr = j.f1761a;
        d = new ArrayDeque(0);
    }

    public void a() {
        this.f1747c = null;
        this.f1746b = null;
        Queue<d> queue = d;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f1746b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1746b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f1746b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f1746b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f1746b.read();
        } catch (IOException e) {
            this.f1747c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f1746b.read(bArr);
        } catch (IOException e) {
            this.f1747c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f1746b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f1747c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f1746b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f1746b.skip(j);
        } catch (IOException e) {
            this.f1747c = e;
            throw e;
        }
    }
}

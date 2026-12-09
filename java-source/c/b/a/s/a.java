package c.b.a.s;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference<byte[]> f1738a = new AtomicReference<>();

    /* renamed from: c.b.a.s.a$a, reason: collision with other inner class name */
    public static class C0072a extends InputStream {

        /* renamed from: b, reason: collision with root package name */
        public final ByteBuffer f1739b;

        /* renamed from: c, reason: collision with root package name */
        public int f1740c = -1;

        public C0072a(ByteBuffer byteBuffer) {
            this.f1739b = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f1739b.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f1740c = this.f1739b.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f1739b.hasRemaining()) {
                return this.f1739b.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!this.f1739b.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i2, available());
            this.f1739b.get(bArr, i, min);
            return min;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i = this.f1740c;
            if (i == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f1739b.position(i);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (!this.f1739b.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j, available());
            this.f1739b.position((int) (r0.position() + min));
            return min;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f1741a;

        /* renamed from: b, reason: collision with root package name */
        public final int f1742b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f1743c;

        public b(byte[] bArr, int i, int i2) {
            this.f1743c = bArr;
            this.f1741a = i;
            this.f1742b = i2;
        }
    }

    public static ByteBuffer a(File file) {
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                fileChannel = randomAccessFile.getChannel();
                MappedByteBuffer load = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    fileChannel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return load;
            } catch (Throwable th) {
                th = th;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    public static void b(ByteBuffer byteBuffer, File file) {
        RandomAccessFile randomAccessFile;
        byteBuffer.position(0);
        FileChannel fileChannel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                fileChannel = randomAccessFile.getChannel();
                fileChannel.write(byteBuffer);
                fileChannel.force(false);
                fileChannel.close();
                randomAccessFile.close();
                try {
                    fileChannel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }
}

package c.b.a.m.w.c;

import android.media.MediaDataSource;
import c.b.a.m.w.c.b0;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class c0 extends MediaDataSource {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f1588b;

    public c0(b0.d dVar, ByteBuffer byteBuffer) {
        this.f1588b = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return this.f1588b.limit();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        if (j >= this.f1588b.limit()) {
            return -1;
        }
        this.f1588b.position((int) j);
        int min = Math.min(i2, this.f1588b.remaining());
        this.f1588b.get(bArr, i, min);
        return min;
    }
}

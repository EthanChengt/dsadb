package c.b.a.m.w.g;

import android.util.Log;
import b.s.m;
import c.b.a.m.o;
import c.b.a.m.q;
import c.b.a.m.u.w;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public class j implements q<InputStream, c> {

    /* renamed from: a, reason: collision with root package name */
    public final List<ImageHeaderParser> f1660a;

    /* renamed from: b, reason: collision with root package name */
    public final q<ByteBuffer, c> f1661b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.u.c0.b f1662c;

    public j(List<ImageHeaderParser> list, q<ByteBuffer, c> qVar, c.b.a.m.u.c0.b bVar) {
        this.f1660a = list;
        this.f1661b = qVar;
        this.f1662c = bVar;
    }

    @Override // c.b.a.m.q
    public w<c> a(InputStream inputStream, int i, int i2, o oVar) {
        byte[] bArr;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream2.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f1661b.a(ByteBuffer.wrap(bArr), i, i2, oVar);
    }

    @Override // c.b.a.m.q
    public boolean b(InputStream inputStream, o oVar) {
        return !((Boolean) oVar.c(i.f1659b)).booleanValue() && m.v(this.f1660a, inputStream, this.f1662c) == ImageHeaderParser.ImageType.GIF;
    }
}

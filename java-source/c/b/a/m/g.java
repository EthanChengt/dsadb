package c.b.a.m;

import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class g implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f1307a;

    public g(ByteBuffer byteBuffer) {
        this.f1307a = byteBuffer;
    }

    @Override // c.b.a.m.l
    public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
        return imageHeaderParser.a(this.f1307a);
    }
}

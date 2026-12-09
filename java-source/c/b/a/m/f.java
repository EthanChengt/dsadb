package c.b.a.m;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;

/* loaded from: classes.dex */
public class f implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f1306a;

    public f(InputStream inputStream) {
        this.f1306a = inputStream;
    }

    @Override // c.b.a.m.l
    public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
        try {
            return imageHeaderParser.c(this.f1306a);
        } finally {
            this.f1306a.reset();
        }
    }
}

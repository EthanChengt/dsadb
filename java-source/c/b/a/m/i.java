package c.b.a.m;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;

/* loaded from: classes.dex */
public class i implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f1310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.b.a.m.u.c0.b f1311b;

    public i(InputStream inputStream, c.b.a.m.u.c0.b bVar) {
        this.f1310a = inputStream;
        this.f1311b = bVar;
    }

    @Override // c.b.a.m.k
    public int a(ImageHeaderParser imageHeaderParser) {
        try {
            return imageHeaderParser.b(this.f1310a, this.f1311b);
        } finally {
            this.f1310a.reset();
        }
    }
}

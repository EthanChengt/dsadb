package c.b.a.m;

import c.b.a.m.w.c.w;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class h implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ParcelFileDescriptorRewinder f1308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.b.a.m.u.c0.b f1309b;

    public h(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, c.b.a.m.u.c0.b bVar) {
        this.f1308a = parcelFileDescriptorRewinder;
        this.f1309b = bVar;
    }

    @Override // c.b.a.m.l
    public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
        w wVar = null;
        try {
            w wVar2 = new w(new FileInputStream(this.f1308a.a().getFileDescriptor()), this.f1309b);
            try {
                ImageHeaderParser.ImageType c2 = imageHeaderParser.c(wVar2);
                try {
                    wVar2.close();
                } catch (IOException unused) {
                }
                this.f1308a.a();
                return c2;
            } catch (Throwable th) {
                th = th;
                wVar = wVar2;
                if (wVar != null) {
                    try {
                        wVar.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f1308a.a();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

package c.b.a.m;

import c.b.a.m.w.c.w;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ParcelFileDescriptorRewinder f1312a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.b.a.m.u.c0.b f1313b;

    public j(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, c.b.a.m.u.c0.b bVar) {
        this.f1312a = parcelFileDescriptorRewinder;
        this.f1313b = bVar;
    }

    @Override // c.b.a.m.k
    public int a(ImageHeaderParser imageHeaderParser) {
        w wVar = null;
        try {
            w wVar2 = new w(new FileInputStream(this.f1312a.a().getFileDescriptor()), this.f1313b);
            try {
                int b2 = imageHeaderParser.b(wVar2, this.f1313b);
                try {
                    wVar2.close();
                } catch (IOException unused) {
                }
                this.f1312a.a();
                return b2;
            } catch (Throwable th) {
                th = th;
                wVar = wVar2;
                if (wVar != null) {
                    try {
                        wVar.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f1312a.a();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

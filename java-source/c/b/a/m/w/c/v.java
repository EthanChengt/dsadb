package c.b.a.m.w.c;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import c.b.a.m.w.c.s;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.util.Objects;

/* loaded from: classes.dex */
public final class v implements c.b.a.m.q<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final m f1625a;

    public v(m mVar) {
        this.f1625a = mVar;
    }

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, c.b.a.m.o oVar) {
        m mVar = this.f1625a;
        return mVar.a(new s.b(parcelFileDescriptor, mVar.d, mVar.f1608c), i, i2, oVar, m.k);
    }

    @Override // c.b.a.m.q
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, c.b.a.m.o oVar) {
        Objects.requireNonNull(this.f1625a);
        return ParcelFileDescriptorRewinder.c();
    }
}

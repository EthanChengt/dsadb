package androidx.media;

import android.media.AudioAttributes;
import b.r.b;
import b.y.a;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static b read(a aVar) {
        b bVar = new b();
        bVar.f1033a = (AudioAttributes) aVar.m(bVar.f1033a, 1);
        bVar.f1034b = aVar.k(bVar.f1034b, 2);
        return bVar;
    }

    public static void write(b bVar, a aVar) {
        Objects.requireNonNull(aVar);
        AudioAttributes audioAttributes = bVar.f1033a;
        aVar.p(1);
        aVar.u(audioAttributes);
        int i = bVar.f1034b;
        aVar.p(2);
        aVar.t(i);
    }
}

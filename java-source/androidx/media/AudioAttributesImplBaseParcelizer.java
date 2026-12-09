package androidx.media;

import b.r.c;
import b.y.a;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static c read(a aVar) {
        c cVar = new c();
        cVar.f1035a = aVar.k(cVar.f1035a, 1);
        cVar.f1036b = aVar.k(cVar.f1036b, 2);
        cVar.f1037c = aVar.k(cVar.f1037c, 3);
        cVar.d = aVar.k(cVar.d, 4);
        return cVar;
    }

    public static void write(c cVar, a aVar) {
        Objects.requireNonNull(aVar);
        int i = cVar.f1035a;
        aVar.p(1);
        aVar.t(i);
        int i2 = cVar.f1036b;
        aVar.p(2);
        aVar.t(i2);
        int i3 = cVar.f1037c;
        aVar.p(3);
        aVar.t(i3);
        int i4 = cVar.d;
        aVar.p(4);
        aVar.t(i4);
    }
}

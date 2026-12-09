package androidx.media;

import b.y.a;
import b.y.c;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        c cVar = audioAttributesCompat.f162a;
        if (aVar.i(1)) {
            cVar = aVar.o();
        }
        audioAttributesCompat.f162a = (b.r.a) cVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        Objects.requireNonNull(aVar);
        b.r.a aVar2 = audioAttributesCompat.f162a;
        aVar.p(1);
        aVar.w(aVar2);
    }
}

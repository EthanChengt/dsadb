package b.r;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

@TargetApi(21)
/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f1033a;

    /* renamed from: b, reason: collision with root package name */
    public int f1034b = -1;

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f1033a.equals(((b) obj).f1033a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1033a.hashCode();
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("AudioAttributesCompat: audioattributes=");
        e.append(this.f1033a);
        return e.toString();
    }
}

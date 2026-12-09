package c.d.a.a.x;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f2435a;

    public h(float f) {
        this.f2435a = f;
    }

    @Override // c.d.a.a.x.c
    public float a(RectF rectF) {
        return rectF.height() * this.f2435a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f2435a == ((h) obj).f2435a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2435a)});
    }
}

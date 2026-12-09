package c.d.a.a.x;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f2426a;

    public a(float f) {
        this.f2426a = f;
    }

    @Override // c.d.a.a.x.c
    public float a(RectF rectF) {
        return this.f2426a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f2426a == ((a) obj).f2426a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2426a)});
    }
}

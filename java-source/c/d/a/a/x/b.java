package c.d.a.a.x;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c f2427a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2428b;

    public b(float f, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f2427a;
            f += ((b) cVar).f2428b;
        }
        this.f2427a = cVar;
        this.f2428b = f;
    }

    @Override // c.d.a.a.x.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f2427a.a(rectF) + this.f2428b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2427a.equals(bVar.f2427a) && this.f2428b == bVar.f2428b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2427a, Float.valueOf(this.f2428b)});
    }
}

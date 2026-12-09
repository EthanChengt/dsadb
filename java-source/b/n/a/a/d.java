package b.n.a.a;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class d implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f1000a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1001b;

    public d(float[] fArr) {
        this.f1000a = fArr;
        this.f1001b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f1000a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f1001b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f1000a;
        return c.a.a.a.a.a(fArr2[min + 1], fArr2[min], f3, fArr2[min]);
    }
}

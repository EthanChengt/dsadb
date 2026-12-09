package b.v.a;

import android.animation.ValueAnimator;
import b.v.a.d;

/* loaded from: classes.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f1147a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f1148b;

    public b(d dVar, d.a aVar) {
        this.f1148b = dVar;
        this.f1147a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f1148b.d(floatValue, this.f1147a);
        this.f1148b.a(floatValue, this.f1147a, false);
        this.f1148b.invalidateSelf();
    }
}

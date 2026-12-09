package c.d.a.a.b0;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f2210a;

    public e(a aVar) {
        this.f2210a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f2210a.f2224c.setScaleX(floatValue);
        this.f2210a.f2224c.setScaleY(floatValue);
    }
}

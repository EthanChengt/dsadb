package c.d.a.a.b0;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f2209a;

    public d(a aVar) {
        this.f2209a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f2209a.f2224c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

package c.d.a.a.b0;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f2221a;

    public m(h hVar) {
        this.f2221a = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f2221a.f2224c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

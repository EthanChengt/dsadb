package c.d.a.a.d;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.d.a.a.x.g f2255a;

    public b(AppBarLayout appBarLayout, c.d.a.a.x.g gVar) {
        this.f2255a = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f2255a.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

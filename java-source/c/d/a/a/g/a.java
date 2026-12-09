package c.d.a.a.g;

import android.animation.ValueAnimator;
import c.d.a.a.x.g;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f2284a;

    public a(BottomSheetBehavior bottomSheetBehavior) {
        this.f2284a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        g gVar = this.f2284a.h;
        if (gVar != null) {
            gVar.q(floatValue);
        }
    }
}

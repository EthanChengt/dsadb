package c.d.a.a.c0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.google.android.material.transformation.FabTransformationBehavior;

/* loaded from: classes.dex */
public class b extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.d.a.a.l.d f2251a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Drawable f2252b;

    public b(FabTransformationBehavior fabTransformationBehavior, c.d.a.a.l.d dVar, Drawable drawable) {
        this.f2251a = dVar;
        this.f2252b = drawable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f2251a.setCircularRevealOverlayDrawable(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2251a.setCircularRevealOverlayDrawable(this.f2252b);
    }
}

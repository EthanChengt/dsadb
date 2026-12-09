package c.d.a.a.c0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import c.d.a.a.l.d;
import com.google.android.material.transformation.FabTransformationBehavior;

/* loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.d.a.a.l.d f2253a;

    public c(FabTransformationBehavior fabTransformationBehavior, c.d.a.a.l.d dVar) {
        this.f2253a = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d.e revealInfo = this.f2253a.getRevealInfo();
        revealInfo.f2297c = Float.MAX_VALUE;
        this.f2253a.setRevealInfo(revealInfo);
    }
}

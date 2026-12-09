package b.w;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.e.a f1190a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1191b;

    public j(i iVar, b.e.a aVar) {
        this.f1191b = iVar;
        this.f1190a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1190a.remove(animator);
        this.f1191b.n.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1191b.n.add(animator);
    }
}

package b.v.a;

import android.animation.Animator;
import b.v.a.d;

/* loaded from: classes.dex */
public class c implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f1149a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f1150b;

    public c(d dVar, d.a aVar) {
        this.f1150b = dVar;
        this.f1149a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.f1150b.a(1.0f, this.f1149a, true);
        d.a aVar = this.f1149a;
        aVar.k = aVar.e;
        aVar.l = aVar.f;
        aVar.m = aVar.g;
        aVar.a((aVar.j + 1) % aVar.i.length);
        d dVar = this.f1150b;
        if (!dVar.g) {
            dVar.f += 1.0f;
            return;
        }
        dVar.g = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        this.f1149a.b(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1150b.f = 0.0f;
    }
}

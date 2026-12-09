package c.d.a.a.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import c.d.a.a.q.e;

/* loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.f f2361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f2362c;

    public d(e eVar, boolean z, e.f fVar) {
        this.f2362c = eVar;
        this.f2360a = z;
        this.f2361b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e eVar = this.f2362c;
        eVar.u = 0;
        eVar.o = null;
        e.f fVar = this.f2361b;
        if (fVar != null) {
            b bVar = (b) fVar;
            bVar.f2355a.b(bVar.f2356b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2362c.y.b(0, this.f2360a);
        e eVar = this.f2362c;
        eVar.u = 2;
        eVar.o = animator;
    }
}

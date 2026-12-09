package c.d.a.a.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import c.d.a.a.q.e;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2357a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2358b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e.f f2359c;
    public final /* synthetic */ e d;

    public c(e eVar, boolean z, e.f fVar) {
        this.d = eVar;
        this.f2358b = z;
        this.f2359c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f2357a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e eVar = this.d;
        eVar.u = 0;
        eVar.o = null;
        if (this.f2357a) {
            return;
        }
        FloatingActionButton floatingActionButton = eVar.y;
        boolean z = this.f2358b;
        floatingActionButton.b(z ? 8 : 4, z);
        e.f fVar = this.f2359c;
        if (fVar != null) {
            b bVar = (b) fVar;
            bVar.f2355a.a(bVar.f2356b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.d.y.b(0, this.f2358b);
        e eVar = this.d;
        eVar.u = 1;
        eVar.o = animator;
        this.f2357a = false;
    }
}

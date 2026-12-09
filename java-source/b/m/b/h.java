package b.m.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import b.m.b.h0;
import b.m.b.r;

/* loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f933b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f934c;
    public final /* synthetic */ h0.a d;
    public final /* synthetic */ b.h.f.a e;

    public h(ViewGroup viewGroup, View view, Fragment fragment, h0.a aVar, b.h.f.a aVar2) {
        this.f932a = viewGroup;
        this.f933b = view;
        this.f934c = fragment;
        this.d = aVar;
        this.e = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f932a.endViewTransition(this.f933b);
        Fragment fragment = this.f934c;
        Fragment.a aVar = fragment.J;
        Animator animator2 = aVar == null ? null : aVar.f144b;
        fragment.u0(null);
        if (animator2 == null || this.f932a.indexOfChild(this.f933b) >= 0) {
            return;
        }
        ((r.b) this.d).a(this.f934c, this.e);
    }
}

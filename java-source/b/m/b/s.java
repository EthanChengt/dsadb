package b.m.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class s extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f982a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f983b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f984c;

    public s(r rVar, ViewGroup viewGroup, View view, Fragment fragment) {
        this.f982a = viewGroup;
        this.f983b = view;
        this.f984c = fragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f982a.endViewTransition(this.f983b);
        animator.removeListener(this);
        Fragment fragment = this.f984c;
        View view = fragment.G;
        if (view == null || !fragment.z) {
            return;
        }
        view.setVisibility(8);
    }
}

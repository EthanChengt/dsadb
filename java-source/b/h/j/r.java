package b.h.j;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import b.b.c.w;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference<View> f844a;

    /* renamed from: b, reason: collision with root package name */
    public int f845b = -1;

    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f846a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f847b;

        public a(r rVar, s sVar, View view) {
            this.f846a = sVar;
            this.f847b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f846a.c(this.f847b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f846a.a(this.f847b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f846a.b(this.f847b);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u f848a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f849b;

        public b(r rVar, u uVar, View view) {
            this.f848a = uVar;
            this.f849b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((View) w.this.d.getParent()).invalidate();
        }
    }

    public r(View view) {
        this.f844a = new WeakReference<>(view);
    }

    public r a(float f) {
        View view = this.f844a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public void b() {
        View view = this.f844a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public r c(long j) {
        View view = this.f844a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public r d(s sVar) {
        View view = this.f844a.get();
        if (view != null) {
            e(view, sVar);
        }
        return this;
    }

    public final void e(View view, s sVar) {
        if (sVar != null) {
            view.animate().setListener(new a(this, sVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public r f(u uVar) {
        View view = this.f844a.get();
        if (view != null) {
            view.animate().setUpdateListener(uVar != null ? new b(this, uVar, view) : null);
        }
        return this;
    }

    public r g(float f) {
        View view = this.f844a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}

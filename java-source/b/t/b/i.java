package b.t.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import b.t.b.k;
import java.util.Objects;

/* loaded from: classes.dex */
public class i extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k.a f1088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1089b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1090c;
    public final /* synthetic */ k d;

    public i(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = kVar;
        this.f1088a = aVar;
        this.f1089b = viewPropertyAnimator;
        this.f1090c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1089b.setListener(null);
        this.f1090c.setAlpha(1.0f);
        this.f1090c.setTranslationX(0.0f);
        this.f1090c.setTranslationY(0.0f);
        this.d.c(this.f1088a.f1094a);
        this.d.r.remove(this.f1088a.f1094a);
        this.d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.d;
        RecyclerView.d0 d0Var = this.f1088a.f1094a;
        Objects.requireNonNull(kVar);
    }
}

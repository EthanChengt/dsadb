package b.t.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import b.t.b.k;
import java.util.Objects;

/* loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k.a f1091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1092b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1093c;
    public final /* synthetic */ k d;

    public j(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = kVar;
        this.f1091a = aVar;
        this.f1092b = viewPropertyAnimator;
        this.f1093c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1092b.setListener(null);
        this.f1093c.setAlpha(1.0f);
        this.f1093c.setTranslationX(0.0f);
        this.f1093c.setTranslationY(0.0f);
        this.d.c(this.f1091a.f1095b);
        this.d.r.remove(this.f1091a.f1095b);
        this.d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.d;
        RecyclerView.d0 d0Var = this.f1091a.f1095b;
        Objects.requireNonNull(kVar);
    }
}

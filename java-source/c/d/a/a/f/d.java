package c.d.a.a.f;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f2279b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2280c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ BottomAppBar e;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i, boolean z) {
        this.e = bottomAppBar;
        this.f2279b = actionMenuView;
        this.f2280c = i;
        this.d = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f2278a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f2278a) {
            return;
        }
        BottomAppBar bottomAppBar = this.e;
        ActionMenuView actionMenuView = this.f2279b;
        int i = this.f2280c;
        boolean z = this.d;
        int i2 = BottomAppBar.b0;
        actionMenuView.setTranslationX(bottomAppBar.A(actionMenuView, i, z));
    }
}

package c.d.a.a.r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f2390a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public b f2391b = null;

    /* renamed from: c, reason: collision with root package name */
    public ValueAnimator f2392c = null;
    public final Animator.AnimatorListener d = new a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l lVar = l.this;
            if (lVar.f2392c == animator) {
                lVar.f2392c = null;
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f2394a;

        /* renamed from: b, reason: collision with root package name */
        public final ValueAnimator f2395b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f2394a = iArr;
            this.f2395b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.d);
        this.f2390a.add(bVar);
    }
}

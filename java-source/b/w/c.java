package b.w;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class c extends b0 {

    public class a extends l {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f1173a;

        public a(c cVar, View view) {
            this.f1173a = view;
        }

        @Override // b.w.i.d
        public void e(i iVar) {
            View view = this.f1173a;
            z zVar = t.f1212a;
            zVar.e(view, 1.0f);
            zVar.a(this.f1173a);
            iVar.v(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final View f1174a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f1175b = false;

        public b(View view) {
            this.f1174a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            t.f1212a.e(this.f1174a, 1.0f);
            if (this.f1175b) {
                this.f1174a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f1174a;
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            if (view.hasOverlappingRendering() && this.f1174a.getLayerType() == 0) {
                this.f1175b = true;
                this.f1174a.setLayerType(2, null);
            }
        }
    }

    public c(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.y = i;
    }

    @Override // b.w.b0
    public Animator J(ViewGroup viewGroup, View view, q qVar, q qVar2) {
        t.f1212a.c(view);
        Float f = (Float) qVar.f1205a.get("android:fade:transitionAlpha");
        return K(view, f != null ? f.floatValue() : 1.0f, 0.0f);
    }

    public final Animator K(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        t.f1212a.e(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, t.f1213b, f2);
        ofFloat.addListener(new b(view));
        a(new a(this, view));
        return ofFloat;
    }

    @Override // b.w.i
    public void g(q qVar) {
        H(qVar);
        qVar.f1205a.put("android:fade:transitionAlpha", Float.valueOf(t.a(qVar.f1206b)));
    }
}

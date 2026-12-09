package c.d.a.a.q;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import c.d.a.a.x.j;
import com.didjdk.adbhelper.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public class h extends e {

    public static class a extends c.d.a.a.x.g {
        public a(j jVar) {
            super(jVar);
        }

        @Override // c.d.a.a.x.g, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public h(FloatingActionButton floatingActionButton, c.d.a.a.w.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // c.d.a.a.q.e
    public c.d.a.a.x.g d() {
        j jVar = this.f2363a;
        Objects.requireNonNull(jVar);
        return new a(jVar);
    }

    @Override // c.d.a.a.q.e
    public float e() {
        return this.y.getElevation();
    }

    @Override // c.d.a.a.q.e
    public void f(Rect rect) {
        if (FloatingActionButton.this.m) {
            super.f(rect);
        } else {
            int sizeDimension = !v() ? (this.k - this.y.getSizeDimension()) / 2 : 0;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // c.d.a.a.q.e
    public void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        j jVar = this.f2363a;
        Objects.requireNonNull(jVar);
        a aVar = new a(jVar);
        this.f2364b = aVar;
        aVar.setTintList(colorStateList);
        if (mode != null) {
            this.f2364b.setTintMode(mode);
        }
        this.f2364b.n(this.y.getContext());
        if (i > 0) {
            Context context = this.y.getContext();
            j jVar2 = this.f2363a;
            Objects.requireNonNull(jVar2);
            c.d.a.a.q.a aVar2 = new c.d.a.a.q.a(jVar2);
            int b2 = b.h.c.a.b(context, R.color.bk);
            int b3 = b.h.c.a.b(context, R.color.bj);
            int b4 = b.h.c.a.b(context, R.color.bh);
            int b5 = b.h.c.a.b(context, R.color.bi);
            aVar2.i = b2;
            aVar2.j = b3;
            aVar2.k = b4;
            aVar2.l = b5;
            float f = i;
            if (aVar2.h != f) {
                aVar2.h = f;
                aVar2.f2352b.setStrokeWidth(f * 1.3333f);
                aVar2.n = true;
                aVar2.invalidateSelf();
            }
            aVar2.b(colorStateList);
            this.d = aVar2;
            c.d.a.a.q.a aVar3 = this.d;
            Objects.requireNonNull(aVar3);
            c.d.a.a.x.g gVar = this.f2364b;
            Objects.requireNonNull(gVar);
            drawable = new LayerDrawable(new Drawable[]{aVar3, gVar});
        } else {
            this.d = null;
            drawable = this.f2364b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(c.d.a.a.v.b.b(colorStateList2), drawable, null);
        this.f2365c = rippleDrawable;
        this.e = rippleDrawable;
    }

    @Override // c.d.a.a.q.e
    public void j() {
    }

    @Override // c.d.a.a.q.e
    public void k() {
        x();
    }

    @Override // c.d.a.a.q.e
    public void l(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f = 0.0f;
            if (this.y.isEnabled()) {
                this.y.setElevation(this.h);
                if (this.y.isPressed()) {
                    floatingActionButton = this.y;
                    f = this.j;
                } else if (this.y.isFocused() || this.y.isHovered()) {
                    floatingActionButton = this.y;
                    f = this.i;
                }
                floatingActionButton.setTranslationZ(f);
            }
            this.y.setElevation(0.0f);
            floatingActionButton = this.y;
            floatingActionButton.setTranslationZ(f);
        }
    }

    @Override // c.d.a.a.q.e
    public void m(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 21) {
            this.y.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(e.G, z(f, f3));
            stateListAnimator.addState(e.H, z(f, f2));
            stateListAnimator.addState(e.I, z(f, f2));
            stateListAnimator.addState(e.J, z(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.y, "elevation", f).setDuration(0L));
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.y;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(e.F);
            stateListAnimator.addState(e.K, animatorSet);
            stateListAnimator.addState(e.L, z(0.0f, 0.0f));
            this.y.setStateListAnimator(stateListAnimator);
        }
        if (t()) {
            x();
        }
    }

    @Override // c.d.a.a.q.e
    public boolean p() {
        return false;
    }

    @Override // c.d.a.a.q.e
    public void r(ColorStateList colorStateList) {
        Drawable drawable = this.f2365c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(c.d.a.a.v.b.b(colorStateList));
        } else if (drawable != null) {
            b.h.b.f.Y(drawable, c.d.a.a.v.b.b(colorStateList));
        }
    }

    @Override // c.d.a.a.q.e
    public boolean t() {
        return FloatingActionButton.this.m || !v();
    }

    @Override // c.d.a.a.q.e
    public void w() {
    }

    public final Animator z(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.y, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(e.F);
        return animatorSet;
    }
}

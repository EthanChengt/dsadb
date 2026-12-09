package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.h.j.m;
import c.d.a.a.c.g;
import c.d.a.a.c.h;
import c.d.a.a.c.i;
import c.d.a.a.c0.c;
import c.d.a.a.c0.e;
import c.d.a.a.l.d;
import com.didjdk.adbhelper.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c, reason: collision with root package name */
    public final Rect f2578c;
    public final RectF d;
    public final RectF e;
    public final int[] f;
    public float g;
    public float h;

    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f2579a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f2580b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f2581c;

        public a(FabTransformationBehavior fabTransformationBehavior, boolean z, View view, View view2) {
            this.f2579a = z;
            this.f2580b = view;
            this.f2581c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f2579a) {
                return;
            }
            this.f2580b.setVisibility(4);
            this.f2581c.setAlpha(1.0f);
            this.f2581c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f2579a) {
                this.f2580b.setVisibility(0);
                this.f2581c.setAlpha(0.0f);
                this.f2581c.setVisibility(4);
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public g f2582a;

        /* renamed from: b, reason: collision with root package name */
        public i f2583b;
    }

    public FabTransformationBehavior() {
        this.f2578c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2578c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet D(View view, View view2, boolean z, boolean z2) {
        h hVar;
        d dVar;
        b bVar;
        Animator animator;
        ObjectAnimator ofInt;
        int i = Build.VERSION.SDK_INT;
        b O = O(view2.getContext(), z);
        if (z) {
            this.g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (i >= 21) {
            L(view, view2, z, z2, O, arrayList);
        }
        RectF rectF = this.d;
        N(view, view2, z, z2, O, arrayList, rectF);
        float width = rectF.width();
        float height = rectF.height();
        float F = F(view, view2, O.f2583b);
        float G = G(view, view2, O.f2583b);
        Pair<h, h> E = E(F, G, z, O);
        h hVar2 = (h) E.first;
        h hVar3 = (h) E.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            F = this.g;
        }
        fArr[0] = F;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            G = this.h;
        }
        fArr2[0] = G;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        hVar2.a(ofFloat);
        hVar3.a(ofFloat2);
        arrayList.add(ofFloat);
        arrayList.add(ofFloat2);
        boolean z3 = view2 instanceof d;
        if (z3 && (view instanceof ImageView)) {
            d dVar2 = (d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    ofInt = ObjectAnimator.ofInt(drawable, c.d.a.a.c.d.f2239b, 0);
                } else {
                    ofInt = ObjectAnimator.ofInt(drawable, c.d.a.a.c.d.f2239b, 255);
                }
                ofInt.addUpdateListener(new c.d.a.a.c0.a(this, view2));
                O.f2582a.d("iconFade").a(ofInt);
                arrayList.add(ofInt);
                arrayList2.add(new c.d.a.a.c0.b(this, dVar2, drawable));
            }
        }
        if (z3) {
            d dVar3 = (d) view2;
            i iVar = O.f2583b;
            RectF rectF2 = this.d;
            RectF rectF3 = this.e;
            I(view, rectF2);
            rectF2.offset(this.g, this.h);
            I(view2, rectF3);
            rectF3.offset(-F(view, view2, iVar), 0.0f);
            float centerX = rectF2.centerX() - rectF3.left;
            i iVar2 = O.f2583b;
            RectF rectF4 = this.d;
            RectF rectF5 = this.e;
            I(view, rectF4);
            rectF4.offset(this.g, this.h);
            I(view2, rectF5);
            rectF5.offset(0.0f, -G(view, view2, iVar2));
            float centerY = rectF4.centerY() - rectF5.top;
            ((FloatingActionButton) view).g(this.f2578c);
            float width2 = this.f2578c.width() / 2.0f;
            h d = O.f2582a.d("expansion");
            if (z) {
                if (!z2) {
                    dVar3.setRevealInfo(new d.e(centerX, centerY, width2));
                }
                if (z2) {
                    width2 = dVar3.getRevealInfo().f2297c;
                }
                float d2 = c.d.a.a.a.d(centerX, centerY, 0.0f, 0.0f);
                float d3 = c.d.a.a.a.d(centerX, centerY, width, 0.0f);
                float d4 = c.d.a.a.a.d(centerX, centerY, width, height);
                float d5 = c.d.a.a.a.d(centerX, centerY, 0.0f, height);
                if (d2 <= d3 || d2 <= d4 || d2 <= d5) {
                    d2 = (d3 <= d4 || d3 <= d5) ? d4 > d5 ? d4 : d5 : d3;
                }
                Animator b2 = c.d.a.a.a.b(dVar3, centerX, centerY, d2);
                b2.addListener(new c(this, dVar3));
                hVar = d;
                M(view2, d.f2247a, (int) centerX, (int) centerY, width2, arrayList);
                dVar = dVar3;
                bVar = O;
                animator = b2;
            } else {
                hVar = d;
                float f = dVar3.getRevealInfo().f2297c;
                Animator b3 = c.d.a.a.a.b(dVar3, centerX, centerY, width2);
                int i2 = (int) centerX;
                int i3 = (int) centerY;
                M(view2, hVar.f2247a, i2, i3, f, arrayList);
                long j = hVar.f2247a;
                long j2 = hVar.f2248b;
                g gVar = O.f2582a;
                int i4 = gVar.f2245a.d;
                long j3 = 0;
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = i4;
                    h l = gVar.f2245a.l(i5);
                    j3 = Math.max(j3, l.f2247a + l.f2248b);
                    i5++;
                    i4 = i6;
                    O = O;
                    dVar3 = dVar3;
                    gVar = gVar;
                }
                dVar = dVar3;
                bVar = O;
                if (i >= 21) {
                    long j4 = j + j2;
                    if (j4 < j3) {
                        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i2, i3, width2, width2);
                        createCircularReveal.setStartDelay(j4);
                        createCircularReveal.setDuration(j3 - j4);
                        arrayList.add(createCircularReveal);
                    }
                }
                animator = b3;
            }
            hVar.a(animator);
            arrayList.add(animator);
            arrayList2.add(new c.d.a.a.l.a(dVar));
        } else {
            bVar = O;
        }
        K(view, view2, z, z2, bVar, arrayList);
        J(view2, z, z2, bVar, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        c.d.a.a.a.s(animatorSet, arrayList);
        animatorSet.addListener(new a(this, z, view2, view));
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i7));
        }
        return animatorSet;
    }

    public final Pair<h, h> E(float f, float f2, boolean z, b bVar) {
        h d;
        g gVar;
        String str;
        if (f == 0.0f || f2 == 0.0f) {
            d = bVar.f2582a.d("translationXLinear");
            gVar = bVar.f2582a;
            str = "translationYLinear";
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            d = bVar.f2582a.d("translationXCurveDownwards");
            gVar = bVar.f2582a;
            str = "translationYCurveDownwards";
        } else {
            d = bVar.f2582a.d("translationXCurveUpwards");
            gVar = bVar.f2582a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(d, gVar.d(str));
    }

    public final float F(View view, View view2, i iVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        I(view, rectF);
        rectF.offset(this.g, this.h);
        I(view2, rectF2);
        Objects.requireNonNull(iVar);
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float G(View view, View view2, i iVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        I(view, rectF);
        rectF.offset(this.g, this.h);
        I(view2, rectF2);
        Objects.requireNonNull(iVar);
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final float H(b bVar, h hVar, float f, float f2) {
        long j = hVar.f2247a;
        long j2 = hVar.f2248b;
        h d = bVar.f2582a.d("expansion");
        float interpolation = hVar.b().getInterpolation((((d.f2247a + d.f2248b) + 17) - j) / j2);
        TimeInterpolator timeInterpolator = c.d.a.a.c.a.f2234a;
        return c.a.a.a.a.a(f2, f, interpolation, f);
    }

    public final void I(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public final void J(View view, boolean z, boolean z2, b bVar, List list) {
        ViewGroup P;
        ObjectAnimator ofFloat;
        if (view instanceof ViewGroup) {
            if ((view instanceof d) && c.d.a.a.l.c.f2290a == 0) {
                return;
            }
            View findViewById = view.findViewById(R.id.jy);
            if (findViewById != null) {
                P = P(findViewById);
            } else {
                if ((view instanceof e) || (view instanceof c.d.a.a.c0.d)) {
                    view = ((ViewGroup) view).getChildAt(0);
                }
                P = P(view);
            }
            if (P == null) {
                return;
            }
            if (z) {
                if (!z2) {
                    c.d.a.a.c.c.f2238a.set(P, Float.valueOf(0.0f));
                }
                ofFloat = ObjectAnimator.ofFloat(P, c.d.a.a.c.c.f2238a, 1.0f);
            } else {
                ofFloat = ObjectAnimator.ofFloat(P, c.d.a.a.c.c.f2238a, 0.0f);
            }
            bVar.f2582a.d("contentFade").a(ofFloat);
            list.add(ofFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(View view, View view2, boolean z, boolean z2, b bVar, List list) {
        ObjectAnimator ofInt;
        if (view2 instanceof d) {
            d dVar = (d) view2;
            ColorStateList h = m.h(view);
            int colorForState = h != null ? h.getColorForState(view.getDrawableState(), h.getDefaultColor()) : 0;
            int i = 16777215 & colorForState;
            if (z) {
                if (!z2) {
                    dVar.setCircularRevealScrimColor(colorForState);
                }
                ofInt = ObjectAnimator.ofInt(dVar, d.C0081d.f2294a, i);
            } else {
                ofInt = ObjectAnimator.ofInt(dVar, d.C0081d.f2294a, colorForState);
            }
            ofInt.setEvaluator(c.d.a.a.c.b.f2237a);
            bVar.f2582a.d("color").a(ofInt);
            list.add(ofInt);
        }
    }

    @TargetApi(21)
    public final void L(View view, View view2, boolean z, boolean z2, b bVar, List list) {
        ObjectAnimator ofFloat;
        float i = m.i(view2) - m.i(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-i);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -i);
        }
        bVar.f2582a.d("elevation").a(ofFloat);
        list.add(ofFloat);
    }

    public final void M(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT < 21 || j <= 0) {
            return;
        }
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
        createCircularReveal.setStartDelay(0L);
        createCircularReveal.setDuration(j);
        list.add(createCircularReveal);
    }

    public final void N(View view, View view2, boolean z, boolean z2, b bVar, List list, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float F = F(view, view2, bVar.f2583b);
        float G = G(view, view2, bVar.f2583b);
        Pair<h, h> E = E(F, G, z, bVar);
        h hVar = (h) E.first;
        h hVar2 = (h) E.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-F);
                view2.setTranslationY(-G);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float H = H(bVar, hVar, -F, 0.0f);
            float H2 = H(bVar, hVar2, -G, 0.0f);
            Rect rect = this.f2578c;
            view2.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.d;
            rectF2.set(rect);
            RectF rectF3 = this.e;
            I(view2, rectF3);
            rectF3.offset(H, H2);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -F);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -G);
        }
        hVar.a(ofFloat);
        hVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    public abstract b O(Context context, boolean z);

    public final ViewGroup P(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f(CoordinatorLayout.f fVar) {
        if (fVar.h == 0) {
            fVar.h = 80;
        }
    }
}

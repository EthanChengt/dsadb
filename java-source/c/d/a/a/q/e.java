package c.d.a.a.q;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.util.StateSet;
import android.view.View;
import android.view.ViewTreeObserver;
import b.h.j.m;
import c.d.a.a.r.l;
import c.d.a.a.x.g;
import c.d.a.a.x.j;
import c.d.a.a.x.n;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class e {
    public static final TimeInterpolator F = c.d.a.a.c.a.f2236c;
    public static final int[] G = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] K = {R.attr.state_enabled};
    public static final int[] L = new int[0];
    public ViewTreeObserver.OnPreDrawListener E;

    /* renamed from: a, reason: collision with root package name */
    public j f2363a;

    /* renamed from: b, reason: collision with root package name */
    public c.d.a.a.x.g f2364b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f2365c;
    public c.d.a.a.q.a d;
    public Drawable e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;
    public final l l;
    public c.d.a.a.c.g m;
    public c.d.a.a.c.g n;
    public Animator o;
    public c.d.a.a.c.g p;
    public c.d.a.a.c.g q;
    public float r;
    public int t;
    public ArrayList<Animator.AnimatorListener> v;
    public ArrayList<Animator.AnimatorListener> w;
    public ArrayList<InterfaceC0084e> x;
    public final FloatingActionButton y;
    public final c.d.a.a.w.b z;
    public boolean g = true;
    public float s = 1.0f;
    public int u = 0;
    public final Rect A = new Rect();
    public final RectF B = new RectF();
    public final RectF C = new RectF();
    public final Matrix D = new Matrix();

    public class a extends c.d.a.a.c.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            e.this.s = f;
            matrix.getValues(this.f2242a);
            matrix2.getValues(this.f2243b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f2243b;
                float f2 = fArr[i];
                float[] fArr2 = this.f2242a;
                fArr[i] = ((f2 - fArr2[i]) * f) + fArr2[i];
            }
            this.f2244c.setValues(this.f2243b);
            return this.f2244c;
        }
    }

    public class b extends h {
        public b(e eVar) {
            super(null);
        }

        @Override // c.d.a.a.q.e.h
        public float a() {
            return 0.0f;
        }
    }

    public class c extends h {
        public c() {
            super(null);
        }

        @Override // c.d.a.a.q.e.h
        public float a() {
            e eVar = e.this;
            return eVar.h + eVar.i;
        }
    }

    public class d extends h {
        public d() {
            super(null);
        }

        @Override // c.d.a.a.q.e.h
        public float a() {
            e eVar = e.this;
            return eVar.h + eVar.j;
        }
    }

    /* renamed from: c.d.a.a.q.e$e, reason: collision with other inner class name */
    public interface InterfaceC0084e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {
        public g() {
            super(null);
        }

        @Override // c.d.a.a.q.e.h
        public float a() {
            return e.this.h;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public boolean f2366a;

        /* renamed from: b, reason: collision with root package name */
        public float f2367b;

        /* renamed from: c, reason: collision with root package name */
        public float f2368c;

        public h(c.d.a.a.q.c cVar) {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.y((int) this.f2368c);
            this.f2366a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f2366a) {
                c.d.a.a.x.g gVar = e.this.f2364b;
                this.f2367b = gVar == null ? 0.0f : gVar.f2429b.o;
                this.f2368c = a();
                this.f2366a = true;
            }
            e eVar = e.this;
            float f = this.f2367b;
            eVar.y((int) ((valueAnimator.getAnimatedFraction() * (this.f2368c - f)) + f));
        }
    }

    public e(FloatingActionButton floatingActionButton, c.d.a.a.w.b bVar) {
        this.y = floatingActionButton;
        this.z = bVar;
        l lVar = new l();
        this.l = lVar;
        lVar.a(G, c(new d()));
        lVar.a(H, c(new c()));
        lVar.a(I, c(new c()));
        lVar.a(J, c(new c()));
        lVar.a(K, c(new g()));
        lVar.a(L, c(new b(this)));
        this.r = floatingActionButton.getRotation();
    }

    public final void a(float f2, Matrix matrix) {
        matrix.reset();
        if (this.y.getDrawable() == null || this.t == 0) {
            return;
        }
        RectF rectF = this.B;
        RectF rectF2 = this.C;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i = this.t;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.t;
        matrix.postScale(f2, f2, i2 / 2.0f, i2 / 2.0f);
    }

    public final AnimatorSet b(c.d.a.a.c.g gVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        gVar.d("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        gVar.d("scale").a(ofFloat2);
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            ofFloat2.setEvaluator(new c.d.a.a.q.f(this));
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        gVar.d("scale").a(ofFloat3);
        if (i == 26) {
            ofFloat3.setEvaluator(new c.d.a.a.q.f(this));
        }
        arrayList.add(ofFloat3);
        a(f4, this.D);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.y, new c.d.a.a.c.e(), new a(), new Matrix(this.D));
        gVar.d("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        c.d.a.a.a.s(animatorSet, arrayList);
        return animatorSet;
    }

    public final ValueAnimator c(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(F);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public c.d.a.a.x.g d() {
        j jVar = this.f2363a;
        Objects.requireNonNull(jVar);
        return new c.d.a.a.x.g(jVar);
    }

    public float e() {
        return this.h;
    }

    public void f(Rect rect) {
        int sizeDimension = this.f ? (this.k - this.y.getSizeDimension()) / 2 : 0;
        int max = Math.max(sizeDimension, (int) Math.ceil(this.g ? e() + this.j : 0.0f));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    public void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        c.d.a.a.x.g d2 = d();
        this.f2364b = d2;
        d2.setTintList(colorStateList);
        if (mode != null) {
            this.f2364b.setTintMode(mode);
        }
        this.f2364b.r(-12303292);
        this.f2364b.n(this.y.getContext());
        c.d.a.a.v.a aVar = new c.d.a.a.v.a(this.f2364b.f2429b.f2432a);
        aVar.setTintList(c.d.a.a.v.b.b(colorStateList2));
        this.f2365c = aVar;
        c.d.a.a.x.g gVar = this.f2364b;
        Objects.requireNonNull(gVar);
        this.e = new LayerDrawable(new Drawable[]{gVar, aVar});
    }

    public boolean h() {
        return this.y.getVisibility() == 0 ? this.u == 1 : this.u != 2;
    }

    public boolean i() {
        return this.y.getVisibility() != 0 ? this.u == 2 : this.u != 1;
    }

    public void j() {
        l lVar = this.l;
        ValueAnimator valueAnimator = lVar.f2392c;
        if (valueAnimator != null) {
            valueAnimator.end();
            lVar.f2392c = null;
        }
    }

    public void k() {
    }

    public void l(int[] iArr) {
        l.b bVar;
        ValueAnimator valueAnimator;
        l lVar = this.l;
        int size = lVar.f2390a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            bVar = lVar.f2390a.get(i);
            if (StateSet.stateSetMatches(bVar.f2394a, iArr)) {
                break;
            } else {
                i++;
            }
        }
        l.b bVar2 = lVar.f2391b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null && (valueAnimator = lVar.f2392c) != null) {
            valueAnimator.cancel();
            lVar.f2392c = null;
        }
        lVar.f2391b = bVar;
        if (bVar != null) {
            ValueAnimator valueAnimator2 = bVar.f2395b;
            lVar.f2392c = valueAnimator2;
            valueAnimator2.start();
        }
    }

    public void m(float f2, float f3, float f4) {
        x();
        y(f2);
    }

    public void n() {
        ArrayList<InterfaceC0084e> arrayList = this.x;
        if (arrayList != null) {
            Iterator<InterfaceC0084e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void o() {
        ArrayList<InterfaceC0084e> arrayList = this.x;
        if (arrayList != null) {
            Iterator<InterfaceC0084e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public boolean p() {
        return true;
    }

    public final void q(float f2) {
        this.s = f2;
        Matrix matrix = this.D;
        a(f2, matrix);
        this.y.setImageMatrix(matrix);
    }

    public void r(ColorStateList colorStateList) {
        Drawable drawable = this.f2365c;
        if (drawable != null) {
            b.h.b.f.Y(drawable, c.d.a.a.v.b.b(colorStateList));
        }
    }

    public final void s(j jVar) {
        this.f2363a = jVar;
        c.d.a.a.x.g gVar = this.f2364b;
        if (gVar != null) {
            gVar.f2429b.f2432a = jVar;
            gVar.invalidateSelf();
        }
        Object obj = this.f2365c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(jVar);
        }
        c.d.a.a.q.a aVar = this.d;
        if (aVar != null) {
            aVar.o = jVar;
            aVar.invalidateSelf();
        }
    }

    public boolean t() {
        return true;
    }

    public final boolean u() {
        FloatingActionButton floatingActionButton = this.y;
        WeakHashMap<View, String> weakHashMap = m.f833a;
        return floatingActionButton.isLaidOut() && !this.y.isInEditMode();
    }

    public final boolean v() {
        return !this.f || this.y.getSizeDimension() >= this.k;
    }

    public void w() {
        FloatingActionButton floatingActionButton;
        int i;
        if (Build.VERSION.SDK_INT == 19) {
            if (this.r % 90.0f != 0.0f) {
                i = 1;
                if (this.y.getLayerType() != 1) {
                    floatingActionButton = this.y;
                    floatingActionButton.setLayerType(i, null);
                }
            } else if (this.y.getLayerType() != 0) {
                floatingActionButton = this.y;
                i = 0;
                floatingActionButton.setLayerType(i, null);
            }
        }
        c.d.a.a.x.g gVar = this.f2364b;
        if (gVar != null) {
            gVar.s((int) this.r);
        }
    }

    public final void x() {
        FloatingActionButton.b bVar;
        Drawable drawable;
        Rect rect = this.A;
        f(rect);
        b.h.b.f.f(this.e, "Didn't initialize content background");
        if (!t()) {
            c.d.a.a.w.b bVar2 = this.z;
            Drawable drawable2 = this.e;
            FloatingActionButton.b bVar3 = (FloatingActionButton.b) bVar2;
            Objects.requireNonNull(bVar3);
            if (drawable2 != null) {
                bVar = bVar3;
                drawable = drawable2;
            }
            c.d.a.a.w.b bVar4 = this.z;
            int i = rect.left;
            int i2 = rect.top;
            int i3 = rect.right;
            int i4 = rect.bottom;
            FloatingActionButton.b bVar5 = (FloatingActionButton.b) bVar4;
            FloatingActionButton.this.n.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            int i5 = floatingActionButton.k;
            floatingActionButton.setPadding(i + i5, i2 + i5, i3 + i5, i4 + i5);
        }
        drawable = new InsetDrawable(this.e, rect.left, rect.top, rect.right, rect.bottom);
        bVar = (FloatingActionButton.b) this.z;
        Objects.requireNonNull(bVar);
        super/*android.widget.ImageButton*/.setBackgroundDrawable(drawable);
        c.d.a.a.w.b bVar42 = this.z;
        int i6 = rect.left;
        int i22 = rect.top;
        int i32 = rect.right;
        int i42 = rect.bottom;
        FloatingActionButton.b bVar52 = (FloatingActionButton.b) bVar42;
        FloatingActionButton.this.n.set(i6, i22, i32, i42);
        FloatingActionButton floatingActionButton2 = FloatingActionButton.this;
        int i52 = floatingActionButton2.k;
        floatingActionButton2.setPadding(i6 + i52, i22 + i52, i32 + i52, i42 + i52);
    }

    public void y(float f2) {
        c.d.a.a.x.g gVar = this.f2364b;
        if (gVar != null) {
            g.b bVar = gVar.f2429b;
            if (bVar.o != f2) {
                bVar.o = f2;
                gVar.y();
            }
        }
    }
}

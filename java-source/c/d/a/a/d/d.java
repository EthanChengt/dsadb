package c.d.a.a.d;

import android.content.Context;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import b.h.j.m;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class d<V extends View> extends f<V> {

    /* renamed from: c, reason: collision with root package name */
    public Runnable f2259c;
    public OverScroller d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public VelocityTracker i;

    /* JADX WARN: Field signature parse error: c
    jadx.core.utils.exceptions.JadxRuntimeException: Can't parse type: TV at position 1 ('V'), unexpected: T
    	at jadx.core.dex.nodes.parser.SignatureParser.consumeType(SignatureParser.java:169)
    	at jadx.core.dex.visitors.SignatureProcessor.parseFieldSignature(SignatureProcessor.java:160)
    	at jadx.core.dex.visitors.SignatureProcessor.visit(SignatureProcessor.java:36)
     */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final CoordinatorLayout f2260b;

        /* renamed from: c, reason: collision with root package name */
        public final View f2261c;

        public a(CoordinatorLayout coordinatorLayout, V v) {
            this.f2260b = coordinatorLayout;
            this.f2261c = v;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f2261c == null || (overScroller = d.this.d) == null) {
                return;
            }
            if (overScroller.computeScrollOffset()) {
                d dVar = d.this;
                dVar.H(this.f2260b, this.f2261c, dVar.d.getCurrY());
                View view = this.f2261c;
                WeakHashMap<View, String> weakHashMap = m.f833a;
                view.postOnAnimation(this);
                return;
            }
            d dVar2 = d.this;
            CoordinatorLayout coordinatorLayout = this.f2260b;
            View view2 = this.f2261c;
            AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) dVar2;
            Objects.requireNonNull(baseBehavior);
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            baseBehavior.P(coordinatorLayout, appBarLayout);
            if (appBarLayout.k) {
                appBarLayout.c(appBarLayout.d(baseBehavior.L(coordinatorLayout)));
            }
        }
    }

    public d() {
        this.f = -1;
        this.h = -1;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = -1;
        this.h = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r0 != 3) goto L52;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean A(androidx.coordinatorlayout.widget.CoordinatorLayout r21, V r22, android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.a.a.d.d.A(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public abstract boolean E(V v);

    public abstract int F();

    public final int G(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return I(coordinatorLayout, v, F() - i, i2, i3);
    }

    public int H(CoordinatorLayout coordinatorLayout, V v, int i) {
        return I(coordinatorLayout, v, i, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
    }

    public abstract int I(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3);

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r0 != 3) goto L37;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean j(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
        /*
            r4 = this;
            int r0 = r4.h
            if (r0 >= 0) goto L12
            android.content.Context r0 = r5.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r4.h = r0
        L12:
            int r0 = r7.getAction()
            r1 = 2
            r2 = 1
            if (r0 != r1) goto L1f
            boolean r0 = r4.e
            if (r0 == 0) goto L1f
            return r2
        L1f:
            int r0 = r7.getActionMasked()
            r3 = 0
            if (r0 == 0) goto L60
            r5 = -1
            if (r0 == r2) goto L51
            if (r0 == r1) goto L2f
            r6 = 3
            if (r0 == r6) goto L51
            goto L8a
        L2f:
            int r6 = r4.f
            if (r6 != r5) goto L34
            goto L8a
        L34:
            int r6 = r7.findPointerIndex(r6)
            if (r6 != r5) goto L3b
            goto L8a
        L3b:
            float r5 = r7.getY(r6)
            int r5 = (int) r5
            int r6 = r4.g
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r0 = r4.h
            if (r6 <= r0) goto L8a
            r4.e = r2
            r4.g = r5
            goto L8a
        L51:
            r4.e = r3
            r4.f = r5
            android.view.VelocityTracker r5 = r4.i
            if (r5 == 0) goto L8a
            r5.recycle()
            r5 = 0
            r4.i = r5
            goto L8a
        L60:
            r4.e = r3
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            boolean r2 = r4.E(r6)
            if (r2 == 0) goto L8a
            boolean r5 = r5.q(r6, r0, r1)
            if (r5 == 0) goto L8a
            r4.g = r1
            int r5 = r7.getPointerId(r3)
            r4.f = r5
            android.view.VelocityTracker r5 = r4.i
            if (r5 != 0) goto L8a
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r4.i = r5
        L8a:
            android.view.VelocityTracker r5 = r4.i
            if (r5 == 0) goto L91
            r5.addMovement(r7)
        L91:
            boolean r5 = r4.e
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.a.a.d.d.j(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }
}

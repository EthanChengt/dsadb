package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.h.j.m;
import b.j.b.e;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    public e f2509a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2510b;

    /* renamed from: c, reason: collision with root package name */
    public int f2511c = 2;
    public float d = 0.5f;
    public float e = 0.0f;
    public float f = 0.5f;
    public final e.c g = new a();

    public class a extends e.c {

        /* renamed from: a, reason: collision with root package name */
        public int f2512a;

        /* renamed from: b, reason: collision with root package name */
        public int f2513b = -1;

        public a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
        
            r5 = r2.f2512a;
            r3 = r3.getWidth() + r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (r5 != false) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
        
            if (r5 != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
        
            r5 = r2.f2512a - r3.getWidth();
            r3 = r2.f2512a;
         */
        @Override // b.j.b.e.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int a(android.view.View r3, int r4, int r5) {
            /*
                r2 = this;
                java.util.WeakHashMap<android.view.View, java.lang.String> r5 = b.h.j.m.f833a
                int r5 = r3.getLayoutDirection()
                r0 = 1
                if (r5 != r0) goto Lb
                r5 = 1
                goto Lc
            Lb:
                r5 = 0
            Lc:
                com.google.android.material.behavior.SwipeDismissBehavior r1 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r1 = r1.f2511c
                if (r1 != 0) goto L26
                if (r5 == 0) goto L1e
            L14:
                int r5 = r2.f2512a
                int r3 = r3.getWidth()
                int r5 = r5 - r3
                int r3 = r2.f2512a
                goto L39
            L1e:
                int r5 = r2.f2512a
                int r3 = r3.getWidth()
                int r3 = r3 + r5
                goto L39
            L26:
                if (r1 != r0) goto L2b
                if (r5 == 0) goto L14
                goto L1e
            L2b:
                int r5 = r2.f2512a
                int r0 = r3.getWidth()
                int r5 = r5 - r0
                int r0 = r2.f2512a
                int r3 = r3.getWidth()
                int r3 = r3 + r0
            L39:
                int r4 = java.lang.Math.max(r5, r4)
                int r3 = java.lang.Math.min(r4, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.a(android.view.View, int, int):int");
        }

        @Override // b.j.b.e.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // b.j.b.e.c
        public int c(View view) {
            return view.getWidth();
        }

        @Override // b.j.b.e.c
        public void h(View view, int i) {
            this.f2513b = i;
            this.f2512a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // b.j.b.e.c
        public void i(int i) {
            Objects.requireNonNull(SwipeDismissBehavior.this);
        }

        @Override // b.j.b.e.c
        public void j(View view, int i, int i2, int i3, int i4) {
            float width = (view.getWidth() * SwipeDismissBehavior.this.e) + this.f2512a;
            float width2 = (view.getWidth() * SwipeDismissBehavior.this.f) + this.f2512a;
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.C(0.0f, 1.0f - ((f - width) / (width2 - width)), 1.0f));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x005a, code lost:
        
            if (java.lang.Math.abs(r7.getLeft() - r6.f2512a) >= java.lang.Math.round(r7.getWidth() * r6.f2514c.d)) goto L18;
         */
        @Override // b.j.b.e.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void k(android.view.View r7, float r8, float r9) {
            /*
                r6 = this;
                r9 = -1
                r6.f2513b = r9
                int r9 = r7.getWidth()
                r0 = 0
                r1 = 0
                r2 = 1
                int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r3 == 0) goto L40
                java.util.WeakHashMap<android.view.View, java.lang.String> r3 = b.h.j.m.f833a
                int r3 = r7.getLayoutDirection()
                if (r3 != r2) goto L18
                r3 = 1
                goto L19
            L18:
                r3 = 0
            L19:
                com.google.android.material.behavior.SwipeDismissBehavior r4 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r4 = r4.f2511c
                r5 = 2
                if (r4 != r5) goto L21
                goto L2e
            L21:
                if (r4 != 0) goto L32
                if (r3 == 0) goto L2a
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 >= 0) goto L30
                goto L2e
            L2a:
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 <= 0) goto L30
            L2e:
                r8 = 1
                goto L5d
            L30:
                r8 = 0
                goto L5d
            L32:
                if (r4 != r2) goto L30
                if (r3 == 0) goto L3b
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 <= 0) goto L30
                goto L3f
            L3b:
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 >= 0) goto L30
            L3f:
                goto L2e
            L40:
                int r8 = r7.getLeft()
                int r0 = r6.f2512a
                int r8 = r8 - r0
                int r0 = r7.getWidth()
                float r0 = (float) r0
                com.google.android.material.behavior.SwipeDismissBehavior r3 = com.google.android.material.behavior.SwipeDismissBehavior.this
                float r3 = r3.d
                float r0 = r0 * r3
                int r0 = java.lang.Math.round(r0)
                int r8 = java.lang.Math.abs(r8)
                if (r8 < r0) goto L30
                goto L2e
            L5d:
                if (r8 == 0) goto L6c
                int r8 = r7.getLeft()
                int r0 = r6.f2512a
                if (r8 >= r0) goto L69
                int r0 = r0 - r9
                goto L6a
            L69:
                int r0 = r0 + r9
            L6a:
                r1 = 1
                goto L6e
            L6c:
                int r0 = r6.f2512a
            L6e:
                com.google.android.material.behavior.SwipeDismissBehavior r8 = com.google.android.material.behavior.SwipeDismissBehavior.this
                b.j.b.e r8 = r8.f2509a
                int r9 = r7.getTop()
                boolean r8 = r8.v(r0, r9)
                if (r8 == 0) goto L89
                com.google.android.material.behavior.SwipeDismissBehavior$b r8 = new com.google.android.material.behavior.SwipeDismissBehavior$b
                com.google.android.material.behavior.SwipeDismissBehavior r9 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r8.<init>(r7, r1)
                java.util.WeakHashMap<android.view.View, java.lang.String> r9 = b.h.j.m.f833a
                r7.postOnAnimation(r8)
                goto L90
            L89:
                if (r1 == 0) goto L90
                com.google.android.material.behavior.SwipeDismissBehavior r7 = com.google.android.material.behavior.SwipeDismissBehavior.this
                java.util.Objects.requireNonNull(r7)
            L90:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.k(android.view.View, float, float):void");
        }

        @Override // b.j.b.e.c
        public boolean l(View view, int i) {
            int i2 = this.f2513b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.B(view);
        }
    }

    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final View f2515b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f2516c;

        public b(View view, boolean z) {
            this.f2515b = view;
            this.f2516c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = SwipeDismissBehavior.this.f2509a;
            if (eVar == null || !eVar.i(true)) {
                if (this.f2516c) {
                    Objects.requireNonNull(SwipeDismissBehavior.this);
                }
            } else {
                View view = this.f2515b;
                WeakHashMap<View, String> weakHashMap = m.f833a;
                view.postOnAnimation(this);
            }
        }
    }

    public static float C(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        e eVar = this.f2509a;
        if (eVar == null) {
            return false;
        }
        eVar.p(motionEvent);
        return true;
    }

    public boolean B(View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f2510b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.q(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f2510b = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f2510b = false;
        }
        if (!z) {
            return false;
        }
        if (this.f2509a == null) {
            this.f2509a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.g);
        }
        return this.f2509a.w(motionEvent);
    }
}

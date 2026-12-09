package b.j.b;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import b.e.i;
import b.h.j.m;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class a extends b.h.j.a {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    public static final b.j.b.b<b.h.j.w.b> o = new C0032a();
    public static final b.j.b.c<i<b.h.j.w.b>, b.h.j.w.b> p = new b();
    public final AccessibilityManager h;
    public final View i;
    public c j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = RecyclerView.UNDEFINED_DURATION;
    public int l = RecyclerView.UNDEFINED_DURATION;
    private int m = RecyclerView.UNDEFINED_DURATION;

    /* renamed from: b.j.b.a$a, reason: collision with other inner class name */
    public static class C0032a implements b.j.b.b<b.h.j.w.b> {
        public void a(Object obj, Rect rect) {
            ((b.h.j.w.b) obj).f853a.getBoundsInParent(rect);
        }
    }

    public static class b implements b.j.b.c<i<b.h.j.w.b>, b.h.j.w.b> {
    }

    public class c extends b.h.j.w.c {
        public c() {
        }

        @Override // b.h.j.w.c
        public b.h.j.w.b a(int i) {
            return new b.h.j.w.b(AccessibilityNodeInfo.obtain(a.this.q(i).f853a));
        }

        @Override // b.h.j.w.c
        public b.h.j.w.b b(int i) {
            int i2 = i == 2 ? a.this.k : a.this.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return new b.h.j.w.b(AccessibilityNodeInfo.obtain(a.this.q(i2).f853a));
        }

        @Override // b.h.j.w.c
        public boolean c(int i, int i2, Bundle bundle) {
            int i3;
            a aVar = a.this;
            if (i == -1) {
                View view = aVar.i;
                WeakHashMap<View, String> weakHashMap = m.f833a;
                return view.performAccessibilityAction(i2, bundle);
            }
            boolean z = true;
            if (i2 == 1) {
                return aVar.v(i);
            }
            if (i2 == 2) {
                return aVar.k(i);
            }
            if (i2 != 64) {
                return i2 != 128 ? aVar.r(i, i2, bundle) : aVar.j(i);
            }
            if (aVar.h.isEnabled() && aVar.h.isTouchExplorationEnabled() && (i3 = aVar.k) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    aVar.j(i3);
                }
                aVar.k = i;
                aVar.i.invalidate();
                aVar.w(i, 32768);
            } else {
                z = false;
            }
            return z;
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap<View, String> weakHashMap = m.f833a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // b.h.j.a
    public b.h.j.w.c b(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    @Override // b.h.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f819a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // b.h.j.a
    public void d(View view, b.h.j.w.b bVar) {
        this.f819a.onInitializeAccessibilityNodeInfo(view, bVar.f853a);
        s(bVar);
    }

    public final boolean j(int i) {
        if (this.k != i) {
            return false;
        }
        this.k = RecyclerView.UNDEFINED_DURATION;
        this.i.invalidate();
        w(i, 65536);
        return true;
    }

    public final boolean k(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = RecyclerView.UNDEFINED_DURATION;
        u(i, false);
        w(i, 8);
        return true;
    }

    public final b.h.j.w.b l(int i) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        b.h.j.w.b bVar = new b.h.j.w.b(obtain);
        obtain.setEnabled(true);
        bVar.f853a.setFocusable(true);
        bVar.f853a.setClassName("android.view.View");
        Rect rect = n;
        bVar.f853a.setBoundsInParent(rect);
        bVar.f853a.setBoundsInScreen(rect);
        bVar.o(this.i);
        t(i, bVar);
        if (bVar.g() == null && bVar.e() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        bVar.f853a.getBoundsInParent(this.e);
        if (this.e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int b2 = bVar.b();
        if ((b2 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        int i2 = 128;
        if ((b2 & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        bVar.f853a.setPackageName(this.i.getContext().getPackageName());
        View view = this.i;
        bVar.f855c = i;
        bVar.f853a.setSource(view, i);
        boolean z = false;
        if (this.k == i) {
            bVar.f853a.setAccessibilityFocused(true);
            accessibilityNodeInfo = bVar.f853a;
        } else {
            bVar.f853a.setAccessibilityFocused(false);
            accessibilityNodeInfo = bVar.f853a;
            i2 = 64;
        }
        accessibilityNodeInfo.addAction(i2);
        boolean z2 = this.l == i;
        if (z2) {
            bVar.f853a.addAction(2);
        } else if (bVar.i()) {
            bVar.f853a.addAction(1);
        }
        bVar.f853a.setFocused(z2);
        this.i.getLocationOnScreen(this.g);
        bVar.f853a.getBoundsInScreen(this.d);
        if (this.d.equals(rect)) {
            bVar.f853a.getBoundsInParent(this.d);
            if (bVar.f854b != -1) {
                b.h.j.w.b bVar2 = new b.h.j.w.b(AccessibilityNodeInfo.obtain());
                for (int i3 = bVar.f854b; i3 != -1; i3 = bVar2.f854b) {
                    View view2 = this.i;
                    bVar2.f854b = -1;
                    bVar2.f853a.setParent(view2, -1);
                    bVar2.f853a.setBoundsInParent(n);
                    t(i3, bVar2);
                    bVar2.f853a.getBoundsInParent(this.e);
                    Rect rect2 = this.d;
                    Rect rect3 = this.e;
                    rect2.offset(rect3.left, rect3.top);
                }
                bVar2.f853a.recycle();
            }
            this.d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
        }
        if (this.i.getLocalVisibleRect(this.f)) {
            this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
            if (this.d.intersect(this.f)) {
                bVar.f853a.setBoundsInScreen(this.d);
                Rect rect4 = this.d;
                if (rect4 != null && !rect4.isEmpty() && this.i.getWindowVisibility() == 0) {
                    View view3 = this.i;
                    while (true) {
                        Object parent = view3.getParent();
                        if (parent instanceof View) {
                            view3 = (View) parent;
                            if (view3.getAlpha() <= 0.0f || view3.getVisibility() != 0) {
                                break;
                            }
                        } else if (parent != null) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    bVar.f853a.setVisibleToUser(true);
                }
            }
        }
        return bVar;
    }

    public final boolean m(MotionEvent motionEvent) {
        int i;
        if (this.h.isEnabled() && this.h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || (i = this.m) == Integer.MIN_VALUE) {
                    return false;
                }
                if (i != Integer.MIN_VALUE) {
                    this.m = RecyclerView.UNDEFINED_DURATION;
                    w(RecyclerView.UNDEFINED_DURATION, 128);
                    w(i, 256);
                }
                return true;
            }
            int n2 = n(motionEvent.getX(), motionEvent.getY());
            int i2 = this.m;
            if (i2 != n2) {
                this.m = n2;
                w(n2, 128);
                w(i2, 256);
            }
            if (n2 != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    public abstract int n(float f, float f2);

    public abstract void o(List<Integer> list);

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0132, code lost:
    
        if (r13 < ((r17 * r17) + ((r12 * 13) * r12))) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(int r20, android.graphics.Rect r21) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.j.b.a.p(int, android.graphics.Rect):boolean");
    }

    public b.h.j.w.b q(int i) {
        if (i != -1) {
            return l(i);
        }
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.i);
        b.h.j.w.b bVar = new b.h.j.w.b(obtain);
        View view = this.i;
        WeakHashMap<View, String> weakHashMap = m.f833a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (bVar.f853a.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bVar.f853a.addChild(this.i, ((Integer) arrayList.get(i2)).intValue());
        }
        return bVar;
    }

    public abstract boolean r(int i, int i2, Bundle bundle);

    public void s(b.h.j.w.b bVar) {
    }

    public abstract void t(int i, b.h.j.w.b bVar);

    public void u(int i, boolean z) {
    }

    public final boolean v(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            k(i2);
        }
        this.l = i;
        u(i, true);
        w(i, 8);
        return true;
    }

    public final boolean w(int i, int i2) {
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        if (i != -1) {
            obtain = AccessibilityEvent.obtain(i2);
            b.h.j.w.b q = q(i);
            obtain.getText().add(q.g());
            obtain.setContentDescription(q.e());
            obtain.setScrollable(q.f853a.isScrollable());
            obtain.setPassword(q.f853a.isPassword());
            obtain.setEnabled(q.h());
            obtain.setChecked(q.f853a.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(q.c());
            obtain.setSource(this.i, i);
            obtain.setPackageName(this.i.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i2);
            this.i.onInitializeAccessibilityEvent(obtain);
        }
        return parent.requestSendAccessibilityEvent(this.i, obtain);
    }

    public final void x(int i) {
        int i2 = this.m;
        if (i2 == i) {
            return;
        }
        this.m = i;
        w(i, 128);
        w(i2, 256);
    }
}

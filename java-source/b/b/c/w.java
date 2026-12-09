package b.b.c;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import b.b.c.a;
import b.b.h.a;
import b.b.h.i.g;
import b.b.i.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class w extends b.b.c.a implements ActionBarOverlayLayout.d {

    /* renamed from: a, reason: collision with root package name */
    public Context f349a;

    /* renamed from: b, reason: collision with root package name */
    public Context f350b;

    /* renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f351c;
    public ActionBarContainer d;
    public d0 e;
    public ActionBarContextView f;
    public View g;
    public boolean h;
    public d i;
    public b.b.h.a j;
    public a.InterfaceC0014a k;
    public boolean l;
    public ArrayList<a.b> m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public b.b.h.g t;
    public boolean u;
    public boolean v;
    public final b.h.j.s w;
    public final b.h.j.s x;
    public final b.h.j.u y;
    public static final Interpolator z = new AccelerateInterpolator();
    public static final Interpolator A = new DecelerateInterpolator();

    public class a extends b.h.j.t {
        public a() {
        }

        @Override // b.h.j.s
        public void a(View view) {
            View view2;
            w wVar = w.this;
            if (wVar.p && (view2 = wVar.g) != null) {
                view2.setTranslationY(0.0f);
                w.this.d.setTranslationY(0.0f);
            }
            w.this.d.setVisibility(8);
            w.this.d.setTransitioning(false);
            w wVar2 = w.this;
            wVar2.t = null;
            a.InterfaceC0014a interfaceC0014a = wVar2.k;
            if (interfaceC0014a != null) {
                interfaceC0014a.d(wVar2.j);
                wVar2.j = null;
                wVar2.k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = w.this.f351c;
            if (actionBarOverlayLayout != null) {
                b.h.j.m.s(actionBarOverlayLayout);
            }
        }
    }

    public class b extends b.h.j.t {
        public b() {
        }

        @Override // b.h.j.s
        public void a(View view) {
            w wVar = w.this;
            wVar.t = null;
            wVar.d.requestLayout();
        }
    }

    public class c implements b.h.j.u {
        public c() {
        }
    }

    public class d extends b.b.h.a implements g.a {
        public final Context d;
        public final b.b.h.i.g e;
        public a.InterfaceC0014a f;
        public WeakReference<View> g;

        public d(Context context, a.InterfaceC0014a interfaceC0014a) {
            this.d = context;
            this.f = interfaceC0014a;
            b.b.h.i.g gVar = new b.b.h.i.g(context);
            gVar.l = 1;
            this.e = gVar;
            gVar.e = this;
        }

        @Override // b.b.h.i.g.a
        public boolean a(b.b.h.i.g gVar, MenuItem menuItem) {
            a.InterfaceC0014a interfaceC0014a = this.f;
            if (interfaceC0014a != null) {
                return interfaceC0014a.b(this, menuItem);
            }
            return false;
        }

        @Override // b.b.h.i.g.a
        public void b(b.b.h.i.g gVar) {
            if (this.f == null) {
                return;
            }
            i();
            b.b.i.c cVar = w.this.f.e;
            if (cVar != null) {
                cVar.q();
            }
        }

        @Override // b.b.h.a
        public void c() {
            w wVar = w.this;
            if (wVar.i != this) {
                return;
            }
            if (!wVar.q) {
                this.f.d(this);
            } else {
                wVar.j = this;
                wVar.k = this.f;
            }
            this.f = null;
            w.this.t(false);
            ActionBarContextView actionBarContextView = w.this.f;
            if (actionBarContextView.l == null) {
                actionBarContextView.h();
            }
            w.this.e.o().sendAccessibilityEvent(32);
            w wVar2 = w.this;
            wVar2.f351c.setHideOnContentScrollEnabled(wVar2.v);
            w.this.i = null;
        }

        @Override // b.b.h.a
        public View d() {
            WeakReference<View> weakReference = this.g;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // b.b.h.a
        public Menu e() {
            return this.e;
        }

        @Override // b.b.h.a
        public MenuInflater f() {
            return new b.b.h.f(this.d);
        }

        @Override // b.b.h.a
        public CharSequence g() {
            return w.this.f.getSubtitle();
        }

        @Override // b.b.h.a
        public CharSequence h() {
            return w.this.f.getTitle();
        }

        @Override // b.b.h.a
        public void i() {
            if (w.this.i != this) {
                return;
            }
            this.e.z();
            try {
                this.f.a(this, this.e);
            } finally {
                this.e.y();
            }
        }

        @Override // b.b.h.a
        public boolean j() {
            return w.this.f.s;
        }

        @Override // b.b.h.a
        public void k(View view) {
            w.this.f.setCustomView(view);
            this.g = new WeakReference<>(view);
        }

        @Override // b.b.h.a
        public void l(int i) {
            w.this.f.setSubtitle(w.this.f349a.getResources().getString(i));
        }

        @Override // b.b.h.a
        public void m(CharSequence charSequence) {
            w.this.f.setSubtitle(charSequence);
        }

        @Override // b.b.h.a
        public void n(int i) {
            w.this.f.setTitle(w.this.f349a.getResources().getString(i));
        }

        @Override // b.b.h.a
        public void o(CharSequence charSequence) {
            w.this.f.setTitle(charSequence);
        }

        @Override // b.b.h.a
        public void p(boolean z) {
            this.f380c = z;
            w.this.f.setTitleOptional(z);
        }
    }

    public w(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.o = 0;
        this.p = true;
        this.s = true;
        this.w = new a();
        this.x = new b();
        this.y = new c();
        View decorView = activity.getWindow().getDecorView();
        u(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public w(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.o = 0;
        this.p = true;
        this.s = true;
        this.w = new a();
        this.x = new b();
        this.y = new c();
        u(dialog.getWindow().getDecorView());
    }

    @Override // b.b.c.a
    public boolean b() {
        d0 d0Var = this.e;
        if (d0Var == null || !d0Var.u()) {
            return false;
        }
        this.e.collapseActionView();
        return true;
    }

    @Override // b.b.c.a
    public void c(boolean z2) {
        if (z2 == this.l) {
            return;
        }
        this.l = z2;
        int size = this.m.size();
        for (int i = 0; i < size; i++) {
            this.m.get(i).a(z2);
        }
    }

    @Override // b.b.c.a
    public int d() {
        return this.e.j();
    }

    @Override // b.b.c.a
    public Context e() {
        if (this.f350b == null) {
            TypedValue typedValue = new TypedValue();
            this.f349a.getTheme().resolveAttribute(com.didjdk.adbhelper.R.attr.k, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f350b = new ContextThemeWrapper(this.f349a, i);
            } else {
                this.f350b = this.f349a;
            }
        }
        return this.f350b;
    }

    @Override // b.b.c.a
    public void g(Configuration configuration) {
        w(this.f349a.getResources().getBoolean(com.didjdk.adbhelper.R.bool.f2599a));
    }

    @Override // b.b.c.a
    public boolean i(int i, KeyEvent keyEvent) {
        b.b.h.i.g gVar;
        d dVar = this.i;
        if (dVar == null || (gVar = dVar.e) == null) {
            return false;
        }
        gVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return gVar.performShortcut(i, keyEvent, 0);
    }

    @Override // b.b.c.a
    public void l(boolean z2) {
        if (this.h) {
            return;
        }
        v(z2 ? 4 : 0, 4);
    }

    @Override // b.b.c.a
    public void m(boolean z2) {
        v(z2 ? 4 : 0, 4);
    }

    @Override // b.b.c.a
    public void n(boolean z2) {
        v(z2 ? 8 : 0, 8);
    }

    @Override // b.b.c.a
    public void o(boolean z2) {
        b.b.h.g gVar;
        this.u = z2;
        if (z2 || (gVar = this.t) == null) {
            return;
        }
        gVar.a();
    }

    @Override // b.b.c.a
    public void p(int i) {
        this.e.setTitle(this.f349a.getString(i));
    }

    @Override // b.b.c.a
    public void q(CharSequence charSequence) {
        this.e.setTitle(charSequence);
    }

    @Override // b.b.c.a
    public void r(CharSequence charSequence) {
        this.e.setWindowTitle(charSequence);
    }

    @Override // b.b.c.a
    public b.b.h.a s(a.InterfaceC0014a interfaceC0014a) {
        d dVar = this.i;
        if (dVar != null) {
            dVar.c();
        }
        this.f351c.setHideOnContentScrollEnabled(false);
        this.f.h();
        d dVar2 = new d(this.f.getContext(), interfaceC0014a);
        dVar2.e.z();
        try {
            if (!dVar2.f.c(dVar2, dVar2.e)) {
                return null;
            }
            this.i = dVar2;
            dVar2.i();
            this.f.f(dVar2);
            t(true);
            this.f.sendAccessibilityEvent(32);
            return dVar2;
        } finally {
            dVar2.e.y();
        }
    }

    public void t(boolean z2) {
        b.h.j.r s;
        b.h.j.r e;
        if (z2) {
            if (!this.r) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f351c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                x(false);
            }
        } else if (this.r) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f351c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            x(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
        if (!actionBarContainer.isLaidOut()) {
            if (z2) {
                this.e.k(4);
                this.f.setVisibility(0);
                return;
            } else {
                this.e.k(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            e = this.e.s(4, 100L);
            s = this.f.e(0, 200L);
        } else {
            s = this.e.s(0, 200L);
            e = this.f.e(8, 100L);
        }
        b.b.h.g gVar = new b.b.h.g();
        gVar.f397a.add(e);
        View view = e.f844a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = s.f844a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        gVar.f397a.add(s);
        gVar.b();
    }

    public final void u(View view) {
        d0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.didjdk.adbhelper.R.id.de);
        this.f351c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.didjdk.adbhelper.R.id.ap);
        if (findViewById instanceof d0) {
            wrapper = (d0) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                StringBuilder e = c.a.a.a.a.e("Can't make a decor toolbar out of ");
                e.append(findViewById != null ? findViewById.getClass().getSimpleName() : "null");
                throw new IllegalStateException(e.toString());
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.didjdk.adbhelper.R.id.ax);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.didjdk.adbhelper.R.id.ar);
        this.d = actionBarContainer;
        d0 d0Var = this.e;
        if (d0Var == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(w.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f349a = d0Var.q();
        boolean z2 = (this.e.j() & 4) != 0;
        if (z2) {
            this.h = true;
        }
        Context context = this.f349a;
        this.e.p((context.getApplicationInfo().targetSdkVersion < 14) || z2);
        w(context.getResources().getBoolean(com.didjdk.adbhelper.R.bool.f2599a));
        TypedArray obtainStyledAttributes = this.f349a.obtainStyledAttributes(null, b.b.b.f285a, com.didjdk.adbhelper.R.attr.f, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f351c;
            if (!actionBarOverlayLayout2.i) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            b.h.j.m.u(this.d, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public void v(int i, int i2) {
        int j = this.e.j();
        if ((i2 & 4) != 0) {
            this.h = true;
        }
        this.e.x((i & i2) | ((i2 ^ (-1)) & j));
    }

    public final void w(boolean z2) {
        this.n = z2;
        if (z2) {
            this.d.setTabContainer(null);
            this.e.n(null);
        } else {
            this.e.n(null);
            this.d.setTabContainer(null);
        }
        boolean z3 = this.e.r() == 2;
        this.e.w(!this.n && z3);
        this.f351c.setHasNonEmbeddedTabs(!this.n && z3);
    }

    public final void x(boolean z2) {
        View view;
        View view2;
        View view3;
        if (!(this.r || !this.q)) {
            if (this.s) {
                this.s = false;
                b.b.h.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                if (this.o != 0 || (!this.u && !z2)) {
                    this.w.a(null);
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                b.b.h.g gVar2 = new b.b.h.g();
                float f = -this.d.getHeight();
                if (z2) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r9[1];
                }
                b.h.j.r a2 = b.h.j.m.a(this.d);
                a2.g(f);
                a2.f(this.y);
                if (!gVar2.e) {
                    gVar2.f397a.add(a2);
                }
                if (this.p && (view = this.g) != null) {
                    b.h.j.r a3 = b.h.j.m.a(view);
                    a3.g(f);
                    if (!gVar2.e) {
                        gVar2.f397a.add(a3);
                    }
                }
                Interpolator interpolator = z;
                boolean z3 = gVar2.e;
                if (!z3) {
                    gVar2.f399c = interpolator;
                }
                if (!z3) {
                    gVar2.f398b = 250L;
                }
                b.h.j.s sVar = this.w;
                if (!z3) {
                    gVar2.d = sVar;
                }
                this.t = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.s) {
            return;
        }
        this.s = true;
        b.b.h.g gVar3 = this.t;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.d.setVisibility(0);
        if (this.o == 0 && (this.u || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r9[1];
            }
            this.d.setTranslationY(f2);
            b.b.h.g gVar4 = new b.b.h.g();
            b.h.j.r a4 = b.h.j.m.a(this.d);
            a4.g(0.0f);
            a4.f(this.y);
            if (!gVar4.e) {
                gVar4.f397a.add(a4);
            }
            if (this.p && (view3 = this.g) != null) {
                view3.setTranslationY(f2);
                b.h.j.r a5 = b.h.j.m.a(this.g);
                a5.g(0.0f);
                if (!gVar4.e) {
                    gVar4.f397a.add(a5);
                }
            }
            Interpolator interpolator2 = A;
            boolean z4 = gVar4.e;
            if (!z4) {
                gVar4.f399c = interpolator2;
            }
            if (!z4) {
                gVar4.f398b = 250L;
            }
            b.h.j.s sVar2 = this.x;
            if (!z4) {
                gVar4.d = sVar2;
            }
            this.t = gVar4;
            gVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.p && (view2 = this.g) != null) {
                view2.setTranslationY(0.0f);
            }
            this.x.a(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f351c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            if (Build.VERSION.SDK_INT >= 20) {
                actionBarOverlayLayout.requestApplyInsets();
            } else {
                actionBarOverlayLayout.requestFitSystemWindows();
            }
        }
    }
}

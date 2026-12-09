package b.b.i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar.d;
import b.b.h.i.g;
import b.b.h.i.m;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class z0 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public Toolbar f592a;

    /* renamed from: b, reason: collision with root package name */
    public int f593b;

    /* renamed from: c, reason: collision with root package name */
    public View f594c;
    public View d;
    public Drawable e;
    public Drawable f;
    public Drawable g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window.Callback l;
    public boolean m;
    public c n;
    public int o;
    public Drawable p;

    public class a extends b.h.j.t {

        /* renamed from: a, reason: collision with root package name */
        public boolean f595a = false;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f596b;

        public a(int i) {
            this.f596b = i;
        }

        @Override // b.h.j.s
        public void a(View view) {
            if (this.f595a) {
                return;
            }
            z0.this.f592a.setVisibility(this.f596b);
        }

        @Override // b.h.j.t, b.h.j.s
        public void b(View view) {
            z0.this.f592a.setVisibility(0);
        }

        @Override // b.h.j.t, b.h.j.s
        public void c(View view) {
            this.f595a = true;
        }
    }

    public z0(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.o = 0;
        this.f592a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        x0 q = x0.q(toolbar.getContext(), null, b.b.b.f285a, R.attr.f, 0);
        int i = 15;
        this.p = q.g(15);
        if (z) {
            CharSequence n = q.n(27);
            if (!TextUtils.isEmpty(n)) {
                setTitle(n);
            }
            CharSequence n2 = q.n(25);
            if (!TextUtils.isEmpty(n2)) {
                this.j = n2;
                if ((this.f593b & 8) != 0) {
                    this.f592a.setSubtitle(n2);
                }
            }
            Drawable g = q.g(20);
            if (g != null) {
                this.f = g;
                A();
            }
            Drawable g2 = q.g(17);
            if (g2 != null) {
                this.e = g2;
                A();
            }
            if (this.g == null && (drawable = this.p) != null) {
                this.g = drawable;
                z();
            }
            x(q.j(10, 0));
            int l = q.l(9, 0);
            if (l != 0) {
                View inflate = LayoutInflater.from(this.f592a.getContext()).inflate(l, (ViewGroup) this.f592a, false);
                View view = this.d;
                if (view != null && (this.f593b & 16) != 0) {
                    this.f592a.removeView(view);
                }
                this.d = inflate;
                if (inflate != null && (this.f593b & 16) != 0) {
                    this.f592a.addView(inflate);
                }
                x(this.f593b | 16);
            }
            int k = q.k(13, 0);
            if (k > 0) {
                ViewGroup.LayoutParams layoutParams = this.f592a.getLayoutParams();
                layoutParams.height = k;
                this.f592a.setLayoutParams(layoutParams);
            }
            int e = q.e(7, -1);
            int e2 = q.e(3, -1);
            if (e >= 0 || e2 >= 0) {
                Toolbar toolbar2 = this.f592a;
                int max = Math.max(e, 0);
                int max2 = Math.max(e2, 0);
                toolbar2.d();
                toolbar2.u.a(max, max2);
            }
            int l2 = q.l(28, 0);
            if (l2 != 0) {
                Toolbar toolbar3 = this.f592a;
                Context context = toolbar3.getContext();
                toolbar3.m = l2;
                TextView textView = toolbar3.f91c;
                if (textView != null) {
                    textView.setTextAppearance(context, l2);
                }
            }
            int l3 = q.l(26, 0);
            if (l3 != 0) {
                Toolbar toolbar4 = this.f592a;
                Context context2 = toolbar4.getContext();
                toolbar4.n = l3;
                TextView textView2 = toolbar4.d;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, l3);
                }
            }
            int l4 = q.l(22, 0);
            if (l4 != 0) {
                this.f592a.setPopupTheme(l4);
            }
        } else {
            if (this.f592a.getNavigationIcon() != null) {
                this.p = this.f592a.getNavigationIcon();
            } else {
                i = 11;
            }
            this.f593b = i;
        }
        q.f578b.recycle();
        if (R.string.f2634b != this.o) {
            this.o = R.string.f2634b;
            if (TextUtils.isEmpty(this.f592a.getNavigationContentDescription())) {
                int i2 = this.o;
                this.k = i2 != 0 ? q().getString(i2) : null;
                y();
            }
        }
        this.k = this.f592a.getNavigationContentDescription();
        this.f592a.setNavigationOnClickListener(new y0(this));
    }

    public final void A() {
        Drawable drawable;
        int i = this.f593b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.e;
        }
        this.f592a.setLogo(drawable);
    }

    @Override // b.b.i.d0
    public void a(Menu menu, m.a aVar) {
        b.b.h.i.i iVar;
        if (this.n == null) {
            c cVar = new c(this.f592a.getContext());
            this.n = cVar;
            cVar.j = R.id.b2;
        }
        c cVar2 = this.n;
        cVar2.f = aVar;
        Toolbar toolbar = this.f592a;
        b.b.h.i.g gVar = (b.b.h.i.g) menu;
        if (gVar == null && toolbar.f90b == null) {
            return;
        }
        toolbar.f();
        b.b.h.i.g gVar2 = toolbar.f90b.q;
        if (gVar2 == gVar) {
            return;
        }
        if (gVar2 != null) {
            gVar2.u(toolbar.K);
            gVar2.u(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = toolbar.new d();
        }
        cVar2.s = true;
        if (gVar != null) {
            gVar.b(cVar2, toolbar.k);
            gVar.b(toolbar.L, toolbar.k);
        } else {
            cVar2.g(toolbar.k, null);
            Toolbar.d dVar = toolbar.L;
            b.b.h.i.g gVar3 = dVar.f95b;
            if (gVar3 != null && (iVar = dVar.f96c) != null) {
                gVar3.d(iVar);
            }
            dVar.f95b = null;
            cVar2.n(true);
            toolbar.L.n(true);
        }
        toolbar.f90b.setPopupTheme(toolbar.l);
        toolbar.f90b.setPresenter(cVar2);
        toolbar.K = cVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // b.b.i.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b() {
        /*
            r4 = this;
            androidx.appcompat.widget.Toolbar r0 = r4.f592a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f90b
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L22
            b.b.i.c r0 = r0.u
            if (r0 == 0) goto L1e
            b.b.i.c$c r3 = r0.x
            if (r3 != 0) goto L19
            boolean r0 = r0.p()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            if (r0 == 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L22
            r1 = 1
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.i.z0.b():boolean");
    }

    @Override // b.b.i.d0
    public boolean c() {
        return this.f592a.o();
    }

    @Override // b.b.i.d0
    public void collapseActionView() {
        Toolbar.d dVar = this.f592a.L;
        b.b.h.i.i iVar = dVar == null ? null : dVar.f96c;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @Override // b.b.i.d0
    public boolean d() {
        ActionMenuView actionMenuView = this.f592a.f90b;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.u;
        return cVar != null && cVar.k();
    }

    @Override // b.b.i.d0
    public boolean e() {
        return this.f592a.u();
    }

    @Override // b.b.i.d0
    public void f() {
        this.m = true;
    }

    @Override // b.b.i.d0
    public boolean g() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f592a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f90b) != null && actionMenuView.t;
    }

    @Override // b.b.i.d0
    public CharSequence getTitle() {
        return this.f592a.getTitle();
    }

    @Override // b.b.i.d0
    public void h() {
        c cVar;
        ActionMenuView actionMenuView = this.f592a.f90b;
        if (actionMenuView == null || (cVar = actionMenuView.u) == null) {
            return;
        }
        cVar.b();
    }

    @Override // b.b.i.d0
    public void i(m.a aVar, g.a aVar2) {
        Toolbar toolbar = this.f592a;
        toolbar.M = aVar;
        toolbar.N = aVar2;
        ActionMenuView actionMenuView = toolbar.f90b;
        if (actionMenuView != null) {
            actionMenuView.v = aVar;
            actionMenuView.w = aVar2;
        }
    }

    @Override // b.b.i.d0
    public int j() {
        return this.f593b;
    }

    @Override // b.b.i.d0
    public void k(int i) {
        this.f592a.setVisibility(i);
    }

    @Override // b.b.i.d0
    public Menu l() {
        return this.f592a.getMenu();
    }

    @Override // b.b.i.d0
    public void m(int i) {
        this.f = i != 0 ? b.b.d.a.a.b(q(), i) : null;
        A();
    }

    @Override // b.b.i.d0
    public void n(q0 q0Var) {
        View view = this.f594c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f592a;
            if (parent == toolbar) {
                toolbar.removeView(this.f594c);
            }
        }
        this.f594c = null;
    }

    @Override // b.b.i.d0
    public ViewGroup o() {
        return this.f592a;
    }

    @Override // b.b.i.d0
    public void p(boolean z) {
    }

    @Override // b.b.i.d0
    public Context q() {
        return this.f592a.getContext();
    }

    @Override // b.b.i.d0
    public int r() {
        return 0;
    }

    @Override // b.b.i.d0
    public b.h.j.r s(int i, long j) {
        b.h.j.r a2 = b.h.j.m.a(this.f592a);
        a2.a(i == 0 ? 1.0f : 0.0f);
        a2.c(j);
        a aVar = new a(i);
        View view = a2.f844a.get();
        if (view != null) {
            a2.e(view, aVar);
        }
        return a2;
    }

    @Override // b.b.i.d0
    public void setIcon(int i) {
        this.e = i != 0 ? b.b.d.a.a.b(q(), i) : null;
        A();
    }

    @Override // b.b.i.d0
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        A();
    }

    @Override // b.b.i.d0
    public void setTitle(CharSequence charSequence) {
        this.h = true;
        this.i = charSequence;
        if ((this.f593b & 8) != 0) {
            this.f592a.setTitle(charSequence);
        }
    }

    @Override // b.b.i.d0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // b.b.i.d0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        this.i = charSequence;
        if ((this.f593b & 8) != 0) {
            this.f592a.setTitle(charSequence);
        }
    }

    @Override // b.b.i.d0
    public void t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // b.b.i.d0
    public boolean u() {
        Toolbar.d dVar = this.f592a.L;
        return (dVar == null || dVar.f96c == null) ? false : true;
    }

    @Override // b.b.i.d0
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // b.b.i.d0
    public void w(boolean z) {
        this.f592a.setCollapsible(z);
    }

    @Override // b.b.i.d0
    public void x(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.f593b ^ i;
        this.f593b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    y();
                }
                z();
            }
            if ((i2 & 3) != 0) {
                A();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f592a.setTitle(this.i);
                    toolbar = this.f592a;
                    charSequence = this.j;
                } else {
                    charSequence = null;
                    this.f592a.setTitle((CharSequence) null);
                    toolbar = this.f592a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i2 & 16) == 0 || (view = this.d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f592a.addView(view);
            } else {
                this.f592a.removeView(view);
            }
        }
    }

    public final void y() {
        if ((this.f593b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.f592a.setNavigationContentDescription(this.o);
            } else {
                this.f592a.setNavigationContentDescription(this.k);
            }
        }
    }

    public final void z() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f593b & 4) != 0) {
            toolbar = this.f592a;
            drawable = this.g;
            if (drawable == null) {
                drawable = this.p;
            }
        } else {
            toolbar = this.f592a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }
}

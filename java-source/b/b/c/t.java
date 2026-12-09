package b.b.c;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import b.b.c.a;
import b.b.h.i.g;
import b.b.h.i.m;
import b.b.i.d0;
import b.b.i.z0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class t extends b.b.c.a {

    /* renamed from: a, reason: collision with root package name */
    public d0 f332a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f333b;

    /* renamed from: c, reason: collision with root package name */
    public Window.Callback f334c;
    public boolean d;
    public boolean e;
    public ArrayList<a.b> f = new ArrayList<>();
    public final Runnable g = new a();
    public final Toolbar.f h;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVar = t.this;
            Menu t = tVar.t();
            b.b.h.i.g gVar = t instanceof b.b.h.i.g ? (b.b.h.i.g) t : null;
            if (gVar != null) {
                gVar.z();
            }
            try {
                t.clear();
                if (!tVar.f334c.onCreatePanelMenu(0, t) || !tVar.f334c.onPreparePanel(0, null, t)) {
                    t.clear();
                }
            } finally {
                if (gVar != null) {
                    gVar.y();
                }
            }
        }
    }

    public class b implements Toolbar.f {
        public b() {
        }
    }

    public final class c implements m.a {

        /* renamed from: b, reason: collision with root package name */
        public boolean f337b;

        public c() {
        }

        @Override // b.b.h.i.m.a
        public void a(b.b.h.i.g gVar, boolean z) {
            if (this.f337b) {
                return;
            }
            this.f337b = true;
            t.this.f332a.h();
            Window.Callback callback = t.this.f334c;
            if (callback != null) {
                callback.onPanelClosed(108, gVar);
            }
            this.f337b = false;
        }

        @Override // b.b.h.i.m.a
        public boolean b(b.b.h.i.g gVar) {
            Window.Callback callback = t.this.f334c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, gVar);
            return true;
        }
    }

    public final class d implements g.a {
        public d() {
        }

        @Override // b.b.h.i.g.a
        public boolean a(b.b.h.i.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // b.b.h.i.g.a
        public void b(b.b.h.i.g gVar) {
            t tVar = t.this;
            if (tVar.f334c != null) {
                if (tVar.f332a.c()) {
                    t.this.f334c.onPanelClosed(108, gVar);
                } else if (t.this.f334c.onPreparePanel(0, null, gVar)) {
                    t.this.f334c.onMenuOpened(108, gVar);
                }
            }
        }
    }

    public class e extends b.b.h.h {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // b.b.h.h, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(t.this.f332a.q()) : this.f403b.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = this.f403b.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                t tVar = t.this;
                if (!tVar.f333b) {
                    tVar.f332a.f();
                    t.this.f333b = true;
                }
            }
            return onPreparePanel;
        }
    }

    public t(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.h = bVar;
        this.f332a = new z0(toolbar, false);
        e eVar = new e(callback);
        this.f334c = eVar;
        this.f332a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(bVar);
        this.f332a.setWindowTitle(charSequence);
    }

    @Override // b.b.c.a
    public boolean a() {
        return this.f332a.d();
    }

    @Override // b.b.c.a
    public boolean b() {
        if (!this.f332a.u()) {
            return false;
        }
        this.f332a.collapseActionView();
        return true;
    }

    @Override // b.b.c.a
    public void c(boolean z) {
        if (z == this.e) {
            return;
        }
        this.e = z;
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            this.f.get(i).a(z);
        }
    }

    @Override // b.b.c.a
    public int d() {
        return this.f332a.j();
    }

    @Override // b.b.c.a
    public Context e() {
        return this.f332a.q();
    }

    @Override // b.b.c.a
    public boolean f() {
        this.f332a.o().removeCallbacks(this.g);
        ViewGroup o = this.f332a.o();
        Runnable runnable = this.g;
        WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
        o.postOnAnimation(runnable);
        return true;
    }

    @Override // b.b.c.a
    public void g(Configuration configuration) {
    }

    @Override // b.b.c.a
    public void h() {
        this.f332a.o().removeCallbacks(this.g);
    }

    @Override // b.b.c.a
    public boolean i(int i, KeyEvent keyEvent) {
        Menu t = t();
        if (t == null) {
            return false;
        }
        t.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return t.performShortcut(i, keyEvent, 0);
    }

    @Override // b.b.c.a
    public boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            this.f332a.e();
        }
        return true;
    }

    @Override // b.b.c.a
    public boolean k() {
        return this.f332a.e();
    }

    @Override // b.b.c.a
    public void l(boolean z) {
    }

    @Override // b.b.c.a
    public void m(boolean z) {
        this.f332a.x(((z ? 4 : 0) & 4) | (this.f332a.j() & (-5)));
    }

    @Override // b.b.c.a
    public void n(boolean z) {
        this.f332a.x(((z ? 8 : 0) & 8) | (this.f332a.j() & (-9)));
    }

    @Override // b.b.c.a
    public void o(boolean z) {
    }

    @Override // b.b.c.a
    public void p(int i) {
        d0 d0Var = this.f332a;
        d0Var.setTitle(i != 0 ? d0Var.q().getText(i) : null);
    }

    @Override // b.b.c.a
    public void q(CharSequence charSequence) {
        this.f332a.setTitle(charSequence);
    }

    @Override // b.b.c.a
    public void r(CharSequence charSequence) {
        this.f332a.setWindowTitle(charSequence);
    }

    public final Menu t() {
        if (!this.d) {
            this.f332a.i(new c(), new d());
            this.d = true;
        }
        return this.f332a.l();
    }
}

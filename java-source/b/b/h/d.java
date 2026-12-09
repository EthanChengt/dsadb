package b.b.h;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import b.b.h.a;
import b.b.h.i.g;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class d extends a implements g.a {
    public Context d;
    public ActionBarContextView e;
    public a.InterfaceC0014a f;
    public WeakReference<View> g;
    public boolean h;
    public b.b.h.i.g i;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0014a interfaceC0014a, boolean z) {
        this.d = context;
        this.e = actionBarContextView;
        this.f = interfaceC0014a;
        b.b.h.i.g gVar = new b.b.h.i.g(actionBarContextView.getContext());
        gVar.l = 1;
        this.i = gVar;
        gVar.e = this;
    }

    @Override // b.b.h.i.g.a
    public boolean a(b.b.h.i.g gVar, MenuItem menuItem) {
        return this.f.b(this, menuItem);
    }

    @Override // b.b.h.i.g.a
    public void b(b.b.h.i.g gVar) {
        i();
        b.b.i.c cVar = this.e.e;
        if (cVar != null) {
            cVar.q();
        }
    }

    @Override // b.b.h.a
    public void c() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.sendAccessibilityEvent(32);
        this.f.d(this);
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
        return this.i;
    }

    @Override // b.b.h.a
    public MenuInflater f() {
        return new f(this.e.getContext());
    }

    @Override // b.b.h.a
    public CharSequence g() {
        return this.e.getSubtitle();
    }

    @Override // b.b.h.a
    public CharSequence h() {
        return this.e.getTitle();
    }

    @Override // b.b.h.a
    public void i() {
        this.f.a(this, this.i);
    }

    @Override // b.b.h.a
    public boolean j() {
        return this.e.s;
    }

    @Override // b.b.h.a
    public void k(View view) {
        this.e.setCustomView(view);
        this.g = view != null ? new WeakReference<>(view) : null;
    }

    @Override // b.b.h.a
    public void l(int i) {
        this.e.setSubtitle(this.d.getString(i));
    }

    @Override // b.b.h.a
    public void m(CharSequence charSequence) {
        this.e.setSubtitle(charSequence);
    }

    @Override // b.b.h.a
    public void n(int i) {
        this.e.setTitle(this.d.getString(i));
    }

    @Override // b.b.h.a
    public void o(CharSequence charSequence) {
        this.e.setTitle(charSequence);
    }

    @Override // b.b.h.a
    public void p(boolean z) {
        this.f380c = z;
        this.e.setTitleOptional(z);
    }
}

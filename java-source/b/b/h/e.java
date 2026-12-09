package b.b.h;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import b.b.h.a;
import b.b.h.i.j;
import b.b.h.i.o;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f384a;

    /* renamed from: b, reason: collision with root package name */
    public final b.b.h.a f385b;

    public static class a implements a.InterfaceC0014a {

        /* renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f386a;

        /* renamed from: b, reason: collision with root package name */
        public final Context f387b;

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f388c = new ArrayList<>();
        public final b.e.h<Menu, Menu> d = new b.e.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f387b = context;
            this.f386a = callback;
        }

        @Override // b.b.h.a.InterfaceC0014a
        public boolean a(b.b.h.a aVar, Menu menu) {
            return this.f386a.onPrepareActionMode(e(aVar), f(menu));
        }

        @Override // b.b.h.a.InterfaceC0014a
        public boolean b(b.b.h.a aVar, MenuItem menuItem) {
            return this.f386a.onActionItemClicked(e(aVar), new j(this.f387b, (b.h.e.a.b) menuItem));
        }

        @Override // b.b.h.a.InterfaceC0014a
        public boolean c(b.b.h.a aVar, Menu menu) {
            return this.f386a.onCreateActionMode(e(aVar), f(menu));
        }

        @Override // b.b.h.a.InterfaceC0014a
        public void d(b.b.h.a aVar) {
            this.f386a.onDestroyActionMode(e(aVar));
        }

        public ActionMode e(b.b.h.a aVar) {
            int size = this.f388c.size();
            for (int i = 0; i < size; i++) {
                e eVar = this.f388c.get(i);
                if (eVar != null && eVar.f385b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f387b, aVar);
            this.f388c.add(eVar2);
            return eVar2;
        }

        public final Menu f(Menu menu) {
            Menu orDefault = this.d.getOrDefault(menu, null);
            if (orDefault != null) {
                return orDefault;
            }
            o oVar = new o(this.f387b, (b.h.e.a.a) menu);
            this.d.put(menu, oVar);
            return oVar;
        }
    }

    public e(Context context, b.b.h.a aVar) {
        this.f384a = context;
        this.f385b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f385b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f385b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f384a, (b.h.e.a.a) this.f385b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f385b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f385b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f385b.f379b;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f385b.h();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f385b.f380c;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f385b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f385b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f385b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f385b.l(i);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f385b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f385b.f379b = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f385b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f385b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f385b.p(z);
    }
}

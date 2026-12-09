package b.b.h.i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f409a;

    /* renamed from: b, reason: collision with root package name */
    public Map<b.h.e.a.b, MenuItem> f410b;

    /* renamed from: c, reason: collision with root package name */
    public Map<b.h.e.a.c, SubMenu> f411c;

    public c(Context context) {
        this.f409a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof b.h.e.a.b)) {
            return menuItem;
        }
        b.h.e.a.b bVar = (b.h.e.a.b) menuItem;
        if (this.f410b == null) {
            this.f410b = new b.e.a();
        }
        MenuItem menuItem2 = this.f410b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f409a, bVar);
        this.f410b.put(bVar, jVar);
        return jVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof b.h.e.a.c)) {
            return subMenu;
        }
        b.h.e.a.c cVar = (b.h.e.a.c) subMenu;
        if (this.f411c == null) {
            this.f411c = new b.e.a();
        }
        SubMenu subMenu2 = this.f411c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f409a, cVar);
        this.f411c.put(cVar, sVar);
        return sVar;
    }
}

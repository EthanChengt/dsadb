package c.d.a.a.r;

import android.content.Context;
import android.view.SubMenu;

/* loaded from: classes.dex */
public class g extends b.b.h.i.g {
    public g(Context context) {
        super(context);
    }

    @Override // b.b.h.i.g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        b.b.h.i.i iVar = (b.b.h.i.i) a(i, i2, i3, charSequence);
        i iVar2 = new i(this.f427a, this, iVar);
        iVar.o = iVar2;
        iVar2.setHeaderTitle(iVar.e);
        return iVar2;
    }
}

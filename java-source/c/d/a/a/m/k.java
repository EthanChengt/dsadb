package c.d.a.a.m;

import android.view.View;
import c.d.a.a.m.g;

/* loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f2324b;

    public k(g gVar) {
        this.f2324b = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar = this.f2324b;
        g.e eVar = g.e.DAY;
        g.e eVar2 = gVar.a0;
        g.e eVar3 = g.e.YEAR;
        if (eVar2 == eVar3) {
            gVar.J0(eVar);
        } else if (eVar2 == eVar) {
            gVar.J0(eVar3);
        }
    }
}

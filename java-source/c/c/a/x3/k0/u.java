package c.c.a.x3.k0;

import android.view.View;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class u implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f2069b;

    public u(t tVar) {
        this.f2069b = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        t tVar = this.f2069b;
        if (tVar.A0 < 1) {
            b.s.m.H(tVar.h(), this.f2069b.y(R.string.ec));
            return;
        }
        int i = 0;
        while (!tVar.X.get(i).r) {
            i++;
        }
        v vVar = tVar.X.get(i);
        c.c.a.a4.g gVar = new c.c.a.a4.g(tVar.h());
        gVar.b(tVar.h().getString(R.string.bj));
        gVar.b(tVar.h().getString(R.string.fw));
        gVar.b(tVar.h().getString(R.string.bl));
        gVar.e(new s(tVar, vVar, gVar));
        gVar.g();
    }
}

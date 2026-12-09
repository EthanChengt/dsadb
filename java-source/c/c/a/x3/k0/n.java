package c.c.a.x3.k0;

import android.content.Intent;
import android.view.View;
import c.c.a.a4.c;
import c.c.a.r3;
import c.c.a.x3.k0.q;
import com.didjdk.adbhelper.FilePickerActivity;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q.b f2047b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f2048c;

    public n(q qVar, q.b bVar) {
        this.f2048c = qVar;
        this.f2047b = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int e = this.f2047b.e();
        final t tVar = t.this;
        final v vVar = tVar.X.get(e);
        if (tVar.w0) {
            tVar.K0(vVar);
            tVar.a0.f210a.c(e, 1, null);
            return;
        }
        int i = vVar.f2071b;
        if (i == 0 || i == 1) {
            tVar.d0 = tVar.X.get(e).l;
            tVar.N0();
        } else {
            if (i != 2) {
                return;
            }
            final c.c.a.a4.g gVar = new c.c.a.a4.g(tVar.h());
            gVar.f(vVar.i);
            gVar.b(tVar.y(R.string.ej));
            gVar.b(tVar.y(R.string.bs));
            gVar.b(tVar.y(R.string.bm));
            gVar.e(new c.a() { // from class: c.c.a.x3.k0.b
                @Override // c.c.a.a4.c.a
                public final void a(int i2) {
                    t tVar2 = t.this;
                    v vVar2 = vVar;
                    c.c.a.a4.g gVar2 = gVar;
                    if (i2 == 0) {
                        r3 r3Var = tVar2.l0;
                        StringBuilder sb = new StringBuilder();
                        sb.append(tVar2.W);
                        sb.append("pull ");
                        sb.append(vVar2.l);
                        sb.append(" ");
                        sb.append(tVar2.G0);
                        sb.append(v.a(vVar2.i));
                        sb.append(";echo $?");
                        c.a.a.a.a.g(sb, tVar2.i0, r3Var);
                        tVar2.H0 = vVar2;
                        c.c.a.a4.k kVar = new c.c.a.a4.k(tVar2.h());
                        tVar2.I0 = kVar;
                        String string = tVar2.h().getString(R.string.cc);
                        kVar.f1805b.setVisibility(0);
                        kVar.f1805b.setText(string);
                        tVar2.I0.f1804a.show();
                    } else if (i2 == 1) {
                        vVar2.r = true;
                        Intent intent = new Intent(tVar2.h(), (Class<?>) FilePickerActivity.class);
                        intent.putExtra("picker_mode", 1);
                        tVar2.F0(intent, 2);
                    } else if (i2 == 2) {
                        b.s.m.E(tVar2, vVar2);
                    }
                    gVar2.f1793b.dismiss();
                }
            });
            gVar.g();
        }
    }
}

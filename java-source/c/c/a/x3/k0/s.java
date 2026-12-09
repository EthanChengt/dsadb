package c.c.a.x3.k0;

import android.view.View;
import android.widget.Button;
import c.c.a.a4.c;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public final class s implements c.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f2056a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f2057b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.g f2058c;

    public s(t tVar, v vVar, c.c.a.a4.g gVar) {
        this.f2056a = tVar;
        this.f2057b = vVar;
        this.f2058c = gVar;
    }

    @Override // c.c.a.a4.c.a
    public void a(int i) {
        b.m.b.e h;
        b.m.b.e h2;
        int i2;
        if (i == 0) {
            final c.c.a.a4.h hVar = new c.c.a.a4.h(this.f2056a.h());
            hVar.e(this.f2056a.h().getString(R.string.h_));
            hVar.b(this.f2056a.h().getString(R.string.aq));
            hVar.c(this.f2056a.h().getString(R.string.eg));
            Button button = hVar.e;
            final t tVar = this.f2056a;
            button.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.k0.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t tVar2 = t.this;
                    c.c.a.a4.h hVar2 = hVar;
                    if (tVar2.A0 <= 5 || b.s.m.J(tVar2.h())) {
                        StringBuilder sb = new StringBuilder();
                        tVar2.B0 = 0;
                        for (v vVar : tVar2.X) {
                            if (vVar.r) {
                                tVar2.B0++;
                                sb.append("rm -rf ");
                                sb.append(vVar.l);
                                sb.append(";echo $?");
                                sb.append(tVar2.g0);
                                sb.append(";");
                            }
                        }
                        tVar2.m0.c(sb.toString() + "echo $?" + tVar2.h0);
                        b.s.m.G(tVar2, tVar2.y(R.string.bk) + tVar2.B0 + tVar2.y(R.string.cu));
                        tVar2.O0(false);
                    } else {
                        b.s.m.H(tVar2.h(), "未解锁高级功能最多选择5项");
                    }
                    hVar2.f1795a.dismiss();
                }
            });
            hVar.f1795a.show();
        } else if (i == 1) {
            t tVar2 = this.f2056a;
            if (tVar2.A0 > 1) {
                h = tVar2.h();
                h2 = this.f2056a.h();
                i2 = R.string.eh;
                b.s.m.H(h, h2.getString(i2));
            } else {
                b.s.m.F(tVar2, 2, this.f2057b.i);
            }
        } else if (i == 2) {
            t tVar3 = this.f2056a;
            if (tVar3.A0 > 1) {
                h = tVar3.h();
                h2 = this.f2056a.h();
                i2 = R.string.ei;
                b.s.m.H(h, h2.getString(i2));
            } else {
                b.s.m.E(tVar3, this.f2057b);
            }
        }
        this.f2058c.f1793b.dismiss();
    }
}

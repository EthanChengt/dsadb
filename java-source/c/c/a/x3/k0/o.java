package c.c.a.x3.k0;

import android.view.View;
import c.c.a.x3.k0.q;

/* loaded from: classes.dex */
public class o implements View.OnLongClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q.b f2049b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f2050c;

    public o(q qVar, q.b bVar) {
        this.f2050c = qVar;
        this.f2049b = bVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        int e = this.f2049b.e();
        t tVar = t.this;
        tVar.K0(tVar.X.get(e));
        tVar.O0(true);
        return true;
    }
}

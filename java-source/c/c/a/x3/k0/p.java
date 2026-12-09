package c.c.a.x3.k0;

import android.view.View;
import c.c.a.x3.k0.q;

/* loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q.b f2051b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f2052c;

    public p(q qVar, q.b bVar) {
        this.f2052c = qVar;
        this.f2051b = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int e = this.f2051b.e();
        t tVar = t.this;
        tVar.K0(tVar.X.get(e));
    }
}

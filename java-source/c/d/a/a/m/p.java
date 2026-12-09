package c.d.a.a.m;

import android.view.View;

/* loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f2332b;

    public p(o oVar) {
        this.f2332b = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f2332b.w0.toggle();
        o oVar = this.f2332b;
        oVar.N0(oVar.w0);
        this.f2332b.L0();
    }
}

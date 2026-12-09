package c.c.a.x3.i0;

import android.view.View;
import c.c.a.r3;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class t implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f2014b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.h f2015c;
    public final /* synthetic */ q d;

    public t(q qVar, u uVar, c.c.a.a4.h hVar) {
        this.d = qVar;
        this.f2014b = uVar;
        this.f2015c = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        r3 r3Var = this.d.j0;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.W);
        sb.append("shell pm clear ");
        sb.append(this.f2014b.f2018c);
        sb.append(" 2>&1;echo $?");
        c.a.a.a.a.g(sb, this.d.m0, r3Var);
        q qVar = this.d;
        qVar.M0(qVar.y(R.string.fi));
        this.f2015c.f1795a.dismiss();
    }
}

package c.c.a.x3.i0;

import android.view.View;
import c.c.a.r3;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class r implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f2010b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f2011c;

    public r(q qVar, u uVar) {
        this.f2011c = qVar;
        this.f2010b = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        r3 r3Var = this.f2011c.j0;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2011c.W);
        sb.append("shell pm ");
        sb.append(this.f2010b.f ? "disable-user " : "enable ");
        sb.append(this.f2010b.f2018c);
        sb.append(" 2>&1;echo $?");
        c.a.a.a.a.g(sb, this.f2010b.f ? this.f2011c.n0 : this.f2011c.o0, r3Var);
        this.f2011c.e0.f1795a.dismiss();
        q qVar = this.f2011c;
        qVar.M0(qVar.y(R.string.fi));
    }
}

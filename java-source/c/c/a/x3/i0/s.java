package c.c.a.x3.i0;

import android.view.View;
import c.c.a.r3;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class s implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.h f2012b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f2013c;
    public final /* synthetic */ q d;

    public s(q qVar, c.c.a.a4.h hVar, u uVar) {
        this.d = qVar;
        this.f2012b = hVar;
        this.f2013c = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        try {
            i = Integer.parseInt(this.d.G0().y);
        } catch (Exception unused) {
            i = 21;
        }
        r3 r3Var = this.d.j0;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.W);
        sb.append("shell pm uninstall ");
        sb.append(this.f2012b.d.isChecked() ? "-k " : "");
        sb.append(i >= 21 ? "--user 0 " : "");
        sb.append(this.f2013c.f2018c);
        sb.append(" 2>&1;echo $?");
        c.a.a.a.a.g(sb, this.d.q0, r3Var);
        q qVar = this.d;
        qVar.M0(qVar.y(R.string.fi));
        this.f2012b.f1795a.dismiss();
    }
}

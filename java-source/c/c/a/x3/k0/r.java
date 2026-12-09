package c.c.a.x3.k0;

import android.content.Intent;
import c.c.a.a4.c;
import c.c.a.r3;
import com.didjdk.adbhelper.FilePickerActivity;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public final class r implements c.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f2054a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.g f2055b;

    public r(t tVar, c.c.a.a4.g gVar) {
        this.f2054a = tVar;
        this.f2055b = gVar;
    }

    @Override // c.c.a.a4.c.a
    public void a(int i) {
        if (i == 0 || i == 1) {
            b.s.m.F(this.f2054a, i, null);
        } else if (i == 2) {
            Intent intent = new Intent(this.f2054a.h(), (Class<?>) FilePickerActivity.class);
            intent.putExtra("picker_mode", 0);
            this.f2054a.F0(intent, 2);
        } else if (i == 3) {
            t tVar = this.f2054a;
            StringBuilder sb = new StringBuilder();
            for (String str : tVar.D0) {
                if (tVar.E0 == 0) {
                    sb.append("cp -r ");
                    sb.append(str);
                    sb.append(" ");
                    sb.append(tVar.d0);
                    sb.append(";echo $?");
                    sb.append(tVar.g0);
                    sb.append(";");
                }
                if (tVar.E0 == 1) {
                    sb.append("mv -f ");
                    sb.append(str);
                    sb.append(" ");
                    sb.append(tVar.d0);
                    sb.append(";echo $?");
                    sb.append(tVar.g0);
                    sb.append(";");
                }
            }
            r3 r3Var = tVar.m0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(sb.toString());
            sb2.append("echo $?");
            c.a.a.a.a.g(sb2, tVar.h0, r3Var);
            tVar.B0 = tVar.D0.size();
            b.s.m.G(tVar, tVar.y(R.string.f2) + tVar.B0 + tVar.y(R.string.cu));
            tVar.D0.clear();
        }
        this.f2055b.f1793b.dismiss();
    }
}

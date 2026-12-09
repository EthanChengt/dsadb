package c.c.a;

import com.didjdk.adbhelper.ConnectActivity;

/* loaded from: classes.dex */
public class b3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1811b;

    public b3(ConnectActivity connectActivity) {
        this.f1811b = connectActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        r3 r3Var = this.f1811b.I;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1811b.w);
        sb.append(this.f1811b.s);
        c.a.a.a.a.g(sb, ConnectActivity.W, r3Var);
    }
}

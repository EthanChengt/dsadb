package c.c.a;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.didjdk.adbhelper.ConnectActivity;
import java.io.File;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1865a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 26 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        final ConnectActivity connectActivity = this.f1865a;
        connectActivity.D.append((String) message.obj);
        String sb = connectActivity.D.toString();
        String str = ConnectActivity.X;
        if (sb.contains(str)) {
            String sb2 = connectActivity.D.toString();
            try {
                String trim = sb2.substring(sb2.indexOf("/"), sb2.indexOf(str)).trim();
                if (Build.VERSION.SDK_INT < 21) {
                    connectActivity.J.d();
                    b.s.m.s(trim);
                } else {
                    connectActivity.J.c("echo FC93BD774657D41804E2D8846AA60476A2FFB0F9 ; echo " + ConnectActivity.Y);
                }
            } catch (Exception unused) {
            }
            StringBuilder sb3 = connectActivity.D;
            sb3.delete(0, sb3.length());
        }
        if (connectActivity.D.toString().contains(ConnectActivity.Y)) {
            connectActivity.J.d();
            new File(connectActivity.getFilesDir().getAbsolutePath(), connectActivity.t.a("tS6WiOk=")).delete();
            b.s.m.k(new File(connectActivity.getFilesDir().getAbsolutePath(), "oat"));
            if (!connectActivity.D.toString().contains(connectActivity.t.a("4Ta2ysRMkuyqJQ=="))) {
                connectActivity.runOnUiThread(new Runnable() { // from class: c.c.a.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectActivity connectActivity2 = ConnectActivity.this;
                        Objects.requireNonNull(connectActivity2);
                        try {
                            connectActivity2.getClass().getMethod(connectActivity2.t.a("sGmZkfFi"), new Class[0]).invoke(connectActivity2, new Object[0]);
                        } catch (Exception unused2) {
                        }
                    }
                });
            }
            connectActivity.D.delete(0, connectActivity.C.length());
        }
        return false;
    }
}

package c.c.a;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.didjdk.adbhelper.ConnectActivity;
import com.didjdk.adbhelper.R;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1897b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final ConnectActivity connectActivity = this.f1897b;
        String replace = connectActivity.z.getText().toString().replace("：", ":");
        connectActivity.G = replace;
        if (replace.isEmpty()) {
            b.s.m.H(connectActivity, connectActivity.getString(R.string.fc));
        } else if (b.s.m.J(connectActivity) || connectActivity.E.size() < 2) {
            if (connectActivity.G.split(":").length > 2 || !connectActivity.G.matches(".*[a-z]+.*")) {
                connectActivity.F = connectActivity.G.contains(":") ? connectActivity.G : c.a.a.a.a.q(new StringBuilder(), connectActivity.G, ":5555");
                r3 r3Var = connectActivity.I;
                StringBuilder sb = new StringBuilder();
                sb.append(connectActivity.w);
                sb.append("connect ");
                sb.append(connectActivity.G);
                sb.append(" 2>&1;echo ");
                c.a.a.a.a.g(sb, ConnectActivity.U, r3Var);
                connectActivity.x.sendEmptyMessage(0);
            } else {
                new Thread(new Runnable() { // from class: c.c.a.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectActivity connectActivity2 = ConnectActivity.this;
                        String[] split = connectActivity2.G.split(":");
                        StringBuilder sb2 = new StringBuilder();
                        String str = split[0];
                        try {
                            String hostAddress = InetAddress.getAllByName(str)[0].getHostAddress();
                            if (hostAddress.contains(":")) {
                                str = "[" + hostAddress + "]";
                            } else {
                                str = hostAddress;
                            }
                        } catch (UnknownHostException e) {
                            e.printStackTrace();
                        }
                        sb2.append(str);
                        sb2.append(":");
                        sb2.append(split.length > 1 ? split[1] : "5555");
                        connectActivity2.F = sb2.toString();
                        r3 r3Var2 = connectActivity2.I;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(connectActivity2.w);
                        sb3.append("connect ");
                        sb3.append(connectActivity2.F);
                        sb3.append(" 2>&1;echo ");
                        c.a.a.a.a.g(sb3, ConnectActivity.U, r3Var2);
                        connectActivity2.x.sendEmptyMessage(0);
                    }
                }).start();
            }
        }
        InputMethodManager inputMethodManager = (InputMethodManager) connectActivity.getSystemService("input_method");
        if (inputMethodManager == null || !inputMethodManager.isActive() || connectActivity.getCurrentFocus() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(connectActivity.getCurrentFocus().getWindowToken(), 2);
    }
}

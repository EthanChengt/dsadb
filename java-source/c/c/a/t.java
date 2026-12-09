package c.c.a;

import android.os.Handler;
import android.os.Message;
import com.didjdk.adbhelper.ConnectActivity;
import com.didjdk.adbhelper.ConnectActivity.c;
import com.didjdk.adbhelper.R;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class t implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1930a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        StringBuilder e;
        String str;
        r3 r3Var;
        StringBuilder sb;
        String sb2;
        r3 r3Var2;
        String q;
        final ConnectActivity connectActivity = this.f1930a;
        connectActivity.C.append((String) message.obj);
        if (connectActivity.y == 4) {
            if (connectActivity.C.toString().contains(connectActivity.t.a("hXWUm+d5o7qZcEQx2O2EHfSVIQ=="))) {
                b.s.m.H(connectActivity, connectActivity.getString(R.string.ey));
                connectActivity.I.c(connectActivity.w + connectActivity.s + ConnectActivity.W);
                connectActivity.z();
                StringBuilder sb3 = connectActivity.C;
                sb3.delete(0, sb3.length());
            }
            if (connectActivity.C.toString().contains(connectActivity.t.a("kGGelOdu")) || connectActivity.C.toString().contains(connectActivity.t.a("n26Bme5jtPycc1o8"))) {
                b.s.m.H(connectActivity, connectActivity.getString(R.string.ew));
                connectActivity.z();
                StringBuilder sb4 = connectActivity.C;
                sb4.delete(0, sb4.length());
            }
        }
        String sb5 = connectActivity.C.toString();
        String str2 = ConnectActivity.V;
        if (sb5.contains(str2)) {
            if (connectActivity.C.toString().contains(connectActivity.t.a("s3KFl/Aw"))) {
                int i = connectActivity.v;
                if (i < 5047) {
                    connectActivity.v = i + 1;
                    StringBuilder e2 = c.a.a.a.a.e("adb -P ");
                    e2.append(connectActivity.v);
                    e2.append(" ");
                    connectActivity.w = e2.toString();
                    connectActivity.I.c(connectActivity.w + "kill-server 2>&1;" + connectActivity.w + "start-server 2>&1;echo " + str2);
                }
                StringBuilder sb6 = connectActivity.C;
                sb6.delete(0, sb6.length());
            }
            if (connectActivity.C.toString().contains(connectActivity.t.a("smGSle1k8K+YfVo8nfnFBxmzfTu80w2Tq23Z"))) {
                connectActivity.K = true;
                connectActivity.L.setText(R.string.fs);
                new Handler().postDelayed(new b3(connectActivity), 1000L);
                StringBuilder sb7 = connectActivity.C;
                sb7.delete(0, sb7.length());
            }
        }
        if (connectActivity.C.toString().contains(ConnectActivity.W)) {
            String[] split = connectActivity.C.toString().split("\n");
            connectActivity.E.clear();
            for (String str3 : split) {
                if (str3.matches(".*\\s+.*\\stransport_id:.*")) {
                    c.c.a.w3.a aVar = new c.c.a.w3.a(str3);
                    if (aVar.f1957a.equals(connectActivity.F)) {
                        connectActivity.H = aVar;
                        if (!aVar.f1958b.equals("device") || (connectActivity.E.size() >= 2 && !b.s.m.J(connectActivity))) {
                            if (aVar.f1958b.equals("unauthorized")) {
                                r3Var2 = connectActivity.I;
                                q = connectActivity.w + connectActivity.s + ConnectActivity.W;
                            } else {
                                r3Var2 = connectActivity.I;
                                StringBuilder sb8 = new StringBuilder();
                                sb8.append(connectActivity.w);
                                sb8.append("-t ");
                                q = c.a.a.a.a.q(sb8, aVar.d, " reconnect");
                            }
                            r3Var2.c(q);
                        } else {
                            if (!aVar.f1957a.equals(connectActivity.r)) {
                                String str4 = connectActivity.G;
                                Iterator<String> it = connectActivity.O.iterator();
                                while (it.hasNext()) {
                                    if (it.next().equals(str4)) {
                                        it.remove();
                                    }
                                }
                                connectActivity.O.add(0, str4);
                                connectActivity.O.size();
                                ConnectActivity.c cVar = connectActivity.new c(connectActivity, R.layout.bq, connectActivity.O);
                                connectActivity.N = cVar;
                                connectActivity.z.setAdapter(cVar);
                            }
                            connectActivity.E.add(aVar);
                            connectActivity.x.sendEmptyMessage(1);
                        }
                    } else if (aVar.f1958b.equals("device") && (b.s.m.J(connectActivity) || connectActivity.E.size() < 2)) {
                        connectActivity.E.add(aVar);
                    }
                }
            }
            if (connectActivity.E.size() == 0) {
                connectActivity.H = null;
                connectActivity.L.setText(R.string.ea);
            } else {
                connectActivity.L.setText(connectActivity.getString(R.string.b7) + connectActivity.E.size() + connectActivity.getString(R.string.i3));
            }
            connectActivity.M.notifyDataSetChanged();
            StringBuilder sb9 = connectActivity.C;
            sb9.delete(0, sb9.length());
        }
        String sb10 = connectActivity.C.toString();
        String str5 = ConnectActivity.U;
        if (sb10.contains(str5)) {
            String sb11 = connectActivity.C.toString();
            String str6 = "";
            sb11.replace("\n", "").replace(str5, "").replace(connectActivity.r, "device");
            if (sb11.contains("no host in") || sb11.contains("failed to resolve host")) {
                e = c.a.a.a.a.e("无法连接到");
                e.append(connectActivity.F);
                e.append("主机");
            } else if (sb11.contains("failed to connect")) {
                if (sb11.contains("Connection timed out")) {
                    str6 = "：连接超时";
                } else if (sb11.contains("Connection refused")) {
                    str6 = "：连接被拒绝";
                } else if (sb11.contains("No route to host")) {
                    str6 = "：找不到主机";
                }
                e = new StringBuilder();
                e.append(connectActivity.F);
                e.append("连接失败");
                e.append(str6);
            } else if (sb11.contains("Connection refused")) {
                str = "拒绝连接";
                b.s.m.H(connectActivity, str);
                connectActivity.x.sendEmptyMessage(2);
                StringBuilder sb12 = connectActivity.C;
                sb12.delete(0, sb12.length());
            } else {
                if (sb11.contains("already connected to")) {
                    c.c.a.w3.a aVar2 = connectActivity.H;
                    if (aVar2 == null || !sb11.contains(aVar2.f1957a) || connectActivity.H.f1958b.equals("device")) {
                        StringBuilder e3 = c.a.a.a.a.e("已经连接到");
                        e3.append(connectActivity.F);
                        b.s.m.H(connectActivity, e3.toString());
                        r3 r3Var3 = connectActivity.I;
                        StringBuilder sb13 = new StringBuilder();
                        sb13.append(connectActivity.w);
                        sb13.append(connectActivity.s);
                        c.a.a.a.a.g(sb13, ConnectActivity.W, r3Var3);
                        connectActivity.x.sendEmptyMessage(3);
                    } else {
                        r3Var = connectActivity.I;
                        sb2 = connectActivity.w + "-t " + connectActivity.H.d + connectActivity.t.a("9nKSm+1kvrmPaBMtm/WKVA==") + str5;
                        r3Var.c(sb2);
                        StringBuilder sb122 = connectActivity.C;
                        sb122.delete(0, sb122.length());
                    }
                }
                if (sb11.contains("reconnecting")) {
                    c.c.a.w3.a aVar3 = connectActivity.H;
                    if (aVar3 == null) {
                        r3 r3Var4 = connectActivity.I;
                        StringBuilder sb14 = new StringBuilder();
                        sb14.append(connectActivity.w);
                        sb14.append(connectActivity.s);
                        c.a.a.a.a.g(sb14, ConnectActivity.W, r3Var4);
                    } else if (sb11.contains(aVar3.f1957a)) {
                        r3Var = connectActivity.I;
                        sb = new StringBuilder();
                        sb.append(connectActivity.w);
                        sb.append("connect ");
                        sb.append(connectActivity.H.f1957a);
                        sb.append(connectActivity.t.a("7WWUkO0q"));
                        sb.append(str5);
                        sb2 = sb.toString();
                        r3Var.c(sb2);
                        StringBuilder sb1222 = connectActivity.C;
                        sb1222.delete(0, sb1222.length());
                    }
                }
                if (sb11.replace("\n", "").matches("connected.+")) {
                    r3Var = connectActivity.I;
                    sb = new StringBuilder();
                    sb.append(connectActivity.w);
                    sb.append(connectActivity.s);
                    str5 = ConnectActivity.W;
                    sb.append(str5);
                    sb2 = sb.toString();
                    r3Var.c(sb2);
                    StringBuilder sb12222 = connectActivity.C;
                    sb12222.delete(0, sb12222.length());
                } else {
                    if (sb11.contains("failed to authenticate")) {
                        new Thread(new c3(connectActivity)).start();
                        new Thread(new Runnable() { // from class: c.c.a.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                ConnectActivity connectActivity2 = ConnectActivity.this;
                                while (connectActivity2.y == 0) {
                                    r3 r3Var5 = connectActivity2.I;
                                    StringBuilder sb15 = new StringBuilder();
                                    sb15.append(connectActivity2.w);
                                    sb15.append(connectActivity2.s);
                                    c.a.a.a.a.g(sb15, ConnectActivity.W, r3Var5);
                                    try {
                                        Thread.sleep(2000L);
                                    } catch (InterruptedException e4) {
                                        e4.printStackTrace();
                                    }
                                }
                            }
                        }).start();
                    }
                    StringBuilder sb122222 = connectActivity.C;
                    sb122222.delete(0, sb122222.length());
                }
            }
            str = e.toString();
            b.s.m.H(connectActivity, str);
            connectActivity.x.sendEmptyMessage(2);
            StringBuilder sb1222222 = connectActivity.C;
            sb1222222.delete(0, sb1222222.length());
        }
        return false;
    }
}

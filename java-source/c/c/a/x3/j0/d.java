package c.c.a.x3.j0;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import b.s.j;
import c.c.a.r3;
import c.c.a.x3.g0;
import com.didjdk.adbhelper.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class d extends g0 {
    public StringBuilder n0;
    public SwipeRefreshLayout w0;
    public e x0;
    public r3 y0;
    public final String X = c.a.a.a.a.j();
    public final String Y = c.a.a.a.a.j();
    public final String Z = c.a.a.a.a.j();
    public final String a0 = c.a.a.a.a.j();
    public final String b0 = c.a.a.a.a.j();
    public final String c0 = c.a.a.a.a.j();
    public final String d0 = c.a.a.a.a.j();
    public final String e0 = c.a.a.a.a.j();
    public final String f0 = c.a.a.a.a.j();
    public final String g0 = c.a.a.a.a.j();
    public final String h0 = c.a.a.a.a.j();
    public final String i0 = c.a.a.a.a.j();
    public final String j0 = c.a.a.a.a.j();
    public final String k0 = c.a.a.a.a.j();
    public final String l0 = c.a.a.a.a.j();
    public final String m0 = c.a.a.a.a.j();
    public Map<String, String> o0 = new HashMap();
    public Map<String, String> p0 = new HashMap();
    public Map<String, String> q0 = new HashMap();
    public Map<String, String> r0 = new HashMap();
    public Map<String, String> s0 = new HashMap();
    public Map<String, String> t0 = new HashMap();
    public Map<String, String> u0 = new HashMap();
    public Map<String, String> v0 = new HashMap();

    @Override // c.c.a.x3.g0
    public void H0() {
        super.H0();
        SwipeRefreshLayout swipeRefreshLayout = this.w0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
        this.n0 = new StringBuilder();
        r3 r3Var = new r3(h());
        this.y0 = r3Var;
        r3Var.j = new Handler(new Handler.Callback() { // from class: c.c.a.x3.j0.a
            /* JADX WARN: Can't wrap try/catch for region: R(18:3|(2:4|(30:6|(2:9|7)|10|11|(2:112|113)|13|(2:108|109)|15|(2:104|105)|17|(4:92|93|(3:95|(2:97|98)(1:100)|99)|101)|19|(2:88|89)|21|(4:76|77|(3:79|(2:81|82)(1:84)|83)|85)|23|(2:72|73)|25|(4:60|61|(3:63|(2:65|66)(1:68)|67)|69)|27|(2:56|57)|29|(2:52|53)|31|(2:48|49)|33|(2:44|45)|35|(1:43)(4:37|(1:39)|40|41)|42)(1:116))|117|(1:119)|120|(13:148|149|123|124|125|126|127|128|(1:130)(2:137|(1:139)(2:140|(1:142)(1:143)))|131|132|133|134)|122|123|124|125|126|127|128|(0)(0)|131|132|133|134) */
            /* JADX WARN: Code restructure failed: missing block: B:145:0x0523, code lost:
            
                r5 = "未知";
             */
            /* JADX WARN: Code restructure failed: missing block: B:147:0x03d9, code lost:
            
                r5 = null;
             */
            /* JADX WARN: Removed duplicated region for block: B:130:0x04fb  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x04fe A[Catch: Exception -> 0x0523, TryCatch #12 {Exception -> 0x0523, blocks: (B:128:0x04ed, B:137:0x04fe, B:140:0x050f), top: B:127:0x04ed }] */
            @Override // android.os.Handler.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean handleMessage(android.os.Message r15) {
                /*
                    Method dump skipped, instructions count: 1527
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.j0.a.handleMessage(android.os.Message):boolean");
            }
        });
        StringBuilder e = c.a.a.a.a.e("echo ");
        e.append(this.X);
        e.append(this.b0);
        e.append(";getprop;echo ");
        e.append(this.X);
        e.append(this.k0);
        e.append(";dumpsys display | grep DisplayInfo;echo ");
        e.append(this.X);
        e.append(this.d0);
        e.append(";cat /proc/cpuinfo;echo ");
        e.append(this.X);
        e.append(this.c0);
        e.append(";cat /proc/meminfo;echo ");
        e.append(this.X);
        e.append(this.g0);
        e.append(";df;echo ");
        e.append(this.X);
        e.append(this.h0);
        e.append(";df /system;echo ");
        e.append(this.X);
        e.append(this.i0);
        e.append(";df /data;echo ");
        e.append(this.X);
        e.append(this.j0);
        e.append(";df $EXTERNAL_STORAGE;echo ");
        e.append(this.X);
        e.append(this.f0);
        e.append(";dumpsys mount;echo ");
        e.append(this.X);
        e.append(this.e0);
        e.append(";dumpsys diskstats;echo ");
        e.append(this.X);
        e.append(this.l0);
        e.append(";dumpsys connectivity | grep NetworkAgentInfo;echo ");
        e.append(this.X);
        e.append(this.m0);
        e.append(";dumpsys battery;echo ");
        e.append(this.Y);
        String sb = e.toString();
        if (j.a(h()).getBoolean("no_device_info", false)) {
            StringBuilder e2 = c.a.a.a.a.e("echo ");
            e2.append(this.X);
            sb = c.a.a.a.a.q(e2, this.b0, ";getprop;");
        }
        StringBuilder e3 = c.a.a.a.a.e("echo ");
        e3.append(this.X);
        e3.append(";");
        e3.append(this.W);
        e3.append("shell ls /data/local/tmp 2>&1;echo ");
        e3.append(this.a0);
        String sb2 = e3.toString();
        r3 r3Var2 = this.y0;
        StringBuilder sb3 = new StringBuilder();
        c.a.a.a.a.h(sb3, this.W, "shell '", sb, "';");
        c.a.a.a.a.g(sb3, sb2, r3Var2);
    }

    public final void J0(String[] strArr) {
        for (String str : strArr) {
            if (str.contains("ni{[type:")) {
                String str2 = str.split("ni\\{\\[type:", 2)[1].split(",", 2)[0];
                String trim = str.split("Link\\s*Addresses:")[1].split("]")[0].replace("[", "").replaceAll("/.+?,", "\n").replaceAll("/.+", "").trim();
                if (str2.contains("MOBILE")) {
                    this.u0.put("mobile ip", trim);
                }
                if (str2.contains("WIFI")) {
                    String replace = str.split("extra:")[1].split(",")[0].replace("\"", "");
                    this.u0.put("wifi ip", trim);
                    this.u0.put("wifi ssid", replace);
                }
            }
        }
    }

    public final void K0(String[] strArr) {
        for (String str : strArr) {
            if (str.matches("Processor\\s*:.+")) {
                this.r0.put(str.split("\\s*:\\s*")[0], str.split("\\s*:\\s*")[1]);
            }
            if (str.matches("processor\\s*:.+")) {
                this.r0.put(str.split("\\s*:\\s*")[0], str.split("\\s*:\\s*")[1]);
            }
            if (str.contains("Hardware")) {
                this.r0.put(str.split("\\s+: ")[0], str.split("\\s+: ")[1]);
            }
        }
    }

    public final void L0(String[] strArr) {
        if (strArr[0].equals(this.g0)) {
            for (String str : strArr) {
                if (str.matches(".+\\s+?.+")) {
                    this.t0.put(str.split("\\s+")[r4.length - 1], str);
                }
            }
        }
        if (strArr[0].equals(this.h0) && strArr.length > 2) {
            this.t0.put("/system", strArr[2]);
        }
        if (strArr[0].equals(this.i0) && strArr.length > 2) {
            this.t0.put("/data", strArr[2]);
        }
        if (!strArr[0].equals(this.j0) || strArr.length <= 2) {
            return;
        }
        this.t0.put("external", strArr[2]);
    }

    public final void M0(String[] strArr) {
        for (String str : strArr) {
            if (str.contains("{") && str.contains(",")) {
                String[] split = str.substring(str.indexOf("{") + 1, str.length() - 1).split(",\\s*");
                int i = 2;
                if (str.contains("mBaseDisplayInfo")) {
                    int length = split.length;
                    int i2 = 0;
                    while (i2 < length) {
                        String str2 = split[i2];
                        if (str2.contains("real ")) {
                            this.p0.put("Physical size", str2.split(" ", i)[1]);
                        }
                        if (str2.contains("density ")) {
                            this.p0.put("Base density", str2.split(" ")[1]);
                            this.p0.put("ppi", str2.split("\\(")[1].split("\\)")[0]);
                        }
                        i2++;
                        i = 2;
                    }
                }
                if (str.contains("mOverrideDisplayInfo")) {
                    for (String str3 : split) {
                        if (str3.contains("real ")) {
                            this.p0.put("Override size", str3.split(" ", 2)[1]);
                        }
                        if (str3.contains("density ")) {
                            this.p0.put("Override density", str3.split(" ")[1]);
                        }
                    }
                }
            }
        }
    }

    public final void N0(String[] strArr) {
        for (String str : strArr) {
            if (str.matches("\\[.+]: \\[.+]")) {
                this.o0.put(str.split("]: \\[")[0].substring(1).trim(), str.split("]: \\[")[1].replace("]", "").trim());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O(Menu menu, MenuInflater menuInflater) {
    }

    public final void O0(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].contains("VolumeInfo") && strArr[i + 1].contains("type=EMULATED")) {
                this.t0.put("emulated", strArr[i + 3].trim().split("\\s+")[0].replace("path=", ""));
            }
            if (strArr[i].contains("VolumeInfo") && strArr[i + 1].contains("type=PUBLIC")) {
                this.t0.put("removable", strArr[i + 3].trim().split("\\s+")[0].replace("path=", ""));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        w0(true);
        View inflate = layoutInflater.inflate(R.layout.b9, viewGroup, false);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) inflate.findViewById(R.id.lt);
        this.w0 = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.h() { // from class: c.c.a.x3.j0.b
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.h
            public final void a() {
                d.this.w0.setRefreshing(false);
            }
        });
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.lp);
        recyclerView.setLayoutManager(new LinearLayoutManager(h()));
        e eVar = new e(this);
        this.x0 = eVar;
        recyclerView.setAdapter(eVar);
        G0().H.f1888a.set(0, this);
        H0();
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void c0(Menu menu) {
    }
}

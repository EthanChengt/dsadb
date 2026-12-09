package c.c.a.x3.i0;

import android.os.Handler;
import android.os.Message;
import c.c.a.r3;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class p {
    public String g;
    public String h;
    public q i;
    public final String j;
    public r3 k;
    public r3 l;
    public StringBuilder m;
    public StringBuilder n;
    public int p;
    public int q;

    /* renamed from: a, reason: collision with root package name */
    public final String f2004a = c.a.a.a.a.j();

    /* renamed from: b, reason: collision with root package name */
    public final String f2005b = c.a.a.a.a.j();

    /* renamed from: c, reason: collision with root package name */
    public final String f2006c = c.a.a.a.a.j();
    public final String d = c.a.a.a.a.j();
    public final String e = c.a.a.a.a.j();
    public final String f = c.a.a.a.a.j();
    public boolean o = false;
    public Map<String, String> r = new HashMap();
    public boolean s = false;

    public p(q qVar) {
        this.i = qVar;
        this.j = qVar.W;
        StringBuilder e = c.a.a.a.a.e("shell CLASSPATH=");
        e.append(qVar.G0().t);
        e.append("/adbhelper_server.apk app_process ./ com.didjdk.adbhelper.Server ");
        e.append(qVar.G0().t);
        this.g = e.toString();
        this.h = qVar.h().getFilesDir().getAbsolutePath() + "/icons/" + qVar.G0().w;
        File file = new File(this.h);
        if (!file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdir();
        }
        this.m = new StringBuilder();
        r3 r3Var = new r3(this.i.h());
        this.k = r3Var;
        r3Var.j = new Handler(new Handler.Callback() { // from class: c.c.a.x3.i0.e
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                p pVar = p.this;
                pVar.m.append((String) message.obj);
                if (pVar.m.toString().contains(pVar.f2005b)) {
                    for (String str : pVar.m.toString().split("\n")) {
                        if (str.contains(pVar.f2005b)) {
                            Objects.requireNonNull(pVar.i.Y.get(pVar.p));
                            pVar.i.b0.d(pVar.p);
                            int i = pVar.q;
                            if (i == 0 || pVar.p != i) {
                                pVar.i.f0.setProgress(pVar.p);
                            } else {
                                pVar.d();
                            }
                            pVar.p++;
                        }
                    }
                    StringBuilder sb = pVar.m;
                    sb.delete(0, sb.length());
                }
                return false;
            }
        });
        this.n = new StringBuilder();
        r3 r3Var2 = new r3(this.i.h());
        this.l = r3Var2;
        r3Var2.h = true;
        r3Var2.j = new Handler(new Handler.Callback() { // from class: c.c.a.x3.i0.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                p pVar = p.this;
                pVar.n.append((String) message.obj);
                if (pVar.n.toString().contains("====loading") && pVar.n.toString().contains("packages====")) {
                    pVar.s = false;
                    pVar.o = true;
                    int parseInt = Integer.parseInt(pVar.n.toString().split("====loading ")[1].split("\\s")[0]);
                    pVar.i.g0.setVisibility(8);
                    pVar.i.f0.setVisibility(0);
                    pVar.i.f0.setMax(parseInt);
                    pVar.i.f0.setProgress(0);
                    StringBuilder sb = pVar.n;
                    sb.delete(0, sb.length());
                }
                if (!pVar.o || message.what != 1) {
                    if (pVar.n.toString().contains(pVar.f2004a)) {
                        pVar.c(pVar.l);
                    }
                    pVar.b(pVar.n);
                    return false;
                }
                for (String str : pVar.n.toString().split("\n")) {
                    try {
                        pVar.e(new JSONObject(str));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
                if (pVar.n.toString().contains(pVar.f2004a)) {
                    pVar.o = false;
                    int size = pVar.i.Y.size() - 1;
                    pVar.q = size;
                    if (pVar.p >= size) {
                        pVar.d();
                    }
                }
                StringBuilder sb2 = pVar.n;
                sb2.delete(0, sb2.length());
                pVar.b(pVar.n);
                return false;
            }
        });
        new Thread(new Runnable() { // from class: c.c.a.x3.i0.d
            @Override // java.lang.Runnable
            public final void run() {
                p pVar = p.this;
                while (!pVar.i.G0().r) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
                pVar.l.c(pVar.j + pVar.g + ";echo " + pVar.f2004a);
            }
        }).start();
    }

    public final void a(String[] strArr, boolean z, boolean z2) {
        for (int i = 0; i < strArr.length - 1; i++) {
            if (strArr[i].trim().matches("package:.+=.+")) {
                String str = strArr[i];
                u uVar = new u();
                uVar.e = false;
                String substring = str.substring(str.lastIndexOf("=") + 1);
                uVar.f2018c = substring;
                uVar.d = substring;
                uVar.f2016a = str.substring(8, str.lastIndexOf("="));
                uVar.f = z;
                uVar.g = z2;
                this.i.Y.add(uVar);
                if (!this.s) {
                    this.i.X.add(uVar);
                }
            }
        }
    }

    public void b(StringBuilder sb) {
        if (sb.toString().contains(this.f2006c)) {
            a(sb.toString().split("\n"), true, true);
            sb.delete(0, sb.length());
        }
        if (sb.toString().contains(this.d)) {
            a(sb.toString().split("\n"), true, false);
            sb.delete(0, sb.length());
        }
        if (sb.toString().contains(this.e)) {
            a(sb.toString().split("\n"), false, true);
            sb.delete(0, sb.length());
        }
        if (sb.toString().contains(this.f)) {
            a(sb.toString().split("\n"), false, false);
            sb.delete(0, sb.length());
            this.i.g0.setVisibility(8);
            d();
        }
    }

    public native void c(r3 r3Var);

    public final void d() {
        this.s = true;
        this.i.f0.setVisibility(4);
        Iterator<u> it = this.i.Y.iterator();
        while (it.hasNext()) {
            u next = it.next();
            this.r.put(next.f2018c, next.g + " " + next.d);
        }
        this.i.J0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(org.json.JSONObject r4) {
        /*
            r3 = this;
            java.lang.String r0 = "package"
            boolean r0 = r4.has(r0)
            if (r0 == 0) goto L97
            c.c.a.x3.i0.u r0 = new c.c.a.x3.i0.u
            r0.<init>(r4)
            boolean r4 = r0.e
            if (r4 == 0) goto L74
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = r3.h
            r4.append(r1)
            java.lang.String r1 = "/"
            r4.append(r1)
            java.lang.String r1 = r0.f2018c
            java.lang.String r2 = ".png"
            java.lang.String r4 = c.a.a.a.a.q(r4, r1, r2)
            r0.o = r4
            java.io.File r4 = new java.io.File
            java.lang.String r1 = r0.o
            r4.<init>(r1)
            r0.p = r4
            boolean r4 = r4.exists()
            if (r4 != 0) goto L6c
            c.c.a.r3 r4 = r3.k
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.j
            r1.append(r2)
            java.lang.String r2 = "pull "
            r1.append(r2)
            c.c.a.x3.i0.q r2 = r3.i
            com.didjdk.adbhelper.MainActivity r2 = r2.G0()
            java.lang.String r2 = r2.t
            r1.append(r2)
            java.lang.String r2 = "/icons/"
            r1.append(r2)
            java.lang.String r2 = r0.f2018c
            r1.append(r2)
            java.lang.String r2 = ".png "
            r1.append(r2)
            java.lang.String r2 = r3.h
            r1.append(r2)
            java.lang.String r2 = ";echo "
            goto L7d
        L6c:
            c.c.a.r3 r4 = r3.k
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto L7b
        L74:
            c.c.a.r3 r4 = r3.k
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
        L7b:
            java.lang.String r2 = "echo "
        L7d:
            r1.append(r2)
            java.lang.String r2 = r3.f2005b
            c.a.a.a.a.g(r1, r2, r4)
            c.c.a.x3.i0.q r4 = r3.i
            java.util.ArrayList<c.c.a.x3.i0.u> r4 = r4.Y
            r4.add(r0)
            boolean r4 = r3.s
            if (r4 != 0) goto L97
            c.c.a.x3.i0.q r4 = r3.i
            java.util.ArrayList<c.c.a.x3.i0.u> r4 = r4.X
            r4.add(r0)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.p.e(org.json.JSONObject):void");
    }
}

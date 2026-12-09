package c.c.a.x3.l0;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import c.c.a.r3;
import c.c.a.x3.g0;
import c.c.a.x3.i0.q;
import com.didjdk.adbhelper.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes.dex */
public class l extends g0 {
    public static final /* synthetic */ int n0 = 0;
    public String X = c.a.a.a.a.j();
    public String Y = c.a.a.a.a.j();
    public ArrayList<k> Z = new ArrayList<>();
    public ArrayList<k> a0 = new ArrayList<>();
    public r3 b0;
    public StringBuilder c0;
    public j d0;
    public SwipeRefreshLayout e0;
    public q f0;
    public String g0;
    public String h0;
    public String i0;
    public int j0;
    public int k0;
    public int l0;
    public k m0;

    @Override // c.c.a.x3.g0
    public void H0() {
        super.H0();
        this.e0.setRefreshing(true);
        q qVar = (q) G0().H.a(4);
        this.f0 = qVar;
        if (qVar.x0 == null) {
            qVar.H0();
        }
        this.c0 = new StringBuilder();
        r3 r3Var = new r3(h());
        this.b0 = r3Var;
        r3Var.j = new Handler(new Handler.Callback() { // from class: c.c.a.x3.l0.d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                final l lVar = l.this;
                lVar.c0.append((String) message.obj);
                if (lVar.c0.toString().contains(lVar.X)) {
                    lVar.Z.clear();
                    lVar.a0.clear();
                    for (String str : lVar.c0.toString().split("\nTotal\\s")) {
                        String[] split = str.split("\n");
                        if (str.contains("PSS by process")) {
                            for (String str2 : split) {
                                if (str2.trim().matches(".+:.+\\(.+\\)")) {
                                    lVar.Z.add(new k(str2.trim()));
                                }
                            }
                        }
                        if (str.contains("Free RAM")) {
                            if (split[0].trim().matches("RAM:.+")) {
                                int parseInt = Integer.parseInt(split[0].split("\\s+")[1].replaceAll("\\D", ""));
                                lVar.j0 = parseInt;
                                lVar.g0 = k.a(parseInt);
                            }
                            for (String str3 : split) {
                                if (str3.trim().contains("Free RAM")) {
                                    int parseInt2 = Integer.parseInt(str3.trim().split("\\s+")[2].replaceAll("\\D", ""));
                                    lVar.k0 = parseInt2;
                                    lVar.h0 = k.a(parseInt2);
                                }
                            }
                            int i = lVar.j0 - lVar.k0;
                            lVar.l0 = i;
                            lVar.i0 = k.a(i);
                        }
                    }
                    StringBuilder sb = lVar.c0;
                    sb.delete(0, sb.length());
                    new Thread(new Runnable() { // from class: c.c.a.x3.l0.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            final l lVar2 = l.this;
                            while (!lVar2.f0.x0.s) {
                                try {
                                    Thread.sleep(100L);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                            }
                            lVar2.h().runOnUiThread(new Runnable() { // from class: c.c.a.x3.l0.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i2;
                                    l lVar3 = l.this;
                                    Iterator<k> it = lVar3.Z.iterator();
                                    while (it.hasNext()) {
                                        k next = it.next();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(lVar3.f0.x0.h);
                                        sb2.append("/");
                                        next.f2087a = c.a.a.a.a.q(sb2, next.f2089c, ".png");
                                        next.g = new File(next.f2087a).exists();
                                        String str4 = lVar3.f0.x0.r.get(next.f2089c);
                                        if (str4 != null) {
                                            try {
                                                next.n = Boolean.parseBoolean(str4.split(" ", 2)[0]);
                                                next.d = str4.split(" ", 2)[1];
                                                next.m = true;
                                            } catch (Exception unused) {
                                            }
                                        } else {
                                            next.d = next.f2089c;
                                        }
                                    }
                                    Collections.sort(lVar3.Z, new Comparator() { // from class: c.c.a.x3.l0.e
                                        @Override // java.util.Comparator
                                        public final int compare(Object obj, Object obj2) {
                                            int i3 = l.n0;
                                            return ((k) obj).f2089c.compareToIgnoreCase(((k) obj2).f2089c);
                                        }
                                    });
                                    int i3 = 0;
                                    while (i3 < lVar3.Z.size() - 1) {
                                        k kVar = lVar3.Z.get(i3);
                                        if (lVar3.Z.get(i3 + 1).f2089c.equals(kVar.f2089c)) {
                                            lVar3.Z.get(i3).l = true;
                                            k kVar2 = new k(kVar);
                                            kVar2.f2088b = kVar.f2089c;
                                            kVar2.j = i3;
                                            int i4 = 1;
                                            while (true) {
                                                i2 = i3 + i4;
                                                if (!lVar3.Z.get(i2).f2089c.equals(kVar.f2089c)) {
                                                    break;
                                                }
                                                lVar3.Z.get(i2).l = true;
                                                kVar2.i++;
                                                kVar2.h += lVar3.Z.get(i2).h;
                                                if (i2 >= lVar3.Z.size() - 1) {
                                                    break;
                                                } else {
                                                    i4++;
                                                }
                                            }
                                            kVar2.e = k.a(kVar2.h);
                                            lVar3.Z.add(i3, kVar2);
                                        } else {
                                            i2 = i3;
                                        }
                                        k kVar3 = lVar3.Z.get(i3);
                                        if (kVar3.m) {
                                            lVar3.a0.add(kVar3);
                                        }
                                        i3 = i2 + 1;
                                    }
                                    Collections.sort(lVar3.a0, new Comparator() { // from class: c.c.a.x3.l0.g
                                        @Override // java.util.Comparator
                                        public final int compare(Object obj, Object obj2) {
                                            int i5 = l.n0;
                                            return ((k) obj2).h - ((k) obj).h;
                                        }
                                    });
                                    lVar3.a0.add(0, new k());
                                    lVar3.d0.f210a.b();
                                    lVar3.e0.setRefreshing(false);
                                }
                            });
                        }
                    }).start();
                }
                if (lVar.c0.toString().contains(lVar.Y)) {
                    if (c.a.a.a.a.i(c.a.a.a.a.e("0"), lVar.Y, lVar.c0.toString())) {
                        lVar.a0.remove(lVar.m0);
                    } else {
                        String c2 = c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), lVar.Y, lVar.c0.toString(), "");
                        c.c.a.a4.h hVar = new c.c.a.a4.h(lVar.h());
                        hVar.e(lVar.y(R.string.c1));
                        hVar.a(c2);
                        hVar.c(lVar.y(R.string.eg));
                        hVar.f1795a.show();
                    }
                    lVar.e0.setEnabled(true);
                    lVar.d0.f210a.b();
                }
                return false;
            }
        });
        r3 r3Var2 = this.b0;
        StringBuilder sb = new StringBuilder();
        sb.append(this.W);
        sb.append("shell dumpsys meminfo;echo ");
        c.a.a.a.a.g(sb, this.X, r3Var2);
    }

    @Override // androidx.fragment.app.Fragment
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.bb, viewGroup, false);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) inflate.findViewById(R.id.nn);
        this.e0 = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.h() { // from class: c.c.a.x3.l0.i
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.h
            public final void a() {
                l lVar = l.this;
                r3 r3Var = lVar.b0;
                StringBuilder sb = new StringBuilder();
                sb.append(lVar.W);
                sb.append("shell dumpsys meminfo;echo ");
                c.a.a.a.a.g(sb, lVar.X, r3Var);
            }
        });
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.ll);
        recyclerView.setLayoutManager(new LinearLayoutManager(h()));
        j jVar = new j(this, this.a0);
        this.d0 = jVar;
        recyclerView.setAdapter(jVar);
        G0().H.f1888a.set(5, this);
        if (G0().z == 5) {
            H0();
        }
        return inflate;
    }
}

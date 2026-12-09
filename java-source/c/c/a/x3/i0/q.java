package c.c.a.x3.i0;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c.c.a.a4.c;
import c.c.a.r3;
import c.c.a.x3.g0;
import c.c.a.x3.i0.o;
import com.didjdk.adbhelper.AppPickerActivity;
import com.didjdk.adbhelper.FilePickerActivity;
import com.didjdk.adbhelper.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class q extends g0 {
    public static final /* synthetic */ int y0 = 0;
    public View Z;
    public RecyclerView a0;
    public o b0;
    public FloatingActionButton c0;
    public c.c.a.a4.j d0;
    public c.c.a.a4.h e0;
    public ProgressBar f0;
    public ProgressBar g0;
    public int h0;
    public r3 j0;
    public StringBuilder k0;
    public u l0;
    public Menu w0;
    public p x0;
    public ArrayList<u> X = new ArrayList<>();
    public ArrayList<u> Y = new ArrayList<>();
    public final boolean[] i0 = {true, true, true, true};
    public final String m0 = c.a.a.a.a.j();
    public final String n0 = c.a.a.a.a.j();
    public final String o0 = c.a.a.a.a.j();
    public final String p0 = c.a.a.a.a.j();
    public final String q0 = c.a.a.a.a.j();
    public final String r0 = c.a.a.a.a.j();
    public final String s0 = c.a.a.a.a.j();
    public final String t0 = c.a.a.a.a.j();
    public final String u0 = c.a.a.a.a.j();
    public final String[] v0 = new String[2];

    public class a implements o.a {
        public a() {
        }
    }

    public class b implements MenuItem.OnActionExpandListener {
        public b() {
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            Menu menu = q.this.w0;
            if (menu != null) {
                menu.findItem(R.id.il).setVisible(true);
                q.this.w0.findItem(R.id.ik).setVisible(true);
            }
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return true;
        }
    }

    public class c implements SearchView.m {
        public c() {
        }
    }

    @Override // c.c.a.x3.g0
    public void H0() {
        super.H0();
        if (this.x0 == null) {
            this.x0 = new p(this);
        }
        this.k0 = new StringBuilder();
        r3 r3Var = new r3(h());
        this.j0 = r3Var;
        r3Var.j = new Handler(new Handler.Callback() { // from class: c.c.a.x3.i0.h
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                final q qVar = q.this;
                qVar.k0.append((String) message.obj);
                if (qVar.k0.toString().contains(qVar.m0)) {
                    c.c.a.a4.j jVar = qVar.d0;
                    if (jVar != null) {
                        jVar.f1801a.dismiss();
                    }
                    if (c.a.a.a.a.i(c.a.a.a.a.e("0"), qVar.m0, qVar.k0.toString())) {
                        b.s.m.H(qVar.h(), qVar.y(R.string.ep));
                    } else {
                        qVar.L0(qVar.y(R.string.c1), c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), qVar.m0, qVar.k0.toString(), ""), null);
                    }
                    StringBuilder sb = qVar.k0;
                    sb.delete(0, sb.length());
                }
                if (qVar.k0.toString().contains(qVar.p0)) {
                    c.c.a.a4.j jVar2 = qVar.d0;
                    if (jVar2 != null) {
                        jVar2.f1801a.dismiss();
                    }
                    if (qVar.k0.toString().contains("Success")) {
                        b.s.m.H(qVar.h(), qVar.y(R.string.cp));
                    } else {
                        qVar.L0(qVar.y(R.string.c1), c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), qVar.p0, qVar.k0.toString(), ""), null);
                    }
                    StringBuilder sb2 = qVar.k0;
                    sb2.delete(0, sb2.length());
                }
                if (qVar.k0.toString().contains(qVar.q0)) {
                    c.c.a.a4.j jVar3 = qVar.d0;
                    if (jVar3 != null) {
                        jVar3.f1801a.dismiss();
                    }
                    if (qVar.k0.toString().contains("Success")) {
                        qVar.X.remove(qVar.l0);
                        qVar.Y.remove(qVar.l0);
                        qVar.b0.f210a.b();
                        b.s.m.H(qVar.h(), qVar.y(R.string.ho));
                    } else {
                        qVar.L0(qVar.y(R.string.c1), c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), qVar.q0, qVar.k0.toString(), ""), null);
                    }
                    StringBuilder sb3 = qVar.k0;
                    sb3.delete(0, sb3.length());
                }
                if (qVar.k0.toString().contains(qVar.n0)) {
                    c.c.a.a4.j jVar4 = qVar.d0;
                    if (jVar4 != null) {
                        jVar4.f1801a.dismiss();
                    }
                    if (c.a.a.a.a.i(c.a.a.a.a.e("0"), qVar.n0, qVar.k0.toString())) {
                        qVar.l0.f = false;
                        qVar.J0(false);
                        b.s.m.H(qVar.h(), qVar.y(R.string.a9));
                    } else {
                        qVar.L0(qVar.y(R.string.c1), c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), qVar.n0, qVar.k0.toString(), ""), null);
                    }
                    StringBuilder sb4 = qVar.k0;
                    sb4.delete(0, sb4.length());
                }
                if (qVar.k0.toString().contains(qVar.o0)) {
                    c.c.a.a4.j jVar5 = qVar.d0;
                    if (jVar5 != null) {
                        jVar5.f1801a.dismiss();
                    }
                    if (c.a.a.a.a.i(c.a.a.a.a.e("0"), qVar.o0, qVar.k0.toString())) {
                        qVar.l0.f = true;
                        qVar.J0(false);
                        b.s.m.H(qVar.h(), qVar.y(R.string.a_));
                    } else {
                        qVar.L0(qVar.y(R.string.c1), c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), qVar.o0, qVar.k0.toString(), ""), null);
                    }
                    StringBuilder sb5 = qVar.k0;
                    sb5.delete(0, sb5.length());
                }
                if (qVar.k0.toString().contains(qVar.u0)) {
                    c.c.a.a4.j jVar6 = qVar.d0;
                    if (jVar6 != null) {
                        jVar6.f1801a.dismiss();
                    }
                    if (c.a.a.a.a.i(c.a.a.a.a.e("0"), qVar.u0, qVar.k0.toString())) {
                        b.s.m.H(qVar.h(), "安装完成");
                    } else {
                        qVar.L0(qVar.y(R.string.c1), c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), qVar.u0, qVar.k0.toString(), ""), null);
                    }
                    StringBuilder sb6 = qVar.k0;
                    sb6.delete(0, sb6.length());
                }
                if (qVar.k0.toString().contains(qVar.r0)) {
                    c.c.a.a4.j jVar7 = qVar.d0;
                    if (jVar7 != null) {
                        jVar7.f1801a.dismiss();
                    }
                    if (c.a.a.a.a.i(c.a.a.a.a.e("0"), qVar.r0, qVar.k0.toString())) {
                        b.s.m.H(qVar.h(), qVar.y(R.string.bv));
                    } else {
                        qVar.L0(qVar.y(R.string.c1), c.a.a.a.a.c(c.a.a.a.a.e("\\d*"), qVar.r0, qVar.k0.toString(), ""), null);
                    }
                    StringBuilder sb7 = qVar.k0;
                    sb7.delete(0, sb7.length());
                }
                if (qVar.k0.toString().contains(qVar.s0)) {
                    c.c.a.a4.j jVar8 = qVar.d0;
                    if (jVar8 != null) {
                        jVar8.f1801a.dismiss();
                    }
                    final c.c.a.a4.g gVar = new c.c.a.a4.g(qVar.h());
                    gVar.f1794c.setVisibility(0);
                    gVar.f1794c.setText("恢复应用");
                    String[] split = qVar.k0.toString().split(qVar.t0);
                    String[] split2 = split[0].split("\n");
                    for (int i = 0; i < split2.length - 1; i++) {
                        if (split2[i].matches("package:.+")) {
                            if (!split[1].contains(split2[i] + "\n")) {
                                gVar.b(split2[i].replace("package:", ""));
                            }
                        }
                    }
                    if (gVar.h.size() > 0) {
                        gVar.e(new c.a() { // from class: c.c.a.x3.i0.l
                            @Override // c.c.a.a4.c.a
                            public final void a(int i2) {
                                q qVar2 = q.this;
                                c.c.a.a4.g gVar2 = gVar;
                                r3 r3Var2 = qVar2.j0;
                                StringBuilder sb8 = new StringBuilder();
                                sb8.append(qVar2.W);
                                sb8.append("shell cmd package install-existing ");
                                sb8.append(gVar2.h.get(i2).f1783b);
                                sb8.append(" 2>&1;echo $?");
                                c.a.a.a.a.g(sb8, qVar2.u0, r3Var2);
                            }
                        });
                        gVar.g();
                    } else {
                        b.s.m.H(qVar.k(), "没有可恢复的应用");
                    }
                    StringBuilder sb8 = qVar.k0;
                    sb8.delete(0, sb8.length());
                }
                p pVar = qVar.x0;
                if (pVar != null) {
                    pVar.b(qVar.k0);
                }
                return false;
            }
        });
    }

    @Override // c.c.a.x3.g0
    public void I0() {
        G0().x();
    }

    public void J0(boolean z) {
        this.X.clear();
        boolean[] zArr = this.i0;
        if (zArr[0] && zArr[2]) {
            Iterator<u> it = this.Y.iterator();
            while (it.hasNext()) {
                u next = it.next();
                if (next.g && next.f) {
                    this.X.add(next);
                }
            }
        }
        boolean[] zArr2 = this.i0;
        if (zArr2[0] && zArr2[3]) {
            Iterator<u> it2 = this.Y.iterator();
            while (it2.hasNext()) {
                u next2 = it2.next();
                if (next2.g && !next2.f) {
                    this.X.add(next2);
                }
            }
        }
        boolean[] zArr3 = this.i0;
        if (zArr3[1] && zArr3[2]) {
            Iterator<u> it3 = this.Y.iterator();
            while (it3.hasNext()) {
                u next3 = it3.next();
                if (!next3.g && next3.f) {
                    this.X.add(next3);
                }
            }
        }
        boolean[] zArr4 = this.i0;
        if (zArr4[1] && zArr4[3]) {
            Iterator<u> it4 = this.Y.iterator();
            while (it4.hasNext()) {
                u next4 = it4.next();
                if (!next4.g && !next4.f) {
                    this.X.add(next4);
                }
            }
        }
        N0(z);
    }

    public void K0(String str) {
        this.X.clear();
        Iterator<u> it = this.Y.iterator();
        while (it.hasNext()) {
            u next = it.next();
            if (next.f2018c.contains(str) || next.d.contains(str)) {
                this.X.add(next);
            }
        }
        N0(true);
    }

    public final void L0(String str, String str2, View.OnClickListener onClickListener) {
        c.c.a.a4.h hVar = new c.c.a.a4.h(h());
        this.e0 = hVar;
        if (str != null) {
            hVar.f1796b.setVisibility(0);
            hVar.f1796b.setText(str);
        }
        if (str2 != null) {
            c.c.a.a4.h hVar2 = this.e0;
            hVar2.f1797c.setVisibility(0);
            hVar2.f1797c.setText(str2);
        }
        this.e0.c(y(R.string.eg));
        if (onClickListener != null) {
            this.e0.b(y(R.string.aq));
            this.e0.e.setOnClickListener(onClickListener);
        }
        this.e0.f1795a.show();
    }

    public final void M0(String str) {
        c.c.a.a4.h hVar = this.e0;
        if (hVar != null) {
            hVar.f1795a.dismiss();
        }
        c.c.a.a4.j jVar = new c.c.a.a4.j(h());
        this.d0 = jVar;
        jVar.f1803c.setVisibility(0);
        jVar.f1803c.setText(str);
        this.d0.f1801a.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void N0(boolean r4) {
        /*
            r3 = this;
            java.util.ArrayList<c.c.a.x3.i0.u> r0 = r3.X
            c.c.a.x3.i0.m r1 = new java.util.Comparator() { // from class: c.c.a.x3.i0.m
                static {
                    /*
                        c.c.a.x3.i0.m r0 = new c.c.a.x3.i0.m
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:c.c.a.x3.i0.m) c.c.a.x3.i0.m.b c.c.a.x3.i0.m
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.m.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.m.<init>():void");
                }

                @Override // java.util.Comparator
                public final int compare(java.lang.Object r2, java.lang.Object r3) {
                    /*
                        r1 = this;
                        c.c.a.x3.i0.u r2 = (c.c.a.x3.i0.u) r2
                        c.c.a.x3.i0.u r3 = (c.c.a.x3.i0.u) r3
                        int r0 = c.c.a.x3.i0.q.y0
                        java.lang.String r2 = r2.f2018c
                        java.lang.String r3 = r3.f2018c
                        int r2 = r2.compareTo(r3)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.m.compare(java.lang.Object, java.lang.Object):int");
                }
            }
            java.util.Collections.sort(r0, r1)
            int r0 = r3.h0
            if (r0 == 0) goto L28
            r1 = 1
            if (r0 == r1) goto L17
            r1 = 2
            if (r0 == r1) goto L12
            goto L2f
        L12:
            java.util.ArrayList<c.c.a.x3.i0.u> r0 = r3.X
            c.c.a.x3.i0.f r1 = new java.util.Comparator() { // from class: c.c.a.x3.i0.f
                static {
                    /*
                        c.c.a.x3.i0.f r0 = new c.c.a.x3.i0.f
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:c.c.a.x3.i0.f) c.c.a.x3.i0.f.b c.c.a.x3.i0.f
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.f.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.f.<init>():void");
                }

                @Override // java.util.Comparator
                public final int compare(java.lang.Object r2, java.lang.Object r3) {
                    /*
                        r1 = this;
                        c.c.a.x3.i0.u r2 = (c.c.a.x3.i0.u) r2
                        c.c.a.x3.i0.u r3 = (c.c.a.x3.i0.u) r3
                        int r0 = c.c.a.x3.i0.q.y0
                        boolean r2 = r2.f
                        java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                        boolean r3 = r3.f
                        java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                        int r2 = r2.compareTo(r3)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.f.compare(java.lang.Object, java.lang.Object):int");
                }
            }
            goto L2c
        L17:
            java.util.Locale r0 = java.util.Locale.CHINA
            java.text.Collator r0 = java.text.Collator.getInstance(r0)
            java.util.ArrayList<c.c.a.x3.i0.u> r1 = r3.X
            c.c.a.x3.i0.n r2 = new c.c.a.x3.i0.n
            r2.<init>()
            java.util.Collections.sort(r1, r2)
            goto L2f
        L28:
            java.util.ArrayList<c.c.a.x3.i0.u> r0 = r3.X
            c.c.a.x3.i0.j r1 = new java.util.Comparator() { // from class: c.c.a.x3.i0.j
                static {
                    /*
                        c.c.a.x3.i0.j r0 = new c.c.a.x3.i0.j
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:c.c.a.x3.i0.j) c.c.a.x3.i0.j.b c.c.a.x3.i0.j
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.j.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.j.<init>():void");
                }

                @Override // java.util.Comparator
                public final int compare(java.lang.Object r2, java.lang.Object r3) {
                    /*
                        r1 = this;
                        c.c.a.x3.i0.u r2 = (c.c.a.x3.i0.u) r2
                        c.c.a.x3.i0.u r3 = (c.c.a.x3.i0.u) r3
                        int r0 = c.c.a.x3.i0.q.y0
                        java.lang.String r2 = r2.f2018c
                        java.lang.String r3 = r3.f2018c
                        int r2 = r2.compareTo(r3)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.j.compare(java.lang.Object, java.lang.Object):int");
                }
            }
        L2c:
            java.util.Collections.sort(r0, r1)
        L2f:
            c.c.a.x3.i0.o r0 = r3.b0
            androidx.recyclerview.widget.RecyclerView$h r0 = r0.f210a
            r0.b()
            if (r4 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView r4 = r3.a0
            r0 = 0
            r4.scrollToPosition(r0)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.c.a.x3.i0.q.N0(boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void O(Menu menu, MenuInflater menuInflater) {
        this.w0 = menu;
        menu.clear();
        if (b.s.m.J(k())) {
            menuInflater.inflate(R.menu.d, menu);
        }
        menuInflater.inflate(R.menu.f2624b, menu);
        menuInflater.inflate(R.menu.e, menu);
        menuInflater.inflate(R.menu.f2625c, menu);
        if (this.h0 == 0) {
            menu.findItem(R.id.io).setChecked(true);
        }
        if (this.h0 == 1) {
            menu.findItem(R.id.im).setChecked(true);
        }
        if (this.h0 == 2) {
            menu.findItem(R.id.iv).setChecked(true);
        }
        if (this.i0[0]) {
            menu.findItem(R.id.it).setChecked(true);
        }
        if (this.i0[1]) {
            menu.findItem(R.id.iu).setChecked(true);
        }
        if (this.i0[2]) {
            menu.findItem(R.id.is).setChecked(true);
        }
        if (this.i0[3]) {
            menu.findItem(R.id.ir).setChecked(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.Z = layoutInflater.inflate(R.layout.b7, viewGroup, false);
        FloatingActionButton floatingActionButton = (FloatingActionButton) h().findViewById(R.id.ek);
        this.c0 = floatingActionButton;
        floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.i0.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final q qVar = q.this;
                final c.c.a.a4.g gVar = new c.c.a.a4.g(qVar.h());
                gVar.f(qVar.y(R.string.co));
                gVar.b(qVar.y(R.string.aw));
                gVar.b(qVar.y(R.string.ax));
                gVar.e(new c.a() { // from class: c.c.a.x3.i0.i
                    @Override // c.c.a.a4.c.a
                    public final void a(int i) {
                        q qVar2 = q.this;
                        c.c.a.a4.g gVar2 = gVar;
                        Objects.requireNonNull(qVar2);
                        if (i == 0) {
                            Intent intent = new Intent(qVar2.h(), (Class<?>) FilePickerActivity.class);
                            intent.putExtra("picker_mode", 3);
                            qVar2.F0(intent, 3);
                        }
                        if (i == 1) {
                            if (b.s.m.J(qVar2.h())) {
                                qVar2.F0(new Intent(qVar2.h(), (Class<?>) AppPickerActivity.class), 3);
                            } else {
                                b.s.m.H(qVar2.h(), qVar2.y(R.string.ar));
                            }
                        }
                        gVar2.f1793b.dismiss();
                    }
                });
                gVar.g();
            }
        });
        this.f0 = (ProgressBar) this.Z.findViewById(R.id.lf);
        this.g0 = (ProgressBar) this.Z.findViewById(R.id.lg);
        this.a0 = (RecyclerView) this.Z.findViewById(R.id.lr);
        this.a0.setLayoutManager(new LinearLayoutManager(h()));
        o oVar = new o(h(), this.X, new a());
        this.b0 = oVar;
        this.a0.setAdapter(oVar);
        w0(true);
        this.g0.setVisibility(0);
        G0().H.f1888a.set(4, this);
        if (G0().z == 4) {
            H0();
        }
        return this.Z;
    }

    @Override // androidx.fragment.app.Fragment
    public void Q() {
        this.E = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void R() {
        this.E = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"NonConstantResourceId"})
    public boolean Y(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId != R.id.md) {
            switch (itemId) {
                case R.id.im /* 2131296601 */:
                    menuItem.setChecked(true);
                    this.h0 = 1;
                    N0(true);
                    break;
                case R.id.in /* 2131296602 */:
                    if (!menuItem.isChecked()) {
                        p pVar = this.x0;
                        if (pVar != null && pVar.s) {
                            this.g0.setVisibility(0);
                            menuItem.setChecked(true);
                            this.Y.clear();
                            this.X.clear();
                            this.b0.f210a.b();
                            this.x0.c(this.j0);
                            break;
                        }
                    } else {
                        menuItem.setChecked(false);
                        break;
                    }
                    break;
                case R.id.io /* 2131296603 */:
                    menuItem.setChecked(true);
                    this.h0 = 0;
                    N0(true);
                    break;
                case R.id.ip /* 2131296604 */:
                    if (!this.w0.findItem(R.id.in).isChecked()) {
                        p pVar2 = this.x0;
                        if (pVar2.s) {
                            pVar2.p = 0;
                            pVar2.o = false;
                            pVar2.q = 0;
                            pVar2.i.Y.clear();
                            pVar2.l.c(pVar2.j + pVar2.g + ";echo " + pVar2.f2004a);
                            break;
                        }
                    } else {
                        p pVar3 = this.x0;
                        if (pVar3 != null && pVar3.s) {
                            this.g0.setVisibility(0);
                            this.Y.clear();
                            this.X.clear();
                            this.x0.c(this.j0);
                            break;
                        }
                    }
                    break;
                case R.id.iq /* 2131296605 */:
                    this.j0.c(this.W + "shell cmd package list packages -u 2>&1;echo " + this.t0 + ";" + this.W + "shell cmd package list packages 2>&1;echo " + this.s0);
                    M0("请稍候...");
                    break;
                case R.id.ir /* 2131296606 */:
                    menuItem.setChecked(!menuItem.isChecked());
                    this.i0[3] = menuItem.isChecked();
                    J0(false);
                    break;
                case R.id.is /* 2131296607 */:
                    menuItem.setChecked(!menuItem.isChecked());
                    this.i0[2] = menuItem.isChecked();
                    J0(false);
                    break;
                case R.id.it /* 2131296608 */:
                    menuItem.setChecked(!menuItem.isChecked());
                    this.i0[0] = menuItem.isChecked();
                    J0(true);
                    break;
                case R.id.iu /* 2131296609 */:
                    menuItem.setChecked(!menuItem.isChecked());
                    this.i0[1] = menuItem.isChecked();
                    J0(false);
                    break;
                case R.id.iv /* 2131296610 */:
                    menuItem.setChecked(true);
                    this.h0 = 2;
                    N0(true);
                    break;
            }
        } else {
            Menu menu = this.w0;
            if (menu != null) {
                menu.findItem(R.id.il).setVisible(false);
                this.w0.findItem(R.id.ik).setVisible(false);
            }
            SearchView searchView = (SearchView) menuItem.getActionView();
            searchView.setIconified(false);
            menuItem.setOnActionExpandListener(new b());
            searchView.setOnQueryTextListener(new c());
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void i0() {
        this.E = true;
    }
}

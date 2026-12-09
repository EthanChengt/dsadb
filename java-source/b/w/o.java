package b.w;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import b.w.i;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class o extends i {
    public int A;
    public ArrayList<i> y = new ArrayList<>();
    public boolean z = true;
    public boolean B = false;
    public int C = 0;

    public class a extends l {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f1200a;

        public a(o oVar, i iVar) {
            this.f1200a = iVar;
        }

        @Override // b.w.i.d
        public void e(i iVar) {
            this.f1200a.y();
            iVar.v(this);
        }
    }

    public static class b extends l {

        /* renamed from: a, reason: collision with root package name */
        public o f1201a;

        public b(o oVar) {
            this.f1201a = oVar;
        }

        @Override // b.w.l, b.w.i.d
        public void c(i iVar) {
            o oVar = this.f1201a;
            if (oVar.B) {
                return;
            }
            oVar.F();
            this.f1201a.B = true;
        }

        @Override // b.w.i.d
        public void e(i iVar) {
            o oVar = this.f1201a;
            int i = oVar.A - 1;
            oVar.A = i;
            if (i == 0) {
                oVar.B = false;
                oVar.m();
            }
            iVar.v(this);
        }
    }

    @Override // b.w.i
    public void A(i.c cVar) {
        this.t = cVar;
        this.C |= 8;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).A(cVar);
        }
    }

    @Override // b.w.i
    public i B(TimeInterpolator timeInterpolator) {
        this.C |= 1;
        ArrayList<i> arrayList = this.y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.y.get(i).B(timeInterpolator);
            }
        }
        this.e = timeInterpolator;
        return this;
    }

    @Override // b.w.i
    public void C(e eVar) {
        this.u = eVar == null ? i.w : eVar;
        this.C |= 4;
        if (this.y != null) {
            for (int i = 0; i < this.y.size(); i++) {
                this.y.get(i).C(eVar);
            }
        }
    }

    @Override // b.w.i
    public void D(n nVar) {
        this.C |= 2;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).D(nVar);
        }
    }

    @Override // b.w.i
    public i E(long j) {
        this.f1186c = j;
        return this;
    }

    @Override // b.w.i
    public String G(String str) {
        String G = super.G(str);
        for (int i = 0; i < this.y.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(G);
            sb.append("\n");
            sb.append(this.y.get(i).G(str + "  "));
            G = sb.toString();
        }
        return G;
    }

    public o H(i iVar) {
        this.y.add(iVar);
        iVar.j = this;
        long j = this.d;
        if (j >= 0) {
            iVar.z(j);
        }
        if ((this.C & 1) != 0) {
            iVar.B(this.e);
        }
        if ((this.C & 2) != 0) {
            iVar.D(null);
        }
        if ((this.C & 4) != 0) {
            iVar.C(this.u);
        }
        if ((this.C & 8) != 0) {
            iVar.A(this.t);
        }
        return this;
    }

    public i I(int i) {
        if (i < 0 || i >= this.y.size()) {
            return null;
        }
        return this.y.get(i);
    }

    public o J(int i) {
        if (i == 0) {
            this.z = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(c.a.a.a.a.l("Invalid parameter for TransitionSet ordering: ", i));
            }
            this.z = false;
        }
        return this;
    }

    @Override // b.w.i
    public i a(i.d dVar) {
        super.a(dVar);
        return this;
    }

    @Override // b.w.i
    public i b(View view) {
        for (int i = 0; i < this.y.size(); i++) {
            this.y.get(i).b(view);
        }
        this.g.add(view);
        return this;
    }

    @Override // b.w.i
    public void d(q qVar) {
        if (s(qVar.f1206b)) {
            Iterator<i> it = this.y.iterator();
            while (it.hasNext()) {
                i next = it.next();
                if (next.s(qVar.f1206b)) {
                    next.d(qVar);
                    qVar.f1207c.add(next);
                }
            }
        }
    }

    @Override // b.w.i
    public void f(q qVar) {
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).f(qVar);
        }
    }

    @Override // b.w.i
    public void g(q qVar) {
        if (s(qVar.f1206b)) {
            Iterator<i> it = this.y.iterator();
            while (it.hasNext()) {
                i next = it.next();
                if (next.s(qVar.f1206b)) {
                    next.g(qVar);
                    qVar.f1207c.add(next);
                }
            }
        }
    }

    @Override // b.w.i
    /* renamed from: j */
    public i clone() {
        o oVar = (o) super.clone();
        oVar.y = new ArrayList<>();
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            i clone = this.y.get(i).clone();
            oVar.y.add(clone);
            clone.j = oVar;
        }
        return oVar;
    }

    @Override // b.w.i
    public void l(ViewGroup viewGroup, r rVar, r rVar2, ArrayList<q> arrayList, ArrayList<q> arrayList2) {
        long j = this.f1186c;
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            i iVar = this.y.get(i);
            if (j > 0 && (this.z || i == 0)) {
                long j2 = iVar.f1186c;
                if (j2 > 0) {
                    iVar.E(j2 + j);
                } else {
                    iVar.E(j);
                }
            }
            iVar.l(viewGroup, rVar, rVar2, arrayList, arrayList2);
        }
    }

    @Override // b.w.i
    public void u(View view) {
        super.u(view);
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).u(view);
        }
    }

    @Override // b.w.i
    public i v(i.d dVar) {
        super.v(dVar);
        return this;
    }

    @Override // b.w.i
    public i w(View view) {
        for (int i = 0; i < this.y.size(); i++) {
            this.y.get(i).w(view);
        }
        this.g.remove(view);
        return this;
    }

    @Override // b.w.i
    public void x(View view) {
        super.x(view);
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            this.y.get(i).x(view);
        }
    }

    @Override // b.w.i
    public void y() {
        if (this.y.isEmpty()) {
            F();
            m();
            return;
        }
        b bVar = new b(this);
        Iterator<i> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.A = this.y.size();
        if (this.z) {
            Iterator<i> it2 = this.y.iterator();
            while (it2.hasNext()) {
                it2.next().y();
            }
            return;
        }
        for (int i = 1; i < this.y.size(); i++) {
            this.y.get(i - 1).a(new a(this, this.y.get(i)));
        }
        i iVar = this.y.get(0);
        if (iVar != null) {
            iVar.y();
        }
    }

    @Override // b.w.i
    public i z(long j) {
        ArrayList<i> arrayList;
        this.d = j;
        if (j >= 0 && (arrayList = this.y) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.y.get(i).z(j);
            }
        }
        return this;
    }
}

package b.f.a.h;

import androidx.recyclerview.widget.RecyclerView;
import b.f.a.h.c;
import b.f.a.h.d;

/* loaded from: classes.dex */
public class g extends d {
    public float i0 = -1.0f;
    public int j0 = -1;
    public int k0 = -1;
    public c l0 = this.t;
    public int m0 = 0;

    public g() {
        this.B.clear();
        this.B.add(this.l0);
        int length = this.A.length;
        for (int i = 0; i < length; i++) {
            this.A[i] = this.l0;
        }
    }

    @Override // b.f.a.h.d
    public void E(b.f.a.e eVar) {
        if (this.D == null) {
            return;
        }
        int o = eVar.o(this.l0);
        if (this.m0 == 1) {
            this.I = o;
            this.J = 0;
            w(this.D.h());
            C(0);
            return;
        }
        this.I = 0;
        this.J = o;
        C(this.D.n());
        w(0);
    }

    public void F(int i) {
        if (this.m0 == i) {
            return;
        }
        this.m0 = i;
        this.B.clear();
        this.l0 = this.m0 == 1 ? this.s : this.t;
        this.B.add(this.l0);
        int length = this.A.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.A[i2] = this.l0;
        }
    }

    @Override // b.f.a.h.d
    public void a(b.f.a.e eVar) {
        d.a aVar = d.a.WRAP_CONTENT;
        e eVar2 = (e) this.D;
        if (eVar2 == null) {
            return;
        }
        c f = eVar2.f(c.b.LEFT);
        c f2 = eVar2.f(c.b.RIGHT);
        d dVar = this.D;
        boolean z = dVar != null && dVar.C[0] == aVar;
        if (this.m0 == 0) {
            f = eVar2.f(c.b.TOP);
            f2 = eVar2.f(c.b.BOTTOM);
            d dVar2 = this.D;
            z = dVar2 != null && dVar2.C[1] == aVar;
        }
        if (this.j0 != -1) {
            b.f.a.g l = eVar.l(this.l0);
            eVar.d(l, eVar.l(f), this.j0, 6);
            if (z) {
                eVar.f(eVar.l(f2), l, 0, 5);
                return;
            }
            return;
        }
        if (this.k0 != -1) {
            b.f.a.g l2 = eVar.l(this.l0);
            b.f.a.g l3 = eVar.l(f2);
            eVar.d(l2, l3, -this.k0, 6);
            if (z) {
                eVar.f(l2, eVar.l(f), 0, 5);
                eVar.f(l3, l2, 0, 5);
                return;
            }
            return;
        }
        if (this.i0 != -1.0f) {
            b.f.a.g l4 = eVar.l(this.l0);
            b.f.a.g l5 = eVar.l(f);
            b.f.a.g l6 = eVar.l(f2);
            float f3 = this.i0;
            b.f.a.b m = eVar.m();
            m.f649c.h(l4, -1.0f);
            m.f649c.h(l5, 1.0f - f3);
            m.f649c.h(l6, f3);
            eVar.c(m);
        }
    }

    @Override // b.f.a.h.d
    public boolean b() {
        return true;
    }

    @Override // b.f.a.h.d
    public void c(int i) {
        int i2;
        j jVar;
        c cVar;
        j jVar2;
        c cVar2;
        c cVar3;
        j jVar3;
        int i3;
        d.a aVar = d.a.FIXED;
        d dVar = this.D;
        if (dVar == null) {
            return;
        }
        if (this.m0 == 1) {
            this.t.f666a.f(1, dVar.t.f666a, 0);
            this.v.f666a.f(1, dVar.t.f666a, 0);
            int i4 = this.j0;
            if (i4 != -1) {
                this.s.f666a.f(1, dVar.s.f666a, i4);
                jVar2 = this.u.f666a;
                cVar3 = dVar.s;
                jVar3 = cVar3.f666a;
                i3 = this.j0;
            } else {
                int i5 = this.k0;
                if (i5 == -1) {
                    if (this.i0 == -1.0f || dVar.i() != aVar) {
                        return;
                    }
                    i2 = (int) (dVar.E * this.i0);
                    this.s.f666a.f(1, dVar.s.f666a, i2);
                    jVar = this.u.f666a;
                    cVar = dVar.s;
                    jVar.f(1, cVar.f666a, i2);
                    return;
                }
                this.s.f666a.f(1, dVar.u.f666a, -i5);
                jVar2 = this.u.f666a;
                cVar2 = dVar.u;
                jVar3 = cVar2.f666a;
                i3 = -this.k0;
            }
        } else {
            this.s.f666a.f(1, dVar.s.f666a, 0);
            this.u.f666a.f(1, dVar.s.f666a, 0);
            int i6 = this.j0;
            if (i6 != -1) {
                this.t.f666a.f(1, dVar.t.f666a, i6);
                jVar2 = this.v.f666a;
                cVar3 = dVar.t;
                jVar3 = cVar3.f666a;
                i3 = this.j0;
            } else {
                int i7 = this.k0;
                if (i7 == -1) {
                    if (this.i0 == -1.0f || dVar.m() != aVar) {
                        return;
                    }
                    i2 = (int) (dVar.F * this.i0);
                    this.t.f666a.f(1, dVar.t.f666a, i2);
                    jVar = this.v.f666a;
                    cVar = dVar.t;
                    jVar.f(1, cVar.f666a, i2);
                    return;
                }
                this.t.f666a.f(1, dVar.v.f666a, -i7);
                jVar2 = this.v.f666a;
                cVar2 = dVar.v;
                jVar3 = cVar2.f666a;
                i3 = -this.k0;
            }
        }
        jVar2.f(1, jVar3, i3);
    }

    @Override // b.f.a.h.d
    public c f(c.b bVar) {
        switch (bVar.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.m0 == 1) {
                    return this.l0;
                }
                break;
            case RecyclerView.SCROLL_STATE_SETTLING /* 2 */:
            case 4:
                if (this.m0 == 0) {
                    return this.l0;
                }
                break;
        }
        throw new AssertionError(bVar.name());
    }
}

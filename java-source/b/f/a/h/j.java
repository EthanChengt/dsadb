package b.f.a.h;

import b.f.a.h.c;

/* loaded from: classes.dex */
public class j extends l {

    /* renamed from: c, reason: collision with root package name */
    public c f682c;
    public j d;
    public float e;
    public j f;
    public float g;
    public j i;
    public int h = 0;
    public k j = null;
    public int k = 1;
    public k l = null;
    public int m = 1;

    public j(c cVar) {
        this.f682c = cVar;
    }

    @Override // b.f.a.h.l
    public void d() {
        int i;
        j jVar;
        j jVar2;
        j jVar3;
        j jVar4;
        j jVar5;
        j jVar6;
        float n;
        float f;
        j jVar7;
        float f2;
        boolean z = true;
        if (this.f685b == 1 || (i = this.h) == 4) {
            return;
        }
        k kVar = this.j;
        if (kVar != null) {
            if (kVar.f685b != 1) {
                return;
            } else {
                this.e = this.k * kVar.f683c;
            }
        }
        k kVar2 = this.l;
        if (kVar2 != null) {
            if (kVar2.f685b != 1) {
                return;
            } else {
                float f3 = kVar2.f683c;
            }
        }
        if (i == 1 && ((jVar7 = this.d) == null || jVar7.f685b == 1)) {
            if (jVar7 == null) {
                this.f = this;
                f2 = this.e;
            } else {
                this.f = jVar7.f;
                f2 = jVar7.g + this.e;
            }
            this.g = f2;
            a();
            return;
        }
        if (i == 2 && (jVar4 = this.d) != null && jVar4.f685b == 1 && (jVar5 = this.i) != null && (jVar6 = jVar5.d) != null && jVar6.f685b == 1) {
            this.f = jVar4.f;
            jVar5.f = jVar6.f;
            c.b bVar = this.f682c.f668c;
            c.b bVar2 = c.b.RIGHT;
            int i2 = 0;
            if (bVar != bVar2 && bVar != c.b.BOTTOM) {
                z = false;
            }
            float f4 = z ? jVar4.g - jVar6.g : jVar6.g - jVar4.g;
            if (bVar == c.b.LEFT || bVar == bVar2) {
                n = f4 - r0.f667b.n();
                f = this.f682c.f667b.V;
            } else {
                n = f4 - r0.f667b.h();
                f = this.f682c.f667b.W;
            }
            int b2 = this.f682c.b();
            int b3 = this.i.f682c.b();
            c cVar = this.f682c.d;
            j jVar8 = this.i;
            if (cVar == jVar8.f682c.d) {
                f = 0.5f;
                b3 = 0;
            } else {
                i2 = b2;
            }
            float f5 = i2;
            float f6 = b3;
            float f7 = (n - f5) - f6;
            if (z) {
                jVar8.g = (f7 * f) + jVar8.d.g + f6;
                this.g = (this.d.g - f5) - ((1.0f - f) * f7);
            } else {
                this.g = (f7 * f) + this.d.g + f5;
                jVar8.g = (jVar8.d.g - f6) - ((1.0f - f) * f7);
            }
        } else if (i != 3 || (jVar = this.d) == null || jVar.f685b != 1 || (jVar2 = this.i) == null || (jVar3 = jVar2.d) == null || jVar3.f685b != 1) {
            if (i == 5) {
                this.f682c.f667b.u();
                return;
            }
            return;
        } else {
            this.f = jVar.f;
            jVar2.f = jVar3.f;
            this.g = jVar.g + this.e;
            jVar2.g = jVar3.g + jVar2.e;
        }
        a();
        this.i.a();
    }

    public void e(b.f.a.e eVar) {
        b.f.a.g gVar = this.f682c.i;
        j jVar = this.f;
        if (jVar == null) {
            eVar.e(gVar, (int) (this.g + 0.5f));
        } else {
            eVar.d(gVar, eVar.l(jVar.f682c), (int) (this.g + 0.5f), 6);
        }
    }

    public void f(int i, j jVar, int i2) {
        this.h = i;
        this.d = jVar;
        this.e = i2;
        jVar.f684a.add(this);
    }

    public void g(j jVar, int i) {
        this.d = jVar;
        this.e = i;
        jVar.f684a.add(this);
    }

    public void h(j jVar, int i, k kVar) {
        this.d = jVar;
        jVar.f684a.add(this);
        this.j = kVar;
        this.k = i;
        kVar.f684a.add(this);
    }

    public void i() {
        this.f685b = 0;
        this.f684a.clear();
        this.d = null;
        this.e = 0.0f;
        this.j = null;
        this.k = 1;
        this.l = null;
        this.m = 1;
        this.f = null;
        this.g = 0.0f;
        this.i = null;
        this.h = 0;
    }

    public void j(j jVar, float f) {
        int i = this.f685b;
        if (i == 0 || !(this.f == jVar || this.g == f)) {
            this.f = jVar;
            this.g = f;
            if (i == 1) {
                b();
            }
            a();
        }
    }

    public String k(int i) {
        return i == 1 ? "DIRECT" : i == 2 ? "CENTER" : i == 3 ? "MATCH" : i == 4 ? "CHAIN" : i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public String toString() {
        StringBuilder e;
        String str;
        if (this.f685b != 1) {
            e = c.a.a.a.a.e("{ ");
            e.append(this.f682c);
            str = " UNRESOLVED} type: ";
        } else if (this.f == this) {
            e = c.a.a.a.a.e("[");
            e.append(this.f682c);
            e.append(", RESOLVED: ");
            e.append(this.g);
            str = "]  type: ";
        } else {
            e = c.a.a.a.a.e("[");
            e.append(this.f682c);
            e.append(", RESOLVED: ");
            e.append(this.f);
            e.append(":");
            e.append(this.g);
            str = "] type: ";
        }
        e.append(str);
        e.append(k(this.h));
        return e.toString();
    }
}

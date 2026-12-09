package b.f.a;

import b.f.a.g;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public class e {
    public static int o = 1000;

    /* renamed from: b, reason: collision with root package name */
    public a f654b;
    public b[] e;
    public final c k;
    public final a n;

    /* renamed from: a, reason: collision with root package name */
    public int f653a = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f655c = 32;
    public int d = 32;
    public boolean f = false;
    public boolean[] g = new boolean[32];
    public int h = 1;
    public int i = 0;
    public int j = 32;
    public g[] l = new g[o];
    public int m = 0;

    public interface a {
        void a(g gVar);
    }

    public e() {
        this.e = null;
        this.e = new b[32];
        s();
        c cVar = new c();
        this.k = cVar;
        this.f654b = new d(cVar);
        this.n = new b(cVar);
    }

    public final g a(g.a aVar, String str) {
        g a2 = this.k.f651b.a();
        if (a2 == null) {
            a2 = new g(aVar);
        } else {
            a2.c();
        }
        a2.f = aVar;
        int i = this.m;
        int i2 = o;
        if (i >= i2) {
            int i3 = i2 * 2;
            o = i3;
            this.l = (g[]) Arrays.copyOf(this.l, i3);
        }
        g[] gVarArr = this.l;
        int i4 = this.m;
        this.m = i4 + 1;
        gVarArr[i4] = a2;
        return a2;
    }

    public void b(g gVar, g gVar2, int i, float f, g gVar3, g gVar4, int i2, int i3) {
        float f2;
        b m = m();
        if (gVar2 == gVar3) {
            m.f649c.h(gVar, 1.0f);
            m.f649c.h(gVar4, 1.0f);
            m.f649c.h(gVar2, -2.0f);
        } else if (f == 0.5f) {
            m.f649c.h(gVar, 1.0f);
            m.f649c.h(gVar2, -1.0f);
            m.f649c.h(gVar3, -1.0f);
            m.f649c.h(gVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                f2 = (-i) + i2;
                m.f648b = f2;
            }
        } else {
            if (f <= 0.0f) {
                m.f649c.h(gVar, -1.0f);
                m.f649c.h(gVar2, 1.0f);
                f2 = i;
            } else if (f >= 1.0f) {
                m.f649c.h(gVar3, -1.0f);
                m.f649c.h(gVar4, 1.0f);
                f2 = i2;
            } else {
                float f3 = 1.0f - f;
                m.f649c.h(gVar, f3 * 1.0f);
                m.f649c.h(gVar2, f3 * (-1.0f));
                m.f649c.h(gVar3, (-1.0f) * f);
                m.f649c.h(gVar4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    m.f648b = (i2 * f) + ((-i) * f3);
                }
            }
            m.f648b = f2;
        }
        if (i3 != 6) {
            m.b(this, i3);
        }
        c(m);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(b.f.a.b r20) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.e.c(b.f.a.b):void");
    }

    public b d(g gVar, g gVar2, int i, int i2) {
        b m = m();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            m.f648b = i;
        }
        if (z) {
            m.f649c.h(gVar, 1.0f);
            m.f649c.h(gVar2, -1.0f);
        } else {
            m.f649c.h(gVar, -1.0f);
            m.f649c.h(gVar2, 1.0f);
        }
        if (i2 != 6) {
            m.b(this, i2);
        }
        c(m);
        return m;
    }

    public void e(g gVar, int i) {
        b m;
        b.f.a.a aVar;
        float f;
        int i2 = gVar.f659b;
        if (i2 != -1) {
            b bVar = this.e[i2];
            if (!bVar.d) {
                if (bVar.f649c.f644a == 0) {
                    bVar.d = true;
                } else {
                    m = m();
                    if (i < 0) {
                        m.f648b = i * (-1);
                        aVar = m.f649c;
                        f = 1.0f;
                    } else {
                        m.f648b = i;
                        aVar = m.f649c;
                        f = -1.0f;
                    }
                    aVar.h(gVar, f);
                }
            }
            bVar.f648b = i;
            return;
        }
        m = m();
        m.f647a = gVar;
        float f2 = i;
        gVar.d = f2;
        m.f648b = f2;
        m.d = true;
        c(m);
    }

    public void f(g gVar, g gVar2, int i, int i2) {
        b m = m();
        g n = n();
        n.f660c = 0;
        m.d(gVar, gVar2, n, i);
        if (i2 != 6) {
            m.f649c.h(k(i2, null), (int) (m.f649c.c(n) * (-1.0f)));
        }
        c(m);
    }

    public void g(g gVar, g gVar2, int i, int i2) {
        b m = m();
        g n = n();
        n.f660c = 0;
        m.e(gVar, gVar2, n, i);
        if (i2 != 6) {
            m.f649c.h(k(i2, null), (int) (m.f649c.c(n) * (-1.0f)));
        }
        c(m);
    }

    public void h(g gVar, g gVar2, g gVar3, g gVar4, float f, int i) {
        b m = m();
        m.c(gVar, gVar2, gVar3, gVar4, f);
        if (i != 6) {
            m.b(this, i);
        }
        c(m);
    }

    public final void i(b bVar) {
        b[] bVarArr = this.e;
        int i = this.i;
        if (bVarArr[i] != null) {
            this.k.f650a.b(bVarArr[i]);
        }
        b[] bVarArr2 = this.e;
        int i2 = this.i;
        bVarArr2[i2] = bVar;
        g gVar = bVar.f647a;
        gVar.f659b = i2;
        this.i = i2 + 1;
        gVar.d(bVar);
    }

    public final void j() {
        for (int i = 0; i < this.i; i++) {
            b bVar = this.e[i];
            bVar.f647a.d = bVar.f648b;
        }
    }

    public g k(int i, String str) {
        if (this.h + 1 >= this.d) {
            p();
        }
        g a2 = a(g.a.ERROR, str);
        int i2 = this.f653a + 1;
        this.f653a = i2;
        this.h++;
        a2.f658a = i2;
        a2.f660c = i;
        this.k.f652c[i2] = a2;
        this.f654b.a(a2);
        return a2;
    }

    public g l(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.h + 1 >= this.d) {
            p();
        }
        if (obj instanceof b.f.a.h.c) {
            b.f.a.h.c cVar = (b.f.a.h.c) obj;
            gVar = cVar.i;
            if (gVar == null) {
                cVar.e();
                gVar = cVar.i;
            }
            int i = gVar.f658a;
            if (i == -1 || i > this.f653a || this.k.f652c[i] == null) {
                if (i != -1) {
                    gVar.c();
                }
                int i2 = this.f653a + 1;
                this.f653a = i2;
                this.h++;
                gVar.f658a = i2;
                gVar.f = g.a.UNRESTRICTED;
                this.k.f652c[i2] = gVar;
            }
        }
        return gVar;
    }

    public b m() {
        b a2 = this.k.f650a.a();
        if (a2 == null) {
            a2 = new b(this.k);
        } else {
            a2.f647a = null;
            a2.f649c.b();
            a2.f648b = 0.0f;
            a2.d = false;
        }
        g.j++;
        return a2;
    }

    public g n() {
        if (this.h + 1 >= this.d) {
            p();
        }
        g a2 = a(g.a.SLACK, null);
        int i = this.f653a + 1;
        this.f653a = i;
        this.h++;
        a2.f658a = i;
        this.k.f652c[i] = a2;
        return a2;
    }

    public int o(Object obj) {
        g gVar = ((b.f.a.h.c) obj).i;
        if (gVar != null) {
            return (int) (gVar.d + 0.5f);
        }
        return 0;
    }

    public final void p() {
        int i = this.f655c * 2;
        this.f655c = i;
        this.e = (b[]) Arrays.copyOf(this.e, i);
        c cVar = this.k;
        cVar.f652c = (g[]) Arrays.copyOf(cVar.f652c, this.f655c);
        int i2 = this.f655c;
        this.g = new boolean[i2];
        this.d = i2;
        this.j = i2;
    }

    public void q(a aVar) {
        float f;
        int i;
        boolean z;
        u((b) aVar);
        g.a aVar2 = g.a.UNRESTRICTED;
        int i2 = 0;
        while (true) {
            f = 0.0f;
            i = 1;
            if (i2 >= this.i) {
                z = false;
                break;
            }
            b[] bVarArr = this.e;
            if (bVarArr[i2].f647a.f != aVar2 && bVarArr[i2].f648b < 0.0f) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                i3 += i;
                float f2 = Float.MAX_VALUE;
                int i4 = 0;
                int i5 = -1;
                int i6 = -1;
                int i7 = 0;
                while (i4 < this.i) {
                    b bVar = this.e[i4];
                    if (bVar.f647a.f != aVar2 && !bVar.d && bVar.f648b < f) {
                        int i8 = 1;
                        while (i8 < this.h) {
                            g gVar = this.k.f652c[i8];
                            float c2 = bVar.f649c.c(gVar);
                            if (c2 > f) {
                                for (int i9 = 0; i9 < 7; i9++) {
                                    float f3 = gVar.e[i9] / c2;
                                    if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                        i7 = i9;
                                        f2 = f3;
                                        i5 = i4;
                                        i6 = i8;
                                    }
                                }
                            }
                            i8++;
                            f = 0.0f;
                        }
                    }
                    i4++;
                    f = 0.0f;
                }
                if (i5 != -1) {
                    b bVar2 = this.e[i5];
                    bVar2.f647a.f659b = -1;
                    bVar2.g(this.k.f652c[i6]);
                    g gVar2 = bVar2.f647a;
                    gVar2.f659b = i5;
                    gVar2.d(bVar2);
                } else {
                    z2 = true;
                }
                if (i3 > this.h / 2) {
                    z2 = true;
                }
                f = 0.0f;
                i = 1;
            }
        }
        r(aVar);
        j();
    }

    public final int r(a aVar) {
        boolean z;
        for (int i = 0; i < this.h; i++) {
            this.g[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 >= this.h * 2) {
                return i2;
            }
            b bVar = (b) aVar;
            g gVar = bVar.f647a;
            if (gVar != null) {
                this.g[gVar.f658a] = true;
            }
            g d = bVar.f649c.d(this.g, null);
            if (d != null) {
                boolean[] zArr = this.g;
                int i3 = d.f658a;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (d != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.i; i5++) {
                    b bVar2 = this.e[i5];
                    if (bVar2.f647a.f != g.a.UNRESTRICTED && !bVar2.d) {
                        b.f.a.a aVar2 = bVar2.f649c;
                        int i6 = aVar2.h;
                        if (i6 != -1) {
                            for (int i7 = 0; i6 != -1 && i7 < aVar2.f644a; i7++) {
                                if (aVar2.e[i6] == d.f658a) {
                                    z = true;
                                    break;
                                }
                                i6 = aVar2.f[i6];
                            }
                        }
                        z = false;
                        if (z) {
                            float c2 = bVar2.f649c.c(d);
                            if (c2 < 0.0f) {
                                float f2 = (-bVar2.f648b) / c2;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    b bVar3 = this.e[i4];
                    bVar3.f647a.f659b = -1;
                    bVar3.g(d);
                    g gVar2 = bVar3.f647a;
                    gVar2.f659b = i4;
                    gVar2.d(bVar3);
                }
            }
            z2 = true;
        }
        return i2;
    }

    public final void s() {
        int i = 0;
        while (true) {
            b[] bVarArr = this.e;
            if (i >= bVarArr.length) {
                return;
            }
            b bVar = bVarArr[i];
            if (bVar != null) {
                this.k.f650a.b(bVar);
            }
            this.e[i] = null;
            i++;
        }
    }

    public void t() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.k;
            g[] gVarArr = cVar.f652c;
            if (i >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i];
            if (gVar != null) {
                gVar.c();
            }
            i++;
        }
        f<g> fVar = cVar.f651b;
        g[] gVarArr2 = this.l;
        int i2 = this.m;
        Objects.requireNonNull(fVar);
        if (i2 > gVarArr2.length) {
            i2 = gVarArr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            g gVar2 = gVarArr2[i3];
            int i4 = fVar.f657b;
            Object[] objArr = fVar.f656a;
            if (i4 < objArr.length) {
                objArr[i4] = gVar2;
                fVar.f657b = i4 + 1;
            }
        }
        this.m = 0;
        Arrays.fill(this.k.f652c, (Object) null);
        this.f653a = 0;
        b bVar = (b) this.f654b;
        bVar.f649c.b();
        bVar.f647a = null;
        bVar.f648b = 0.0f;
        this.h = 1;
        for (int i5 = 0; i5 < this.i; i5++) {
            Objects.requireNonNull(this.e[i5]);
        }
        s();
        this.i = 0;
    }

    public final void u(b bVar) {
        if (this.i > 0) {
            b.f.a.a aVar = bVar.f649c;
            b[] bVarArr = this.e;
            loop0: while (true) {
                int i = aVar.h;
                for (int i2 = 0; i != -1 && i2 < aVar.f644a; i2++) {
                    g gVar = aVar.f646c.f652c[aVar.e[i]];
                    if (gVar.f659b != -1) {
                        float f = aVar.g[i];
                        aVar.i(gVar, true);
                        b bVar2 = bVarArr[gVar.f659b];
                        if (!bVar2.d) {
                            b.f.a.a aVar2 = bVar2.f649c;
                            int i3 = aVar2.h;
                            for (int i4 = 0; i3 != -1 && i4 < aVar2.f644a; i4++) {
                                aVar.a(aVar.f646c.f652c[aVar2.e[i3]], aVar2.g[i3] * f, true);
                                i3 = aVar2.f[i3];
                            }
                        }
                        bVar.f648b = (bVar2.f648b * f) + bVar.f648b;
                        bVar2.f647a.b(bVar);
                    } else {
                        i = aVar.f[i];
                    }
                }
            }
            if (bVar.f649c.f644a == 0) {
                bVar.d = true;
            }
        }
    }
}

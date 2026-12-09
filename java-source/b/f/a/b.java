package b.f.a;

import b.f.a.e;

/* loaded from: classes.dex */
public class b implements e.a {

    /* renamed from: c, reason: collision with root package name */
    public final a f649c;

    /* renamed from: a, reason: collision with root package name */
    public g f647a = null;

    /* renamed from: b, reason: collision with root package name */
    public float f648b = 0.0f;
    public boolean d = false;

    public b(c cVar) {
        this.f649c = new a(this, cVar);
    }

    @Override // b.f.a.e.a
    public void a(g gVar) {
        int i = gVar.f660c;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.f649c.h(gVar, f);
    }

    public b b(e eVar, int i) {
        this.f649c.h(eVar.k(i, "ep"), 1.0f);
        this.f649c.h(eVar.k(i, "em"), -1.0f);
        return this;
    }

    public b c(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.f649c.h(gVar, -1.0f);
        this.f649c.h(gVar2, 1.0f);
        this.f649c.h(gVar3, f);
        this.f649c.h(gVar4, -f);
        return this;
    }

    public b d(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f648b = i;
        }
        if (z) {
            this.f649c.h(gVar, 1.0f);
            this.f649c.h(gVar2, -1.0f);
            this.f649c.h(gVar3, -1.0f);
        } else {
            this.f649c.h(gVar, -1.0f);
            this.f649c.h(gVar2, 1.0f);
            this.f649c.h(gVar3, 1.0f);
        }
        return this;
    }

    public b e(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f648b = i;
        }
        if (z) {
            this.f649c.h(gVar, 1.0f);
            this.f649c.h(gVar2, -1.0f);
            this.f649c.h(gVar3, 1.0f);
        } else {
            this.f649c.h(gVar, -1.0f);
            this.f649c.h(gVar2, 1.0f);
            this.f649c.h(gVar3, -1.0f);
        }
        return this;
    }

    public b f(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.f649c.h(gVar3, 0.5f);
        this.f649c.h(gVar4, 0.5f);
        this.f649c.h(gVar, -0.5f);
        this.f649c.h(gVar2, -0.5f);
        this.f648b = -f;
        return this;
    }

    public void g(g gVar) {
        g gVar2 = this.f647a;
        if (gVar2 != null) {
            this.f649c.h(gVar2, -1.0f);
            this.f647a = null;
        }
        float i = this.f649c.i(gVar, true) * (-1.0f);
        this.f647a = gVar;
        if (i == 1.0f) {
            return;
        }
        this.f648b /= i;
        a aVar = this.f649c;
        int i2 = aVar.h;
        for (int i3 = 0; i2 != -1 && i3 < aVar.f644a; i3++) {
            float[] fArr = aVar.g;
            fArr[i2] = fArr[i2] / i;
            i2 = aVar.f[i2];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r7 = this;
            b.f.a.g r0 = r7.f647a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L16
        L7:
            java.lang.String r0 = ""
            java.lang.StringBuilder r0 = c.a.a.a.a.e(r0)
            b.f.a.g r1 = r7.f647a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L16:
            java.lang.String r1 = " = "
            java.lang.String r0 = c.a.a.a.a.o(r0, r1)
            float r1 = r7.f648b
            r2 = 0
            r3 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L33
            java.lang.StringBuilder r0 = c.a.a.a.a.e(r0)
            float r1 = r7.f648b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            goto L34
        L33:
            r1 = 0
        L34:
            b.f.a.a r4 = r7.f649c
            int r4 = r4.f644a
        L38:
            if (r3 >= r4) goto L9a
            b.f.a.a r5 = r7.f649c
            b.f.a.g r5 = r5.e(r3)
            if (r5 != 0) goto L43
            goto L97
        L43:
            b.f.a.a r5 = r7.f649c
            float r5 = r5.f(r3)
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L4e
            goto L97
        L4e:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L5d
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 >= 0) goto L77
            java.lang.StringBuilder r0 = c.a.a.a.a.e(r0)
            java.lang.String r1 = "- "
            goto L6e
        L5d:
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 <= 0) goto L68
            java.lang.String r1 = " + "
            java.lang.String r0 = c.a.a.a.a.o(r0, r1)
            goto L77
        L68:
            java.lang.StringBuilder r0 = c.a.a.a.a.e(r0)
            java.lang.String r1 = " - "
        L6e:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            float r5 = r5 * r6
        L77:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 != 0) goto L83
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto L90
        L83:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " "
        L90:
            java.lang.String r5 = "null"
            java.lang.String r0 = c.a.a.a.a.q(r1, r0, r5)
            r1 = 1
        L97:
            int r3 = r3 + 1
            goto L38
        L9a:
            if (r1 != 0) goto La2
            java.lang.String r1 = "0.0"
            java.lang.String r0 = c.a.a.a.a.o(r0, r1)
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.b.toString():java.lang.String");
    }
}

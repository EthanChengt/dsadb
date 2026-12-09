package b.f.a.h;

import b.f.a.h.d;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a extends h {
    public int k0 = 0;
    public ArrayList<j> l0 = new ArrayList<>(4);
    public boolean m0 = true;

    @Override // b.f.a.h.d
    public void a(b.f.a.e eVar) {
        c[] cVarArr;
        boolean z;
        b.f.a.g gVar;
        c cVar;
        int i;
        int i2;
        d.a aVar = d.a.MATCH_CONSTRAINT;
        d.a aVar2 = d.a.WRAP_CONTENT;
        c[] cVarArr2 = this.A;
        cVarArr2[0] = this.s;
        cVarArr2[2] = this.t;
        cVarArr2[1] = this.u;
        cVarArr2[3] = this.v;
        int i3 = 0;
        while (true) {
            cVarArr = this.A;
            if (i3 >= cVarArr.length) {
                break;
            }
            cVarArr[i3].i = eVar.l(cVarArr[i3]);
            i3++;
        }
        int i4 = this.k0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        c cVar2 = cVarArr[i4];
        for (int i5 = 0; i5 < this.j0; i5++) {
            d dVar = this.i0[i5];
            if ((this.m0 || dVar.b()) && ((((i = this.k0) == 0 || i == 1) && dVar.i() == aVar) || (((i2 = this.k0) == 2 || i2 == 3) && dVar.m() == aVar))) {
                z = true;
                break;
            }
        }
        z = false;
        int i6 = this.k0;
        if (i6 == 0 || i6 == 1 ? this.D.i() == aVar2 : this.D.m() == aVar2) {
            z = false;
        }
        for (int i7 = 0; i7 < this.j0; i7++) {
            d dVar2 = this.i0[i7];
            if (this.m0 || dVar2.b()) {
                b.f.a.g l = eVar.l(dVar2.A[this.k0]);
                c[] cVarArr3 = dVar2.A;
                int i8 = this.k0;
                cVarArr3[i8].i = l;
                if (i8 == 0 || i8 == 2) {
                    b.f.a.g gVar2 = cVar2.i;
                    b.f.a.b m = eVar.m();
                    b.f.a.g n = eVar.n();
                    n.f660c = 0;
                    m.e(gVar2, l, n, 0);
                    if (z) {
                        m.f649c.h(eVar.k(1, null), (int) (m.f649c.c(n) * (-1.0f)));
                    }
                    eVar.c(m);
                } else {
                    b.f.a.g gVar3 = cVar2.i;
                    b.f.a.b m2 = eVar.m();
                    b.f.a.g n2 = eVar.n();
                    n2.f660c = 0;
                    m2.d(gVar3, l, n2, 0);
                    if (z) {
                        m2.f649c.h(eVar.k(1, null), (int) (m2.f649c.c(n2) * (-1.0f)));
                    }
                    eVar.c(m2);
                }
            }
        }
        int i9 = this.k0;
        if (i9 == 0) {
            eVar.d(this.u.i, this.s.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.s.i;
            cVar = this.D.u;
        } else if (i9 == 1) {
            eVar.d(this.s.i, this.u.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.s.i;
            cVar = this.D.s;
        } else if (i9 == 2) {
            eVar.d(this.v.i, this.t.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.t.i;
            cVar = this.D.v;
        } else {
            if (i9 != 3) {
                return;
            }
            eVar.d(this.t.i, this.v.i, 0, 6);
            if (z) {
                return;
            }
            gVar = this.t.i;
            cVar = this.D.t;
        }
        eVar.d(gVar, cVar.i, 0, 5);
    }

    @Override // b.f.a.h.d
    public boolean b() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b A[SYNTHETIC] */
    @Override // b.f.a.h.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(int r8) {
        /*
            r7 = this;
            b.f.a.h.d r8 = r7.D
            if (r8 != 0) goto L5
            return
        L5:
            b.f.a.h.e r8 = (b.f.a.h.e) r8
            r0 = 2
            boolean r8 = r8.I(r0)
            if (r8 != 0) goto Lf
            return
        Lf:
            int r8 = r7.k0
            r1 = 3
            r2 = 1
            if (r8 == 0) goto L27
            if (r8 == r2) goto L24
            if (r8 == r0) goto L21
            if (r8 == r1) goto L1c
            return
        L1c:
            b.f.a.h.c r3 = r7.v
        L1e:
            b.f.a.h.j r3 = r3.f666a
            goto L2a
        L21:
            b.f.a.h.c r3 = r7.t
            goto L1e
        L24:
            b.f.a.h.c r3 = r7.u
            goto L1e
        L27:
            b.f.a.h.c r3 = r7.s
            goto L1e
        L2a:
            r4 = 5
            r3.h = r4
            r4 = 0
            r5 = 0
            if (r8 == 0) goto L3e
            if (r8 != r2) goto L34
            goto L3e
        L34:
            b.f.a.h.c r8 = r7.s
            b.f.a.h.j r8 = r8.f666a
            r8.j(r5, r4)
            b.f.a.h.c r8 = r7.u
            goto L47
        L3e:
            b.f.a.h.c r8 = r7.t
            b.f.a.h.j r8 = r8.f666a
            r8.j(r5, r4)
            b.f.a.h.c r8 = r7.v
        L47:
            b.f.a.h.j r8 = r8.f666a
            r8.j(r5, r4)
            java.util.ArrayList<b.f.a.h.j> r8 = r7.l0
            r8.clear()
            r8 = 0
        L52:
            int r4 = r7.j0
            if (r8 >= r4) goto L8e
            b.f.a.h.d[] r4 = r7.i0
            r4 = r4[r8]
            boolean r6 = r7.m0
            if (r6 != 0) goto L65
            boolean r6 = r4.b()
            if (r6 != 0) goto L65
            goto L8b
        L65:
            int r6 = r7.k0
            if (r6 == 0) goto L7c
            if (r6 == r2) goto L79
            if (r6 == r0) goto L76
            if (r6 == r1) goto L71
            r4 = r5
            goto L7f
        L71:
            b.f.a.h.c r4 = r4.v
        L73:
            b.f.a.h.j r4 = r4.f666a
            goto L7f
        L76:
            b.f.a.h.c r4 = r4.t
            goto L73
        L79:
            b.f.a.h.c r4 = r4.u
            goto L73
        L7c:
            b.f.a.h.c r4 = r4.s
            goto L73
        L7f:
            if (r4 == 0) goto L8b
            java.util.ArrayList<b.f.a.h.j> r6 = r7.l0
            r6.add(r4)
            java.util.HashSet<b.f.a.h.l> r4 = r4.f684a
            r4.add(r3)
        L8b:
            int r8 = r8 + 1
            goto L52
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.h.a.c(int):void");
    }

    @Override // b.f.a.h.d
    public void s() {
        super.s();
        this.l0.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    @Override // b.f.a.h.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u() {
        /*
            r11 = this;
            int r0 = r11.k0
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L20
            if (r0 == r4) goto L1a
            if (r0 == r3) goto L15
            if (r0 == r2) goto L12
            return
        L12:
            b.f.a.h.c r0 = r11.v
            goto L1c
        L15:
            b.f.a.h.c r0 = r11.t
        L17:
            b.f.a.h.j r0 = r0.f666a
            goto L23
        L1a:
            b.f.a.h.c r0 = r11.u
        L1c:
            b.f.a.h.j r0 = r0.f666a
            r1 = 0
            goto L23
        L20:
            b.f.a.h.c r0 = r11.s
            goto L17
        L23:
            java.util.ArrayList<b.f.a.h.j> r5 = r11.l0
            int r5 = r5.size()
            r6 = 0
            r7 = 0
        L2b:
            if (r7 >= r5) goto L55
            java.util.ArrayList<b.f.a.h.j> r8 = r11.l0
            java.lang.Object r8 = r8.get(r7)
            b.f.a.h.j r8 = (b.f.a.h.j) r8
            int r9 = r8.f685b
            if (r9 == r4) goto L3a
            return
        L3a:
            int r9 = r11.k0
            if (r9 == 0) goto L48
            if (r9 != r3) goto L41
            goto L48
        L41:
            float r9 = r8.g
            int r10 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r10 <= 0) goto L52
            goto L4e
        L48:
            float r9 = r8.g
            int r10 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r10 >= 0) goto L52
        L4e:
            b.f.a.h.j r1 = r8.f
            r6 = r1
            r1 = r9
        L52:
            int r7 = r7 + 1
            goto L2b
        L55:
            r0.f = r6
            r0.g = r1
            r0.a()
            int r0 = r11.k0
            if (r0 == 0) goto L70
            if (r0 == r4) goto L6d
            if (r0 == r3) goto L6a
            if (r0 == r2) goto L67
            return
        L67:
            b.f.a.h.c r0 = r11.t
            goto L72
        L6a:
            b.f.a.h.c r0 = r11.v
            goto L72
        L6d:
            b.f.a.h.c r0 = r11.s
            goto L72
        L70:
            b.f.a.h.c r0 = r11.u
        L72:
            b.f.a.h.j r0 = r0.f666a
            r0.j(r6, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.h.a.u():void");
    }
}

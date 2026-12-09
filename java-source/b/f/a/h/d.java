package b.f.a.h;

import androidx.recyclerview.widget.RecyclerView;
import b.f.a.h.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d {
    public c[] A;
    public ArrayList<c> B;
    public a[] C;
    public d D;
    public int E;
    public int F;
    public float G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public float W;
    public Object X;
    public int Y;
    public String Z;
    public boolean a0;
    public boolean b0;

    /* renamed from: c, reason: collision with root package name */
    public k f675c;
    public boolean c0;
    public k d;
    public int d0;
    public int e0;
    public float[] f0;
    public d[] g0;
    public d[] h0;
    public c z;

    /* renamed from: a, reason: collision with root package name */
    public int f673a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f674b = -1;
    public int e = 0;
    public int f = 0;
    public int[] g = new int[2];
    public int h = 0;
    public int i = 0;
    public float j = 1.0f;
    public int k = 0;
    public int l = 0;
    public float m = 1.0f;
    public int n = -1;
    public float o = 1.0f;
    public f p = null;
    public int[] q = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float r = 0.0f;
    public c s = new c(this, c.b.LEFT);
    public c t = new c(this, c.b.TOP);
    public c u = new c(this, c.b.RIGHT);
    public c v = new c(this, c.b.BOTTOM);
    public c w = new c(this, c.b.BASELINE);
    public c x = new c(this, c.b.CENTER_X);
    public c y = new c(this, c.b.CENTER_Y);

    public enum a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public d() {
        c cVar = new c(this, c.b.CENTER);
        this.z = cVar;
        this.A = new c[]{this.s, this.u, this.t, this.v, this.w, cVar};
        ArrayList<c> arrayList = new ArrayList<>();
        this.B = arrayList;
        a aVar = a.FIXED;
        this.C = new a[]{aVar, aVar};
        this.D = null;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.V = 0.5f;
        this.W = 0.5f;
        this.Y = 0;
        this.Z = null;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = new float[]{-1.0f, -1.0f};
        this.g0 = new d[]{null, null};
        this.h0 = new d[]{null, null};
        arrayList.add(this.s);
        this.B.add(this.t);
        this.B.add(this.u);
        this.B.add(this.v);
        this.B.add(this.x);
        this.B.add(this.y);
        this.B.add(this.z);
        this.B.add(this.w);
    }

    public void A(int i, int i2) {
        this.J = i;
        int i3 = i2 - i;
        this.F = i3;
        int i4 = this.S;
        if (i3 < i4) {
            this.F = i4;
        }
    }

    public void B(a aVar) {
        this.C[1] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            w(this.U);
        }
    }

    public void C(int i) {
        this.E = i;
        int i2 = this.R;
        if (i < i2) {
            this.E = i2;
        }
    }

    public void D() {
        int i = this.I;
        int i2 = this.J;
        this.M = i;
        this.N = i2;
    }

    public void E(b.f.a.e eVar) {
        int i;
        int i2;
        int o = eVar.o(this.s);
        int o2 = eVar.o(this.t);
        int o3 = eVar.o(this.u);
        int o4 = eVar.o(this.v);
        int i3 = o4 - o2;
        if (o3 - o < 0 || i3 < 0 || o == Integer.MIN_VALUE || o == Integer.MAX_VALUE || o2 == Integer.MIN_VALUE || o2 == Integer.MAX_VALUE || o3 == Integer.MIN_VALUE || o3 == Integer.MAX_VALUE || o4 == Integer.MIN_VALUE || o4 == Integer.MAX_VALUE) {
            o4 = 0;
            o = 0;
            o2 = 0;
            o3 = 0;
        }
        int i4 = o3 - o;
        int i5 = o4 - o2;
        this.I = o;
        this.J = o2;
        if (this.Y == 8) {
            this.E = 0;
            this.F = 0;
            return;
        }
        a[] aVarArr = this.C;
        a aVar = aVarArr[0];
        a aVar2 = a.FIXED;
        if (aVar == aVar2 && i4 < (i2 = this.E)) {
            i4 = i2;
        }
        if (aVarArr[1] == aVar2 && i5 < (i = this.F)) {
            i5 = i;
        }
        this.E = i4;
        this.F = i5;
        int i6 = this.S;
        if (i5 < i6) {
            this.F = i6;
        }
        int i7 = this.R;
        if (i4 < i7) {
            this.E = i7;
        }
        this.b0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0334 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(b.f.a.e r42) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.h.d.a(b.f.a.e):void");
    }

    public boolean b() {
        return this.Y != 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01d2, code lost:
    
        if (r9 != false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e8, code lost:
    
        r7.d = r4;
        r7.e = r1;
        r4.f684a.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01df, code lost:
    
        r7.h(r4, 1, k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01dd, code lost:
    
        if (r9 != false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        if (r9 != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        r6.d = r3;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011f, code lost:
    
        r6.e = r2;
        r3.f684a.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010f, code lost:
    
        r6.h(r3, 1, l());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        if (r9 != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fe, code lost:
    
        if (r9 != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0118, code lost:
    
        r2 = n();
        r6.d = r3;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010d, code lost:
    
        if (r9 != false) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(int r18) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.h.d.c(int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x019a, code lost:
    
        if (r25 != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a3, code lost:
    
        r24.f(r27, r3, 0, 5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a1, code lost:
    
        if (r25 != false) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0293 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x028f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(b.f.a.e r24, boolean r25, b.f.a.g r26, b.f.a.g r27, b.f.a.h.d.a r28, boolean r29, b.f.a.h.c r30, b.f.a.h.c r31, int r32, int r33, int r34, int r35, float r36, boolean r37, boolean r38, int r39, int r40, int r41, float r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.h.d.d(b.f.a.e, boolean, b.f.a.g, b.f.a.g, b.f.a.h.d$a, boolean, b.f.a.h.c, b.f.a.h.c, int, int, int, int, float, boolean, boolean, int, int, int, float, boolean):void");
    }

    public void e(b.f.a.e eVar) {
        eVar.l(this.s);
        eVar.l(this.t);
        eVar.l(this.u);
        eVar.l(this.v);
        if (this.Q > 0) {
            eVar.l(this.w);
        }
    }

    public c f(c.b bVar) {
        switch (bVar.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.s;
            case RecyclerView.SCROLL_STATE_SETTLING /* 2 */:
                return this.t;
            case 3:
                return this.u;
            case 4:
                return this.v;
            case 5:
                return this.w;
            case 6:
                return this.z;
            case 7:
                return this.x;
            case 8:
                return this.y;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public a g(int i) {
        if (i == 0) {
            return i();
        }
        if (i == 1) {
            return m();
        }
        return null;
    }

    public int h() {
        if (this.Y == 8) {
            return 0;
        }
        return this.F;
    }

    public a i() {
        return this.C[0];
    }

    public int j(int i) {
        if (i == 0) {
            return n();
        }
        if (i == 1) {
            return h();
        }
        return 0;
    }

    public k k() {
        if (this.d == null) {
            this.d = new k();
        }
        return this.d;
    }

    public k l() {
        if (this.f675c == null) {
            this.f675c = new k();
        }
        return this.f675c;
    }

    public a m() {
        return this.C[1];
    }

    public int n() {
        if (this.Y == 8) {
            return 0;
        }
        return this.E;
    }

    public void o(c.b bVar, d dVar, c.b bVar2, int i, int i2) {
        f(bVar).a(dVar.f(bVar2), i, i2, c.a.STRONG, 0, true);
    }

    public final boolean p(int i) {
        int i2 = i * 2;
        c[] cVarArr = this.A;
        if (cVarArr[i2].d != null && cVarArr[i2].d.d != cVarArr[i2]) {
            int i3 = i2 + 1;
            if (cVarArr[i3].d != null && cVarArr[i3].d.d == cVarArr[i3]) {
                return true;
            }
        }
        return false;
    }

    public boolean q() {
        return this.s.f666a.f685b == 1 && this.u.f666a.f685b == 1 && this.t.f666a.f685b == 1 && this.v.f666a.f685b == 1;
    }

    public void r() {
        this.s.d();
        this.t.d();
        this.u.d();
        this.v.d();
        this.w.d();
        this.x.d();
        this.y.d();
        this.z.d();
        this.D = null;
        this.r = 0.0f;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.J = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0.5f;
        this.W = 0.5f;
        a[] aVarArr = this.C;
        a aVar = a.FIXED;
        aVarArr[0] = aVar;
        aVarArr[1] = aVar;
        this.X = null;
        this.Y = 0;
        this.d0 = 0;
        this.e0 = 0;
        float[] fArr = this.f0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f673a = -1;
        this.f674b = -1;
        int[] iArr = this.q;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.e = 0;
        this.f = 0;
        this.j = 1.0f;
        this.m = 1.0f;
        this.i = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.h = 0;
        this.k = 0;
        this.n = -1;
        this.o = 1.0f;
        k kVar = this.f675c;
        if (kVar != null) {
            kVar.f685b = 0;
            kVar.f684a.clear();
            kVar.f683c = 0.0f;
        }
        k kVar2 = this.d;
        if (kVar2 != null) {
            kVar2.f685b = 0;
            kVar2.f684a.clear();
            kVar2.f683c = 0.0f;
        }
        this.p = null;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
    }

    public void s() {
        for (int i = 0; i < 6; i++) {
            this.A[i].f666a.i();
        }
    }

    public void t(b.f.a.c cVar) {
        this.s.e();
        this.t.e();
        this.u.e();
        this.v.e();
        this.w.e();
        this.z.e();
        this.x.e();
        this.y.e();
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("");
        e.append(this.Z != null ? c.a.a.a.a.q(c.a.a.a.a.e("id: "), this.Z, " ") : "");
        e.append("(");
        e.append(this.I);
        e.append(", ");
        e.append(this.J);
        e.append(") - (");
        e.append(this.E);
        e.append(" x ");
        e.append(this.F);
        e.append(") wrap: (");
        e.append(this.T);
        e.append(" x ");
        e.append(this.U);
        e.append(")");
        return e.toString();
    }

    public void u() {
    }

    public void v(int i, int i2, int i3) {
        if (i3 == 0) {
            this.I = i;
            int i4 = i2 - i;
            this.E = i4;
            int i5 = this.R;
            if (i4 < i5) {
                this.E = i5;
            }
        } else if (i3 == 1) {
            this.J = i;
            int i6 = i2 - i;
            this.F = i6;
            int i7 = this.S;
            if (i6 < i7) {
                this.F = i7;
            }
        }
        this.b0 = true;
    }

    public void w(int i) {
        this.F = i;
        int i2 = this.S;
        if (i < i2) {
            this.F = i2;
        }
    }

    public void x(int i, int i2) {
        this.I = i;
        int i3 = i2 - i;
        this.E = i3;
        int i4 = this.R;
        if (i3 < i4) {
            this.E = i4;
        }
    }

    public void y(a aVar) {
        this.C[0] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            C(this.T);
        }
    }

    public void z(int i, int i2) {
        this.O = i;
        this.P = i2;
    }
}

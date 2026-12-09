package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import b.t.b.m;
import b.t.b.o;
import b.t.b.t;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    public int A;
    public d B;
    public final a C;
    public final b D;
    public int E;
    public int[] F;
    public int r;
    public c s;
    public t t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public t f186a;

        /* renamed from: b, reason: collision with root package name */
        public int f187b;

        /* renamed from: c, reason: collision with root package name */
        public int f188c;
        public boolean d;
        public boolean e;

        public a() {
            d();
        }

        public void a() {
            this.f188c = this.d ? this.f186a.g() : this.f186a.k();
        }

        public void b(View view, int i) {
            if (this.d) {
                this.f188c = this.f186a.m() + this.f186a.b(view);
            } else {
                this.f188c = this.f186a.e(view);
            }
            this.f187b = i;
        }

        public void c(View view, int i) {
            int min;
            int m = this.f186a.m();
            if (m >= 0) {
                b(view, i);
                return;
            }
            this.f187b = i;
            if (this.d) {
                int g = (this.f186a.g() - m) - this.f186a.b(view);
                this.f188c = this.f186a.g() - g;
                if (g <= 0) {
                    return;
                }
                int c2 = this.f188c - this.f186a.c(view);
                int k = this.f186a.k();
                int min2 = c2 - (Math.min(this.f186a.e(view) - k, 0) + k);
                if (min2 >= 0) {
                    return;
                }
                min = Math.min(g, -min2) + this.f188c;
            } else {
                int e = this.f186a.e(view);
                int k2 = e - this.f186a.k();
                this.f188c = e;
                if (k2 <= 0) {
                    return;
                }
                int g2 = (this.f186a.g() - Math.min(0, (this.f186a.g() - m) - this.f186a.b(view))) - (this.f186a.c(view) + e);
                if (g2 >= 0) {
                    return;
                } else {
                    min = this.f188c - Math.min(k2, -g2);
                }
            }
            this.f188c = min;
        }

        public void d() {
            this.f187b = -1;
            this.f188c = RecyclerView.UNDEFINED_DURATION;
            this.d = false;
            this.e = false;
        }

        public String toString() {
            StringBuilder e = c.a.a.a.a.e("AnchorInfo{mPosition=");
            e.append(this.f187b);
            e.append(", mCoordinate=");
            e.append(this.f188c);
            e.append(", mLayoutFromEnd=");
            e.append(this.d);
            e.append(", mValid=");
            e.append(this.e);
            e.append('}');
            return e.toString();
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f189a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f190b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f191c;
        public boolean d;
    }

    public static class c {

        /* renamed from: b, reason: collision with root package name */
        public int f193b;

        /* renamed from: c, reason: collision with root package name */
        public int f194c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int j;
        public boolean l;

        /* renamed from: a, reason: collision with root package name */
        public boolean f192a = true;
        public int h = 0;
        public int i = 0;
        public List<RecyclerView.d0> k = null;

        public void a(View view) {
            int a2;
            int size = this.k.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.k.get(i2).f205a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (a2 = (pVar.a() - this.d) * this.e) >= 0 && a2 < i) {
                    view2 = view3;
                    if (a2 == 0) {
                        break;
                    } else {
                        i = a2;
                    }
                }
            }
            this.d = view2 == null ? -1 : ((RecyclerView.p) view2.getLayoutParams()).a();
        }

        public boolean b(RecyclerView.a0 a0Var) {
            int i = this.d;
            return i >= 0 && i < a0Var.b();
        }

        public View c(RecyclerView.v vVar) {
            List<RecyclerView.d0> list = this.k;
            if (list == null) {
                View view = vVar.k(this.d, false, RecyclerView.FOREVER_NS).f205a;
                this.d += this.e;
                return view;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view2 = this.k.get(i).f205a;
                RecyclerView.p pVar = (RecyclerView.p) view2.getLayoutParams();
                if (!pVar.c() && this.d == pVar.a()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        public int f195b;

        /* renamed from: c, reason: collision with root package name */
        public int f196c;
        public boolean d;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public d[] newArray(int i) {
                return new d[i];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f195b = parcel.readInt();
            this.f196c = parcel.readInt();
            this.d = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f195b = dVar.f195b;
            this.f196c = dVar.f196c;
            this.d = dVar.d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean j() {
            return this.f195b >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f195b);
            parcel.writeInt(this.f196c);
            parcel.writeInt(this.d ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i, boolean z) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = RecyclerView.UNDEFINED_DURATION;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        A1(i);
        d(null);
        if (z == this.v) {
            return;
        }
        this.v = z;
        I0();
    }

    public LinearLayoutManager(Context context) {
        this(1, false);
    }

    public void A1(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(c.a.a.a.a.l("invalid orientation:", i));
        }
        d(null);
        if (i != this.r || this.t == null) {
            t a2 = t.a(this, i);
            this.t = a2;
            this.C.f186a = a2;
            this.r = i;
            I0();
        }
    }

    public void B1(boolean z) {
        d(null);
        if (this.x == z) {
            return;
        }
        this.x = z;
        I0();
    }

    public final void C1(int i, int i2, boolean z, RecyclerView.a0 a0Var) {
        int k;
        this.s.l = x1();
        this.s.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        X0(a0Var, iArr);
        int max = Math.max(0, this.F[0]);
        int max2 = Math.max(0, this.F[1]);
        boolean z2 = i == 1;
        c cVar = this.s;
        int i3 = z2 ? max2 : max;
        cVar.h = i3;
        if (!z2) {
            max = max2;
        }
        cVar.i = max;
        if (z2) {
            cVar.h = this.t.h() + i3;
            View q1 = q1();
            c cVar2 = this.s;
            cVar2.e = this.w ? -1 : 1;
            int P = P(q1);
            c cVar3 = this.s;
            cVar2.d = P + cVar3.e;
            cVar3.f193b = this.t.b(q1);
            k = this.t.b(q1) - this.t.g();
        } else {
            View r1 = r1();
            c cVar4 = this.s;
            cVar4.h = this.t.k() + cVar4.h;
            c cVar5 = this.s;
            cVar5.e = this.w ? 1 : -1;
            int P2 = P(r1);
            c cVar6 = this.s;
            cVar5.d = P2 + cVar6.e;
            cVar6.f193b = this.t.e(r1);
            k = (-this.t.e(r1)) + this.t.k();
        }
        c cVar7 = this.s;
        cVar7.f194c = i2;
        if (z) {
            cVar7.f194c = i2 - k;
        }
        cVar7.g = k;
    }

    public final void D1(int i, int i2) {
        this.s.f194c = this.t.g() - i2;
        c cVar = this.s;
        cVar.e = this.w ? -1 : 1;
        cVar.d = i;
        cVar.f = 1;
        cVar.f193b = i2;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
    }

    public final void E1(int i, int i2) {
        this.s.f194c = i2 - this.t.k();
        c cVar = this.s;
        cVar.d = i;
        cVar.e = this.w ? 1 : -1;
        cVar.f = -1;
        cVar.f193b = i2;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int J0(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.r == 1) {
            return 0;
        }
        return z1(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void K0(int i) {
        this.z = i;
        this.A = RecyclerView.UNDEFINED_DURATION;
        d dVar = this.B;
        if (dVar != null) {
            dVar.f195b = -1;
        }
        I0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int L0(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.r == 0) {
            return 0;
        }
        return z1(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean S0() {
        boolean z;
        if (this.o != 1073741824 && this.n != 1073741824) {
            int y = y();
            int i = 0;
            while (true) {
                if (i >= y) {
                    z = false;
                    break;
                }
                ViewGroup.LayoutParams layoutParams = x(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean U() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.f238a = i;
        V0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean W0() {
        return this.B == null && this.u == this.x;
    }

    public void X0(RecyclerView.a0 a0Var, int[] iArr) {
        int i;
        int l = a0Var.f198a != -1 ? this.t.l() : 0;
        if (this.s.f == -1) {
            i = 0;
        } else {
            i = l;
            l = 0;
        }
        iArr[0] = l;
        iArr[1] = i;
    }

    public void Y0(RecyclerView.a0 a0Var, c cVar, RecyclerView.o.c cVar2) {
        int i = cVar.d;
        if (i < 0 || i >= a0Var.b()) {
            return;
        }
        ((m.b) cVar2).a(i, Math.max(0, cVar.g));
    }

    public final int Z0(RecyclerView.a0 a0Var) {
        if (y() == 0) {
            return 0;
        }
        d1();
        return b.s.m.d(a0Var, this.t, h1(!this.y, true), g1(!this.y, true), this, this.y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i) {
        if (y() == 0) {
            return null;
        }
        int i2 = (i < P(x(0))) != this.w ? -1 : 1;
        return this.r == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final int a1(RecyclerView.a0 a0Var) {
        if (y() == 0) {
            return 0;
        }
        d1();
        return b.s.m.e(a0Var, this.t, h1(!this.y, true), g1(!this.y, true), this, this.y, this.w);
    }

    public final int b1(RecyclerView.a0 a0Var) {
        if (y() == 0) {
            return 0;
        }
        d1();
        return b.s.m.f(a0Var, this.t, h1(!this.y, true), g1(!this.y, true), this, this.y);
    }

    public int c1(int i) {
        if (i == 1) {
            return (this.r != 1 && s1()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.r != 1 && s1()) ? -1 : 1;
        }
        if (i == 17) {
            if (this.r == 0) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 33) {
            if (this.r == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 66) {
            if (this.r == 0) {
                return 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 130 && this.r == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.f219b) == null) {
            return;
        }
        recyclerView.assertNotInLayoutOrScroll(str);
    }

    public void d1() {
        if (this.s == null) {
            this.s = new c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean e() {
        return this.r == 0;
    }

    public int e1(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z) {
        int i = cVar.f194c;
        int i2 = cVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.g = i2 + i;
            }
            v1(vVar, cVar);
        }
        int i3 = cVar.f194c + cVar.h;
        b bVar = this.D;
        while (true) {
            if ((!cVar.l && i3 <= 0) || !cVar.b(a0Var)) {
                break;
            }
            bVar.f189a = 0;
            bVar.f190b = false;
            bVar.f191c = false;
            bVar.d = false;
            t1(vVar, a0Var, cVar, bVar);
            if (!bVar.f190b) {
                int i4 = cVar.f193b;
                int i5 = bVar.f189a;
                cVar.f193b = (cVar.f * i5) + i4;
                if (!bVar.f191c || cVar.k != null || !a0Var.g) {
                    cVar.f194c -= i5;
                    i3 -= i5;
                }
                int i6 = cVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    cVar.g = i7;
                    int i8 = cVar.f194c;
                    if (i8 < 0) {
                        cVar.g = i7 + i8;
                    }
                    v1(vVar, cVar);
                }
                if (z && bVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f194c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean f() {
        return this.r == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f0(RecyclerView recyclerView, RecyclerView.v vVar) {
        e0();
    }

    public final View f1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return n1(vVar, a0Var, 0, y(), a0Var.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View g0(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int c1;
        y1();
        if (y() == 0 || (c1 = c1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        d1();
        C1(c1, (int) (this.t.l() * 0.33333334f), false, a0Var);
        c cVar = this.s;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
        cVar.f192a = false;
        e1(vVar, cVar, a0Var, true);
        View l1 = c1 == -1 ? this.w ? l1(y() - 1, -1) : l1(0, y()) : this.w ? l1(0, y()) : l1(y() - 1, -1);
        View r1 = c1 == -1 ? r1() : q1();
        if (!r1.hasFocusable()) {
            return l1;
        }
        if (l1 == null) {
            return null;
        }
        return r1;
    }

    public View g1(boolean z, boolean z2) {
        int y;
        int i;
        if (this.w) {
            y = 0;
            i = y();
        } else {
            y = y() - 1;
            i = -1;
        }
        return m1(y, i, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h0(AccessibilityEvent accessibilityEvent) {
        RecyclerView.v vVar = this.f219b.mRecycler;
        i0(accessibilityEvent);
        if (y() > 0) {
            accessibilityEvent.setFromIndex(i1());
            accessibilityEvent.setToIndex(k1());
        }
    }

    public View h1(boolean z, boolean z2) {
        int i;
        int y;
        if (this.w) {
            i = y() - 1;
            y = -1;
        } else {
            i = 0;
            y = y();
        }
        return m1(i, y, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        if (this.r != 0) {
            i = i2;
        }
        if (y() == 0 || i == 0) {
            return;
        }
        d1();
        C1(i > 0 ? 1 : -1, Math.abs(i), true, a0Var);
        Y0(a0Var, this.s, cVar);
    }

    public int i1() {
        View m1 = m1(0, y(), false, true);
        if (m1 == null) {
            return -1;
        }
        return P(m1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void j(int i, RecyclerView.o.c cVar) {
        boolean z;
        int i2;
        d dVar = this.B;
        if (dVar == null || !dVar.j()) {
            y1();
            z = this.w;
            i2 = this.z;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            d dVar2 = this.B;
            z = dVar2.d;
            i2 = dVar2.f195b;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.E && i2 >= 0 && i2 < i; i4++) {
            ((m.b) cVar).a(i2, 0);
            i2 += i3;
        }
    }

    public final View j1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return n1(vVar, a0Var, y() - 1, -1, a0Var.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int k(RecyclerView.a0 a0Var) {
        return Z0(a0Var);
    }

    public int k1() {
        View m1 = m1(y() - 1, -1, false, true);
        if (m1 == null) {
            return -1;
        }
        return P(m1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int l(RecyclerView.a0 a0Var) {
        return a1(a0Var);
    }

    public View l1(int i, int i2) {
        int i3;
        int i4;
        d1();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return x(i);
        }
        if (this.t.e(x(i)) < this.t.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return (this.r == 0 ? this.e : this.f).a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int m(RecyclerView.a0 a0Var) {
        return b1(a0Var);
    }

    public View m1(int i, int i2, boolean z, boolean z2) {
        d1();
        return (this.r == 0 ? this.e : this.f).a(i, i2, z ? 24579 : 320, z2 ? 320 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int n(RecyclerView.a0 a0Var) {
        return Z0(a0Var);
    }

    public View n1(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, int i2, int i3) {
        d1();
        int k = this.t.k();
        int g = this.t.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View x = x(i);
            int P = P(x);
            if (P >= 0 && P < i3) {
                if (((RecyclerView.p) x.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = x;
                    }
                } else {
                    if (this.t.e(x) < g && this.t.b(x) >= k) {
                        return x;
                    }
                    if (view == null) {
                        view = x;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int o(RecyclerView.a0 a0Var) {
        return a1(a0Var);
    }

    public final int o1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int g;
        int g2 = this.t.g() - i;
        if (g2 <= 0) {
            return 0;
        }
        int i2 = -z1(-g2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (g = this.t.g() - i3) <= 0) {
            return i2;
        }
        this.t.p(g);
        return g + i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int p(RecyclerView.a0 a0Var) {
        return b1(a0Var);
    }

    public final int p1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int k;
        int k2 = i - this.t.k();
        if (k2 <= 0) {
            return 0;
        }
        int i2 = -z1(k2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (k = i3 - this.t.k()) <= 0) {
            return i2;
        }
        this.t.p(-k);
        return i2 - k;
    }

    public final View q1() {
        return x(this.w ? 0 : y() - 1);
    }

    public final View r1() {
        return x(this.w ? y() - 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0222  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s0(androidx.recyclerview.widget.RecyclerView.v r17, androidx.recyclerview.widget.RecyclerView.a0 r18) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.s0(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0):void");
    }

    public boolean s1() {
        return I() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View t(int i) {
        int y = y();
        if (y == 0) {
            return null;
        }
        int P = i - P(x(0));
        if (P >= 0 && P < y) {
            View x = x(P);
            if (P(x) == i) {
                return x;
            }
        }
        return super.t(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void t0(RecyclerView.a0 a0Var) {
        this.B = null;
        this.z = -1;
        this.A = RecyclerView.UNDEFINED_DURATION;
        this.C.d();
    }

    public void t1(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int d2;
        View c2 = cVar.c(vVar);
        if (c2 == null) {
            bVar.f190b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) c2.getLayoutParams();
        if (cVar.k == null) {
            if (this.w == (cVar.f == -1)) {
                c(c2, -1, false);
            } else {
                c(c2, 0, false);
            }
        } else {
            if (this.w == (cVar.f == -1)) {
                c(c2, -1, true);
            } else {
                c(c2, 0, true);
            }
        }
        RecyclerView.p pVar2 = (RecyclerView.p) c2.getLayoutParams();
        Rect itemDecorInsetsForChild = this.f219b.getItemDecorInsetsForChild(c2);
        int i5 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + 0;
        int i6 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + 0;
        int z = RecyclerView.o.z(this.p, this.n, N() + M() + ((ViewGroup.MarginLayoutParams) pVar2).leftMargin + ((ViewGroup.MarginLayoutParams) pVar2).rightMargin + i5, ((ViewGroup.MarginLayoutParams) pVar2).width, e());
        int z2 = RecyclerView.o.z(this.q, this.o, L() + O() + ((ViewGroup.MarginLayoutParams) pVar2).topMargin + ((ViewGroup.MarginLayoutParams) pVar2).bottomMargin + i6, ((ViewGroup.MarginLayoutParams) pVar2).height, f());
        if (R0(c2, z, z2, pVar2)) {
            c2.measure(z, z2);
        }
        bVar.f189a = this.t.c(c2);
        if (this.r == 1) {
            if (s1()) {
                d2 = this.p - N();
                i4 = d2 - this.t.d(c2);
            } else {
                i4 = M();
                d2 = this.t.d(c2) + i4;
            }
            int i7 = cVar.f;
            int i8 = cVar.f193b;
            if (i7 == -1) {
                i3 = i8;
                i2 = d2;
                i = i8 - bVar.f189a;
            } else {
                i = i8;
                i2 = d2;
                i3 = bVar.f189a + i8;
            }
        } else {
            int O = O();
            int d3 = this.t.d(c2) + O;
            int i9 = cVar.f;
            int i10 = cVar.f193b;
            if (i9 == -1) {
                i2 = i10;
                i = O;
                i3 = d3;
                i4 = i10 - bVar.f189a;
            } else {
                i = O;
                i2 = bVar.f189a + i10;
                i3 = d3;
                i4 = i10;
            }
        }
        Y(c2, i4, i, i2, i3);
        if (pVar.c() || pVar.b()) {
            bVar.f191c = true;
        }
        bVar.d = c2.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p u() {
        return new RecyclerView.p(-2, -2);
    }

    public void u1(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i) {
    }

    public final void v1(RecyclerView.v vVar, c cVar) {
        if (!cVar.f192a || cVar.l) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            int y = y();
            if (i < 0) {
                return;
            }
            int f = (this.t.f() - i) + i2;
            if (this.w) {
                for (int i3 = 0; i3 < y; i3++) {
                    View x = x(i3);
                    if (this.t.e(x) < f || this.t.o(x) < f) {
                        w1(vVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = y - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View x2 = x(i5);
                if (this.t.e(x2) < f || this.t.o(x2) < f) {
                    w1(vVar, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int y2 = y();
        if (!this.w) {
            for (int i7 = 0; i7 < y2; i7++) {
                View x3 = x(i7);
                if (this.t.b(x3) > i6 || this.t.n(x3) > i6) {
                    w1(vVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = y2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View x4 = x(i9);
            if (this.t.b(x4) > i6 || this.t.n(x4) > i6) {
                w1(vVar, i8, i9);
                return;
            }
        }
    }

    public final void w1(RecyclerView.v vVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                F0(i, vVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                F0(i3, vVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void x0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.B = (d) parcelable;
            I0();
        }
    }

    public boolean x1() {
        return this.t.i() == 0 && this.t.f() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable y0() {
        d dVar = this.B;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (y() > 0) {
            d1();
            boolean z = this.u ^ this.w;
            dVar2.d = z;
            if (z) {
                View q1 = q1();
                dVar2.f196c = this.t.g() - this.t.b(q1);
                dVar2.f195b = P(q1);
            } else {
                View r1 = r1();
                dVar2.f195b = P(r1);
                dVar2.f196c = this.t.e(r1) - this.t.k();
            }
        } else {
            dVar2.f195b = -1;
        }
        return dVar2;
    }

    public final void y1() {
        this.w = (this.r == 1 || !s1()) ? this.v : !this.v;
    }

    public int z1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        d1();
        this.s.f192a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        C1(i2, abs, true, a0Var);
        c cVar = this.s;
        int e1 = e1(vVar, cVar, a0Var, false) + cVar.g;
        if (e1 < 0) {
            return 0;
        }
        if (abs > e1) {
            i = i2 * e1;
        }
        this.t.p(-i);
        this.s.j = i;
        return i;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = RecyclerView.UNDEFINED_DURATION;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        RecyclerView.o.d Q = RecyclerView.o.Q(context, attributeSet, i, i2);
        A1(Q.f223a);
        boolean z = Q.f225c;
        d(null);
        if (z != this.v) {
            this.v = z;
            I0();
        }
        B1(Q.d);
    }
}

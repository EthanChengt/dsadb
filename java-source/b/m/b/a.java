package b.m.b;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import b.m.b.a0;
import b.m.b.r;
import b.o.d;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a extends a0 implements r.e {
    public final r q;
    public boolean r;
    public int s;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(b.m.b.r r3) {
        /*
            r2 = this;
            b.m.b.n r0 = r3.K()
            b.m.b.o<?> r1 = r3.n
            if (r1 == 0) goto Lf
            android.content.Context r1 = r1.f965c
            java.lang.ClassLoader r1 = r1.getClassLoader()
            goto L10
        Lf:
            r1 = 0
        L10:
            r2.<init>(r0, r1)
            r0 = -1
            r2.s = r0
            r2.q = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.m.b.a.<init>(b.m.b.r):void");
    }

    public static boolean o(a0.a aVar) {
        Fragment fragment = aVar.f908b;
        if (fragment == null || !fragment.l || fragment.G == null || fragment.A || fragment.z) {
            return false;
        }
        Fragment.a aVar2 = fragment.J;
        return false;
    }

    @Override // b.m.b.r.e
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (r.M(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        r rVar = this.q;
        if (rVar.d == null) {
            rVar.d = new ArrayList<>();
        }
        rVar.d.add(this);
        return true;
    }

    @Override // b.m.b.a0
    public int c() {
        return i(false);
    }

    @Override // b.m.b.a0
    public void d() {
        if (this.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.h = false;
        this.q.C(this, true);
    }

    @Override // b.m.b.a0
    public void e(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder e = c.a.a.a.a.e("Fragment ");
            e.append(cls.getCanonicalName());
            e.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(e.toString());
        }
        if (str != null) {
            String str2 = fragment.y;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.y + " now " + str);
            }
            fragment.y = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.w;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.w + " now " + i);
            }
            fragment.w = i;
            fragment.x = i;
        }
        b(new a0.a(i2, fragment));
        fragment.s = this.q;
    }

    @Override // b.m.b.a0
    public a0 g(Fragment fragment, d.b bVar) {
        if (fragment.s != this.q) {
            StringBuilder e = c.a.a.a.a.e("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            e.append(this.q);
            throw new IllegalArgumentException(e.toString());
        }
        d.b bVar2 = d.b.CREATED;
        if (bVar.compareTo(bVar2) >= 0) {
            b(new a0.a(10, fragment, bVar));
            return this;
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + bVar2);
    }

    public void h(int i) {
        if (this.g) {
            if (r.M(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f904a.size();
            for (int i2 = 0; i2 < size; i2++) {
                a0.a aVar = this.f904a.get(i2);
                Fragment fragment = aVar.f908b;
                if (fragment != null) {
                    fragment.r += i;
                    if (r.M(2)) {
                        StringBuilder e = c.a.a.a.a.e("Bump nesting of ");
                        e.append(aVar.f908b);
                        e.append(" to ");
                        e.append(aVar.f908b.r);
                        Log.v("FragmentManager", e.toString());
                    }
                }
            }
        }
    }

    public int i(boolean z) {
        if (this.r) {
            throw new IllegalStateException("commit already called");
        }
        if (r.M(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new b.h.i.a("FragmentManager"));
            j("  ", printWriter, true);
            printWriter.close();
        }
        this.r = true;
        this.s = this.g ? this.q.i.getAndIncrement() : -1;
        this.q.z(this, z);
        return this.s;
    }

    public void j(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.f905b != 0 || this.f906c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f905b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f906c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        if (this.f904a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f904a.size();
        for (int i = 0; i < size; i++) {
            a0.a aVar = this.f904a.get(i);
            switch (aVar.f907a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case RecyclerView.SCROLL_STATE_SETTLING /* 2 */:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    StringBuilder e = c.a.a.a.a.e("cmd=");
                    e.append(aVar.f907a);
                    str2 = e.toString();
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f908b);
            if (z) {
                if (aVar.f909c != 0 || aVar.d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f909c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.d));
                }
                if (aVar.e != 0 || aVar.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f));
                }
            }
        }
    }

    public void k() {
        int size = this.f904a.size();
        for (int i = 0; i < size; i++) {
            a0.a aVar = this.f904a.get(i);
            Fragment fragment = aVar.f908b;
            if (fragment != null) {
                int i2 = this.f;
                if (fragment.J != null || i2 != 0) {
                    fragment.f();
                    fragment.J.e = i2;
                }
            }
            switch (aVar.f907a) {
                case 1:
                    fragment.z0(aVar.f909c);
                    this.q.e0(fragment, false);
                    this.q.b(fragment);
                    break;
                case RecyclerView.SCROLL_STATE_SETTLING /* 2 */:
                default:
                    StringBuilder e = c.a.a.a.a.e("Unknown cmd: ");
                    e.append(aVar.f907a);
                    throw new IllegalArgumentException(e.toString());
                case 3:
                    fragment.z0(aVar.d);
                    this.q.Y(fragment);
                    break;
                case 4:
                    fragment.z0(aVar.d);
                    this.q.L(fragment);
                    break;
                case 5:
                    fragment.z0(aVar.f909c);
                    this.q.e0(fragment, false);
                    this.q.i0(fragment);
                    break;
                case 6:
                    fragment.z0(aVar.d);
                    this.q.i(fragment);
                    break;
                case 7:
                    fragment.z0(aVar.f909c);
                    this.q.e0(fragment, false);
                    this.q.d(fragment);
                    break;
                case 8:
                    this.q.g0(fragment);
                    break;
                case 9:
                    this.q.g0(null);
                    break;
                case 10:
                    this.q.f0(fragment, aVar.h);
                    break;
            }
            if (!this.p && aVar.f907a != 1 && fragment != null) {
                this.q.R(fragment);
            }
        }
        if (this.p) {
            return;
        }
        r rVar = this.q;
        rVar.S(rVar.m, true);
    }

    public void l(boolean z) {
        for (int size = this.f904a.size() - 1; size >= 0; size--) {
            a0.a aVar = this.f904a.get(size);
            Fragment fragment = aVar.f908b;
            if (fragment != null) {
                int i = this.f;
                int i2 = i != 4097 ? i != 4099 ? i != 8194 ? 0 : 4097 : 4099 : 8194;
                if (fragment.J != null || i2 != 0) {
                    fragment.f();
                    fragment.J.e = i2;
                }
            }
            switch (aVar.f907a) {
                case 1:
                    fragment.z0(aVar.f);
                    this.q.e0(fragment, true);
                    this.q.Y(fragment);
                    break;
                case RecyclerView.SCROLL_STATE_SETTLING /* 2 */:
                default:
                    StringBuilder e = c.a.a.a.a.e("Unknown cmd: ");
                    e.append(aVar.f907a);
                    throw new IllegalArgumentException(e.toString());
                case 3:
                    fragment.z0(aVar.e);
                    this.q.b(fragment);
                    break;
                case 4:
                    fragment.z0(aVar.e);
                    this.q.i0(fragment);
                    break;
                case 5:
                    fragment.z0(aVar.f);
                    this.q.e0(fragment, true);
                    this.q.L(fragment);
                    break;
                case 6:
                    fragment.z0(aVar.e);
                    this.q.d(fragment);
                    break;
                case 7:
                    fragment.z0(aVar.f);
                    this.q.e0(fragment, true);
                    this.q.i(fragment);
                    break;
                case 8:
                    this.q.g0(null);
                    break;
                case 9:
                    this.q.g0(fragment);
                    break;
                case 10:
                    this.q.f0(fragment, aVar.g);
                    break;
            }
            if (!this.p && aVar.f907a != 3 && fragment != null) {
                this.q.R(fragment);
            }
        }
        if (this.p || !z) {
            return;
        }
        r rVar = this.q;
        rVar.S(rVar.m, true);
    }

    public boolean m(int i) {
        int size = this.f904a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f904a.get(i2).f908b;
            int i3 = fragment != null ? fragment.x : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public boolean n(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f904a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f904a.get(i4).f908b;
            int i5 = fragment != null ? fragment.x : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.f904a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.f904a.get(i7).f908b;
                        if ((fragment2 != null ? fragment2.x : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }
}

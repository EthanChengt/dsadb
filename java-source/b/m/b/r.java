package b.m.b;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcher.LifecycleOnBackPressedCancellable;
import androidx.fragment.app.Fragment;
import b.h.f.a;
import b.m.b.a0;
import b.m.b.h0;
import b.m.b.v;
import b.o.d;
import b.p.a.b;
import com.didjdk.adbhelper.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class r {
    public ArrayList<g> A;
    public v B;

    /* renamed from: b, reason: collision with root package name */
    public boolean f970b;
    public ArrayList<b.m.b.a> d;
    public ArrayList<Fragment> e;
    public OnBackPressedDispatcher g;
    public o<?> n;
    public k o;
    public Fragment p;
    public Fragment q;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public ArrayList<b.m.b.a> x;
    public ArrayList<Boolean> y;
    public ArrayList<Fragment> z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<e> f969a = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final z f971c = new z();
    public final p f = new p(this);
    public final b.a.b h = new a(false);
    public final AtomicInteger i = new AtomicInteger();
    public ConcurrentHashMap<Fragment, HashSet<b.h.f.a>> j = new ConcurrentHashMap<>();
    public final h0.a k = new b();
    public final q l = new q(this);
    public int m = -1;
    public n r = new c();
    public Runnable C = new d();

    public class a extends b.a.b {
        public a(boolean z) {
            super(z);
        }

        @Override // b.a.b
        public void a() {
            r rVar = r.this;
            rVar.B(true);
            if (rVar.h.f280a) {
                rVar.W();
            } else {
                rVar.g.a();
            }
        }
    }

    public class b implements h0.a {
        public b() {
        }

        public void a(Fragment fragment, b.h.f.a aVar) {
            boolean z;
            synchronized (aVar) {
                z = aVar.f765a;
            }
            if (z) {
                return;
            }
            r rVar = r.this;
            HashSet<b.h.f.a> hashSet = rVar.j.get(fragment);
            if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
                rVar.j.remove(fragment);
                if (fragment.f140b < 3) {
                    rVar.h(fragment);
                    rVar.T(fragment, fragment.x());
                }
            }
        }

        public void b(Fragment fragment, b.h.f.a aVar) {
            r rVar = r.this;
            if (rVar.j.get(fragment) == null) {
                rVar.j.put(fragment, new HashSet<>());
            }
            rVar.j.get(fragment).add(aVar);
        }
    }

    public class c extends n {
        public c() {
        }

        @Override // b.m.b.n
        public Fragment a(ClassLoader classLoader, String str) {
            o<?> oVar = r.this.n;
            Context context = oVar.f965c;
            Objects.requireNonNull(oVar);
            Object obj = Fragment.U;
            try {
                return n.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e) {
                throw new Fragment.b(c.a.a.a.a.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
            } catch (InstantiationException e2) {
                throw new Fragment.b(c.a.a.a.a.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
            } catch (NoSuchMethodException e3) {
                throw new Fragment.b(c.a.a.a.a.p("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
            } catch (InvocationTargetException e4) {
                throw new Fragment.b(c.a.a.a.a.p("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r.this.B(true);
        }
    }

    public interface e {
        boolean a(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class f implements e {

        /* renamed from: a, reason: collision with root package name */
        public final int f976a;

        /* renamed from: b, reason: collision with root package name */
        public final int f977b;

        public f(String str, int i, int i2) {
            this.f976a = i;
            this.f977b = i2;
        }

        @Override // b.m.b.r.e
        public boolean a(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = r.this.q;
            if (fragment == null || this.f976a >= 0 || !fragment.j().W()) {
                return r.this.X(arrayList, arrayList2, null, this.f976a, this.f977b);
            }
            return false;
        }
    }

    public static class g implements Fragment.c {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f979a;

        /* renamed from: b, reason: collision with root package name */
        public final b.m.b.a f980b;

        /* renamed from: c, reason: collision with root package name */
        public int f981c;

        public g(b.m.b.a aVar, boolean z) {
            this.f979a = z;
            this.f980b = aVar;
        }

        public void a() {
            boolean z = this.f981c > 0;
            Iterator<Fragment> it = this.f980b.q.f971c.g().iterator();
            while (it.hasNext()) {
                it.next().A0(null);
            }
            b.m.b.a aVar = this.f980b;
            aVar.q.g(aVar, this.f979a, !z, true);
        }
    }

    public static boolean M(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public final void A(boolean z) {
        if (this.f970b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.n == null) {
            if (!this.v) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.n.d.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && P()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.x == null) {
            this.x = new ArrayList<>();
            this.y = new ArrayList<>();
        }
        this.f970b = true;
        try {
            E(null, null);
        } finally {
            this.f970b = false;
        }
    }

    public boolean B(boolean z) {
        boolean z2;
        A(z);
        boolean z3 = false;
        while (true) {
            ArrayList<b.m.b.a> arrayList = this.x;
            ArrayList<Boolean> arrayList2 = this.y;
            synchronized (this.f969a) {
                if (this.f969a.isEmpty()) {
                    z2 = false;
                } else {
                    int size = this.f969a.size();
                    z2 = false;
                    for (int i = 0; i < size; i++) {
                        z2 |= this.f969a.get(i).a(arrayList, arrayList2);
                    }
                    this.f969a.clear();
                    this.n.d.removeCallbacks(this.C);
                }
            }
            if (!z2) {
                k0();
                w();
                this.f971c.b();
                return z3;
            }
            this.f970b = true;
            try {
                Z(this.x, this.y);
                f();
                z3 = true;
            } catch (Throwable th) {
                f();
                throw th;
            }
        }
    }

    public void C(e eVar, boolean z) {
        if (z && (this.n == null || this.v)) {
            return;
        }
        A(z);
        ((b.m.b.a) eVar).a(this.x, this.y);
        this.f970b = true;
        try {
            Z(this.x, this.y);
            f();
            k0();
            w();
            this.f971c.b();
        } catch (Throwable th) {
            f();
            throw th;
        }
    }

    public final void D(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        ArrayList<Boolean> arrayList3 = arrayList2;
        boolean z2 = arrayList.get(i).p;
        ArrayList<Fragment> arrayList4 = this.z;
        if (arrayList4 == null) {
            this.z = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.z.addAll(this.f971c.g());
        Fragment fragment = this.q;
        int i7 = i;
        boolean z3 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i2) {
                this.z.clear();
                if (!z2) {
                    h0.o(this, arrayList, arrayList2, i, i2, false, this.k);
                }
                int i9 = i;
                while (i9 < i2) {
                    b.m.b.a aVar = arrayList.get(i9);
                    if (arrayList2.get(i9).booleanValue()) {
                        aVar.h(-1);
                        aVar.l(i9 == i2 + (-1));
                    } else {
                        aVar.h(1);
                        aVar.k();
                    }
                    i9++;
                }
                if (z2) {
                    b.e.c<Fragment> cVar = new b.e.c<>();
                    a(cVar);
                    i3 = i;
                    int i10 = i2;
                    for (int i11 = i2 - 1; i11 >= i3; i11--) {
                        b.m.b.a aVar2 = arrayList.get(i11);
                        boolean booleanValue = arrayList2.get(i11).booleanValue();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= aVar2.f904a.size()) {
                                z = false;
                            } else if (b.m.b.a.o(aVar2.f904a.get(i12))) {
                                z = true;
                            } else {
                                i12++;
                            }
                        }
                        if (z && !aVar2.n(arrayList, i11 + 1, i2)) {
                            if (this.A == null) {
                                this.A = new ArrayList<>();
                            }
                            g gVar = new g(aVar2, booleanValue);
                            this.A.add(gVar);
                            for (int i13 = 0; i13 < aVar2.f904a.size(); i13++) {
                                a0.a aVar3 = aVar2.f904a.get(i13);
                                if (b.m.b.a.o(aVar3)) {
                                    aVar3.f908b.A0(gVar);
                                }
                            }
                            if (booleanValue) {
                                aVar2.k();
                            } else {
                                aVar2.l(false);
                            }
                            i10--;
                            if (i11 != i10) {
                                arrayList.remove(i11);
                                arrayList.add(i10, aVar2);
                            }
                            a(cVar);
                        }
                    }
                    int i14 = cVar.d;
                    for (int i15 = 0; i15 < i14; i15++) {
                        Fragment fragment2 = (Fragment) cVar.f621c[i15];
                        if (!fragment2.l) {
                            View r0 = fragment2.r0();
                            fragment2.M = r0.getAlpha();
                            r0.setAlpha(0.0f);
                        }
                    }
                    i4 = i10;
                } else {
                    i3 = i;
                    i4 = i2;
                }
                if (i4 != i3 && z2) {
                    h0.o(this, arrayList, arrayList2, i, i4, true, this.k);
                    S(this.m, true);
                }
                while (i3 < i2) {
                    b.m.b.a aVar4 = arrayList.get(i3);
                    if (arrayList2.get(i3).booleanValue() && aVar4.s >= 0) {
                        aVar4.s = -1;
                    }
                    Objects.requireNonNull(aVar4);
                    i3++;
                }
                return;
            }
            b.m.b.a aVar5 = arrayList.get(i7);
            int i16 = 3;
            if (arrayList3.get(i7).booleanValue()) {
                int i17 = 1;
                ArrayList<Fragment> arrayList5 = this.z;
                int size = aVar5.f904a.size() - 1;
                while (size >= 0) {
                    a0.a aVar6 = aVar5.f904a.get(size);
                    int i18 = aVar6.f907a;
                    if (i18 != i17) {
                        if (i18 != 3) {
                            switch (i18) {
                                case 8:
                                    fragment = null;
                                    break;
                                case 9:
                                    fragment = aVar6.f908b;
                                    break;
                                case 10:
                                    aVar6.h = aVar6.g;
                                    break;
                            }
                            size--;
                            i17 = 1;
                        }
                        arrayList5.add(aVar6.f908b);
                        size--;
                        i17 = 1;
                    }
                    arrayList5.remove(aVar6.f908b);
                    size--;
                    i17 = 1;
                }
            } else {
                ArrayList<Fragment> arrayList6 = this.z;
                int i19 = 0;
                while (i19 < aVar5.f904a.size()) {
                    a0.a aVar7 = aVar5.f904a.get(i19);
                    int i20 = aVar7.f907a;
                    if (i20 != i8) {
                        if (i20 == 2) {
                            Fragment fragment3 = aVar7.f908b;
                            int i21 = fragment3.x;
                            int size2 = arrayList6.size() - 1;
                            boolean z4 = false;
                            while (size2 >= 0) {
                                Fragment fragment4 = arrayList6.get(size2);
                                if (fragment4.x != i21) {
                                    i6 = i21;
                                } else if (fragment4 == fragment3) {
                                    i6 = i21;
                                    z4 = true;
                                } else {
                                    if (fragment4 == fragment) {
                                        i6 = i21;
                                        aVar5.f904a.add(i19, new a0.a(9, fragment4));
                                        i19++;
                                        fragment = null;
                                    } else {
                                        i6 = i21;
                                    }
                                    a0.a aVar8 = new a0.a(3, fragment4);
                                    aVar8.f909c = aVar7.f909c;
                                    aVar8.e = aVar7.e;
                                    aVar8.d = aVar7.d;
                                    aVar8.f = aVar7.f;
                                    aVar5.f904a.add(i19, aVar8);
                                    arrayList6.remove(fragment4);
                                    i19++;
                                }
                                size2--;
                                i21 = i6;
                            }
                            if (z4) {
                                aVar5.f904a.remove(i19);
                                i19--;
                            } else {
                                i5 = 1;
                                aVar7.f907a = 1;
                                arrayList6.add(fragment3);
                                i19 += i5;
                                i16 = 3;
                                i8 = 1;
                            }
                        } else if (i20 == i16 || i20 == 6) {
                            arrayList6.remove(aVar7.f908b);
                            Fragment fragment5 = aVar7.f908b;
                            if (fragment5 == fragment) {
                                aVar5.f904a.add(i19, new a0.a(9, fragment5));
                                i19++;
                                fragment = null;
                            }
                        } else if (i20 != 7) {
                            if (i20 == 8) {
                                aVar5.f904a.add(i19, new a0.a(9, fragment));
                                i19++;
                                fragment = aVar7.f908b;
                            }
                        }
                        i5 = 1;
                        i19 += i5;
                        i16 = 3;
                        i8 = 1;
                    }
                    i5 = 1;
                    arrayList6.add(aVar7.f908b);
                    i19 += i5;
                    i16 = 3;
                    i8 = 1;
                }
            }
            z3 = z3 || aVar5.g;
            i7++;
            arrayList3 = arrayList2;
        }
    }

    public final void E(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<g> arrayList3 = this.A;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            g gVar = this.A.get(i);
            if (arrayList == null || gVar.f979a || (indexOf2 = arrayList.indexOf(gVar.f980b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf2).booleanValue()) {
                if ((gVar.f981c == 0) || (arrayList != null && gVar.f980b.n(arrayList, 0, arrayList.size()))) {
                    this.A.remove(i);
                    i--;
                    size--;
                    if (arrayList == null || gVar.f979a || (indexOf = arrayList.indexOf(gVar.f980b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                        gVar.a();
                    }
                }
                i++;
            } else {
                this.A.remove(i);
                i--;
                size--;
            }
            b.m.b.a aVar = gVar.f980b;
            aVar.q.g(aVar, gVar.f979a, false, false);
            i++;
        }
    }

    public Fragment F(String str) {
        return this.f971c.e(str);
    }

    public Fragment G(int i) {
        z zVar = this.f971c;
        int size = zVar.f995a.size();
        while (true) {
            size--;
            if (size < 0) {
                for (y yVar : zVar.f996b.values()) {
                    if (yVar != null) {
                        Fragment fragment = yVar.f993b;
                        if (fragment.w == i) {
                            return fragment;
                        }
                    }
                }
                return null;
            }
            Fragment fragment2 = zVar.f995a.get(size);
            if (fragment2 != null && fragment2.w == i) {
                return fragment2;
            }
        }
    }

    public Fragment H(String str) {
        z zVar = this.f971c;
        Objects.requireNonNull(zVar);
        if (str != null) {
            int size = zVar.f995a.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                Fragment fragment = zVar.f995a.get(size);
                if (fragment != null && str.equals(fragment.y)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (y yVar : zVar.f996b.values()) {
                if (yVar != null) {
                    Fragment fragment2 = yVar.f993b;
                    if (str.equals(fragment2.y)) {
                        return fragment2;
                    }
                }
            }
        }
        return null;
    }

    public Fragment I(String str) {
        for (y yVar : this.f971c.f996b.values()) {
            if (yVar != null) {
                Fragment fragment = yVar.f993b;
                if (!str.equals(fragment.f)) {
                    fragment = fragment.u.I(str);
                }
                if (fragment != null) {
                    return fragment;
                }
            }
        }
        return null;
    }

    public final ViewGroup J(Fragment fragment) {
        if (fragment.x > 0 && this.o.e()) {
            View b2 = this.o.b(fragment.x);
            if (b2 instanceof ViewGroup) {
                return (ViewGroup) b2;
            }
        }
        return null;
    }

    public n K() {
        Fragment fragment = this.p;
        return fragment != null ? fragment.s.K() : this.r;
    }

    public void L(Fragment fragment) {
        if (M(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.z) {
            return;
        }
        fragment.z = true;
        fragment.L = true ^ fragment.L;
        h0(fragment);
    }

    public final boolean N(Fragment fragment) {
        boolean z;
        if (fragment.C && fragment.D) {
            return true;
        }
        r rVar = fragment.u;
        Iterator it = ((ArrayList) rVar.f971c.f()).iterator();
        boolean z2 = false;
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Fragment fragment2 = (Fragment) it.next();
            if (fragment2 != null) {
                z2 = rVar.N(fragment2);
            }
            if (z2) {
                z = true;
                break;
            }
        }
        return z;
    }

    public boolean O(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        r rVar = fragment.s;
        return fragment.equals(rVar.q) && O(rVar.p);
    }

    public boolean P() {
        return this.t || this.u;
    }

    public void Q(Fragment fragment) {
        if (this.f971c.c(fragment.f)) {
            return;
        }
        y yVar = new y(this.l, fragment);
        yVar.a(this.n.f965c.getClassLoader());
        this.f971c.f996b.put(yVar.f993b.f, yVar);
        yVar.f994c = this.m;
        if (M(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public void R(Fragment fragment) {
        Animator animator;
        if (!this.f971c.c(fragment.f)) {
            if (M(3)) {
                Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.m + "since it is not added to " + this);
                return;
            }
            return;
        }
        T(fragment, this.m);
        if (fragment.G != null) {
            z zVar = this.f971c;
            Objects.requireNonNull(zVar);
            ViewGroup viewGroup = fragment.F;
            View view = fragment.G;
            Fragment fragment2 = null;
            if (viewGroup != null && view != null) {
                int indexOf = zVar.f995a.indexOf(fragment);
                while (true) {
                    indexOf--;
                    if (indexOf < 0) {
                        break;
                    }
                    Fragment fragment3 = zVar.f995a.get(indexOf);
                    if (fragment3.F == viewGroup && fragment3.G != null) {
                        fragment2 = fragment3;
                        break;
                    }
                }
            }
            if (fragment2 != null) {
                View view2 = fragment2.G;
                ViewGroup viewGroup2 = fragment.F;
                int indexOfChild = viewGroup2.indexOfChild(view2);
                int indexOfChild2 = viewGroup2.indexOfChild(fragment.G);
                if (indexOfChild2 < indexOfChild) {
                    viewGroup2.removeViewAt(indexOfChild2);
                    viewGroup2.addView(fragment.G, indexOfChild);
                }
            }
            if (fragment.K && fragment.F != null) {
                float f2 = fragment.M;
                if (f2 > 0.0f) {
                    fragment.G.setAlpha(f2);
                }
                fragment.M = 0.0f;
                fragment.K = false;
                i B = b.h.b.f.B(this.n.f965c, this.o, fragment, true);
                if (B != null) {
                    Animation animation = B.f941a;
                    if (animation != null) {
                        fragment.G.startAnimation(animation);
                    } else {
                        B.f942b.setTarget(fragment.G);
                        B.f942b.start();
                    }
                }
            }
        }
        if (fragment.L) {
            if (fragment.G != null) {
                i B2 = b.h.b.f.B(this.n.f965c, this.o, fragment, !fragment.z);
                if (B2 == null || (animator = B2.f942b) == null) {
                    if (B2 != null) {
                        fragment.G.startAnimation(B2.f941a);
                        B2.f941a.start();
                    }
                    fragment.G.setVisibility((!fragment.z || fragment.C()) ? 0 : 8);
                    if (fragment.C()) {
                        fragment.x0(false);
                    }
                } else {
                    animator.setTarget(fragment.G);
                    if (!fragment.z) {
                        fragment.G.setVisibility(0);
                    } else if (fragment.C()) {
                        fragment.x0(false);
                    } else {
                        ViewGroup viewGroup3 = fragment.F;
                        View view3 = fragment.G;
                        viewGroup3.startViewTransition(view3);
                        B2.f942b.addListener(new s(this, viewGroup3, view3, fragment));
                    }
                    B2.f942b.start();
                }
            }
            if (fragment.l && N(fragment)) {
                this.s = true;
            }
            fragment.L = false;
            fragment.U();
        }
    }

    public void S(int i, boolean z) {
        o<?> oVar;
        if (this.n == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.m) {
            this.m = i;
            Iterator<Fragment> it = this.f971c.g().iterator();
            while (it.hasNext()) {
                R(it.next());
            }
            Iterator it2 = ((ArrayList) this.f971c.f()).iterator();
            while (it2.hasNext()) {
                Fragment fragment = (Fragment) it2.next();
                if (fragment != null && !fragment.K) {
                    R(fragment);
                }
            }
            j0();
            if (this.s && (oVar = this.n) != null && this.m == 4) {
                oVar.l();
                this.s = false;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
    
        if (r2 != 3) goto L387;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0264  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void T(androidx.fragment.app.Fragment r14, int r15) {
        /*
            Method dump skipped, instructions count: 2245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.m.b.r.T(androidx.fragment.app.Fragment, int):void");
    }

    public void U() {
        if (this.n == null) {
            return;
        }
        this.t = false;
        this.u = false;
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                fragment.u.U();
            }
        }
    }

    public void V(Fragment fragment) {
        if (fragment.H) {
            if (this.f970b) {
                this.w = true;
            } else {
                fragment.H = false;
                T(fragment, this.m);
            }
        }
    }

    public boolean W() {
        B(false);
        A(true);
        Fragment fragment = this.q;
        if (fragment != null && fragment.j().W()) {
            return true;
        }
        boolean X = X(this.x, this.y, null, -1, 0);
        if (X) {
            this.f970b = true;
            try {
                Z(this.x, this.y);
            } finally {
                f();
            }
        }
        k0();
        w();
        this.f971c.b();
        return X;
    }

    public boolean X(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        Boolean bool = Boolean.TRUE;
        ArrayList<b.m.b.a> arrayList3 = this.d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.d.remove(size));
            arrayList2.add(bool);
        } else {
            int i3 = -1;
            if (str != null || i >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    b.m.b.a aVar = this.d.get(size2);
                    if ((str != null && str.equals(aVar.i)) || (i >= 0 && i == aVar.s)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        b.m.b.a aVar2 = this.d.get(size2);
                        if (str == null || !str.equals(aVar2.i)) {
                            if (i < 0 || i != aVar2.s) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            }
            if (i3 == this.d.size() - 1) {
                return false;
            }
            for (int size3 = this.d.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.d.remove(size3));
                arrayList2.add(bool);
            }
        }
        return true;
    }

    public void Y(Fragment fragment) {
        if (M(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.r);
        }
        boolean z = !fragment.D();
        if (!fragment.A || z) {
            this.f971c.h(fragment);
            if (N(fragment)) {
                this.s = true;
            }
            fragment.m = true;
            h0(fragment);
        }
    }

    public final void Z(ArrayList<b.m.b.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        E(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).p) {
                if (i2 != i) {
                    D(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).p) {
                        i2++;
                    }
                }
                D(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            D(arrayList, arrayList2, i2, size);
        }
    }

    public final void a(b.e.c<Fragment> cVar) {
        int i = this.m;
        if (i < 1) {
            return;
        }
        int min = Math.min(i, 3);
        for (Fragment fragment : this.f971c.g()) {
            if (fragment.f140b < min) {
                T(fragment, min);
                if (fragment.G != null && !fragment.z && fragment.K) {
                    cVar.add(fragment);
                }
            }
        }
    }

    public void a0(Fragment fragment) {
        if (P()) {
            if (M(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.B.f987b.remove(fragment.f) != null) && M(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public void b(Fragment fragment) {
        if (M(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        Q(fragment);
        if (fragment.A) {
            return;
        }
        this.f971c.a(fragment);
        fragment.m = false;
        if (fragment.G == null) {
            fragment.L = false;
        }
        if (N(fragment)) {
            this.s = true;
        }
    }

    public void b0(Parcelable parcelable) {
        y yVar;
        if (parcelable == null) {
            return;
        }
        u uVar = (u) parcelable;
        if (uVar.f985b == null) {
            return;
        }
        this.f971c.f996b.clear();
        Iterator<x> it = uVar.f985b.iterator();
        while (it.hasNext()) {
            x next = it.next();
            if (next != null) {
                Fragment fragment = this.B.f987b.get(next.f991c);
                if (fragment != null) {
                    if (M(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    yVar = new y(this.l, fragment, next);
                } else {
                    yVar = new y(this.l, this.n.f965c.getClassLoader(), K(), next);
                }
                Fragment fragment2 = yVar.f993b;
                fragment2.s = this;
                if (M(2)) {
                    StringBuilder e2 = c.a.a.a.a.e("restoreSaveState: active (");
                    e2.append(fragment2.f);
                    e2.append("): ");
                    e2.append(fragment2);
                    Log.v("FragmentManager", e2.toString());
                }
                yVar.a(this.n.f965c.getClassLoader());
                this.f971c.f996b.put(yVar.f993b.f, yVar);
                yVar.f994c = this.m;
            }
        }
        for (Fragment fragment3 : this.B.f987b.values()) {
            if (!this.f971c.c(fragment3.f)) {
                if (M(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + uVar.f985b);
                }
                T(fragment3, 1);
                fragment3.m = true;
                T(fragment3, -1);
            }
        }
        z zVar = this.f971c;
        ArrayList<String> arrayList = uVar.f986c;
        zVar.f995a.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                Fragment e3 = zVar.e(str);
                if (e3 == null) {
                    throw new IllegalStateException(c.a.a.a.a.p("No instantiated fragment for (", str, ")"));
                }
                if (M(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + e3);
                }
                zVar.a(e3);
            }
        }
        if (uVar.d != null) {
            this.d = new ArrayList<>(uVar.d.length);
            int i = 0;
            while (true) {
                b.m.b.b[] bVarArr = uVar.d;
                if (i >= bVarArr.length) {
                    break;
                }
                b.m.b.b bVar = bVarArr[i];
                Objects.requireNonNull(bVar);
                b.m.b.a aVar = new b.m.b.a(this);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int[] iArr = bVar.f910b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    a0.a aVar2 = new a0.a();
                    int i4 = i2 + 1;
                    aVar2.f907a = iArr[i2];
                    if (M(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i3 + " base fragment #" + bVar.f910b[i4]);
                    }
                    String str2 = bVar.f911c.get(i3);
                    aVar2.f908b = str2 != null ? this.f971c.e(str2) : null;
                    aVar2.g = d.b.values()[bVar.d[i3]];
                    aVar2.h = d.b.values()[bVar.e[i3]];
                    int[] iArr2 = bVar.f910b;
                    int i5 = i4 + 1;
                    int i6 = iArr2[i4];
                    aVar2.f909c = i6;
                    int i7 = i5 + 1;
                    int i8 = iArr2[i5];
                    aVar2.d = i8;
                    int i9 = i7 + 1;
                    int i10 = iArr2[i7];
                    aVar2.e = i10;
                    int i11 = iArr2[i9];
                    aVar2.f = i11;
                    aVar.f905b = i6;
                    aVar.f906c = i8;
                    aVar.d = i10;
                    aVar.e = i11;
                    aVar.b(aVar2);
                    i3++;
                    i2 = i9 + 1;
                }
                aVar.f = bVar.f;
                aVar.i = bVar.g;
                aVar.s = bVar.h;
                aVar.g = true;
                aVar.j = bVar.i;
                aVar.k = bVar.j;
                aVar.l = bVar.k;
                aVar.m = bVar.l;
                aVar.n = bVar.m;
                aVar.o = bVar.n;
                aVar.p = bVar.o;
                aVar.h(1);
                if (M(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + aVar.s + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new b.h.i.a("FragmentManager"));
                    aVar.j("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVar);
                i++;
            }
        } else {
            this.d = null;
        }
        this.i.set(uVar.e);
        String str3 = uVar.f;
        if (str3 != null) {
            Fragment e4 = this.f971c.e(str3);
            this.q = e4;
            s(e4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(o<?> oVar, k kVar, Fragment fragment) {
        if (this.n != null) {
            throw new IllegalStateException("Already attached");
        }
        this.n = oVar;
        this.o = kVar;
        this.p = fragment;
        if (fragment != null) {
            k0();
        }
        if (oVar instanceof b.a.c) {
            b.a.c cVar = (b.a.c) oVar;
            OnBackPressedDispatcher c2 = cVar.c();
            this.g = c2;
            Fragment fragment2 = cVar;
            if (fragment != null) {
                fragment2 = fragment;
            }
            b.a.b bVar = this.h;
            Objects.requireNonNull(c2);
            b.o.d a2 = fragment2.a();
            if (((b.o.h) a2).f1012b != d.b.DESTROYED) {
                bVar.f281b.add(c2.new LifecycleOnBackPressedCancellable(a2, bVar));
            }
        }
        if (fragment != null) {
            v vVar = fragment.s.B;
            v vVar2 = vVar.f988c.get(fragment.f);
            if (vVar2 == null) {
                vVar2 = new v(vVar.e);
                vVar.f988c.put(fragment.f, vVar2);
            }
            this.B = vVar2;
            return;
        }
        if (!(oVar instanceof b.o.u)) {
            this.B = new v(false);
            return;
        }
        b.o.t g2 = ((b.o.u) oVar).g();
        Object obj = v.g;
        String canonicalName = v.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String o = c.a.a.a.a.o("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        b.o.p pVar = g2.f1019a.get(o);
        if (!v.class.isInstance(pVar)) {
            pVar = obj instanceof b.o.r ? ((b.o.r) obj).a(o, v.class) : ((v.a) obj).a(v.class);
            b.o.p put = g2.f1019a.put(o, pVar);
            if (put != null) {
                put.a();
            }
        } else if (obj instanceof b.o.s) {
        }
        this.B = (v) pVar;
    }

    public Parcelable c0() {
        b.m.b.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        if (this.A != null) {
            while (!this.A.isEmpty()) {
                this.A.remove(0).a();
            }
        }
        y();
        B(true);
        this.t = true;
        z zVar = this.f971c;
        Objects.requireNonNull(zVar);
        ArrayList<x> arrayList2 = new ArrayList<>(zVar.f996b.size());
        Iterator<y> it = zVar.f996b.values().iterator();
        while (true) {
            bVarArr = null;
            bVarArr = null;
            if (!it.hasNext()) {
                break;
            }
            y next = it.next();
            if (next != null) {
                Fragment fragment = next.f993b;
                x xVar = new x(fragment);
                Fragment fragment2 = next.f993b;
                if (fragment2.f140b <= -1 || xVar.n != null) {
                    xVar.n = fragment2.f141c;
                } else {
                    Bundle bundle = new Bundle();
                    Fragment fragment3 = next.f993b;
                    fragment3.g0(bundle);
                    fragment3.T.b(bundle);
                    Parcelable c0 = fragment3.u.c0();
                    if (c0 != null) {
                        bundle.putParcelable("android:support:fragments", c0);
                    }
                    next.f992a.j(next.f993b, bundle, false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (next.f993b.G != null) {
                        next.b();
                    }
                    if (next.f993b.d != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", next.f993b.d);
                    }
                    if (!next.f993b.I) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", next.f993b.I);
                    }
                    xVar.n = bundle2;
                    if (next.f993b.i != null) {
                        if (bundle2 == null) {
                            xVar.n = new Bundle();
                        }
                        xVar.n.putString("android:target_state", next.f993b.i);
                        int i = next.f993b.j;
                        if (i != 0) {
                            xVar.n.putInt("android:target_req_state", i);
                        }
                    }
                }
                arrayList2.add(xVar);
                if (M(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + xVar.n);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (M(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        z zVar2 = this.f971c;
        synchronized (zVar2.f995a) {
            if (zVar2.f995a.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(zVar2.f995a.size());
                Iterator<Fragment> it2 = zVar2.f995a.iterator();
                while (it2.hasNext()) {
                    Fragment next2 = it2.next();
                    arrayList.add(next2.f);
                    if (M(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + next2.f + "): " + next2);
                    }
                }
            }
        }
        ArrayList<b.m.b.a> arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new b.m.b.b[size];
            for (int i2 = 0; i2 < size; i2++) {
                bVarArr[i2] = new b.m.b.b(this.d.get(i2));
                if (M(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.d.get(i2));
                }
            }
        }
        u uVar = new u();
        uVar.f985b = arrayList2;
        uVar.f986c = arrayList;
        uVar.d = bVarArr;
        uVar.e = this.i.get();
        Fragment fragment4 = this.q;
        if (fragment4 != null) {
            uVar.f = fragment4.f;
        }
        return uVar;
    }

    public void d(Fragment fragment) {
        if (M(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.A) {
            fragment.A = false;
            if (fragment.l) {
                return;
            }
            this.f971c.a(fragment);
            if (M(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (N(fragment)) {
                this.s = true;
            }
        }
    }

    public void d0() {
        synchronized (this.f969a) {
            ArrayList<g> arrayList = this.A;
            boolean z = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z2 = this.f969a.size() == 1;
            if (z || z2) {
                this.n.d.removeCallbacks(this.C);
                this.n.d.post(this.C);
                k0();
            }
        }
    }

    public final void e(Fragment fragment) {
        HashSet<b.h.f.a> hashSet = this.j.get(fragment);
        if (hashSet != null) {
            Iterator<b.h.f.a> it = hashSet.iterator();
            while (it.hasNext()) {
                b.h.f.a next = it.next();
                synchronized (next) {
                    if (!next.f765a) {
                        next.f765a = true;
                        next.f767c = true;
                        a.InterfaceC0024a interfaceC0024a = next.f766b;
                        if (interfaceC0024a != null) {
                            try {
                                ((b.m.b.f) interfaceC0024a).a();
                            } catch (Throwable th) {
                                synchronized (next) {
                                    next.f767c = false;
                                    next.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (next) {
                            next.f767c = false;
                            next.notifyAll();
                        }
                    }
                }
            }
            hashSet.clear();
            h(fragment);
            this.j.remove(fragment);
        }
    }

    public void e0(Fragment fragment, boolean z) {
        ViewGroup J = J(fragment);
        if (J == null || !(J instanceof l)) {
            return;
        }
        ((l) J).setDrawDisappearingViewsLast(!z);
    }

    public final void f() {
        this.f970b = false;
        this.y.clear();
        this.x.clear();
    }

    public void f0(Fragment fragment, d.b bVar) {
        if (fragment.equals(F(fragment.f)) && (fragment.t == null || fragment.s == this)) {
            fragment.P = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void g(b.m.b.a aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.l(z3);
        } else {
            aVar.k();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            h0.o(this, arrayList, arrayList2, 0, 1, true, this.k);
        }
        if (z3) {
            S(this.m, true);
        }
        Iterator it = ((ArrayList) this.f971c.f()).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.G != null && fragment.K && aVar.m(fragment.x)) {
                float f2 = fragment.M;
                if (f2 > 0.0f) {
                    fragment.G.setAlpha(f2);
                }
                if (z3) {
                    fragment.M = 0.0f;
                } else {
                    fragment.M = -1.0f;
                    fragment.K = false;
                }
            }
        }
    }

    public void g0(Fragment fragment) {
        if (fragment == null || (fragment.equals(F(fragment.f)) && (fragment.t == null || fragment.s == this))) {
            Fragment fragment2 = this.q;
            this.q = fragment;
            s(fragment2);
            s(this.q);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void h(Fragment fragment) {
        fragment.u.v(1);
        if (fragment.G != null) {
            n0 n0Var = fragment.R;
            n0Var.f963b.d(d.a.ON_DESTROY);
        }
        fragment.f140b = 1;
        fragment.E = false;
        fragment.R();
        if (!fragment.E) {
            throw new o0(c.a.a.a.a.n("Fragment ", fragment, " did not call through to super.onDestroyView()"));
        }
        b.C0036b c0036b = ((b.p.a.b) b.p.a.a.b(fragment)).f1021b;
        int i = c0036b.f1023b.i();
        for (int i2 = 0; i2 < i; i2++) {
            Objects.requireNonNull(c0036b.f1023b.j(i2));
        }
        fragment.q = false;
        this.l.n(fragment, false);
        fragment.F = null;
        fragment.G = null;
        fragment.R = null;
        fragment.S.g(null);
        fragment.o = false;
    }

    public final void h0(Fragment fragment) {
        ViewGroup J = J(fragment);
        if (J != null) {
            if (J.getTag(R.id.rc) == null) {
                J.setTag(R.id.rc, fragment);
            }
            ((Fragment) J.getTag(R.id.rc)).z0(fragment.q());
        }
    }

    public void i(Fragment fragment) {
        if (M(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.A) {
            return;
        }
        fragment.A = true;
        if (fragment.l) {
            if (M(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f971c.h(fragment);
            if (N(fragment)) {
                this.s = true;
            }
            h0(fragment);
        }
    }

    public void i0(Fragment fragment) {
        if (M(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.z) {
            fragment.z = false;
            fragment.L = !fragment.L;
        }
    }

    public void j(Configuration configuration) {
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                fragment.onConfigurationChanged(configuration);
                fragment.u.j(configuration);
            }
        }
    }

    public final void j0() {
        Iterator it = ((ArrayList) this.f971c.f()).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                V(fragment);
            }
        }
    }

    public boolean k(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                if (!fragment.z && (fragment.K() || fragment.u.k(menuItem))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void k0() {
        synchronized (this.f969a) {
            if (!this.f969a.isEmpty()) {
                this.h.f280a = true;
                return;
            }
            b.a.b bVar = this.h;
            ArrayList<b.m.b.a> arrayList = this.d;
            bVar.f280a = (arrayList != null ? arrayList.size() : 0) > 0 && O(this.p);
        }
    }

    public void l() {
        this.t = false;
        this.u = false;
        v(1);
    }

    public boolean m(Menu menu, MenuInflater menuInflater) {
        boolean z;
        boolean z2;
        if (this.m < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z3 = false;
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                if (fragment.z) {
                    z = false;
                } else {
                    if (fragment.C && fragment.D) {
                        fragment.O(menu, menuInflater);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z = z2 | fragment.u.m(menu, menuInflater);
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fragment);
                    z3 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                Fragment fragment2 = this.e.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    Objects.requireNonNull(fragment2);
                }
            }
        }
        this.e = arrayList;
        return z3;
    }

    public void n() {
        this.v = true;
        B(true);
        y();
        v(-1);
        this.n = null;
        this.o = null;
        this.p = null;
        if (this.g != null) {
            Iterator<b.a.a> it = this.h.f281b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.g = null;
        }
    }

    public void o() {
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                fragment.n0();
            }
        }
    }

    public void p(boolean z) {
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                fragment.X();
                fragment.u.p(z);
            }
        }
    }

    public boolean q(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                if (!fragment.z && ((fragment.C && fragment.D && fragment.Y(menuItem)) || fragment.u.q(menuItem))) {
                    return true;
                }
            }
        }
        return false;
    }

    public void r(Menu menu) {
        if (this.m < 1) {
            return;
        }
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null && !fragment.z) {
                if (fragment.C && fragment.D) {
                    fragment.Z();
                }
                fragment.u.r(menu);
            }
        }
    }

    public final void s(Fragment fragment) {
        if (fragment == null || !fragment.equals(F(fragment.f))) {
            return;
        }
        boolean O = fragment.s.O(fragment);
        Boolean bool = fragment.k;
        if (bool == null || bool.booleanValue() != O) {
            fragment.k = Boolean.valueOf(O);
            fragment.d0();
            r rVar = fragment.u;
            rVar.k0();
            rVar.s(rVar.q);
        }
    }

    public void t(boolean z) {
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null) {
                fragment.b0();
                fragment.u.t(z);
            }
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.p;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.p;
        } else {
            o<?> oVar = this.n;
            if (oVar == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(oVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.n;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public boolean u(Menu menu) {
        boolean z = false;
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f971c.g()) {
            if (fragment != null && fragment.o0(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final void v(int i) {
        try {
            this.f970b = true;
            this.f971c.d(i);
            S(i, false);
            this.f970b = false;
            B(true);
        } catch (Throwable th) {
            this.f970b = false;
            throw th;
        }
    }

    public final void w() {
        if (this.w) {
            this.w = false;
            j0();
        }
    }

    public void x(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String o = c.a.a.a.a.o(str, "    ");
        z zVar = this.f971c;
        Objects.requireNonNull(zVar);
        String str2 = str + "    ";
        if (!zVar.f996b.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (y yVar : zVar.f996b.values()) {
                printWriter.print(str);
                if (yVar != null) {
                    Fragment fragment = yVar.f993b;
                    printWriter.println(fragment);
                    fragment.e(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = zVar.f995a.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                Fragment fragment2 = zVar.f995a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList = this.e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment3 = this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<b.m.b.a> arrayList2 = this.d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                b.m.b.a aVar = this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.j(o, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.f969a) {
            int size4 = this.f969a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    Object obj = (e) this.f969a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.o);
        if (this.p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.t);
        printWriter.print(" mStopped=");
        printWriter.print(this.u);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.v);
        if (this.s) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.s);
        }
    }

    public final void y() {
        if (this.j.isEmpty()) {
            return;
        }
        for (Fragment fragment : this.j.keySet()) {
            e(fragment);
            T(fragment, fragment.x());
        }
    }

    public void z(e eVar, boolean z) {
        if (!z) {
            if (this.n == null) {
                if (!this.v) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (P()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f969a) {
            if (this.n == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f969a.add(eVar);
                d0();
            }
        }
    }
}

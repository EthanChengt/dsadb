package b.m.b;

import android.os.Build;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f935a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b, reason: collision with root package name */
    public static final m0 f936b;

    /* renamed from: c, reason: collision with root package name */
    public static final m0 f937c;

    public interface a {
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public Fragment f938a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f939b;

        /* renamed from: c, reason: collision with root package name */
        public b.m.b.a f940c;
        public Fragment d;
        public boolean e;
        public b.m.b.a f;
    }

    static {
        m0 m0Var = null;
        f936b = Build.VERSION.SDK_INT >= 21 ? new i0() : null;
        try {
            m0Var = (m0) Class.forName("b.w.d").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
        }
        f937c = m0Var;
    }

    public static void a(ArrayList<View> arrayList, b.e.a<String, View> aVar, Collection<String> collection) {
        for (int i = aVar.d - 1; i >= 0; i--) {
            View l = aVar.l(i);
            if (collection.contains(b.h.j.m.k(l))) {
                arrayList.add(l);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0086, code lost:
    
        if (r0.z == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0038, code lost:
    
        if (r0.l != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0088, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0074, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(b.m.b.a r8, b.m.b.a0.a r9, android.util.SparseArray<b.m.b.h0.b> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.m.b.h0.b(b.m.b.a, b.m.b.a0$a, android.util.SparseArray, boolean, boolean):void");
    }

    public static void c(Fragment fragment, Fragment fragment2, boolean z, b.e.a<String, View> aVar, boolean z2) {
        if (z) {
            fragment2.m();
        } else {
            fragment.m();
        }
    }

    public static boolean d(m0 m0Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!m0Var.e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static b.e.a<String, View> e(m0 m0Var, b.e.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        Fragment fragment = bVar.f938a;
        View view = fragment.G;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        b.e.a<String, View> aVar2 = new b.e.a<>();
        m0Var.i(aVar2, view);
        b.m.b.a aVar3 = bVar.f940c;
        if (bVar.f939b) {
            fragment.o();
            arrayList = aVar3.n;
        } else {
            fragment.m();
            arrayList = aVar3.o;
        }
        if (arrayList != null) {
            b.e.g.k(aVar2, arrayList);
            b.e.g.k(aVar2, aVar.values());
        }
        int i = aVar.d;
        while (true) {
            i--;
            if (i < 0) {
                return aVar2;
            }
            if (!aVar2.containsKey(aVar.l(i))) {
                aVar.j(i);
            }
        }
    }

    public static b.e.a<String, View> f(m0 m0Var, b.e.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = bVar.d;
        b.e.a<String, View> aVar2 = new b.e.a<>();
        m0Var.i(aVar2, fragment.r0());
        b.m.b.a aVar3 = bVar.f;
        if (bVar.e) {
            fragment.m();
            arrayList = aVar3.o;
        } else {
            fragment.o();
            arrayList = aVar3.n;
        }
        if (arrayList != null) {
            b.e.g.k(aVar2, arrayList);
        }
        b.e.g.k(aVar, aVar2.keySet());
        return aVar2;
    }

    public static m0 g(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            fragment.n();
            Object u = fragment.u();
            if (u != null) {
                arrayList.add(u);
            }
            Object w = fragment.w();
            if (w != null) {
                arrayList.add(w);
            }
        }
        if (fragment2 != null) {
            fragment2.l();
            Object s = fragment2.s();
            if (s != null) {
                arrayList.add(s);
            }
            fragment2.v();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        m0 m0Var = f936b;
        if (m0Var != null && d(m0Var, arrayList)) {
            return m0Var;
        }
        m0 m0Var2 = f937c;
        if (m0Var2 != null && d(m0Var2, arrayList)) {
            return m0Var2;
        }
        if (m0Var == null && m0Var2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static ArrayList<View> h(m0 m0Var, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.G;
        if (view2 != null) {
            m0Var.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        m0Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static Object i(m0 m0Var, Fragment fragment, boolean z) {
        Object obj = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.s();
        } else {
            fragment.l();
        }
        return m0Var.g(obj);
    }

    public static Object j(m0 m0Var, Fragment fragment, boolean z) {
        Object obj = null;
        if (fragment == null) {
            return null;
        }
        if (z) {
            obj = fragment.u();
        } else {
            fragment.n();
        }
        return m0Var.g(obj);
    }

    public static View k(b.e.a<String, View> aVar, b bVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        b.m.b.a aVar2 = bVar.f940c;
        if (obj == null || aVar == null || (arrayList = aVar2.n) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z ? aVar2.n : aVar2.o).get(0));
    }

    public static Object l(m0 m0Var, Fragment fragment, Fragment fragment2, boolean z) {
        Object obj;
        if (z) {
            obj = fragment2.w();
        } else {
            fragment.v();
            obj = null;
        }
        return m0Var.v(m0Var.g(obj));
    }

    public static void m(m0 m0Var, Object obj, Object obj2, b.e.a<String, View> aVar, boolean z, b.m.b.a aVar2) {
        ArrayList<String> arrayList = aVar2.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get((z ? aVar2.o : aVar2.n).get(0));
        m0Var.r(obj, view);
        if (obj2 != null) {
            m0Var.r(obj2, view);
        }
    }

    public static void n(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0234  */
    /* JADX WARN: Type inference failed for: r13v4, types: [b.e.h] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void o(b.m.b.r r38, java.util.ArrayList<b.m.b.a> r39, java.util.ArrayList<java.lang.Boolean> r40, int r41, int r42, boolean r43, b.m.b.h0.a r44) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.m.b.h0.o(b.m.b.r, java.util.ArrayList, java.util.ArrayList, int, int, boolean, b.m.b.h0$a):void");
    }
}

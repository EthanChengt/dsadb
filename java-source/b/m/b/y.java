package b.m.b;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import b.o.d;

/* loaded from: classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final q f992a;

    /* renamed from: b, reason: collision with root package name */
    public final Fragment f993b;

    /* renamed from: c, reason: collision with root package name */
    public int f994c = -1;

    public y(q qVar, Fragment fragment) {
        this.f992a = qVar;
        this.f993b = fragment;
    }

    public y(q qVar, Fragment fragment, x xVar) {
        this.f992a = qVar;
        this.f993b = fragment;
        fragment.d = null;
        fragment.r = 0;
        fragment.o = false;
        fragment.l = false;
        Fragment fragment2 = fragment.h;
        fragment.i = fragment2 != null ? fragment2.f : null;
        fragment.h = null;
        Bundle bundle = xVar.n;
        fragment.f141c = bundle == null ? new Bundle() : bundle;
    }

    public y(q qVar, ClassLoader classLoader, n nVar, x xVar) {
        this.f992a = qVar;
        Fragment a2 = nVar.a(classLoader, xVar.f990b);
        this.f993b = a2;
        Bundle bundle = xVar.k;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a2.v0(xVar.k);
        a2.f = xVar.f991c;
        a2.n = xVar.d;
        a2.p = true;
        a2.w = xVar.e;
        a2.x = xVar.f;
        a2.y = xVar.g;
        a2.B = xVar.h;
        a2.m = xVar.i;
        a2.A = xVar.j;
        a2.z = xVar.l;
        a2.P = d.b.values()[xVar.m];
        Bundle bundle2 = xVar.n;
        a2.f141c = bundle2 == null ? new Bundle() : bundle2;
        if (r.M(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a2);
        }
    }

    public void a(ClassLoader classLoader) {
        Bundle bundle = this.f993b.f141c;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f993b;
        fragment.d = fragment.f141c.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f993b;
        fragment2.i = fragment2.f141c.getString("android:target_state");
        Fragment fragment3 = this.f993b;
        if (fragment3.i != null) {
            fragment3.j = fragment3.f141c.getInt("android:target_req_state", 0);
        }
        Fragment fragment4 = this.f993b;
        Boolean bool = fragment4.e;
        if (bool != null) {
            fragment4.I = bool.booleanValue();
            this.f993b.e = null;
        } else {
            fragment4.I = fragment4.f141c.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment5 = this.f993b;
        if (fragment5.I) {
            return;
        }
        fragment5.H = true;
    }

    public void b() {
        if (this.f993b.G == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f993b.G.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f993b.d = sparseArray;
        }
    }
}

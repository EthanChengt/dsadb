package b.h.j;

import android.os.Build;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public final Object f850a;

    public v(Object obj) {
        this.f850a = obj;
    }

    public static Object g(v vVar) {
        if (vVar == null) {
            return null;
        }
        return vVar.f850a;
    }

    public static v h(Object obj) {
        if (obj == null) {
            return null;
        }
        return new v(obj);
    }

    public int a() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f850a).getSystemWindowInsetBottom();
        }
        return 0;
    }

    public int b() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f850a).getSystemWindowInsetLeft();
        }
        return 0;
    }

    public int c() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f850a).getSystemWindowInsetRight();
        }
        return 0;
    }

    public int d() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f850a).getSystemWindowInsetTop();
        }
        return 0;
    }

    public boolean e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f850a).isConsumed();
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f850a;
        Object obj3 = ((v) obj).f850a;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public v f(int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 20) {
            return new v(((WindowInsets) this.f850a).replaceSystemWindowInsets(i, i2, i3, i4));
        }
        return null;
    }

    public int hashCode() {
        Object obj = this.f850a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}

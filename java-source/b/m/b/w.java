package b.m.b;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import b.m.b.a0;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class w extends b.z.a.a {

    /* renamed from: c, reason: collision with root package name */
    public final r f989c;
    public boolean g;
    public a0 e = null;
    public Fragment f = null;
    public final int d = 0;

    @Deprecated
    public w(r rVar) {
        this.f989c = rVar;
    }

    public static String e(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    @Override // b.z.a.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.e == null) {
            this.e = new a(this.f989c);
        }
        a aVar = (a) this.e;
        Objects.requireNonNull(aVar);
        r rVar = fragment.s;
        if (rVar != null && rVar != aVar.q) {
            StringBuilder e = c.a.a.a.a.e("Cannot detach Fragment attached to a different FragmentManager. Fragment ");
            e.append(fragment.toString());
            e.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(e.toString());
        }
        aVar.b(new a0.a(6, fragment));
        if (fragment.equals(this.f)) {
            this.f = null;
        }
    }

    @Override // b.z.a.a
    public void b(ViewGroup viewGroup) {
        a0 a0Var = this.e;
        if (a0Var != null) {
            if (!this.g) {
                try {
                    this.g = true;
                    a0Var.d();
                } finally {
                    this.g = false;
                }
            }
            this.e = null;
        }
    }

    @Override // b.z.a.a
    public void d(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}

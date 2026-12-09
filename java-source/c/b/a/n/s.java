package c.b.a.n;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class s extends Fragment {
    public final c.b.a.n.a V;
    public final q W;
    public final Set<s> X;
    public s Y;
    public c.b.a.i Z;
    public Fragment a0;

    public class a implements q {
        public a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + s.this + "}";
        }
    }

    public s() {
        c.b.a.n.a aVar = new c.b.a.n.a();
        this.W = new a();
        this.X = new HashSet();
        this.V = aVar;
    }

    public final Fragment G0() {
        Fragment fragment = this.v;
        return fragment != null ? fragment : this.a0;
    }

    public final void H0(Context context, b.m.b.r rVar) {
        I0();
        s e = c.b.a.b.b(context).g.e(rVar, null);
        this.Y = e;
        if (equals(e)) {
            return;
        }
        this.Y.X.add(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment] */
    @Override // androidx.fragment.app.Fragment
    public void I(Context context) {
        super.I(context);
        s sVar = this;
        while (true) {
            ?? r0 = sVar.v;
            if (r0 == 0) {
                break;
            } else {
                sVar = r0;
            }
        }
        b.m.b.r rVar = sVar.s;
        if (rVar == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                H0(k(), rVar);
            } catch (IllegalStateException e) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e);
                }
            }
        }
    }

    public final void I0() {
        s sVar = this.Y;
        if (sVar != null) {
            sVar.X.remove(this);
            this.Y = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Q() {
        this.E = true;
        this.V.c();
        I0();
    }

    @Override // androidx.fragment.app.Fragment
    public void S() {
        this.E = true;
        this.a0 = null;
        I0();
    }

    @Override // androidx.fragment.app.Fragment
    public void h0() {
        this.E = true;
        this.V.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void i0() {
        this.E = true;
        this.V.e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + G0() + "}";
    }
}

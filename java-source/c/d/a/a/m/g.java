package c.d.a.a.m;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class g<S> extends x<S> {
    public static final /* synthetic */ int g0 = 0;
    public int W;
    public c.d.a.a.m.d<S> X;
    public c.d.a.a.m.a Y;
    public s Z;
    public e a0;
    public c.d.a.a.m.c b0;
    public RecyclerView c0;
    public RecyclerView d0;
    public View e0;
    public View f0;

    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2313b;

        public a(int i) {
            this.f2313b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.d0.smoothScrollToPosition(this.f2313b);
        }
    }

    public class b extends b.h.j.a {
        public b(g gVar) {
        }

        @Override // b.h.j.a
        public void d(View view, b.h.j.w.b bVar) {
            this.f819a.onInitializeAccessibilityNodeInfo(view, bVar.f853a);
            bVar.l(null);
        }
    }

    public class c extends y {
        public final /* synthetic */ int G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.G = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void X0(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.G == 0) {
                iArr[0] = g.this.d0.getWidth();
                iArr[1] = g.this.d0.getWidth();
            } else {
                iArr[0] = g.this.d0.getHeight();
                iArr[1] = g.this.d0.getHeight();
            }
        }
    }

    public class d implements f {
        public d() {
        }
    }

    public enum e {
        DAY,
        YEAR
    }

    public interface f {
    }

    public LinearLayoutManager G0() {
        return (LinearLayoutManager) this.d0.getLayoutManager();
    }

    public final void H0(int i) {
        this.d0.post(new a(i));
    }

    public void I0(s sVar) {
        RecyclerView recyclerView;
        int i;
        v vVar = (v) this.d0.getAdapter();
        int o = vVar.f2340c.f2298b.o(sVar);
        int j = o - vVar.j(this.Z);
        boolean z = Math.abs(j) > 3;
        boolean z2 = j > 0;
        this.Z = sVar;
        if (!z || !z2) {
            if (z) {
                recyclerView = this.d0;
                i = o + 3;
            }
            H0(o);
        }
        recyclerView = this.d0;
        i = o - 3;
        recyclerView.scrollToPosition(i);
        H0(o);
    }

    public void J0(e eVar) {
        this.a0 = eVar;
        if (eVar == e.YEAR) {
            this.c0.getLayoutManager().K0(((a0) this.c0.getAdapter()).i(this.Z.e));
            this.e0.setVisibility(0);
            this.f0.setVisibility(8);
        } else if (eVar == e.DAY) {
            this.e0.setVisibility(8);
            this.f0.setVisibility(0);
            I0(this.Z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void L(Bundle bundle) {
        super.L(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.W = bundle.getInt("THEME_RES_ID_KEY");
        this.X = (c.d.a.a.m.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.Y = (c.d.a.a.m.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.Z = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x013b, code lost:
    
        r13 = new b.t.b.p();
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View P(android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.a.a.m.g.P(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // androidx.fragment.app.Fragment
    public void g0(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.W);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.X);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.Y);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.Z);
    }
}

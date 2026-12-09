package b.t.b;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView.o f1120a;

    /* renamed from: b, reason: collision with root package name */
    public int f1121b = RecyclerView.UNDEFINED_DURATION;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f1122c = new Rect();

    public t(RecyclerView.o oVar, r rVar) {
        this.f1120a = oVar;
    }

    public static t a(RecyclerView.o oVar, int i) {
        if (i == 0) {
            return new r(oVar);
        }
        if (i == 1) {
            return new s(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public int m() {
        if (Integer.MIN_VALUE == this.f1121b) {
            return 0;
        }
        return l() - this.f1121b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i);
}

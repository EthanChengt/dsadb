package b.t.b;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class p extends w {
    public t d;
    public t e;

    @Override // b.t.b.w
    public int[] a(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.e()) {
            iArr[0] = d(view, g(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.f()) {
            iArr[1] = d(view, h(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // b.t.b.w
    public View b(RecyclerView.o oVar) {
        t g;
        if (oVar.f()) {
            g = h(oVar);
        } else {
            if (!oVar.e()) {
                return null;
            }
            g = g(oVar);
        }
        return f(oVar, g);
    }

    public final int d(View view, t tVar) {
        return ((tVar.c(view) / 2) + tVar.e(view)) - ((tVar.l() / 2) + tVar.k());
    }

    public final int e(RecyclerView.o oVar, t tVar, int i, int i2) {
        int max;
        this.f1124b.fling(0, 0, i, i2, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
        int[] iArr = {this.f1124b.getFinalX(), this.f1124b.getFinalY()};
        int y = oVar.y();
        float f = 1.0f;
        if (y != 0) {
            View view = null;
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            int i4 = RecyclerView.UNDEFINED_DURATION;
            for (int i5 = 0; i5 < y; i5++) {
                View x = oVar.x(i5);
                int P = oVar.P(x);
                if (P != -1) {
                    if (P < i3) {
                        view = x;
                        i3 = P;
                    }
                    if (P > i4) {
                        view2 = x;
                        i4 = P;
                    }
                }
            }
            if (view != null && view2 != null && (max = Math.max(tVar.b(view), tVar.b(view2)) - Math.min(tVar.e(view), tVar.e(view2))) != 0) {
                f = (max * 1.0f) / ((i4 - i3) + 1);
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArr[0]) > Math.abs(iArr[1]) ? iArr[0] : iArr[1]) / f);
    }

    public final View f(RecyclerView.o oVar, t tVar) {
        int y = oVar.y();
        View view = null;
        if (y == 0) {
            return null;
        }
        int l = (tVar.l() / 2) + tVar.k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < y; i2++) {
            View x = oVar.x(i2);
            int abs = Math.abs(((tVar.c(x) / 2) + tVar.e(x)) - l);
            if (abs < i) {
                view = x;
                i = abs;
            }
        }
        return view;
    }

    public final t g(RecyclerView.o oVar) {
        t tVar = this.e;
        if (tVar == null || tVar.f1120a != oVar) {
            this.e = new r(oVar);
        }
        return this.e;
    }

    public final t h(RecyclerView.o oVar) {
        t tVar = this.d;
        if (tVar == null || tVar.f1120a != oVar) {
            this.d = new s(oVar);
        }
        return this.d;
    }
}

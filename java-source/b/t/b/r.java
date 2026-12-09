package b.t.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class r extends t {
    public r(RecyclerView.o oVar) {
        super(oVar, null);
    }

    @Override // b.t.b.t
    public int b(View view) {
        return this.f1120a.F(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
    }

    @Override // b.t.b.t
    public int c(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.f1120a.E(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
    }

    @Override // b.t.b.t
    public int d(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.f1120a.D(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
    }

    @Override // b.t.b.t
    public int e(View view) {
        return this.f1120a.C(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
    }

    @Override // b.t.b.t
    public int f() {
        return this.f1120a.p;
    }

    @Override // b.t.b.t
    public int g() {
        RecyclerView.o oVar = this.f1120a;
        return oVar.p - oVar.N();
    }

    @Override // b.t.b.t
    public int h() {
        return this.f1120a.N();
    }

    @Override // b.t.b.t
    public int i() {
        return this.f1120a.n;
    }

    @Override // b.t.b.t
    public int j() {
        return this.f1120a.o;
    }

    @Override // b.t.b.t
    public int k() {
        return this.f1120a.M();
    }

    @Override // b.t.b.t
    public int l() {
        RecyclerView.o oVar = this.f1120a;
        return (oVar.p - oVar.M()) - this.f1120a.N();
    }

    @Override // b.t.b.t
    public int n(View view) {
        this.f1120a.T(view, true, this.f1122c);
        return this.f1122c.right;
    }

    @Override // b.t.b.t
    public int o(View view) {
        this.f1120a.T(view, true, this.f1122c);
        return this.f1122c.left;
    }

    @Override // b.t.b.t
    public void p(int i) {
        this.f1120a.Z(i);
    }
}

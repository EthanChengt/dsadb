package b.t.b;

import androidx.recyclerview.widget.RecyclerView;
import b.t.b.k;

/* loaded from: classes.dex */
public abstract class v extends RecyclerView.l {
    public boolean g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean a(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.f215a;
        int i4 = cVar.f216b;
        if (d0Var2.u()) {
            int i5 = cVar.f215a;
            i2 = cVar.f216b;
            i = i5;
        } else {
            i = cVar2.f215a;
            i2 = cVar2.f216b;
        }
        k kVar = (k) this;
        if (d0Var == d0Var2) {
            return kVar.i(d0Var, i3, i4, i, i2);
        }
        float translationX = d0Var.f205a.getTranslationX();
        float translationY = d0Var.f205a.getTranslationY();
        float alpha = d0Var.f205a.getAlpha();
        kVar.n(d0Var);
        d0Var.f205a.setTranslationX(translationX);
        d0Var.f205a.setTranslationY(translationY);
        d0Var.f205a.setAlpha(alpha);
        kVar.n(d0Var2);
        d0Var2.f205a.setTranslationX(-((int) ((i - i3) - translationX)));
        d0Var2.f205a.setTranslationY(-((int) ((i2 - i4) - translationY)));
        d0Var2.f205a.setAlpha(0.0f);
        kVar.k.add(new k.a(d0Var, d0Var2, i3, i4, i, i2));
        return true;
    }

    public abstract boolean i(RecyclerView.d0 d0Var, int i, int i2, int i3, int i4);
}

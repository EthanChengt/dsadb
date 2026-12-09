package b.d.c;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.cardview.widget.CardView;

/* loaded from: classes.dex */
public class b implements e {
    @Override // b.d.c.e
    public float a(d dVar) {
        return o(dVar).e;
    }

    @Override // b.d.c.e
    public float b(d dVar) {
        return o(dVar).f614a;
    }

    @Override // b.d.c.e
    public float c(d dVar) {
        return o(dVar).f614a * 2.0f;
    }

    @Override // b.d.c.e
    public float d(d dVar) {
        return o(dVar).f614a * 2.0f;
    }

    @Override // b.d.c.e
    public void e(d dVar) {
        m(dVar, o(dVar).e);
    }

    @Override // b.d.c.e
    public ColorStateList f(d dVar) {
        return o(dVar).h;
    }

    @Override // b.d.c.e
    public void g(d dVar, float f) {
        CardView.this.setElevation(f);
    }

    @Override // b.d.c.e
    public void h(d dVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        f fVar = new f(colorStateList, f);
        CardView.a aVar = (CardView.a) dVar;
        aVar.f102a = fVar;
        CardView.this.setBackgroundDrawable(fVar);
        CardView cardView = CardView.this;
        cardView.setClipToOutline(true);
        cardView.setElevation(f2);
        m(dVar, f3);
    }

    @Override // b.d.c.e
    public void i(d dVar, float f) {
        f o = o(dVar);
        if (f == o.f614a) {
            return;
        }
        o.f614a = f;
        o.c(null);
        o.invalidateSelf();
    }

    @Override // b.d.c.e
    public void j(d dVar) {
        m(dVar, o(dVar).e);
    }

    @Override // b.d.c.e
    public void k(d dVar, ColorStateList colorStateList) {
        f o = o(dVar);
        o.b(colorStateList);
        o.invalidateSelf();
    }

    @Override // b.d.c.e
    public float l(d dVar) {
        return CardView.this.getElevation();
    }

    @Override // b.d.c.e
    public void m(d dVar, float f) {
        f o = o(dVar);
        CardView.a aVar = (CardView.a) dVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean a2 = aVar.a();
        if (f != o.e || o.f != useCompatPadding || o.g != a2) {
            o.e = f;
            o.f = useCompatPadding;
            o.g = a2;
            o.c(null);
            o.invalidateSelf();
        }
        if (!CardView.this.getUseCompatPadding()) {
            aVar.b(0, 0, 0, 0);
            return;
        }
        float f2 = o(dVar).e;
        float f3 = o(dVar).f614a;
        int ceil = (int) Math.ceil(g.a(f2, f3, aVar.a()));
        int ceil2 = (int) Math.ceil(g.b(f2, f3, aVar.a()));
        aVar.b(ceil, ceil2, ceil, ceil2);
    }

    @Override // b.d.c.e
    public void n() {
    }

    public final f o(d dVar) {
        return (f) ((CardView.a) dVar).f102a;
    }
}

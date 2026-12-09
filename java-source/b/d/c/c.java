package b.d.c;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.cardview.widget.CardView;
import java.util.Objects;

/* loaded from: classes.dex */
public class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final RectF f613a = new RectF();

    @Override // b.d.c.e
    public float a(d dVar) {
        return o(dVar).h;
    }

    @Override // b.d.c.e
    public float b(d dVar) {
        return o(dVar).f;
    }

    @Override // b.d.c.e
    public float c(d dVar) {
        g o = o(dVar);
        float f = o.h;
        return (((o.h * 1.5f) + o.f617a) * 2.0f) + (Math.max(f, ((f * 1.5f) / 2.0f) + o.f + o.f617a) * 2.0f);
    }

    @Override // b.d.c.e
    public float d(d dVar) {
        g o = o(dVar);
        float f = o.h;
        return ((o.h + o.f617a) * 2.0f) + (Math.max(f, (f / 2.0f) + o.f + o.f617a) * 2.0f);
    }

    @Override // b.d.c.e
    public void e(d dVar) {
    }

    @Override // b.d.c.e
    public ColorStateList f(d dVar) {
        return o(dVar).k;
    }

    @Override // b.d.c.e
    public void g(d dVar, float f) {
        g o = o(dVar);
        o.d(f, o.h);
    }

    @Override // b.d.c.e
    public void h(d dVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        g gVar = new g(context.getResources(), colorStateList, f, f2, f3);
        CardView.a aVar = (CardView.a) dVar;
        gVar.o = aVar.a();
        gVar.invalidateSelf();
        aVar.f102a = gVar;
        CardView.this.setBackgroundDrawable(gVar);
        p(aVar);
    }

    @Override // b.d.c.e
    public void i(d dVar, float f) {
        g o = o(dVar);
        Objects.requireNonNull(o);
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
        float f2 = (int) (f + 0.5f);
        if (o.f != f2) {
            o.f = f2;
            o.l = true;
            o.invalidateSelf();
        }
        p(dVar);
    }

    @Override // b.d.c.e
    public void j(d dVar) {
        g o = o(dVar);
        CardView.a aVar = (CardView.a) dVar;
        o.o = aVar.a();
        o.invalidateSelf();
        p(aVar);
    }

    @Override // b.d.c.e
    public void k(d dVar, ColorStateList colorStateList) {
        g o = o(dVar);
        o.c(colorStateList);
        o.invalidateSelf();
    }

    @Override // b.d.c.e
    public float l(d dVar) {
        return o(dVar).j;
    }

    @Override // b.d.c.e
    public void m(d dVar, float f) {
        g o = o(dVar);
        o.d(o.j, f);
        p(dVar);
    }

    public final g o(d dVar) {
        return (g) ((CardView.a) dVar).f102a;
    }

    public void p(d dVar) {
        Rect rect = new Rect();
        o(dVar).getPadding(rect);
        int ceil = (int) Math.ceil(d(dVar));
        int ceil2 = (int) Math.ceil(c(dVar));
        CardView.a aVar = (CardView.a) dVar;
        CardView cardView = CardView.this;
        if (ceil > cardView.d) {
            super/*android.widget.FrameLayout*/.setMinimumWidth(ceil);
        }
        CardView cardView2 = CardView.this;
        if (ceil2 > cardView2.e) {
            super/*android.widget.FrameLayout*/.setMinimumHeight(ceil2);
        }
        ((CardView.a) dVar).b(rect.left, rect.top, rect.right, rect.bottom);
    }
}

package c.d.a.a.v;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import c.d.a.a.x.g;
import c.d.a.a.x.j;
import c.d.a.a.x.n;

/* loaded from: classes.dex */
public class a extends Drawable implements n, b.h.d.k.a {

    /* renamed from: b, reason: collision with root package name */
    public b f2417b;

    public static final class b extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public g f2418a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f2419b;

        public b(b bVar) {
            this.f2418a = (g) bVar.f2418a.f2429b.newDrawable();
            this.f2419b = bVar.f2419b;
        }

        public b(g gVar) {
            this.f2418a = gVar;
            this.f2419b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(new b(this), null);
        }
    }

    public a(b bVar, C0087a c0087a) {
        this.f2417b = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f2417b;
        if (bVar.f2419b) {
            bVar.f2418a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2417b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2417b.f2418a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2417b = new b(this.f2417b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2417b.f2418a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f2417b.f2418a.setState(iArr)) {
            onStateChange = true;
        }
        boolean c2 = c.d.a.a.v.b.c(iArr);
        b bVar = this.f2417b;
        if (bVar.f2419b == c2) {
            return onStateChange;
        }
        bVar.f2419b = c2;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2417b.f2418a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2417b.f2418a.setColorFilter(colorFilter);
    }

    @Override // c.d.a.a.x.n
    public void setShapeAppearanceModel(j jVar) {
        g gVar = this.f2417b.f2418a;
        gVar.f2429b.f2432a = jVar;
        gVar.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTint(int i) {
        this.f2417b.f2418a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTintList(ColorStateList colorStateList) {
        this.f2417b.f2418a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2417b.f2418a.setTintMode(mode);
    }

    public a(j jVar) {
        this.f2417b = new b(new g(jVar));
    }
}

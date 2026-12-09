package c.b.a.q.j;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* loaded from: classes.dex */
public abstract class e<Z> extends i<ImageView, Z> {
    public Animatable d;

    public e(ImageView imageView) {
        super(imageView);
    }

    @Override // c.b.a.q.j.h
    public void b(Drawable drawable) {
        m(null);
        ((ImageView) this.f1725b).setImageDrawable(drawable);
    }

    @Override // c.b.a.q.j.h
    public void c(Z z, c.b.a.q.k.b<? super Z> bVar) {
        m(z);
    }

    @Override // c.b.a.q.j.h
    public void d(Drawable drawable) {
        m(null);
        ((ImageView) this.f1725b).setImageDrawable(drawable);
    }

    @Override // c.b.a.n.m
    public void e() {
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // c.b.a.q.j.h
    public void g(Drawable drawable) {
        this.f1726c.a();
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.stop();
        }
        m(null);
        ((ImageView) this.f1725b).setImageDrawable(drawable);
    }

    @Override // c.b.a.n.m
    public void i() {
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.start();
        }
    }

    public abstract void l(Z z);

    public final void m(Z z) {
        l(z);
        if (!(z instanceof Animatable)) {
            this.d = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.d = animatable;
        animatable.start();
    }
}

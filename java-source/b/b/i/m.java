package b.b.i;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f523a;

    /* renamed from: b, reason: collision with root package name */
    public v0 f524b;

    /* renamed from: c, reason: collision with root package name */
    public v0 f525c;

    public m(ImageView imageView) {
        this.f523a = imageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        Drawable drawable = this.f523a.getDrawable();
        if (drawable != null) {
            e0.b(drawable);
        }
        if (drawable != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z = true;
            if (i <= 21 && i == 21) {
                if (this.f525c == null) {
                    this.f525c = new v0();
                }
                v0 v0Var = this.f525c;
                PorterDuff.Mode mode = null;
                v0Var.f559a = null;
                v0Var.d = false;
                v0Var.f560b = null;
                v0Var.f561c = false;
                ImageView imageView = this.f523a;
                ColorStateList imageTintList = i >= 21 ? imageView.getImageTintList() : imageView instanceof b.h.k.g ? ((b.h.k.g) imageView).getSupportImageTintList() : null;
                if (imageTintList != null) {
                    v0Var.d = true;
                    v0Var.f559a = imageTintList;
                }
                ImageView imageView2 = this.f523a;
                if (i >= 21) {
                    mode = imageView2.getImageTintMode();
                } else if (imageView2 instanceof b.h.k.g) {
                    mode = ((b.h.k.g) imageView2).getSupportImageTintMode();
                }
                if (mode != null) {
                    v0Var.f561c = true;
                    v0Var.f560b = mode;
                }
                if (v0Var.d || v0Var.f561c) {
                    j.f(drawable, v0Var, this.f523a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            v0 v0Var2 = this.f524b;
            if (v0Var2 != null) {
                j.f(drawable, v0Var2, this.f523a.getDrawableState());
            }
        }
    }

    public boolean b() {
        return Build.VERSION.SDK_INT < 21 || !(this.f523a.getBackground() instanceof RippleDrawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(AttributeSet attributeSet, int i) {
        Drawable drawable;
        Drawable drawable2;
        int l;
        int i2 = Build.VERSION.SDK_INT;
        x0 q = x0.q(this.f523a.getContext(), attributeSet, b.b.b.f, i, 0);
        try {
            Drawable drawable3 = this.f523a.getDrawable();
            if (drawable3 == null && (l = q.l(1, -1)) != -1 && (drawable3 = b.b.d.a.a.b(this.f523a.getContext(), l)) != null) {
                this.f523a.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                e0.b(drawable3);
            }
            if (q.o(2)) {
                ImageView imageView = this.f523a;
                ColorStateList c2 = q.c(2);
                if (i2 >= 21) {
                    imageView.setImageTintList(c2);
                    if (i2 == 21 && (drawable2 = imageView.getDrawable()) != null && imageView.getImageTintList() != null) {
                        if (drawable2.isStateful()) {
                            drawable2.setState(imageView.getDrawableState());
                        }
                        imageView.setImageDrawable(drawable2);
                    }
                } else if (imageView instanceof b.h.k.g) {
                    ((b.h.k.g) imageView).setSupportImageTintList(c2);
                }
            }
            if (q.o(3)) {
                ImageView imageView2 = this.f523a;
                PorterDuff.Mode d = e0.d(q.j(3, -1), null);
                if (i2 >= 21) {
                    imageView2.setImageTintMode(d);
                    if (i2 == 21 && (drawable = imageView2.getDrawable()) != null && imageView2.getImageTintList() != null) {
                        if (drawable.isStateful()) {
                            drawable.setState(imageView2.getDrawableState());
                        }
                        imageView2.setImageDrawable(drawable);
                    }
                } else if (imageView2 instanceof b.h.k.g) {
                    ((b.h.k.g) imageView2).setSupportImageTintMode(d);
                }
            }
            q.f578b.recycle();
        } catch (Throwable th) {
            q.f578b.recycle();
            throw th;
        }
    }

    public void d(int i) {
        if (i != 0) {
            Drawable b2 = b.b.d.a.a.b(this.f523a.getContext(), i);
            if (b2 != null) {
                e0.b(b2);
            }
            this.f523a.setImageDrawable(b2);
        } else {
            this.f523a.setImageDrawable(null);
        }
        a();
    }

    public void e(ColorStateList colorStateList) {
        if (this.f524b == null) {
            this.f524b = new v0();
        }
        v0 v0Var = this.f524b;
        v0Var.f559a = colorStateList;
        v0Var.d = true;
        a();
    }

    public void f(PorterDuff.Mode mode) {
        if (this.f524b == null) {
            this.f524b = new v0();
        }
        v0 v0Var = this.f524b;
        v0Var.f560b = mode;
        v0Var.f561c = true;
        a();
    }
}

package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import b.h.c.b.g;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f580a;

    /* renamed from: b, reason: collision with root package name */
    public v0 f581b;

    /* renamed from: c, reason: collision with root package name */
    public v0 f582c;
    public v0 d;
    public v0 e;
    public v0 f;
    public v0 g;
    public v0 h;
    public final a0 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public static class a extends g.a {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<y> f583a;

        /* renamed from: b, reason: collision with root package name */
        public final int f584b;

        /* renamed from: c, reason: collision with root package name */
        public final int f585c;

        /* renamed from: b.b.i.y$a$a, reason: collision with other inner class name */
        public class RunnableC0018a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            public final WeakReference<y> f586b;

            /* renamed from: c, reason: collision with root package name */
            public final Typeface f587c;

            public RunnableC0018a(a aVar, WeakReference<y> weakReference, Typeface typeface) {
                this.f586b = weakReference;
                this.f587c = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                y yVar = this.f586b.get();
                if (yVar == null) {
                    return;
                }
                Typeface typeface = this.f587c;
                if (yVar.m) {
                    yVar.f580a.setTypeface(typeface);
                    yVar.l = typeface;
                }
            }
        }

        public a(y yVar, int i, int i2) {
            this.f583a = new WeakReference<>(yVar);
            this.f584b = i;
            this.f585c = i2;
        }

        @Override // b.h.c.b.g.a
        public void c(int i) {
        }

        @Override // b.h.c.b.g.a
        public void d(Typeface typeface) {
            int i;
            y yVar = this.f583a.get();
            if (yVar == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f584b) != -1) {
                typeface = Typeface.create(typeface, i, (this.f585c & 2) != 0);
            }
            yVar.f580a.post(new RunnableC0018a(this, this.f583a, typeface));
        }
    }

    public y(TextView textView) {
        this.f580a = textView;
        this.i = new a0(textView);
    }

    public static v0 c(Context context, j jVar, int i) {
        ColorStateList d = jVar.d(context, i);
        if (d == null) {
            return null;
        }
        v0 v0Var = new v0();
        v0Var.d = true;
        v0Var.f559a = d;
        return v0Var;
    }

    public final void a(Drawable drawable, v0 v0Var) {
        if (drawable == null || v0Var == null) {
            return;
        }
        j.f(drawable, v0Var, this.f580a.getDrawableState());
    }

    public void b() {
        if (this.f581b != null || this.f582c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.f580a.getCompoundDrawables();
            a(compoundDrawables[0], this.f581b);
            a(compoundDrawables[1], this.f582c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f580a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public boolean d() {
        a0 a0Var = this.i;
        return a0Var.i() && a0Var.f456a != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:251:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(android.util.AttributeSet r29, int r30) {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.i.y.e(android.util.AttributeSet, int):void");
    }

    public void f(Context context, int i) {
        String m;
        ColorStateList c2;
        x0 x0Var = new x0(context, context.obtainStyledAttributes(i, b.b.b.x));
        if (x0Var.o(14)) {
            this.f580a.setAllCaps(x0Var.a(14, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23 && x0Var.o(3) && (c2 = x0Var.c(3)) != null) {
            this.f580a.setTextColor(c2);
        }
        if (x0Var.o(0) && x0Var.f(0, -1) == 0) {
            this.f580a.setTextSize(0, 0.0f);
        }
        j(context, x0Var);
        if (i2 >= 26 && x0Var.o(13) && (m = x0Var.m(13)) != null) {
            this.f580a.setFontVariationSettings(m);
        }
        x0Var.f578b.recycle();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.f580a.setTypeface(typeface, this.j);
        }
    }

    public void g(int i, int i2, int i3, int i4) {
        a0 a0Var = this.i;
        if (a0Var.i()) {
            DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
            a0Var.j(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (a0Var.g()) {
                a0Var.a();
            }
        }
    }

    public void h(int[] iArr, int i) {
        a0 a0Var = this.i;
        if (a0Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                a0Var.f = a0Var.b(iArr2);
                if (!a0Var.h()) {
                    StringBuilder e = c.a.a.a.a.e("None of the preset sizes is valid: ");
                    e.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(e.toString());
                }
            } else {
                a0Var.g = false;
            }
            if (a0Var.g()) {
                a0Var.a();
            }
        }
    }

    public void i(int i) {
        a0 a0Var = this.i;
        if (a0Var.i()) {
            if (i == 0) {
                a0Var.f456a = 0;
                a0Var.d = -1.0f;
                a0Var.e = -1.0f;
                a0Var.f458c = -1.0f;
                a0Var.f = new int[0];
                a0Var.f457b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(c.a.a.a.a.l("Unknown auto-size text type: ", i));
            }
            DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
            a0Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (a0Var.g()) {
                a0Var.a();
            }
        }
    }

    public final void j(Context context, x0 x0Var) {
        String m;
        Typeface create;
        Typeface typeface;
        int i = Build.VERSION.SDK_INT;
        this.j = x0Var.j(2, this.j);
        if (i >= 28) {
            int j = x0Var.j(11, -1);
            this.k = j;
            if (j != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        if (!x0Var.o(10) && !x0Var.o(12)) {
            if (x0Var.o(1)) {
                this.m = false;
                int j2 = x0Var.j(1, 1);
                if (j2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (j2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (j2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.l = typeface;
                return;
            }
            return;
        }
        this.l = null;
        int i2 = x0Var.o(12) ? 12 : 10;
        int i3 = this.k;
        int i4 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface i5 = x0Var.i(i2, this.j, new a(this, i3, i4));
                if (i5 != null) {
                    if (i >= 28 && this.k != -1) {
                        i5 = Typeface.create(Typeface.create(i5, 0), this.k, (this.j & 2) != 0);
                    }
                    this.l = i5;
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (m = x0Var.m(i2)) == null) {
            return;
        }
        if (i < 28 || this.k == -1) {
            create = Typeface.create(m, this.j);
        } else {
            create = Typeface.create(Typeface.create(m, 0), this.k, (this.j & 2) != 0);
        }
        this.l = create;
    }
}

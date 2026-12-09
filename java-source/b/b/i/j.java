package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import b.b.i.n0;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f505b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static j f506c;

    /* renamed from: a, reason: collision with root package name */
    public n0 f507a;

    public static class a implements n0.e {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f508a = {R.drawable.gh, R.drawable.gf, R.drawable.f9};

        /* renamed from: b, reason: collision with root package name */
        public final int[] f509b = {R.drawable.fg, R.drawable.a3, R.drawable.fl, R.drawable.fh, R.drawable.fi, R.drawable.fk, R.drawable.fj};

        /* renamed from: c, reason: collision with root package name */
        public final int[] f510c = {R.drawable.ge, R.drawable.gg, R.drawable.ff, R.drawable.a8, R.drawable.g9, R.drawable.ga, R.drawable.gc, R.drawable.g_, R.drawable.gb, R.drawable.gd};
        public final int[] d = {R.drawable.g0, R.drawable.h, R.drawable.fz};
        public final int[] e = {R.drawable.a7, R.drawable.a9};
        public final int[] f = {R.drawable.f2609b, R.drawable.f, R.drawable.f2610c, R.drawable.g};

        public final boolean a(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList b(Context context, int i) {
            int b2 = s0.b(context, R.attr.dt);
            return new ColorStateList(new int[][]{s0.f553b, s0.d, s0.f554c, s0.f}, new int[]{s0.a(context, R.attr.dr), b.h.d.a.a(b2, i), b.h.d.a.a(b2, i), i});
        }

        public ColorStateList c(Context context, int i) {
            if (i == R.drawable.k) {
                return b.b.d.a.a.a(context, R.color.t);
            }
            if (i == R.drawable.g7) {
                return b.b.d.a.a.a(context, R.color.w);
            }
            if (i == R.drawable.a6) {
                int[][] iArr = new int[3][];
                int[] iArr2 = new int[3];
                ColorStateList c2 = s0.c(context, R.attr.e9);
                if (c2 == null || !c2.isStateful()) {
                    iArr[0] = s0.f553b;
                    iArr2[0] = s0.a(context, R.attr.e9);
                    iArr[1] = s0.e;
                    iArr2[1] = s0.b(context, R.attr.ds);
                    iArr[2] = s0.f;
                    iArr2[2] = s0.b(context, R.attr.e9);
                } else {
                    iArr[0] = s0.f553b;
                    iArr2[0] = c2.getColorForState(iArr[0], 0);
                    iArr[1] = s0.e;
                    iArr2[1] = s0.b(context, R.attr.ds);
                    iArr[2] = s0.f;
                    iArr2[2] = c2.getDefaultColor();
                }
                return new ColorStateList(iArr, iArr2);
            }
            if (i == R.drawable.e) {
                return b(context, s0.b(context, R.attr.dr));
            }
            if (i == R.drawable.f2608a) {
                return b(context, 0);
            }
            if (i == R.drawable.d) {
                return b(context, s0.b(context, R.attr.dp));
            }
            if (i == R.drawable.g6 || i == R.drawable.a5) {
                return b.b.d.a.a.a(context, R.color.v);
            }
            if (a(this.f509b, i)) {
                return s0.c(context, R.attr.du);
            }
            if (a(this.e, i)) {
                return b.b.d.a.a.a(context, R.color.s);
            }
            if (a(this.f, i)) {
                return b.b.d.a.a.a(context, R.color.r);
            }
            if (i == R.drawable.a2) {
                return b.b.d.a.a.a(context, R.color.u);
            }
            return null;
        }

        public final void d(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f505b;
            }
            drawable.setColorFilter(j.c(i, mode));
        }
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (f506c == null) {
                e();
            }
            jVar = f506c;
        }
        return jVar;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        synchronized (j.class) {
            h = n0.h(i, mode);
        }
        return h;
    }

    public static synchronized void e() {
        synchronized (j.class) {
            if (f506c == null) {
                j jVar = new j();
                f506c = jVar;
                jVar.f507a = n0.d();
                n0 n0Var = f506c.f507a;
                a aVar = new a();
                synchronized (n0Var) {
                    n0Var.g = aVar;
                }
            }
        }
    }

    public static void f(Drawable drawable, v0 v0Var, int[] iArr) {
        PorterDuff.Mode mode = n0.h;
        if (e0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = v0Var.d;
        if (z || v0Var.f561c) {
            PorterDuffColorFilter porterDuffColorFilter = null;
            ColorStateList colorStateList = z ? v0Var.f559a : null;
            PorterDuff.Mode mode2 = v0Var.f561c ? v0Var.f560b : n0.h;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilter = n0.h(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized Drawable b(Context context, int i) {
        return this.f507a.f(context, i);
    }

    public synchronized ColorStateList d(Context context, int i) {
        return this.f507a.i(context, i);
    }
}

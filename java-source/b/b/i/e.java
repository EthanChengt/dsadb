package b.b.i;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final View f478a;
    public v0 d;
    public v0 e;
    public v0 f;

    /* renamed from: c, reason: collision with root package name */
    public int f480c = -1;

    /* renamed from: b, reason: collision with root package name */
    public final j f479b = j.a();

    public e(View view) {
        this.f478a = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        Drawable background = this.f478a.getBackground();
        if (background != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z = true;
            if (i <= 21 ? i == 21 : this.d != null) {
                if (this.f == null) {
                    this.f = new v0();
                }
                v0 v0Var = this.f;
                PorterDuff.Mode mode = null;
                v0Var.f559a = null;
                v0Var.d = false;
                v0Var.f560b = null;
                v0Var.f561c = false;
                ColorStateList h = b.h.j.m.h(this.f478a);
                if (h != null) {
                    v0Var.d = true;
                    v0Var.f559a = h;
                }
                View view = this.f478a;
                if (i >= 21) {
                    mode = view.getBackgroundTintMode();
                } else if (view instanceof b.h.j.l) {
                    mode = ((b.h.j.l) view).getSupportBackgroundTintMode();
                }
                if (mode != null) {
                    v0Var.f561c = true;
                    v0Var.f560b = mode;
                }
                if (v0Var.d || v0Var.f561c) {
                    j.f(background, v0Var, this.f478a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            v0 v0Var2 = this.e;
            if (v0Var2 != null) {
                j.f(background, v0Var2, this.f478a.getDrawableState());
                return;
            }
            v0 v0Var3 = this.d;
            if (v0Var3 != null) {
                j.f(background, v0Var3, this.f478a.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        v0 v0Var = this.e;
        if (v0Var != null) {
            return v0Var.f559a;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        v0 v0Var = this.e;
        if (v0Var != null) {
            return v0Var.f560b;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:3:0x000f, B:5:0x0016, B:7:0x002c, B:8:0x002f, B:10:0x0038, B:12:0x0042, B:14:0x0047, B:16:0x0051, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0073, B:29:0x0077, B:30:0x007c, B:32:0x0083, B:34:0x0092, B:36:0x0097, B:38:0x00a1, B:42:0x00ac, B:44:0x00b2, B:45:0x00b9, B:47:0x00bd, B:49:0x00c1), top: B:2:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(android.util.AttributeSet r8, int r9) {
        /*
            r7 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            android.view.View r1 = r7.f478a
            android.content.Context r1 = r1.getContext()
            int[] r2 = b.b.b.A
            r3 = 0
            b.b.i.x0 r8 = b.b.i.x0.q(r1, r8, r2, r9, r3)
            boolean r9 = r8.o(r3)     // Catch: java.lang.Throwable -> L6d
            r1 = -1
            if (r9 == 0) goto L2f
            int r9 = r8.l(r3, r1)     // Catch: java.lang.Throwable -> L6d
            r7.f480c = r9     // Catch: java.lang.Throwable -> L6d
            b.b.i.j r9 = r7.f479b     // Catch: java.lang.Throwable -> L6d
            android.view.View r2 = r7.f478a     // Catch: java.lang.Throwable -> L6d
            android.content.Context r2 = r2.getContext()     // Catch: java.lang.Throwable -> L6d
            int r4 = r7.f480c     // Catch: java.lang.Throwable -> L6d
            android.content.res.ColorStateList r9 = r9.d(r2, r4)     // Catch: java.lang.Throwable -> L6d
            if (r9 == 0) goto L2f
            r7.g(r9)     // Catch: java.lang.Throwable -> L6d
        L2f:
            r9 = 1
            boolean r2 = r8.o(r9)     // Catch: java.lang.Throwable -> L6d
            r4 = 21
            if (r2 == 0) goto L7c
            android.view.View r2 = r7.f478a     // Catch: java.lang.Throwable -> L6d
            android.content.res.ColorStateList r5 = r8.c(r9)     // Catch: java.lang.Throwable -> L6d
            java.util.WeakHashMap<android.view.View, java.lang.String> r6 = b.h.j.m.f833a     // Catch: java.lang.Throwable -> L6d
            if (r0 < r4) goto L73
            r2.setBackgroundTintList(r5)     // Catch: java.lang.Throwable -> L6d
            if (r0 != r4) goto L7c
            android.graphics.drawable.Drawable r5 = r2.getBackground()     // Catch: java.lang.Throwable -> L6d
            android.content.res.ColorStateList r6 = r2.getBackgroundTintList()     // Catch: java.lang.Throwable -> L6d
            if (r6 != 0) goto L5a
            android.graphics.PorterDuff$Mode r6 = r2.getBackgroundTintMode()     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L58
            goto L5a
        L58:
            r6 = 0
            goto L5b
        L5a:
            r6 = 1
        L5b:
            if (r5 == 0) goto L7c
            if (r6 == 0) goto L7c
            boolean r6 = r5.isStateful()     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L6f
            int[] r6 = r2.getDrawableState()     // Catch: java.lang.Throwable -> L6d
            r5.setState(r6)     // Catch: java.lang.Throwable -> L6d
            goto L6f
        L6d:
            r9 = move-exception
            goto Lcc
        L6f:
            r2.setBackground(r5)     // Catch: java.lang.Throwable -> L6d
            goto L7c
        L73:
            boolean r6 = r2 instanceof b.h.j.l     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L7c
            b.h.j.l r2 = (b.h.j.l) r2     // Catch: java.lang.Throwable -> L6d
            r2.setSupportBackgroundTintList(r5)     // Catch: java.lang.Throwable -> L6d
        L7c:
            r2 = 2
            boolean r5 = r8.o(r2)     // Catch: java.lang.Throwable -> L6d
            if (r5 == 0) goto Lc6
            android.view.View r5 = r7.f478a     // Catch: java.lang.Throwable -> L6d
            int r1 = r8.j(r2, r1)     // Catch: java.lang.Throwable -> L6d
            r2 = 0
            android.graphics.PorterDuff$Mode r1 = b.b.i.e0.d(r1, r2)     // Catch: java.lang.Throwable -> L6d
            java.util.WeakHashMap<android.view.View, java.lang.String> r2 = b.h.j.m.f833a     // Catch: java.lang.Throwable -> L6d
            if (r0 < r4) goto Lbd
            r5.setBackgroundTintMode(r1)     // Catch: java.lang.Throwable -> L6d
            if (r0 != r4) goto Lc6
            android.graphics.drawable.Drawable r0 = r5.getBackground()     // Catch: java.lang.Throwable -> L6d
            android.content.res.ColorStateList r1 = r5.getBackgroundTintList()     // Catch: java.lang.Throwable -> L6d
            if (r1 != 0) goto La7
            android.graphics.PorterDuff$Mode r1 = r5.getBackgroundTintMode()     // Catch: java.lang.Throwable -> L6d
            if (r1 == 0) goto La8
        La7:
            r3 = 1
        La8:
            if (r0 == 0) goto Lc6
            if (r3 == 0) goto Lc6
            boolean r9 = r0.isStateful()     // Catch: java.lang.Throwable -> L6d
            if (r9 == 0) goto Lb9
            int[] r9 = r5.getDrawableState()     // Catch: java.lang.Throwable -> L6d
            r0.setState(r9)     // Catch: java.lang.Throwable -> L6d
        Lb9:
            r5.setBackground(r0)     // Catch: java.lang.Throwable -> L6d
            goto Lc6
        Lbd:
            boolean r9 = r5 instanceof b.h.j.l     // Catch: java.lang.Throwable -> L6d
            if (r9 == 0) goto Lc6
            b.h.j.l r5 = (b.h.j.l) r5     // Catch: java.lang.Throwable -> L6d
            r5.setSupportBackgroundTintMode(r1)     // Catch: java.lang.Throwable -> L6d
        Lc6:
            android.content.res.TypedArray r8 = r8.f578b
            r8.recycle()
            return
        Lcc:
            android.content.res.TypedArray r8 = r8.f578b
            r8.recycle()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.i.e.d(android.util.AttributeSet, int):void");
    }

    public void e() {
        this.f480c = -1;
        g(null);
        a();
    }

    public void f(int i) {
        this.f480c = i;
        j jVar = this.f479b;
        g(jVar != null ? jVar.d(this.f478a.getContext(), i) : null);
        a();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new v0();
            }
            v0 v0Var = this.d;
            v0Var.f559a = colorStateList;
            v0Var.d = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new v0();
        }
        v0 v0Var = this.e;
        v0Var.f559a = colorStateList;
        v0Var.d = true;
        a();
    }

    public void i(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new v0();
        }
        v0 v0Var = this.e;
        v0Var.f560b = mode;
        v0Var.f561c = true;
        a();
    }
}

package b.b.i;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final CompoundButton f498a;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f499b = null;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f500c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public i(CompoundButton compoundButton) {
        this.f498a = compoundButton;
    }

    public void a() {
        Drawable s = b.h.b.f.s(this.f498a);
        if (s != null) {
            if (this.d || this.e) {
                Drawable mutate = b.h.b.f.e0(s).mutate();
                if (this.d) {
                    b.h.b.f.Y(mutate, this.f499b);
                }
                if (this.e) {
                    b.h.b.f.Z(mutate, this.f500c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f498a.getDrawableState());
                }
                this.f498a.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:3:0x000e, B:5:0x0014, B:8:0x001a, B:10:0x002b, B:12:0x0031, B:14:0x0037, B:15:0x0044, B:17:0x004b, B:18:0x0054, B:20:0x005b, B:22:0x006d, B:23:0x0071, B:25:0x0075), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:3:0x000e, B:5:0x0014, B:8:0x001a, B:10:0x002b, B:12:0x0031, B:14:0x0037, B:15:0x0044, B:17:0x004b, B:18:0x0054, B:20:0x005b, B:22:0x006d, B:23:0x0071, B:25:0x0075), top: B:2:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(android.util.AttributeSet r5, int r6) {
        /*
            r4 = this;
            android.widget.CompoundButton r0 = r4.f498a
            android.content.Context r0 = r0.getContext()
            int[] r1 = b.b.b.l
            r2 = 0
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r1, r6, r2)
            r6 = 1
            boolean r0 = r5.hasValue(r6)     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L28
            int r0 = r5.getResourceId(r6, r2)     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L28
            android.widget.CompoundButton r1 = r4.f498a     // Catch: android.content.res.Resources.NotFoundException -> L28 java.lang.Throwable -> L7e
            android.content.Context r3 = r1.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L28 java.lang.Throwable -> L7e
            android.graphics.drawable.Drawable r0 = b.b.d.a.a.b(r3, r0)     // Catch: android.content.res.Resources.NotFoundException -> L28 java.lang.Throwable -> L7e
            r1.setButtonDrawable(r0)     // Catch: android.content.res.Resources.NotFoundException -> L28 java.lang.Throwable -> L7e
            goto L29
        L28:
            r6 = 0
        L29:
            if (r6 != 0) goto L44
            boolean r6 = r5.hasValue(r2)     // Catch: java.lang.Throwable -> L7e
            if (r6 == 0) goto L44
            int r6 = r5.getResourceId(r2, r2)     // Catch: java.lang.Throwable -> L7e
            if (r6 == 0) goto L44
            android.widget.CompoundButton r0 = r4.f498a     // Catch: java.lang.Throwable -> L7e
            android.content.Context r1 = r0.getContext()     // Catch: java.lang.Throwable -> L7e
            android.graphics.drawable.Drawable r6 = b.b.d.a.a.b(r1, r6)     // Catch: java.lang.Throwable -> L7e
            r0.setButtonDrawable(r6)     // Catch: java.lang.Throwable -> L7e
        L44:
            r6 = 2
            boolean r0 = r5.hasValue(r6)     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L54
            android.widget.CompoundButton r0 = r4.f498a     // Catch: java.lang.Throwable -> L7e
            android.content.res.ColorStateList r6 = r5.getColorStateList(r6)     // Catch: java.lang.Throwable -> L7e
            b.h.b.f.M(r0, r6)     // Catch: java.lang.Throwable -> L7e
        L54:
            r6 = 3
            boolean r0 = r5.hasValue(r6)     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L7a
            android.widget.CompoundButton r0 = r4.f498a     // Catch: java.lang.Throwable -> L7e
            r1 = -1
            int r6 = r5.getInt(r6, r1)     // Catch: java.lang.Throwable -> L7e
            r1 = 0
            android.graphics.PorterDuff$Mode r6 = b.b.i.e0.d(r6, r1)     // Catch: java.lang.Throwable -> L7e
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L7e
            r2 = 21
            if (r1 < r2) goto L71
            r0.setButtonTintMode(r6)     // Catch: java.lang.Throwable -> L7e
            goto L7a
        L71:
            boolean r1 = r0 instanceof b.h.k.e     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L7a
            b.h.k.e r0 = (b.h.k.e) r0     // Catch: java.lang.Throwable -> L7e
            r0.setSupportButtonTintMode(r6)     // Catch: java.lang.Throwable -> L7e
        L7a:
            r5.recycle()
            return
        L7e:
            r6 = move-exception
            r5.recycle()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.i.i.b(android.util.AttributeSet, int):void");
    }
}

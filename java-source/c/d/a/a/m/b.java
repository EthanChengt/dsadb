package c.d.a.a.m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f2304a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f2305b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f2306c;
    public final ColorStateList d;
    public final int e;
    public final c.d.a.a.x.j f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, c.d.a.a.x.j jVar, Rect rect) {
        b.h.b.f.e(rect.left);
        b.h.b.f.e(rect.top);
        b.h.b.f.e(rect.right);
        b.h.b.f.e(rect.bottom);
        this.f2304a = rect;
        this.f2305b = colorStateList2;
        this.f2306c = colorStateList;
        this.d = colorStateList3;
        this.e = i;
        this.f = jVar;
    }

    public static b a(Context context, int i) {
        if (!(i != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, c.d.a.a.b.n);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList h = c.d.a.a.a.h(context, obtainStyledAttributes, 4);
        ColorStateList h2 = c.d.a.a.a.h(context, obtainStyledAttributes, 9);
        ColorStateList h3 = c.d.a.a.a.h(context, obtainStyledAttributes, 7);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        c.d.a.a.x.j a2 = c.d.a.a.x.j.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new c.d.a.a.x.a(0)).a();
        obtainStyledAttributes.recycle();
        return new b(h, h2, h3, dimensionPixelSize, a2, rect);
    }

    public void b(TextView textView) {
        c.d.a.a.x.g gVar = new c.d.a.a.x.g();
        c.d.a.a.x.g gVar2 = new c.d.a.a.x.g();
        gVar.setShapeAppearanceModel(this.f);
        gVar2.setShapeAppearanceModel(this.f);
        gVar.p(this.f2306c);
        gVar.u(this.e, this.d);
        textView.setTextColor(this.f2305b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f2305b.withAlpha(30), gVar, gVar2) : gVar;
        Rect rect = this.f2304a;
        InsetDrawable insetDrawable = new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
        textView.setBackground(insetDrawable);
    }
}

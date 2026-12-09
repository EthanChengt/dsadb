package c.d.a.a.m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final b f2307a;

    /* renamed from: b, reason: collision with root package name */
    public final b f2308b;

    /* renamed from: c, reason: collision with root package name */
    public final b f2309c;
    public final b d;
    public final b e;
    public final b f;
    public final b g;
    public final Paint h;

    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(c.d.a.a.a.v(context, R.attr.mc, g.class.getCanonicalName()), c.d.a.a.b.m);
        this.f2307a = b.a(context, obtainStyledAttributes.getResourceId(3, 0));
        this.g = b.a(context, obtainStyledAttributes.getResourceId(1, 0));
        this.f2308b = b.a(context, obtainStyledAttributes.getResourceId(2, 0));
        this.f2309c = b.a(context, obtainStyledAttributes.getResourceId(4, 0));
        ColorStateList h = c.d.a.a.a.h(context, obtainStyledAttributes, 5);
        this.d = b.a(context, obtainStyledAttributes.getResourceId(7, 0));
        this.e = b.a(context, obtainStyledAttributes.getResourceId(6, 0));
        this.f = b.a(context, obtainStyledAttributes.getResourceId(8, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(h.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}

package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import b.h.c.b.g;

/* loaded from: classes.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f577a;

    /* renamed from: b, reason: collision with root package name */
    public final TypedArray f578b;

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f579c;

    public x0(Context context, TypedArray typedArray) {
        this.f577a = context;
        this.f578b = typedArray;
    }

    public static x0 p(Context context, AttributeSet attributeSet, int[] iArr) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static x0 q(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z) {
        return this.f578b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.f578b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList a2;
        return (!this.f578b.hasValue(i) || (resourceId = this.f578b.getResourceId(i, 0)) == 0 || (a2 = b.b.d.a.a.a(this.f577a, resourceId)) == null) ? this.f578b.getColorStateList(i) : a2;
    }

    public float d(int i, float f) {
        return this.f578b.getDimension(i, f);
    }

    public int e(int i, int i2) {
        return this.f578b.getDimensionPixelOffset(i, i2);
    }

    public int f(int i, int i2) {
        return this.f578b.getDimensionPixelSize(i, i2);
    }

    public Drawable g(int i) {
        int resourceId;
        return (!this.f578b.hasValue(i) || (resourceId = this.f578b.getResourceId(i, 0)) == 0) ? this.f578b.getDrawable(i) : b.b.d.a.a.b(this.f577a, resourceId);
    }

    public Drawable h(int i) {
        int resourceId;
        Drawable g;
        if (!this.f578b.hasValue(i) || (resourceId = this.f578b.getResourceId(i, 0)) == 0) {
            return null;
        }
        j a2 = j.a();
        Context context = this.f577a;
        synchronized (a2) {
            g = a2.f507a.g(context, resourceId, true);
        }
        return g;
    }

    public Typeface i(int i, int i2, g.a aVar) {
        int resourceId = this.f578b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f579c == null) {
            this.f579c = new TypedValue();
        }
        Context context = this.f577a;
        TypedValue typedValue = this.f579c;
        if (context.isRestricted()) {
            return null;
        }
        return b.h.c.b.g.j(context, resourceId, typedValue, i2, aVar, null, true);
    }

    public int j(int i, int i2) {
        return this.f578b.getInt(i, i2);
    }

    public int k(int i, int i2) {
        return this.f578b.getLayoutDimension(i, i2);
    }

    public int l(int i, int i2) {
        return this.f578b.getResourceId(i, i2);
    }

    public String m(int i) {
        return this.f578b.getString(i);
    }

    public CharSequence n(int i) {
        return this.f578b.getText(i);
    }

    public boolean o(int i) {
        return this.f578b.hasValue(i);
    }
}

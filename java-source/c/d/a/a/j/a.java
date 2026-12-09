package c.d.a.a.j;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import b.b.i.g;
import b.h.b.f;
import c.d.a.a.b;
import c.d.a.a.r.n;

/* loaded from: classes.dex */
public class a extends g {
    public static final int[][] g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList e;
    public boolean f;

    public a(Context context, AttributeSet attributeSet) {
        super(n.d(context, attributeSet, com.didjdk.adbhelper.R.attr.cl, com.didjdk.adbhelper.R.style.qh), attributeSet, com.didjdk.adbhelper.R.attr.cl);
        Context context2 = getContext();
        TypedArray e = n.e(context2, attributeSet, b.o, com.didjdk.adbhelper.R.attr.cl, com.didjdk.adbhelper.R.style.qh, new int[0]);
        if (e.hasValue(0)) {
            f.M(this, c.d.a.a.a.h(context2, e, 0));
        }
        this.f = e.getBoolean(1, false);
        e.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.e == null) {
            int[][] iArr = g;
            int[] iArr2 = new int[iArr.length];
            int g2 = c.d.a.a.a.g(this, com.didjdk.adbhelper.R.attr.ds);
            int g3 = c.d.a.a.a.g(this, com.didjdk.adbhelper.R.attr.e8);
            int g4 = c.d.a.a.a.g(this, com.didjdk.adbhelper.R.attr.e1);
            iArr2[0] = c.d.a.a.a.p(g3, g2, 1.0f);
            iArr2[1] = c.d.a.a.a.p(g3, g4, 0.54f);
            iArr2[2] = c.d.a.a.a.p(g3, g4, 0.38f);
            iArr2[3] = c.d.a.a.a.p(g3, g4, 0.38f);
            this.e = new ColorStateList(iArr, iArr2);
        }
        return this.e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && f.t(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        f.M(this, z ? getMaterialThemeColorsTintList() : null);
    }
}

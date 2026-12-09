package c.d.a.a.t;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import b.b.i.r;
import b.h.b.f;
import c.d.a.a.b;
import c.d.a.a.r.n;

/* loaded from: classes.dex */
public class a extends r {
    public static final int[][] g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList e;
    public boolean f;

    public a(Context context, AttributeSet attributeSet) {
        super(n.d(context, attributeSet, com.didjdk.adbhelper.R.attr.nx, com.didjdk.adbhelper.R.style.qi), attributeSet, com.didjdk.adbhelper.R.attr.nx);
        TypedArray e = n.e(getContext(), attributeSet, b.p, com.didjdk.adbhelper.R.attr.nx, com.didjdk.adbhelper.R.style.qi, new int[0]);
        this.f = e.getBoolean(0, false);
        e.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.e == null) {
            int g2 = c.d.a.a.a.g(this, com.didjdk.adbhelper.R.attr.ds);
            int g3 = c.d.a.a.a.g(this, com.didjdk.adbhelper.R.attr.e1);
            int g4 = c.d.a.a.a.g(this, com.didjdk.adbhelper.R.attr.e8);
            int[][] iArr = g;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = c.d.a.a.a.p(g4, g2, 1.0f);
            iArr2[1] = c.d.a.a.a.p(g4, g3, 0.54f);
            iArr2[2] = c.d.a.a.a.p(g4, g3, 0.38f);
            iArr2[3] = c.d.a.a.a.p(g4, g3, 0.38f);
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

package b.h.d.k;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* loaded from: classes.dex */
public final class e extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public int f762a;

    /* renamed from: b, reason: collision with root package name */
    public Drawable.ConstantState f763b;

    /* renamed from: c, reason: collision with root package name */
    public ColorStateList f764c;
    public PorterDuff.Mode d;

    public e(e eVar) {
        this.f764c = null;
        this.d = c.h;
        if (eVar != null) {
            this.f762a = eVar.f762a;
            this.f763b = eVar.f763b;
            this.f764c = eVar.f764c;
            this.d = eVar.d;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f762a;
        Drawable.ConstantState constantState = this.f763b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new d(this, resources) : new c(this, resources);
    }
}

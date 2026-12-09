package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* loaded from: classes.dex */
public class r extends RadioButton implements b.h.k.e, b.h.j.l {

    /* renamed from: b, reason: collision with root package name */
    public final i f546b;

    /* renamed from: c, reason: collision with root package name */
    public final e f547c;
    public final y d;

    public r(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        i iVar = new i(this);
        this.f546b = iVar;
        iVar.b(attributeSet, i);
        e eVar = new e(this);
        this.f547c = eVar;
        eVar.d(attributeSet, i);
        y yVar = new y(this);
        this.d = yVar;
        yVar.e(attributeSet, i);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f547c;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.d;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        i iVar = this.f546b;
        return compoundPaddingLeft;
    }

    @Override // b.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f547c;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // b.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f547c;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // b.h.k.e
    public ColorStateList getSupportButtonTintList() {
        i iVar = this.f546b;
        if (iVar != null) {
            return iVar.f499b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        i iVar = this.f546b;
        if (iVar != null) {
            return iVar.f500c;
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f547c;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f547c;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(b.b.d.a.a.b(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        i iVar = this.f546b;
        if (iVar != null) {
            if (iVar.f) {
                iVar.f = false;
            } else {
                iVar.f = true;
                iVar.a();
            }
        }
    }

    @Override // b.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f547c;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // b.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f547c;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // b.h.k.e
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        i iVar = this.f546b;
        if (iVar != null) {
            iVar.f499b = colorStateList;
            iVar.d = true;
            iVar.a();
        }
    }

    @Override // b.h.k.e
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        i iVar = this.f546b;
        if (iVar != null) {
            iVar.f500c = mode;
            iVar.e = true;
            iVar.a();
        }
    }
}

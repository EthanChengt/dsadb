package b.b.i;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;

/* loaded from: classes.dex */
public class o extends MultiAutoCompleteTextView implements b.h.j.l {
    public static final int[] d = {R.attr.popupBackground};

    /* renamed from: b, reason: collision with root package name */
    public final e f531b;

    /* renamed from: c, reason: collision with root package name */
    public final y f532c;

    public o(Context context, AttributeSet attributeSet) {
        super(u0.a(context), attributeSet, com.didjdk.adbhelper.R.attr.an);
        x0 q = x0.q(getContext(), attributeSet, d, com.didjdk.adbhelper.R.attr.an, 0);
        if (q.o(0)) {
            setDropDownBackgroundDrawable(q.g(0));
        }
        q.f578b.recycle();
        e eVar = new e(this);
        this.f531b = eVar;
        eVar.d(attributeSet, com.didjdk.adbhelper.R.attr.an);
        y yVar = new y(this);
        this.f532c = yVar;
        yVar.e(attributeSet, com.didjdk.adbhelper.R.attr.an);
        yVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f531b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f532c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // b.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f531b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // b.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f531b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        b.b.a.b(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f531b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f531b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(b.b.d.a.a.b(getContext(), i));
    }

    @Override // b.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f531b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // b.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f531b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f532c;
        if (yVar != null) {
            yVar.f(context, i);
        }
    }
}

package b.b.i;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* loaded from: classes.dex */
public class h extends CheckedTextView {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f492c = {R.attr.checkMark};

    /* renamed from: b, reason: collision with root package name */
    public final y f493b;

    public h(Context context, AttributeSet attributeSet) {
        super(u0.a(context), attributeSet, R.attr.checkedTextViewStyle);
        y yVar = new y(this);
        this.f493b = yVar;
        yVar.e(attributeSet, R.attr.checkedTextViewStyle);
        yVar.b();
        x0 q = x0.q(getContext(), attributeSet, f492c, R.attr.checkedTextViewStyle, 0);
        setCheckMarkDrawable(q.g(0));
        q.f578b.recycle();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        y yVar = this.f493b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        b.b.a.b(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(b.b.d.a.a.b(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(b.h.b.f.f0(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f493b;
        if (yVar != null) {
            yVar.f(context, i);
        }
    }
}

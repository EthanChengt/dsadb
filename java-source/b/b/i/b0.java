package b.b.i;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* loaded from: classes.dex */
public class b0 extends ToggleButton {

    /* renamed from: b, reason: collision with root package name */
    public final y f464b;

    public b0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        y yVar = new y(this);
        this.f464b = yVar;
        yVar.e(attributeSet, R.attr.buttonStyleToggle);
    }
}

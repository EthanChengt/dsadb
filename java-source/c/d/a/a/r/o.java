package c.d.a.a.r;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class o extends ImageButton {

    /* renamed from: b, reason: collision with root package name */
    public int f2403b;

    public o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f2403b = getVisibility();
    }

    public o(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2403b = getVisibility();
    }

    public final void b(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f2403b = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f2403b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f2403b = i;
    }
}

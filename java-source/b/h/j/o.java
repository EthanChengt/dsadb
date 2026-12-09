package b.h.j;

import android.view.View;
import b.h.j.m;

/* loaded from: classes.dex */
public final class o extends m.b<CharSequence> {
    public o(int i, Class cls, int i2, int i3) {
        super(i, cls, i2, i3);
    }

    @Override // b.h.j.m.b
    public CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }
}

package b.h.j;

import android.view.View;
import b.h.j.m;

/* loaded from: classes.dex */
public final class n extends m.b<Boolean> {
    public n(int i, Class cls, int i2) {
        super(i, cls, i2);
    }

    @Override // b.h.j.m.b
    public Boolean b(View view) {
        return Boolean.valueOf(view.isScreenReaderFocusable());
    }
}

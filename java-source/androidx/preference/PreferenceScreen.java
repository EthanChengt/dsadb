package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import b.h.c.b.g;
import b.s.f;
import b.s.j;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public boolean T;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, g.a(context, R.attr.no, android.R.attr.preferenceScreenStyle), 0);
        this.T = true;
    }

    @Override // androidx.preference.PreferenceGroup
    public boolean K() {
        return false;
    }

    @Override // androidx.preference.Preference
    public void q() {
        j.b bVar;
        if (this.m != null || this.n != null || J() == 0 || (bVar = this.f171c.j) == null) {
            return;
        }
        f fVar = (f) bVar;
        if (fVar.h() instanceof f.InterfaceC0038f) {
            ((f.InterfaceC0038f) fVar.h()).a(fVar, this);
        }
    }
}

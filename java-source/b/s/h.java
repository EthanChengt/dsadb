package b.s;

import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import java.util.Objects;

/* loaded from: classes.dex */
public class h implements Preference.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PreferenceGroup f1050a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f1051b;

    public h(g gVar, PreferenceGroup preferenceGroup) {
        this.f1051b = gVar;
        this.f1050a = preferenceGroup;
    }

    @Override // androidx.preference.Preference.d
    public boolean a(Preference preference) {
        this.f1050a.L(Integer.MAX_VALUE);
        g gVar = this.f1051b;
        gVar.g.removeCallbacks(gVar.h);
        gVar.g.post(gVar.h);
        Objects.requireNonNull(this.f1050a);
        return true;
    }
}

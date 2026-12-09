package b.s;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.didjdk.adbhelper.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class b extends Preference {
    public long N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, List<Preference> list, long j) {
        super(context, null);
        CharSequence charSequence = null;
        this.E = R.layout.b4;
        Drawable b2 = b.b.d.a.a.b(this.f170b, R.drawable.bo);
        if (this.k != b2) {
            this.k = b2;
            this.j = 0;
            l();
        }
        this.j = R.drawable.bo;
        String string = this.f170b.getString(R.string.c6);
        if ((string == null && this.h != null) || (string != null && !string.equals(this.h))) {
            this.h = string;
            l();
        }
        D(999);
        ArrayList arrayList = new ArrayList();
        for (Preference preference : list) {
            CharSequence charSequence2 = preference.h;
            boolean z = preference instanceof PreferenceGroup;
            if (z && !TextUtils.isEmpty(charSequence2)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference.I)) {
                if (z) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequence2)) {
                charSequence = charSequence == null ? charSequence2 : this.f170b.getString(R.string.h2, charSequence, charSequence2);
            }
        }
        E(charSequence);
        this.N = j + 1000000;
    }

    @Override // androidx.preference.Preference
    public long c() {
        return this.N;
    }

    @Override // androidx.preference.Preference
    public void p(l lVar) {
        super.p(lVar);
        lVar.u = false;
    }
}

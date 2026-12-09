package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import b.h.c.b.g;
import b.m.b.c;
import b.m.b.r;
import b.s.d;
import b.s.f;
import b.s.j;
import b.s.n;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    public CharSequence N;
    public CharSequence O;
    public Drawable P;
    public CharSequence Q;
    public CharSequence R;
    public int S;

    public interface a {
        <T extends Preference> T b(CharSequence charSequence);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, R.attr.fk, android.R.attr.dialogPreferenceStyle), 0);
    }

    @Override // androidx.preference.Preference
    public void q() {
        c dVar;
        j.a aVar = this.f171c.i;
        if (aVar != null) {
            f fVar = (f) aVar;
            if (!(fVar.h() instanceof f.d ? ((f.d) fVar.h()).a(fVar, this) : false) && fVar.r().H("androidx.preference.PreferenceFragment.DIALOG") == null) {
                if (this instanceof EditTextPreference) {
                    String str = this.l;
                    dVar = new b.s.a();
                    Bundle bundle = new Bundle(1);
                    bundle.putString("key", str);
                    dVar.v0(bundle);
                } else if (this instanceof ListPreference) {
                    String str2 = this.l;
                    dVar = new b.s.c();
                    Bundle bundle2 = new Bundle(1);
                    bundle2.putString("key", str2);
                    dVar.v0(bundle2);
                } else {
                    if (!(this instanceof MultiSelectListPreference)) {
                        StringBuilder e = c.a.a.a.a.e("Cannot display dialog for an unknown Preference type: ");
                        e.append(getClass().getSimpleName());
                        e.append(". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                        throw new IllegalArgumentException(e.toString());
                    }
                    String str3 = this.l;
                    dVar = new d();
                    Bundle bundle3 = new Bundle(1);
                    bundle3.putString("key", str3);
                    dVar.v0(bundle3);
                }
                dVar.C0(fVar, 0);
                r r = fVar.r();
                dVar.h0 = false;
                dVar.i0 = true;
                b.m.b.a aVar2 = new b.m.b.a(r);
                aVar2.e(0, dVar, "androidx.preference.PreferenceFragment.DIALOG", 1);
                aVar2.c();
            }
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.f1060c, i, i2);
        String g = g.g(obtainStyledAttributes, 9, 0);
        this.N = g;
        if (g == null) {
            this.N = this.h;
        }
        String string = obtainStyledAttributes.getString(8);
        this.O = string == null ? obtainStyledAttributes.getString(1) : string;
        Drawable drawable = obtainStyledAttributes.getDrawable(6);
        this.P = drawable == null ? obtainStyledAttributes.getDrawable(2) : drawable;
        String string2 = obtainStyledAttributes.getString(11);
        this.Q = string2 == null ? obtainStyledAttributes.getString(3) : string2;
        String string3 = obtainStyledAttributes.getString(10);
        this.R = string3 == null ? obtainStyledAttributes.getString(4) : string3;
        this.S = obtainStyledAttributes.getResourceId(7, obtainStyledAttributes.getResourceId(5, 0));
        obtainStyledAttributes.recycle();
    }
}

package b.s;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.preference.EditTextPreference;
import java.util.Objects;

/* loaded from: classes.dex */
public class a extends e {
    public EditText r0;
    public CharSequence s0;

    @Override // b.s.e
    public boolean K0() {
        return true;
    }

    @Override // b.s.e, b.m.b.c, androidx.fragment.app.Fragment
    public void L(Bundle bundle) {
        super.L(bundle);
        this.s0 = bundle == null ? P0().T : bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
    }

    @Override // b.s.e
    public void L0(View view) {
        super.L0(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.r0 = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.r0.setText(this.s0);
        EditText editText2 = this.r0;
        editText2.setSelection(editText2.getText().length());
        Objects.requireNonNull(P0());
    }

    @Override // b.s.e
    public void N0(boolean z) {
        if (z) {
            String obj = this.r0.getText().toString();
            EditTextPreference P0 = P0();
            Objects.requireNonNull(P0);
            P0.H(obj);
        }
    }

    public final EditTextPreference P0() {
        return (EditTextPreference) J0();
    }

    @Override // b.s.e, b.m.b.c, androidx.fragment.app.Fragment
    public void g0(Bundle bundle) {
        super.g0(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.s0);
    }
}

package c.c.a;

import android.text.Editable;
import android.text.TextWatcher;
import com.didjdk.adbhelper.ConnectActivity;

/* loaded from: classes.dex */
public class z2 implements TextWatcher {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f2181b;

    public z2(ConnectActivity connectActivity) {
        this.f2181b = connectActivity;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ConnectActivity connectActivity = this.f2181b;
        if (connectActivity.u) {
            connectActivity.z.showDropDown();
        }
    }
}

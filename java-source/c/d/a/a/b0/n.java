package c.d.a.a.b0;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public TextInputLayout f2222a;

    /* renamed from: b, reason: collision with root package name */
    public Context f2223b;

    /* renamed from: c, reason: collision with root package name */
    public CheckableImageButton f2224c;

    public n(TextInputLayout textInputLayout) {
        this.f2222a = textInputLayout;
        this.f2223b = textInputLayout.getContext();
        this.f2224c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i) {
        return true;
    }

    public boolean c() {
        return false;
    }
}

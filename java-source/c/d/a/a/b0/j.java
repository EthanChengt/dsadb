package c.d.a.a.b0;

import android.view.View;

/* loaded from: classes.dex */
public class j implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f2218a;

    public j(h hVar) {
        this.f2218a = hVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        this.f2218a.f2222a.setEndIconActivated(z);
        if (z) {
            return;
        }
        h.e(this.f2218a, false);
        this.f2218a.g = false;
    }
}

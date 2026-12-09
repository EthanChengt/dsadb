package c.d.a.a.b0;

import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public class k implements AutoCompleteTextView.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f2219a;

    public k(h hVar) {
        this.f2219a = hVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public void onDismiss() {
        h hVar = this.f2219a;
        hVar.g = true;
        hVar.i = System.currentTimeMillis();
        h.e(this.f2219a, false);
    }
}

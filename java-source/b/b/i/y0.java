package b.b.i;

import android.R;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final b.b.h.i.a f588b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f589c;

    public y0(z0 z0Var) {
        this.f589c = z0Var;
        this.f588b = new b.b.h.i.a(z0Var.f592a.getContext(), 0, R.id.home, 0, 0, z0Var.i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        z0 z0Var = this.f589c;
        Window.Callback callback = z0Var.l;
        if (callback == null || !z0Var.m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f588b);
    }
}

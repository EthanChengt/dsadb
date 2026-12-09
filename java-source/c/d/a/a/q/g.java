package c.d.a.a.q;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public class g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f2370b;

    public g(e eVar) {
        this.f2370b = eVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        e eVar = this.f2370b;
        float rotation = eVar.y.getRotation();
        if (eVar.r == rotation) {
            return true;
        }
        eVar.r = rotation;
        eVar.w();
        return true;
    }
}

package b.m.b;

import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class d extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f918a;

    public d(Fragment fragment) {
        this.f918a = fragment;
    }

    @Override // b.m.b.k
    public View b(int i) {
        View view = this.f918a.G;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + this + " does not have a view");
    }

    @Override // b.m.b.k
    public boolean e() {
        return this.f918a.G != null;
    }
}

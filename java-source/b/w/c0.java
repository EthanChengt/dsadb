package b.w;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
public class c0 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f1176a;

    public c0(View view) {
        this.f1176a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof c0) && ((c0) obj).f1176a.equals(this.f1176a);
    }

    public int hashCode() {
        return this.f1176a.hashCode();
    }
}

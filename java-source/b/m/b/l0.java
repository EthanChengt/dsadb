package b.m.b;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public class l0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f959b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f960c;

    public l0(m0 m0Var, ArrayList arrayList, Map map) {
        this.f959b = arrayList;
        this.f960c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f959b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f959b.get(i);
            b.h.j.m.w(view, (String) this.f960c.get(b.h.j.m.k(view)));
        }
    }
}

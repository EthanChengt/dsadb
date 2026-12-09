package b.m.b;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class j0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f953b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f954c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ ArrayList f;

    public j0(m0 m0Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f953b = i;
        this.f954c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = arrayList4;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.f953b; i++) {
            b.h.j.m.w((View) this.f954c.get(i), (String) this.d.get(i));
            b.h.j.m.w((View) this.e.get(i), (String) this.f.get(i));
        }
    }
}

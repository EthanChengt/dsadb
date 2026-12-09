package b.m.b;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class k0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f955b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f956c;

    public k0(m0 m0Var, ArrayList arrayList, Map map) {
        this.f955b = arrayList;
        this.f956c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f955b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f955b.get(i);
            String k = b.h.j.m.k(view);
            if (k != null) {
                Iterator it = this.f956c.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (k.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                b.h.j.m.w(view, str);
            }
        }
    }
}

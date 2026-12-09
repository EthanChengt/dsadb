package c.b.a.n;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public final Set<c.b.a.q.c> f1686a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public final List<c.b.a.q.c> f1687b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f1688c;

    public boolean a(c.b.a.q.c cVar) {
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = this.f1686a.remove(cVar);
        if (!this.f1687b.remove(cVar) && !remove) {
            z = false;
        }
        if (z) {
            cVar.clear();
        }
        return z;
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f1686a.size() + ", isPaused=" + this.f1688c + "}";
    }
}

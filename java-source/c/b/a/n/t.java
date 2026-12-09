package c.b.a.n;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class t implements m {

    /* renamed from: b, reason: collision with root package name */
    public final Set<c.b.a.q.j.h<?>> f1690b = Collections.newSetFromMap(new WeakHashMap());

    @Override // c.b.a.n.m
    public void e() {
        Iterator it = ((ArrayList) c.b.a.s.j.e(this.f1690b)).iterator();
        while (it.hasNext()) {
            ((c.b.a.q.j.h) it.next()).e();
        }
    }

    @Override // c.b.a.n.m
    public void i() {
        Iterator it = ((ArrayList) c.b.a.s.j.e(this.f1690b)).iterator();
        while (it.hasNext()) {
            ((c.b.a.q.j.h) it.next()).i();
        }
    }

    @Override // c.b.a.n.m
    public void k() {
        Iterator it = ((ArrayList) c.b.a.s.j.e(this.f1690b)).iterator();
        while (it.hasNext()) {
            ((c.b.a.q.j.h) it.next()).k();
        }
    }
}

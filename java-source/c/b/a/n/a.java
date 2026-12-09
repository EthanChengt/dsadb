package c.b.a.n;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class a implements l {

    /* renamed from: a, reason: collision with root package name */
    public final Set<m> f1674a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public boolean f1675b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1676c;

    @Override // c.b.a.n.l
    public void a(m mVar) {
        this.f1674a.add(mVar);
        if (this.f1676c) {
            mVar.k();
        } else if (this.f1675b) {
            mVar.i();
        } else {
            mVar.e();
        }
    }

    @Override // c.b.a.n.l
    public void b(m mVar) {
        this.f1674a.remove(mVar);
    }

    public void c() {
        this.f1676c = true;
        Iterator it = ((ArrayList) c.b.a.s.j.e(this.f1674a)).iterator();
        while (it.hasNext()) {
            ((m) it.next()).k();
        }
    }

    public void d() {
        this.f1675b = true;
        Iterator it = ((ArrayList) c.b.a.s.j.e(this.f1674a)).iterator();
        while (it.hasNext()) {
            ((m) it.next()).i();
        }
    }

    public void e() {
        this.f1675b = false;
        Iterator it = ((ArrayList) c.b.a.s.j.e(this.f1674a)).iterator();
        while (it.hasNext()) {
            ((m) it.next()).e();
        }
    }
}

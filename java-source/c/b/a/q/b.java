package c.b.a.q;

import c.b.a.q.d;

/* loaded from: classes.dex */
public final class b implements d, c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1710a;

    /* renamed from: b, reason: collision with root package name */
    public final d f1711b;

    /* renamed from: c, reason: collision with root package name */
    public volatile c f1712c;
    public volatile c d;
    public d.a e;
    public d.a f;

    public b(Object obj, d dVar) {
        d.a aVar = d.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.f1710a = obj;
        this.f1711b = dVar;
    }

    @Override // c.b.a.q.d, c.b.a.q.c
    public boolean a() {
        boolean z;
        synchronized (this.f1710a) {
            z = this.f1712c.a() || this.d.a();
        }
        return z;
    }

    @Override // c.b.a.q.d
    public boolean b(c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f1710a) {
            d dVar = this.f1711b;
            z = true;
            if (dVar != null && !dVar.b(this)) {
                z2 = false;
                if (z2 || !m(cVar)) {
                    z = false;
                }
            }
            z2 = true;
            if (z2) {
            }
            z = false;
        }
        return z;
    }

    @Override // c.b.a.q.d
    public d c() {
        d c2;
        synchronized (this.f1710a) {
            d dVar = this.f1711b;
            c2 = dVar != null ? dVar.c() : this;
        }
        return c2;
    }

    @Override // c.b.a.q.c
    public void clear() {
        synchronized (this.f1710a) {
            d.a aVar = d.a.CLEARED;
            this.e = aVar;
            this.f1712c.clear();
            if (this.f != aVar) {
                this.f = aVar;
                this.d.clear();
            }
        }
    }

    @Override // c.b.a.q.d
    public void d(c cVar) {
        d.a aVar = d.a.FAILED;
        synchronized (this.f1710a) {
            if (cVar.equals(this.d)) {
                this.f = aVar;
                d dVar = this.f1711b;
                if (dVar != null) {
                    dVar.d(this);
                }
                return;
            }
            this.e = aVar;
            d.a aVar2 = this.f;
            d.a aVar3 = d.a.RUNNING;
            if (aVar2 != aVar3) {
                this.f = aVar3;
                this.d.f();
            }
        }
    }

    @Override // c.b.a.q.c
    public void e() {
        d.a aVar = d.a.PAUSED;
        synchronized (this.f1710a) {
            d.a aVar2 = this.e;
            d.a aVar3 = d.a.RUNNING;
            if (aVar2 == aVar3) {
                this.e = aVar;
                this.f1712c.e();
            }
            if (this.f == aVar3) {
                this.f = aVar;
                this.d.e();
            }
        }
    }

    @Override // c.b.a.q.c
    public void f() {
        synchronized (this.f1710a) {
            d.a aVar = this.e;
            d.a aVar2 = d.a.RUNNING;
            if (aVar != aVar2) {
                this.e = aVar2;
                this.f1712c.f();
            }
        }
    }

    @Override // c.b.a.q.d
    public void g(c cVar) {
        d.a aVar = d.a.SUCCESS;
        synchronized (this.f1710a) {
            if (cVar.equals(this.f1712c)) {
                this.e = aVar;
            } else if (cVar.equals(this.d)) {
                this.f = aVar;
            }
            d dVar = this.f1711b;
            if (dVar != null) {
                dVar.g(this);
            }
        }
    }

    @Override // c.b.a.q.c
    public boolean h(c cVar) {
        if (!(cVar instanceof b)) {
            return false;
        }
        b bVar = (b) cVar;
        return this.f1712c.h(bVar.f1712c) && this.d.h(bVar.d);
    }

    @Override // c.b.a.q.c
    public boolean i() {
        boolean z;
        synchronized (this.f1710a) {
            d.a aVar = this.e;
            d.a aVar2 = d.a.SUCCESS;
            z = aVar == aVar2 || this.f == aVar2;
        }
        return z;
    }

    @Override // c.b.a.q.c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f1710a) {
            d.a aVar = this.e;
            d.a aVar2 = d.a.RUNNING;
            z = aVar == aVar2 || this.f == aVar2;
        }
        return z;
    }

    @Override // c.b.a.q.c
    public boolean j() {
        boolean z;
        synchronized (this.f1710a) {
            d.a aVar = this.e;
            d.a aVar2 = d.a.CLEARED;
            z = aVar == aVar2 && this.f == aVar2;
        }
        return z;
    }

    @Override // c.b.a.q.d
    public boolean k(c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f1710a) {
            d dVar = this.f1711b;
            z = true;
            if (dVar != null && !dVar.k(this)) {
                z2 = false;
                if (z2 || !m(cVar)) {
                    z = false;
                }
            }
            z2 = true;
            if (z2) {
            }
            z = false;
        }
        return z;
    }

    @Override // c.b.a.q.d
    public boolean l(c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f1710a) {
            d dVar = this.f1711b;
            z = true;
            if (dVar != null && !dVar.l(this)) {
                z2 = false;
                if (z2 || !m(cVar)) {
                    z = false;
                }
            }
            z2 = true;
            if (z2) {
            }
            z = false;
        }
        return z;
    }

    public final boolean m(c cVar) {
        return cVar.equals(this.f1712c) || (this.e == d.a.FAILED && cVar.equals(this.d));
    }
}

package c.b.a.q;

import c.b.a.q.d;

/* loaded from: classes.dex */
public class i implements d, c {

    /* renamed from: a, reason: collision with root package name */
    public final d f1720a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1721b;

    /* renamed from: c, reason: collision with root package name */
    public volatile c f1722c;
    public volatile c d;
    public d.a e;
    public d.a f;
    public boolean g;

    public i(Object obj, d dVar) {
        d.a aVar = d.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.f1721b = obj;
        this.f1720a = dVar;
    }

    @Override // c.b.a.q.d, c.b.a.q.c
    public boolean a() {
        boolean z;
        synchronized (this.f1721b) {
            z = this.d.a() || this.f1722c.a();
        }
        return z;
    }

    @Override // c.b.a.q.d
    public boolean b(c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f1721b) {
            d dVar = this.f1720a;
            z = true;
            if (dVar != null && !dVar.b(this)) {
                z2 = false;
                if (z2 || (!cVar.equals(this.f1722c) && this.e == d.a.SUCCESS)) {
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
        synchronized (this.f1721b) {
            d dVar = this.f1720a;
            c2 = dVar != null ? dVar.c() : this;
        }
        return c2;
    }

    @Override // c.b.a.q.c
    public void clear() {
        synchronized (this.f1721b) {
            this.g = false;
            d.a aVar = d.a.CLEARED;
            this.e = aVar;
            this.f = aVar;
            this.d.clear();
            this.f1722c.clear();
        }
    }

    @Override // c.b.a.q.d
    public void d(c cVar) {
        d.a aVar = d.a.FAILED;
        synchronized (this.f1721b) {
            if (!cVar.equals(this.f1722c)) {
                this.f = aVar;
                return;
            }
            this.e = aVar;
            d dVar = this.f1720a;
            if (dVar != null) {
                dVar.d(this);
            }
        }
    }

    @Override // c.b.a.q.c
    public void e() {
        d.a aVar = d.a.PAUSED;
        synchronized (this.f1721b) {
            if (!this.f.f1714b) {
                this.f = aVar;
                this.d.e();
            }
            if (!this.e.f1714b) {
                this.e = aVar;
                this.f1722c.e();
            }
        }
    }

    @Override // c.b.a.q.c
    public void f() {
        d.a aVar = d.a.RUNNING;
        synchronized (this.f1721b) {
            this.g = true;
            try {
                if (this.e != d.a.SUCCESS && this.f != aVar) {
                    this.f = aVar;
                    this.d.f();
                }
                if (this.g && this.e != aVar) {
                    this.e = aVar;
                    this.f1722c.f();
                }
            } finally {
                this.g = false;
            }
        }
    }

    @Override // c.b.a.q.d
    public void g(c cVar) {
        d.a aVar = d.a.SUCCESS;
        synchronized (this.f1721b) {
            if (cVar.equals(this.d)) {
                this.f = aVar;
                return;
            }
            this.e = aVar;
            d dVar = this.f1720a;
            if (dVar != null) {
                dVar.g(this);
            }
            if (!this.f.f1714b) {
                this.d.clear();
            }
        }
    }

    @Override // c.b.a.q.c
    public boolean h(c cVar) {
        if (!(cVar instanceof i)) {
            return false;
        }
        i iVar = (i) cVar;
        if (this.f1722c == null) {
            if (iVar.f1722c != null) {
                return false;
            }
        } else if (!this.f1722c.h(iVar.f1722c)) {
            return false;
        }
        if (this.d == null) {
            if (iVar.d != null) {
                return false;
            }
        } else if (!this.d.h(iVar.d)) {
            return false;
        }
        return true;
    }

    @Override // c.b.a.q.c
    public boolean i() {
        boolean z;
        synchronized (this.f1721b) {
            z = this.e == d.a.SUCCESS;
        }
        return z;
    }

    @Override // c.b.a.q.c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f1721b) {
            z = this.e == d.a.RUNNING;
        }
        return z;
    }

    @Override // c.b.a.q.c
    public boolean j() {
        boolean z;
        synchronized (this.f1721b) {
            z = this.e == d.a.CLEARED;
        }
        return z;
    }

    @Override // c.b.a.q.d
    public boolean k(c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f1721b) {
            d dVar = this.f1720a;
            z = true;
            if (dVar != null && !dVar.k(this)) {
                z2 = false;
                if (z2 || !cVar.equals(this.f1722c) || a()) {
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
        synchronized (this.f1721b) {
            d dVar = this.f1720a;
            z = true;
            if (dVar != null && !dVar.l(this)) {
                z2 = false;
                if (z2 || !cVar.equals(this.f1722c) || this.e == d.a.PAUSED) {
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
}

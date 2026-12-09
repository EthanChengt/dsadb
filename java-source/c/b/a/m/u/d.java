package c.b.a.m.u;

import c.b.a.m.t.d;
import c.b.a.m.u.g;
import c.b.a.m.v.n;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class d implements g, d.a<Object> {

    /* renamed from: b, reason: collision with root package name */
    public final List<c.b.a.m.m> f1379b;

    /* renamed from: c, reason: collision with root package name */
    public final h<?> f1380c;
    public final g.a d;
    public int e;
    public c.b.a.m.m f;
    public List<c.b.a.m.v.n<File, ?>> g;
    public int h;
    public volatile n.a<?> i;
    public File j;

    public d(h<?> hVar, g.a aVar) {
        List<c.b.a.m.m> a2 = hVar.a();
        this.e = -1;
        this.f1379b = a2;
        this.f1380c = hVar;
        this.d = aVar;
    }

    public d(List<c.b.a.m.m> list, h<?> hVar, g.a aVar) {
        this.e = -1;
        this.f1379b = list;
        this.f1380c = hVar;
        this.d = aVar;
    }

    @Override // c.b.a.m.u.g
    public boolean a() {
        while (true) {
            List<c.b.a.m.v.n<File, ?>> list = this.g;
            if (list != null) {
                if (this.h < list.size()) {
                    this.i = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.h < this.g.size())) {
                            break;
                        }
                        List<c.b.a.m.v.n<File, ?>> list2 = this.g;
                        int i = this.h;
                        this.h = i + 1;
                        c.b.a.m.v.n<File, ?> nVar = list2.get(i);
                        File file = this.j;
                        h<?> hVar = this.f1380c;
                        this.i = nVar.a(file, hVar.e, hVar.f, hVar.i);
                        if (this.i != null && this.f1380c.g(this.i.f1522c.a())) {
                            this.i.f1522c.e(this.f1380c.o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i2 = this.e + 1;
            this.e = i2;
            if (i2 >= this.f1379b.size()) {
                return false;
            }
            c.b.a.m.m mVar = this.f1379b.get(this.e);
            h<?> hVar2 = this.f1380c;
            File b2 = hVar2.b().b(new e(mVar, hVar2.n));
            this.j = b2;
            if (b2 != null) {
                this.f = mVar;
                this.g = this.f1380c.f1420c.f1258b.f(b2);
                this.h = 0;
            }
        }
    }

    @Override // c.b.a.m.u.g
    public void cancel() {
        n.a<?> aVar = this.i;
        if (aVar != null) {
            aVar.f1522c.cancel();
        }
    }

    @Override // c.b.a.m.t.d.a
    public void d(Exception exc) {
        this.d.d(this.f, exc, this.i.f1522c, c.b.a.m.a.DATA_DISK_CACHE);
    }

    @Override // c.b.a.m.t.d.a
    public void f(Object obj) {
        this.d.c(this.f, obj, this.i.f1522c, c.b.a.m.a.DATA_DISK_CACHE, this.f);
    }
}

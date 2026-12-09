package b.t.b;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final b.e.h<RecyclerView.d0, a> f1133a = new b.e.h<>();

    /* renamed from: b, reason: collision with root package name */
    public final b.e.e<RecyclerView.d0> f1134b = new b.e.e<>();

    public static class a {
        public static b.h.i.c<a> d = new b.h.i.d(20);

        /* renamed from: a, reason: collision with root package name */
        public int f1135a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.l.c f1136b;

        /* renamed from: c, reason: collision with root package name */
        public RecyclerView.l.c f1137c;

        public static a a() {
            a b2 = d.b();
            return b2 == null ? new a() : b2;
        }

        public static void b(a aVar) {
            aVar.f1135a = 0;
            aVar.f1136b = null;
            aVar.f1137c = null;
            d.a(aVar);
        }
    }

    public interface b {
    }

    public void a(RecyclerView.d0 d0Var) {
        a orDefault = this.f1133a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1133a.put(d0Var, orDefault);
        }
        orDefault.f1135a |= 1;
    }

    public void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a orDefault = this.f1133a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1133a.put(d0Var, orDefault);
        }
        orDefault.f1137c = cVar;
        orDefault.f1135a |= 8;
    }

    public void c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a orDefault = this.f1133a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1133a.put(d0Var, orDefault);
        }
        orDefault.f1136b = cVar;
        orDefault.f1135a |= 4;
    }

    public boolean d(RecyclerView.d0 d0Var) {
        a orDefault = this.f1133a.getOrDefault(d0Var, null);
        return (orDefault == null || (orDefault.f1135a & 1) == 0) ? false : true;
    }

    public final RecyclerView.l.c e(RecyclerView.d0 d0Var, int i) {
        a l;
        RecyclerView.l.c cVar;
        int e = this.f1133a.e(d0Var);
        if (e >= 0 && (l = this.f1133a.l(e)) != null) {
            int i2 = l.f1135a;
            if ((i2 & i) != 0) {
                int i3 = (i ^ (-1)) & i2;
                l.f1135a = i3;
                if (i == 4) {
                    cVar = l.f1136b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = l.f1137c;
                }
                if ((i3 & 12) == 0) {
                    this.f1133a.j(e);
                    a.b(l);
                }
                return cVar;
            }
        }
        return null;
    }

    public void f(RecyclerView.d0 d0Var) {
        a orDefault = this.f1133a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f1135a &= -2;
    }

    public void g(RecyclerView.d0 d0Var) {
        int h = this.f1134b.h() - 1;
        while (true) {
            if (h < 0) {
                break;
            }
            if (d0Var == this.f1134b.i(h)) {
                b.e.e<RecyclerView.d0> eVar = this.f1134b;
                Object[] objArr = eVar.d;
                Object obj = objArr[h];
                Object obj2 = b.e.e.f;
                if (obj != obj2) {
                    objArr[h] = obj2;
                    eVar.f625b = true;
                }
            } else {
                h--;
            }
        }
        a remove = this.f1133a.remove(d0Var);
        if (remove != null) {
            a.b(remove);
        }
    }
}

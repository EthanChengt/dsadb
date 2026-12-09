package c.b.a.s.k;

import android.util.Log;
import c.b.a.s.k.d;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final e<Object> f1765a = new C0073a();

    /* renamed from: c.b.a.s.k.a$a, reason: collision with other inner class name */
    public class C0073a implements e<Object> {
        @Override // c.b.a.s.k.a.e
        public void a(Object obj) {
        }
    }

    public interface b<T> {
        T a();
    }

    public static final class c<T> implements b.h.i.c<T> {

        /* renamed from: a, reason: collision with root package name */
        public final b<T> f1766a;

        /* renamed from: b, reason: collision with root package name */
        public final e<T> f1767b;

        /* renamed from: c, reason: collision with root package name */
        public final b.h.i.c<T> f1768c;

        public c(b.h.i.c<T> cVar, b<T> bVar, e<T> eVar) {
            this.f1768c = cVar;
            this.f1766a = bVar;
            this.f1767b = eVar;
        }

        @Override // b.h.i.c
        public boolean a(T t) {
            if (t instanceof d) {
                ((d.b) ((d) t).a()).f1769a = true;
            }
            this.f1767b.a(t);
            return this.f1768c.a(t);
        }

        @Override // b.h.i.c
        public T b() {
            T b2 = this.f1768c.b();
            if (b2 == null) {
                b2 = this.f1766a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    StringBuilder e = c.a.a.a.a.e("Created new ");
                    e.append(b2.getClass());
                    Log.v("FactoryPools", e.toString());
                }
            }
            if (b2 instanceof d) {
                ((d.b) b2.a()).f1769a = false;
            }
            return (T) b2;
        }
    }

    public interface d {
        c.b.a.s.k.d a();
    }

    public interface e<T> {
        void a(T t);
    }

    public static <T extends d> b.h.i.c<T> a(int i, b<T> bVar) {
        return new c(new b.h.i.e(i), bVar, f1765a);
    }
}

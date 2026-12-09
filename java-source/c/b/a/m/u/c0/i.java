package c.b.a.m.u.c0;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class i implements c.b.a.m.u.c0.b {

    /* renamed from: a, reason: collision with root package name */
    public final g<a, Object> f1363a = new g<>();

    /* renamed from: b, reason: collision with root package name */
    public final b f1364b = new b();

    /* renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f1365c = new HashMap();
    public final Map<Class<?>, c.b.a.m.u.c0.a<?>> d = new HashMap();
    public final int e;
    public int f;

    public static final class a implements l {

        /* renamed from: a, reason: collision with root package name */
        public final b f1366a;

        /* renamed from: b, reason: collision with root package name */
        public int f1367b;

        /* renamed from: c, reason: collision with root package name */
        public Class<?> f1368c;

        public a(b bVar) {
            this.f1366a = bVar;
        }

        @Override // c.b.a.m.u.c0.l
        public void a() {
            this.f1366a.c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f1367b == aVar.f1367b && this.f1368c == aVar.f1368c;
        }

        public int hashCode() {
            int i = this.f1367b * 31;
            Class<?> cls = this.f1368c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            StringBuilder e = c.a.a.a.a.e("Key{size=");
            e.append(this.f1367b);
            e.append("array=");
            e.append(this.f1368c);
            e.append('}');
            return e.toString();
        }
    }

    public static final class b extends c<a> {
        @Override // c.b.a.m.u.c0.c
        public a a() {
            return new a(this);
        }

        public a d(int i, Class<?> cls) {
            a b2 = b();
            b2.f1367b = i;
            b2.f1368c = cls;
            return b2;
        }
    }

    public i(int i) {
        this.e = i;
    }

    @Override // c.b.a.m.u.c0.b
    public synchronized void a(int i) {
        if (i >= 40) {
            synchronized (this) {
                g(0);
            }
        } else if (i >= 20 || i == 15) {
            g(this.e / 2);
        }
    }

    @Override // c.b.a.m.u.c0.b
    public synchronized void b() {
        g(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.b.a.m.u.c0.b
    public synchronized <T> T c(int i, Class<T> cls) {
        a b2;
        b2 = this.f1364b.b();
        b2.f1367b = i;
        b2.f1368c = cls;
        return (T) i(b2, cls);
    }

    @Override // c.b.a.m.u.c0.b
    public synchronized <T> void d(T t) {
        Class<?> cls = t.getClass();
        c.b.a.m.u.c0.a<T> h = h(cls);
        int b2 = h.b(t);
        int c2 = h.c() * b2;
        int i = 1;
        if (c2 <= this.e / 2) {
            a d = this.f1364b.d(b2, cls);
            this.f1363a.b(d, t);
            NavigableMap<Integer, Integer> j = j(cls);
            Integer num = (Integer) j.get(Integer.valueOf(d.f1367b));
            Integer valueOf = Integer.valueOf(d.f1367b);
            if (num != null) {
                i = 1 + num.intValue();
            }
            j.put(valueOf, Integer.valueOf(i));
            this.f += c2;
            g(this.e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:12:0x0023, B:16:0x002f, B:17:0x0047, B:22:0x003a), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:12:0x0023, B:16:0x002f, B:17:0x0047, B:22:0x003a), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:12:0x0023, B:16:0x002f, B:17:0x0047, B:22:0x003a), top: B:2:0x0001 }] */
    @Override // c.b.a.m.u.c0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized <T> T e(int r6, java.lang.Class<T> r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.NavigableMap r0 = r5.j(r7)     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L4d
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2c
            int r3 = r5.f     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L20
            int r4 = r5.e     // Catch: java.lang.Throwable -> L4d
            int r4 = r4 / r3
            r3 = 2
            if (r4 < r3) goto L1e
            goto L20
        L1e:
            r3 = 0
            goto L21
        L20:
            r3 = 1
        L21:
            if (r3 != 0) goto L2d
            int r3 = r0.intValue()     // Catch: java.lang.Throwable -> L4d
            int r4 = r6 * 8
            if (r3 > r4) goto L2c
            goto L2d
        L2c:
            r1 = 0
        L2d:
            if (r1 == 0) goto L3a
            c.b.a.m.u.c0.i$b r6 = r5.f1364b     // Catch: java.lang.Throwable -> L4d
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L4d
            c.b.a.m.u.c0.i$a r6 = r6.d(r0, r7)     // Catch: java.lang.Throwable -> L4d
            goto L47
        L3a:
            c.b.a.m.u.c0.i$b r0 = r5.f1364b     // Catch: java.lang.Throwable -> L4d
            c.b.a.m.u.c0.l r0 = r0.b()     // Catch: java.lang.Throwable -> L4d
            c.b.a.m.u.c0.i$a r0 = (c.b.a.m.u.c0.i.a) r0     // Catch: java.lang.Throwable -> L4d
            r0.f1367b = r6     // Catch: java.lang.Throwable -> L4d
            r0.f1368c = r7     // Catch: java.lang.Throwable -> L4d
            r6 = r0
        L47:
            java.lang.Object r6 = r5.i(r6, r7)     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r5)
            return r6
        L4d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.u.c0.i.e(int, java.lang.Class):java.lang.Object");
    }

    public final void f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> j = j(cls);
        Integer num = (Integer) j.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        int intValue = num.intValue();
        Integer valueOf = Integer.valueOf(i);
        if (intValue == 1) {
            j.remove(valueOf);
        } else {
            j.put(valueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void g(int i) {
        while (this.f > i) {
            Object c2 = this.f1363a.c();
            Objects.requireNonNull(c2, "Argument must not be null");
            c.b.a.m.u.c0.a h = h(c2.getClass());
            this.f -= h.c() * h.b(c2);
            f(h.b(c2), c2.getClass());
            if (Log.isLoggable(h.a(), 2)) {
                String a2 = h.a();
                StringBuilder e = c.a.a.a.a.e("evicted: ");
                e.append(h.b(c2));
                Log.v(a2, e.toString());
            }
        }
    }

    public final <T> c.b.a.m.u.c0.a<T> h(Class<T> cls) {
        c.b.a.m.u.c0.a<T> aVar = (c.b.a.m.u.c0.a) this.d.get(cls);
        if (aVar == null) {
            if (cls.equals(int[].class)) {
                aVar = new h();
            } else {
                if (!cls.equals(byte[].class)) {
                    StringBuilder e = c.a.a.a.a.e("No array pool found for: ");
                    e.append(cls.getSimpleName());
                    throw new IllegalArgumentException(e.toString());
                }
                aVar = new f();
            }
            this.d.put(cls, aVar);
        }
        return aVar;
    }

    public final <T> T i(a aVar, Class<T> cls) {
        c.b.a.m.u.c0.a<T> h = h(cls);
        T t = (T) this.f1363a.a(aVar);
        if (t != null) {
            this.f -= h.c() * h.b(t);
            f(h.b(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(h.a(), 2)) {
            String a2 = h.a();
            StringBuilder e = c.a.a.a.a.e("Allocated ");
            e.append(aVar.f1367b);
            e.append(" bytes");
            Log.v(a2, e.toString());
        }
        return h.newArray(aVar.f1367b);
    }

    public final NavigableMap<Integer, Integer> j(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f1365c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f1365c.put(cls, treeMap);
        return treeMap;
    }
}

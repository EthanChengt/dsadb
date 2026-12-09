package c.b.a.m.u;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f1438a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final k f1439b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final k f1440c = new c();

    public class a extends k {
        @Override // c.b.a.m.u.k
        public boolean a() {
            return false;
        }

        @Override // c.b.a.m.u.k
        public boolean b() {
            return false;
        }

        @Override // c.b.a.m.u.k
        public boolean c(c.b.a.m.a aVar) {
            return false;
        }

        @Override // c.b.a.m.u.k
        public boolean d(boolean z, c.b.a.m.a aVar, c.b.a.m.c cVar) {
            return false;
        }
    }

    public class b extends k {
        @Override // c.b.a.m.u.k
        public boolean a() {
            return true;
        }

        @Override // c.b.a.m.u.k
        public boolean b() {
            return false;
        }

        @Override // c.b.a.m.u.k
        public boolean c(c.b.a.m.a aVar) {
            return (aVar == c.b.a.m.a.DATA_DISK_CACHE || aVar == c.b.a.m.a.MEMORY_CACHE) ? false : true;
        }

        @Override // c.b.a.m.u.k
        public boolean d(boolean z, c.b.a.m.a aVar, c.b.a.m.c cVar) {
            return false;
        }
    }

    public class c extends k {
        @Override // c.b.a.m.u.k
        public boolean a() {
            return true;
        }

        @Override // c.b.a.m.u.k
        public boolean b() {
            return true;
        }

        @Override // c.b.a.m.u.k
        public boolean c(c.b.a.m.a aVar) {
            return aVar == c.b.a.m.a.REMOTE;
        }

        @Override // c.b.a.m.u.k
        public boolean d(boolean z, c.b.a.m.a aVar, c.b.a.m.c cVar) {
            return ((z && aVar == c.b.a.m.a.DATA_DISK_CACHE) || aVar == c.b.a.m.a.LOCAL) && cVar == c.b.a.m.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(c.b.a.m.a aVar);

    public abstract boolean d(boolean z, c.b.a.m.a aVar, c.b.a.m.c cVar);
}

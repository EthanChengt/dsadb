package c.b.a.m.v;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public final r f1523a;

    /* renamed from: b, reason: collision with root package name */
    public final a f1524b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Map<Class<?>, C0062a<?>> f1525a = new HashMap();

        /* renamed from: c.b.a.m.v.p$a$a, reason: collision with other inner class name */
        public static class C0062a<Model> {

            /* renamed from: a, reason: collision with root package name */
            public final List<n<Model, ?>> f1526a;

            public C0062a(List<n<Model, ?>> list) {
                this.f1526a = list;
            }
        }
    }

    public p(b.h.i.c<List<Throwable>> cVar) {
        r rVar = new r(cVar);
        this.f1524b = new a();
        this.f1523a = rVar;
    }
}

package c.b.a.m.t;

import c.b.a.m.t.e;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    public static final e.a<?> f1325b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, e.a<?>> f1326a = new HashMap();

    public class a implements e.a<Object> {
        @Override // c.b.a.m.t.e.a
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // c.b.a.m.t.e.a
        public e<Object> b(Object obj) {
            return new b(obj);
        }
    }

    public static final class b implements e<Object> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f1327a;

        public b(Object obj) {
            this.f1327a = obj;
        }

        @Override // c.b.a.m.t.e
        public Object a() {
            return this.f1327a;
        }

        @Override // c.b.a.m.t.e
        public void b() {
        }
    }
}

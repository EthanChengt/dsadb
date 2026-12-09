package c.b.a.p;

import c.b.a.m.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final List<a<?>> f1705a = new ArrayList();

    public static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<T> f1706a;

        /* renamed from: b, reason: collision with root package name */
        public final r<T> f1707b;

        public a(Class<T> cls, r<T> rVar) {
            this.f1706a = cls;
            this.f1707b = rVar;
        }
    }

    public synchronized <Z> r<Z> a(Class<Z> cls) {
        int size = this.f1705a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.f1705a.get(i);
            if (aVar.f1706a.isAssignableFrom(cls)) {
                return (r<Z>) aVar.f1707b;
            }
        }
        return null;
    }
}

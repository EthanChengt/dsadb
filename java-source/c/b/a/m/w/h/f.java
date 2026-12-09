package c.b.a.m.w.h;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final List<a<?, ?>> f1669a = new ArrayList();

    public static final class a<Z, R> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<Z> f1670a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<R> f1671b;

        /* renamed from: c, reason: collision with root package name */
        public final e<Z, R> f1672c;

        public a(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
            this.f1670a = cls;
            this.f1671b = cls2;
            this.f1672c = eVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f1670a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f1671b);
        }
    }

    public synchronized <Z, R> List<Class<R>> a(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator<a<?, ?>> it = this.f1669a.iterator();
        while (it.hasNext()) {
            if (it.next().a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }
}

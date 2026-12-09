package c.b.a.p;

import c.b.a.m.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final List<String> f1700a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Map<String, List<a<?, ?>>> f1701b = new HashMap();

    public static class a<T, R> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<T> f1702a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<R> f1703b;

        /* renamed from: c, reason: collision with root package name */
        public final q<T, R> f1704c;

        public a(Class<T> cls, Class<R> cls2, q<T, R> qVar) {
            this.f1702a = cls;
            this.f1703b = cls2;
            this.f1704c = qVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f1702a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f1703b);
        }
    }

    public final synchronized List<a<?, ?>> a(String str) {
        List<a<?, ?>> list;
        if (!this.f1700a.contains(str)) {
            this.f1700a.add(str);
        }
        list = this.f1701b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f1701b.put(str, list);
        }
        return list;
    }

    public synchronized <T, R> List<Class<R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f1700a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f1701b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f1703b)) {
                        arrayList.add(aVar.f1703b);
                    }
                }
            }
        }
        return arrayList;
    }
}

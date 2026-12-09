package b.o;

import b.o.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    public static a f1002c = new a();

    /* renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, C0035a> f1003a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Boolean> f1004b = new HashMap();

    /* renamed from: b.o.a$a, reason: collision with other inner class name */
    public static class C0035a {

        /* renamed from: a, reason: collision with root package name */
        public final Map<d.a, List<b>> f1005a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        public final Map<b, d.a> f1006b;

        public C0035a(Map<b, d.a> map) {
            this.f1006b = map;
            for (Map.Entry<b, d.a> entry : map.entrySet()) {
                d.a value = entry.getValue();
                List<b> list = this.f1005a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f1005a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        public static void a(List<b> list, g gVar, d.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar = list.get(size);
                    Objects.requireNonNull(bVar);
                    try {
                        int i = bVar.f1007a;
                        if (i == 0) {
                            bVar.f1008b.invoke(obj, new Object[0]);
                        } else if (i == 1) {
                            bVar.f1008b.invoke(obj, gVar);
                        } else if (i == 2) {
                            bVar.f1008b.invoke(obj, gVar, aVar);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InvocationTargetException e2) {
                        throw new RuntimeException("Failed to call observer method", e2.getCause());
                    }
                }
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f1007a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f1008b;

        public b(int i, Method method) {
            this.f1007a = i;
            this.f1008b = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1007a == bVar.f1007a && this.f1008b.getName().equals(bVar.f1008b.getName());
        }

        public int hashCode() {
            return this.f1008b.getName().hashCode() + (this.f1007a * 31);
        }
    }

    public final C0035a a(Class<?> cls, Method[] methodArr) {
        int i;
        C0035a b2;
        Class<?> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (b2 = b(superclass)) != null) {
            hashMap.putAll(b2.f1006b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, d.a> entry : b(cls2).f1006b.entrySet()) {
                c(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            n nVar = (n) method.getAnnotation(n.class);
            if (nVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(g.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                d.a value = nVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(d.a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != d.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                c(hashMap, new b(i, method), value, cls);
                z = true;
            }
        }
        C0035a c0035a = new C0035a(hashMap);
        this.f1003a.put(cls, c0035a);
        this.f1004b.put(cls, Boolean.valueOf(z));
        return c0035a;
    }

    public C0035a b(Class<?> cls) {
        C0035a c0035a = this.f1003a.get(cls);
        return c0035a != null ? c0035a : a(cls, null);
    }

    public final void c(Map<b, d.a> map, b bVar, d.a aVar, Class<?> cls) {
        d.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        Method method = bVar.f1008b;
        StringBuilder e = c.a.a.a.a.e("Method ");
        e.append(method.getName());
        e.append(" in ");
        e.append(cls.getName());
        e.append(" already declared with different @OnLifecycleEvent value: previous value ");
        e.append(aVar2);
        e.append(", new value ");
        e.append(aVar);
        throw new IllegalArgumentException(e.toString());
    }
}

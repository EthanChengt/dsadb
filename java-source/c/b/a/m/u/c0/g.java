package c.b.a.m.u.c0;

import c.b.a.m.u.c0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class g<K extends l, V> {

    /* renamed from: a, reason: collision with root package name */
    public final a<K, V> f1358a = new a<>(null);

    /* renamed from: b, reason: collision with root package name */
    public final Map<K, a<K, V>> f1359b = new HashMap();

    public static class a<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public final K f1360a;

        /* renamed from: b, reason: collision with root package name */
        public List<V> f1361b;

        /* renamed from: c, reason: collision with root package name */
        public a<K, V> f1362c;
        public a<K, V> d;

        public a() {
            this(null);
        }

        public a(K k) {
            this.d = this;
            this.f1362c = this;
            this.f1360a = k;
        }

        public V a() {
            List<V> list = this.f1361b;
            int size = list != null ? list.size() : 0;
            if (size > 0) {
                return this.f1361b.remove(size - 1);
            }
            return null;
        }
    }

    public V a(K k) {
        a<K, V> aVar = this.f1359b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            this.f1359b.put(k, aVar);
        } else {
            k.a();
        }
        a<K, V> aVar2 = aVar.d;
        aVar2.f1362c = aVar.f1362c;
        aVar.f1362c.d = aVar2;
        a<K, V> aVar3 = this.f1358a;
        aVar.d = aVar3;
        a<K, V> aVar4 = aVar3.f1362c;
        aVar.f1362c = aVar4;
        aVar4.d = aVar;
        aVar.d.f1362c = aVar;
        return aVar.a();
    }

    public void b(K k, V v) {
        a<K, V> aVar = this.f1359b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            a<K, V> aVar2 = aVar.d;
            aVar2.f1362c = aVar.f1362c;
            aVar.f1362c.d = aVar2;
            a<K, V> aVar3 = this.f1358a;
            aVar.d = aVar3.d;
            aVar.f1362c = aVar3;
            aVar3.d = aVar;
            aVar.d.f1362c = aVar;
            this.f1359b.put(k, aVar);
        } else {
            k.a();
        }
        if (aVar.f1361b == null) {
            aVar.f1361b = new ArrayList();
        }
        aVar.f1361b.add(v);
    }

    public V c() {
        a aVar = this.f1358a;
        while (true) {
            aVar = aVar.d;
            if (aVar.equals(this.f1358a)) {
                return null;
            }
            V v = (V) aVar.a();
            if (v != null) {
                return v;
            }
            a<K, V> aVar2 = aVar.d;
            aVar2.f1362c = aVar.f1362c;
            aVar.f1362c.d = aVar2;
            this.f1359b.remove(aVar.f1360a);
            ((l) aVar.f1360a).a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (a aVar = this.f1358a.f1362c; !aVar.equals(this.f1358a); aVar = aVar.f1362c) {
            z = true;
            sb.append('{');
            sb.append(aVar.f1360a);
            sb.append(':');
            List<V> list = aVar.f1361b;
            sb.append(list != null ? list.size() : 0);
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}

package b.e;

import b.e.g.b;
import b.e.g.c;
import b.e.g.e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class a<K, V> extends h<K, V> implements Map<K, V> {
    public g<K, V> i;

    /* renamed from: b.e.a$a, reason: collision with other inner class name */
    public class C0021a extends g<K, V> {
        public C0021a() {
        }

        @Override // b.e.g
        public void a() {
            a.this.clear();
        }

        @Override // b.e.g
        public Object b(int i, int i2) {
            return a.this.f641c[(i << 1) + i2];
        }

        @Override // b.e.g
        public Map<K, V> c() {
            return a.this;
        }

        @Override // b.e.g
        public int d() {
            return a.this.d;
        }

        @Override // b.e.g
        public int e(Object obj) {
            return a.this.e(obj);
        }

        @Override // b.e.g
        public int f(Object obj) {
            return a.this.g(obj);
        }

        @Override // b.e.g
        public void g(K k, V v) {
            a.this.put(k, v);
        }

        @Override // b.e.g
        public void h(int i) {
            a.this.j(i);
        }

        @Override // b.e.g
        public V i(int i, V v) {
            return a.this.k(i, v);
        }
    }

    public a() {
    }

    public a(int i) {
        super(i);
    }

    public a(h hVar) {
        if (hVar != null) {
            i(hVar);
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V> m = m();
        if (m.f630a == null) {
            m.f630a = m.new b();
        }
        return m.f630a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        g<K, V> m = m();
        if (m.f631b == null) {
            m.f631b = m.new c();
        }
        return m.f631b;
    }

    public final g<K, V> m() {
        if (this.i == null) {
            this.i = new C0021a();
        }
        return this.i;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.d);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        g<K, V> m = m();
        if (m.f632c == null) {
            m.f632c = m.new e();
        }
        return m.f632c;
    }
}

package c.b.a.s;

/* loaded from: classes.dex */
public final class b<K, V> extends b.e.a<K, V> {
    public int j;

    @Override // b.e.h, java.util.Map
    public void clear() {
        this.j = 0;
        super.clear();
    }

    @Override // b.e.h, java.util.Map
    public int hashCode() {
        if (this.j == 0) {
            this.j = super.hashCode();
        }
        return this.j;
    }

    @Override // b.e.h
    public void i(b.e.h<? extends K, ? extends V> hVar) {
        this.j = 0;
        super.i(hVar);
    }

    @Override // b.e.h
    public V j(int i) {
        this.j = 0;
        return (V) super.j(i);
    }

    @Override // b.e.h
    public V k(int i, V v) {
        this.j = 0;
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f641c;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    @Override // b.e.h, java.util.Map
    public V put(K k, V v) {
        this.j = 0;
        return (V) super.put(k, v);
    }
}

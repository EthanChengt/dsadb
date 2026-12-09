package b.e;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [E] */
/* loaded from: classes.dex */
public class b<E> extends g<E, E> {
    public final /* synthetic */ c d;

    public b(c cVar) {
        this.d = cVar;
    }

    @Override // b.e.g
    public void a() {
        this.d.clear();
    }

    @Override // b.e.g
    public Object b(int i, int i2) {
        return this.d.f621c[i];
    }

    @Override // b.e.g
    public Map<E, E> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // b.e.g
    public int d() {
        return this.d.d;
    }

    @Override // b.e.g
    public int e(Object obj) {
        return this.d.c(obj);
    }

    @Override // b.e.g
    public int f(Object obj) {
        return this.d.c(obj);
    }

    @Override // b.e.g
    public void g(E e, E e2) {
        this.d.add(e);
    }

    @Override // b.e.g
    public void h(int i) {
        this.d.f(i);
    }

    @Override // b.e.g
    public E i(int i, E e) {
        throw new UnsupportedOperationException("not a map");
    }
}

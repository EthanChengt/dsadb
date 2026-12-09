package b.h.i;

/* loaded from: classes.dex */
public class e<T> extends d<T> {

    /* renamed from: c, reason: collision with root package name */
    public final Object f817c;

    public e(int i) {
        super(i);
        this.f817c = new Object();
    }

    @Override // b.h.i.d, b.h.i.c
    public boolean a(T t) {
        boolean a2;
        synchronized (this.f817c) {
            a2 = super.a(t);
        }
        return a2;
    }

    @Override // b.h.i.d, b.h.i.c
    public T b() {
        T t;
        synchronized (this.f817c) {
            t = (T) super.b();
        }
        return t;
    }
}

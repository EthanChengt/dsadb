package b.h.i;

/* loaded from: classes.dex */
public class d<T> implements c<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f815a;

    /* renamed from: b, reason: collision with root package name */
    public int f816b;

    public d(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f815a = new Object[i];
    }

    @Override // b.h.i.c
    public boolean a(T t) {
        int i;
        boolean z;
        int i2 = 0;
        while (true) {
            i = this.f816b;
            if (i2 >= i) {
                z = false;
                break;
            }
            if (this.f815a[i2] == t) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            throw new IllegalStateException("Already in the pool!");
        }
        Object[] objArr = this.f815a;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f816b = i + 1;
        return true;
    }

    @Override // b.h.i.c
    public T b() {
        int i = this.f816b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f815a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f816b = i - 1;
        return t;
    }
}

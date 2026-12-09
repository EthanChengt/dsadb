package c.b.a.s;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class g<T, Y> {

    /* renamed from: a, reason: collision with root package name */
    public final Map<T, a<Y>> f1752a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b, reason: collision with root package name */
    public long f1753b;

    /* renamed from: c, reason: collision with root package name */
    public long f1754c;

    public static final class a<Y> {

        /* renamed from: a, reason: collision with root package name */
        public final Y f1755a;

        /* renamed from: b, reason: collision with root package name */
        public final int f1756b;

        public a(Y y, int i) {
            this.f1755a = y;
            this.f1756b = i;
        }
    }

    public g(long j) {
        this.f1753b = j;
    }

    public synchronized Y a(T t) {
        a<Y> aVar;
        aVar = this.f1752a.get(t);
        return aVar != null ? aVar.f1755a : null;
    }

    public int b(Y y) {
        return 1;
    }

    public void c(T t, Y y) {
    }

    public synchronized Y d(T t, Y y) {
        int b2 = b(y);
        long j = b2;
        if (j >= this.f1753b) {
            c(t, y);
            return null;
        }
        if (y != null) {
            this.f1754c += j;
        }
        a<Y> put = this.f1752a.put(t, y == null ? null : new a<>(y, b2));
        if (put != null) {
            this.f1754c -= put.f1756b;
            if (!put.f1755a.equals(y)) {
                c(t, put.f1755a);
            }
        }
        e(this.f1753b);
        return put != null ? put.f1755a : null;
    }

    public synchronized void e(long j) {
        while (this.f1754c > j) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f1752a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f1754c -= value.f1756b;
            T key = next.getKey();
            it.remove();
            c(key, value.f1755a);
        }
    }
}

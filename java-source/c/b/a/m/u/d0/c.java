package c.b.a.m.u.d0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, a> f1381a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final b f1382b = new b();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Lock f1383a = new ReentrantLock();

        /* renamed from: b, reason: collision with root package name */
        public int f1384b;
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final Queue<a> f1385a = new ArrayDeque();
    }

    public void a(String str) {
        a aVar;
        synchronized (this) {
            a aVar2 = this.f1381a.get(str);
            Objects.requireNonNull(aVar2, "Argument must not be null");
            aVar = aVar2;
            int i = aVar.f1384b;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f1384b);
            }
            int i2 = i - 1;
            aVar.f1384b = i2;
            if (i2 == 0) {
                a remove = this.f1381a.remove(str);
                if (!remove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                }
                b bVar = this.f1382b;
                synchronized (bVar.f1385a) {
                    if (bVar.f1385a.size() < 10) {
                        bVar.f1385a.offer(remove);
                    }
                }
            }
        }
        aVar.f1383a.unlock();
    }
}

package c.b.a.m.v;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

/* loaded from: classes.dex */
public class m<A, B> {

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.s.g<b<A>, B> f1516a;

    public class a extends c.b.a.s.g<b<A>, B> {
        public a(m mVar, long j) {
            super(j);
        }

        @Override // c.b.a.s.g
        public void c(Object obj, Object obj2) {
            b<?> bVar = (b) obj;
            Objects.requireNonNull(bVar);
            Queue<b<?>> queue = b.d;
            synchronized (queue) {
                queue.offer(bVar);
            }
        }
    }

    public static final class b<A> {
        public static final Queue<b<?>> d;

        /* renamed from: a, reason: collision with root package name */
        public int f1517a;

        /* renamed from: b, reason: collision with root package name */
        public int f1518b;

        /* renamed from: c, reason: collision with root package name */
        public A f1519c;

        static {
            char[] cArr = c.b.a.s.j.f1761a;
            d = new ArrayDeque(0);
        }

        public static <A> b<A> a(A a2, int i, int i2) {
            b<A> bVar;
            Queue<b<?>> queue = d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.f1519c = a2;
            bVar.f1518b = i;
            bVar.f1517a = i2;
            return bVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1518b == bVar.f1518b && this.f1517a == bVar.f1517a && this.f1519c.equals(bVar.f1519c);
        }

        public int hashCode() {
            return this.f1519c.hashCode() + (((this.f1517a * 31) + this.f1518b) * 31);
        }
    }

    public m(long j) {
        this.f1516a = new a(this, j);
    }
}

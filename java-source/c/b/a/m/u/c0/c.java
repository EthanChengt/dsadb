package c.b.a.m.u.c0;

import c.b.a.m.u.c0.l;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes.dex */
public abstract class c<T extends l> {

    /* renamed from: a, reason: collision with root package name */
    public final Queue<T> f1357a;

    public c() {
        char[] cArr = c.b.a.s.j.f1761a;
        this.f1357a = new ArrayDeque(20);
    }

    public abstract T a();

    public T b() {
        T poll = this.f1357a.poll();
        return poll == null ? a() : poll;
    }

    public void c(T t) {
        if (this.f1357a.size() < 20) {
            this.f1357a.offer(t);
        }
    }
}

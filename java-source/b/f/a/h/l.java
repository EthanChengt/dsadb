package b.f.a.h;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public HashSet<l> f684a = new HashSet<>(2);

    /* renamed from: b, reason: collision with root package name */
    public int f685b = 0;

    public void a() {
        this.f685b = 1;
        Iterator<l> it = this.f684a.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public void b() {
        this.f685b = 0;
        Iterator<l> it = this.f684a.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public boolean c() {
        return this.f685b == 1;
    }

    public void d() {
    }
}

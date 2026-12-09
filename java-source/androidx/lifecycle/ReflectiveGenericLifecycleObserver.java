package androidx.lifecycle;

import b.o.a;
import b.o.d;
import b.o.e;
import b.o.g;

/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f155a;

    /* renamed from: b, reason: collision with root package name */
    public final a.C0035a f156b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f155a = obj;
        this.f156b = a.f1002c.b(obj.getClass());
    }

    @Override // b.o.e
    public void d(g gVar, d.a aVar) {
        a.C0035a c0035a = this.f156b;
        Object obj = this.f155a;
        a.C0035a.a(c0035a.f1005a.get(aVar), gVar, aVar, obj);
        a.C0035a.a(c0035a.f1005a.get(d.a.ON_ANY), gVar, aVar, obj);
    }
}

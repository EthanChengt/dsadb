package androidx.lifecycle;

import b.c.a.b.b;
import b.o.d;
import b.o.e;
import b.o.g;
import b.o.h;
import b.o.m;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LiveData<T> {
    public static final Object i = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f149a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public b<m<? super T>, LiveData<T>.a> f150b = new b<>();

    /* renamed from: c, reason: collision with root package name */
    public int f151c = 0;
    public volatile Object d;
    public volatile Object e;
    public int f;
    public boolean g;
    public boolean h;

    public class LifecycleBoundObserver extends LiveData<T>.a implements e {
        public final g e;
        public final /* synthetic */ LiveData f;

        @Override // b.o.e
        public void d(g gVar, d.a aVar) {
            if (((h) this.e.a()).f1012b == d.b.DESTROYED) {
                this.f.f(this.f152a);
            } else {
                h(j());
            }
        }

        @Override // androidx.lifecycle.LiveData.a
        public void i() {
            ((h) this.e.a()).f1011a.e(this);
        }

        @Override // androidx.lifecycle.LiveData.a
        public boolean j() {
            return ((h) this.e.a()).f1012b.compareTo(d.b.STARTED) >= 0;
        }
    }

    public abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final m<? super T> f152a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f153b;

        /* renamed from: c, reason: collision with root package name */
        public int f154c;
        public final /* synthetic */ LiveData d;

        public void h(boolean z) {
            if (z == this.f153b) {
                return;
            }
            this.f153b = z;
            LiveData liveData = this.d;
            int i = liveData.f151c;
            boolean z2 = i == 0;
            liveData.f151c = i + (z ? 1 : -1);
            if (z2 && z) {
                liveData.d();
            }
            LiveData liveData2 = this.d;
            if (liveData2.f151c == 0 && !this.f153b) {
                liveData2.e();
            }
            if (this.f153b) {
                this.d.c(this);
            }
        }

        public void i() {
        }

        public abstract boolean j();
    }

    public LiveData() {
        Object obj = i;
        this.e = obj;
        this.d = obj;
        this.f = -1;
    }

    public static void a(String str) {
        if (!b.c.a.a.a.b().f599a.a()) {
            throw new IllegalStateException(c.a.a.a.a.p("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.a aVar) {
        if (aVar.f153b) {
            if (!aVar.j()) {
                aVar.h(false);
                return;
            }
            int i2 = aVar.f154c;
            int i3 = this.f;
            if (i2 >= i3) {
                return;
            }
            aVar.f154c = i3;
            aVar.f152a.a((Object) this.d);
        }
    }

    public void c(LiveData<T>.a aVar) {
        if (this.g) {
            this.h = true;
            return;
        }
        this.g = true;
        do {
            this.h = false;
            if (aVar != null) {
                b(aVar);
                aVar = null;
            } else {
                b<m<? super T>, LiveData<T>.a>.d b2 = this.f150b.b();
                while (b2.hasNext()) {
                    b((a) ((Map.Entry) b2.next()).getValue());
                    if (this.h) {
                        break;
                    }
                }
            }
        } while (this.h);
        this.g = false;
    }

    public void d() {
    }

    public void e() {
    }

    public void f(m<? super T> mVar) {
        a("removeObserver");
        LiveData<T>.a e = this.f150b.e(mVar);
        if (e == null) {
            return;
        }
        e.i();
        e.h(false);
    }
}

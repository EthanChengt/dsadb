package androidx.lifecycle;

import b.o.d;
import b.o.e;
import b.o.g;
import b.o.h;
import b.o.p;
import b.o.t;
import b.o.u;
import b.u.a;
import b.u.c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f157a;

    /* renamed from: androidx.lifecycle.SavedStateHandleController$1, reason: invalid class name */
    public final class AnonymousClass1 implements e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f158a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b.u.a f159b;

        @Override // b.o.e
        public void d(g gVar, d.a aVar) {
            if (aVar == d.a.ON_START) {
                ((h) this.f158a).f1011a.e(this);
                this.f159b.a(a.class);
            }
        }
    }

    public static final class a implements a.InterfaceC0041a {
        @Override // b.u.a.InterfaceC0041a
        public void a(c cVar) {
            Object obj;
            boolean z;
            if (!(cVar instanceof u)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            t g = ((u) cVar).g();
            b.u.a d = cVar.d();
            Objects.requireNonNull(g);
            Iterator it = new HashSet(g.f1019a.keySet()).iterator();
            while (it.hasNext()) {
                p pVar = g.f1019a.get((String) it.next());
                d a2 = cVar.a();
                Map<String, Object> map = pVar.f1018a;
                if (map == null) {
                    obj = null;
                } else {
                    synchronized (map) {
                        obj = pVar.f1018a.get("androidx.lifecycle.savedstate.vm.tag");
                    }
                }
                SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                if (savedStateHandleController != null && !(z = savedStateHandleController.f157a)) {
                    if (z) {
                        throw new IllegalStateException("Already attached to lifecycleOwner");
                    }
                    savedStateHandleController.f157a = true;
                    a2.a(savedStateHandleController);
                    throw null;
                }
            }
            if (new HashSet(g.f1019a.keySet()).isEmpty()) {
                return;
            }
            d.a(a.class);
        }
    }

    @Override // b.o.e
    public void d(g gVar, d.a aVar) {
        if (aVar == d.a.ON_DESTROY) {
            this.f157a = false;
            ((h) gVar.a()).f1011a.e(this);
        }
    }
}

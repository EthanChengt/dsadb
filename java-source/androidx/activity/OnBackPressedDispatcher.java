package androidx.activity;

import b.a.b;
import b.o.d;
import b.o.e;
import b.o.g;
import b.o.h;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f31a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque<b> f32b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements e, b.a.a {

        /* renamed from: a, reason: collision with root package name */
        public final d f33a;

        /* renamed from: b, reason: collision with root package name */
        public final b f34b;

        /* renamed from: c, reason: collision with root package name */
        public b.a.a f35c;

        public LifecycleOnBackPressedCancellable(d dVar, b bVar) {
            this.f33a = dVar;
            this.f34b = bVar;
            dVar.a(this);
        }

        @Override // b.a.a
        public void cancel() {
            ((h) this.f33a).f1011a.e(this);
            this.f34b.f281b.remove(this);
            b.a.a aVar = this.f35c;
            if (aVar != null) {
                aVar.cancel();
                this.f35c = null;
            }
        }

        @Override // b.o.e
        public void d(g gVar, d.a aVar) {
            if (aVar == d.a.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                b bVar = this.f34b;
                onBackPressedDispatcher.f32b.add(bVar);
                a aVar2 = onBackPressedDispatcher.new a(bVar);
                bVar.f281b.add(aVar2);
                this.f35c = aVar2;
                return;
            }
            if (aVar != d.a.ON_STOP) {
                if (aVar == d.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                b.a.a aVar3 = this.f35c;
                if (aVar3 != null) {
                    aVar3.cancel();
                }
            }
        }
    }

    public class a implements b.a.a {

        /* renamed from: a, reason: collision with root package name */
        public final b f36a;

        public a(b bVar) {
            this.f36a = bVar;
        }

        @Override // b.a.a
        public void cancel() {
            OnBackPressedDispatcher.this.f32b.remove(this.f36a);
            this.f36a.f281b.remove(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f31a = runnable;
    }

    public void a() {
        Iterator<b> descendingIterator = this.f32b.descendingIterator();
        while (descendingIterator.hasNext()) {
            b next = descendingIterator.next();
            if (next.f280a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f31a;
        if (runnable != null) {
            runnable.run();
        }
    }
}

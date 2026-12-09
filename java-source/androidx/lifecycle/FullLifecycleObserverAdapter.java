package androidx.lifecycle;

import androidx.recyclerview.widget.RecyclerView;
import b.o.b;
import b.o.d;
import b.o.e;
import b.o.g;

/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements e {

    /* renamed from: a, reason: collision with root package name */
    public final b f147a;

    /* renamed from: b, reason: collision with root package name */
    public final e f148b;

    public FullLifecycleObserverAdapter(b bVar, e eVar) {
        this.f147a = bVar;
        this.f148b = eVar;
    }

    @Override // b.o.e
    public void d(g gVar, d.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                this.f147a.c(gVar);
                break;
            case 1:
                this.f147a.g(gVar);
                break;
            case RecyclerView.SCROLL_STATE_SETTLING /* 2 */:
                this.f147a.a(gVar);
                break;
            case 3:
                this.f147a.e(gVar);
                break;
            case 4:
                this.f147a.f(gVar);
                break;
            case 5:
                this.f147a.b(gVar);
                break;
            case 6:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        e eVar = this.f148b;
        if (eVar != null) {
            eVar.d(gVar, aVar);
        }
    }
}

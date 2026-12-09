package b.h.g;

import android.os.Handler;
import b.h.c.b.g;
import b.h.g.e;
import b.h.g.f;

/* loaded from: classes.dex */
public final class c implements f.c<e.d> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.a f774a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Handler f775b;

    public c(g.a aVar, Handler handler) {
        this.f774a = aVar;
        this.f775b = handler;
    }

    @Override // b.h.g.f.c
    public void a(e.d dVar) {
        int i;
        g.a aVar;
        e.d dVar2 = dVar;
        if (dVar2 == null) {
            aVar = this.f774a;
            i = 1;
        } else {
            i = dVar2.f786b;
            if (i == 0) {
                this.f774a.b(dVar2.f785a, this.f775b);
                return;
            }
            aVar = this.f774a;
        }
        aVar.a(i, this.f775b);
    }
}

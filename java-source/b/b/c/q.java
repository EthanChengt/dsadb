package b.b.c;

import android.view.View;

/* loaded from: classes.dex */
public class q implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f326b;

    public class a extends b.h.j.t {
        public a() {
        }

        @Override // b.h.j.s
        public void a(View view) {
            q.this.f326b.p.setAlpha(1.0f);
            q.this.f326b.s.d(null);
            q.this.f326b.s = null;
        }

        @Override // b.h.j.t, b.h.j.s
        public void b(View view) {
            q.this.f326b.p.setVisibility(0);
        }
    }

    public q(m mVar) {
        this.f326b = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f326b;
        mVar.q.showAtLocation(mVar.p, 55, 0, 0);
        this.f326b.I();
        if (!this.f326b.U()) {
            this.f326b.p.setAlpha(1.0f);
            this.f326b.p.setVisibility(0);
            return;
        }
        this.f326b.p.setAlpha(0.0f);
        m mVar2 = this.f326b;
        b.h.j.r a2 = b.h.j.m.a(mVar2.p);
        a2.a(1.0f);
        mVar2.s = a2;
        b.h.j.r rVar = this.f326b.s;
        a aVar = new a();
        View view = rVar.f844a.get();
        if (view != null) {
            rVar.e(view, aVar);
        }
    }
}

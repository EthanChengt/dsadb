package b.b.h;

import android.view.View;
import android.view.animation.Interpolator;
import b.h.j.r;
import b.h.j.s;
import b.h.j.t;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class g {

    /* renamed from: c, reason: collision with root package name */
    public Interpolator f399c;
    public s d;
    public boolean e;

    /* renamed from: b, reason: collision with root package name */
    public long f398b = -1;
    public final t f = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<r> f397a = new ArrayList<>();

    public class a extends t {

        /* renamed from: a, reason: collision with root package name */
        public boolean f400a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f401b = 0;

        public a() {
        }

        @Override // b.h.j.s
        public void a(View view) {
            int i = this.f401b + 1;
            this.f401b = i;
            if (i == g.this.f397a.size()) {
                s sVar = g.this.d;
                if (sVar != null) {
                    sVar.a(null);
                }
                this.f401b = 0;
                this.f400a = false;
                g.this.e = false;
            }
        }

        @Override // b.h.j.t, b.h.j.s
        public void b(View view) {
            if (this.f400a) {
                return;
            }
            this.f400a = true;
            s sVar = g.this.d;
            if (sVar != null) {
                sVar.b(null);
            }
        }
    }

    public void a() {
        if (this.e) {
            Iterator<r> it = this.f397a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.e = false;
        }
    }

    public void b() {
        View view;
        if (this.e) {
            return;
        }
        Iterator<r> it = this.f397a.iterator();
        while (it.hasNext()) {
            r next = it.next();
            long j = this.f398b;
            if (j >= 0) {
                next.c(j);
            }
            Interpolator interpolator = this.f399c;
            if (interpolator != null && (view = next.f844a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                next.d(this.f);
            }
            View view2 = next.f844a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}

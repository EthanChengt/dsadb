package c.b.a.m.w.g;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import c.b.a.m.s;
import c.b.a.m.u.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.l.a f1653a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f1654b;

    /* renamed from: c, reason: collision with root package name */
    public final List<b> f1655c;
    public final c.b.a.i d;
    public final c.b.a.m.u.c0.d e;
    public boolean f;
    public boolean g;
    public c.b.a.h<Bitmap> h;
    public a i;
    public boolean j;
    public a k;
    public Bitmap l;
    public s<Bitmap> m;
    public a n;
    public int o;
    public int p;
    public int q;

    public static class a extends c.b.a.q.j.c<Bitmap> {
        public final Handler e;
        public final int f;
        public final long g;
        public Bitmap h;

        public a(Handler handler, int i, long j) {
            this.e = handler;
            this.f = i;
            this.g = j;
        }

        @Override // c.b.a.q.j.h
        public void c(Object obj, c.b.a.q.k.b bVar) {
            this.h = (Bitmap) obj;
            this.e.sendMessageAtTime(this.e.obtainMessage(1, this), this.g);
        }

        @Override // c.b.a.q.j.h
        public void g(Drawable drawable) {
            this.h = null;
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                g.this.b((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            g.this.d.m((a) message.obj);
            return false;
        }
    }

    public g(c.b.a.b bVar, c.b.a.l.a aVar, int i, int i2, s<Bitmap> sVar, Bitmap bitmap) {
        c.b.a.m.u.c0.d dVar = bVar.f1252b;
        c.b.a.i e = c.b.a.b.e(bVar.d.getBaseContext());
        c.b.a.i e2 = c.b.a.b.e(bVar.d.getBaseContext());
        Objects.requireNonNull(e2);
        c.b.a.h<Bitmap> a2 = new c.b.a.h(e2.f1269b, e2, Bitmap.class, e2.f1270c).a(c.b.a.i.l).a(c.b.a.q.f.r(k.f1438a).q(true).n(true).h(i, i2));
        this.f1655c = new ArrayList();
        this.d = e;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.e = dVar;
        this.f1654b = handler;
        this.h = a2;
        this.f1653a = aVar;
        c(sVar, bitmap);
    }

    public final void a() {
        if (!this.f || this.g) {
            return;
        }
        a aVar = this.n;
        if (aVar != null) {
            this.n = null;
            b(aVar);
            return;
        }
        this.g = true;
        long uptimeMillis = SystemClock.uptimeMillis() + this.f1653a.f();
        this.f1653a.d();
        this.k = new a(this.f1654b, this.f1653a.a(), uptimeMillis);
        c.b.a.h<Bitmap> y = this.h.a(new c.b.a.q.f().m(new c.b.a.r.d(Double.valueOf(Math.random())))).y(this.f1653a);
        y.w(this.k, null, y, c.b.a.s.e.f1748a);
    }

    public void b(a aVar) {
        this.g = false;
        if (this.j) {
            this.f1654b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            this.n = aVar;
            return;
        }
        if (aVar.h != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.e(bitmap);
                this.l = null;
            }
            a aVar2 = this.i;
            this.i = aVar;
            int size = this.f1655c.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    this.f1655c.get(size).a();
                }
            }
            if (aVar2 != null) {
                this.f1654b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        a();
    }

    public void c(s<Bitmap> sVar, Bitmap bitmap) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.m = sVar;
        Objects.requireNonNull(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.a(new c.b.a.q.f().o(sVar, true));
        this.o = c.b.a.s.j.d(bitmap);
        this.p = bitmap.getWidth();
        this.q = bitmap.getHeight();
    }
}

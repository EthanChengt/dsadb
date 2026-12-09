package c.b.a.m.w.c;

import android.graphics.Bitmap;
import c.b.a.m.w.c.m;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;

/* loaded from: classes.dex */
public class y implements c.b.a.m.q<InputStream, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final m f1630a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.u.c0.b f1631b;

    public static class a implements m.b {

        /* renamed from: a, reason: collision with root package name */
        public final w f1632a;

        /* renamed from: b, reason: collision with root package name */
        public final c.b.a.s.d f1633b;

        public a(w wVar, c.b.a.s.d dVar) {
            this.f1632a = wVar;
            this.f1633b = dVar;
        }

        @Override // c.b.a.m.w.c.m.b
        public void a(c.b.a.m.u.c0.d dVar, Bitmap bitmap) {
            IOException iOException = this.f1633b.f1747c;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                dVar.e(bitmap);
                throw iOException;
            }
        }

        @Override // c.b.a.m.w.c.m.b
        public void b() {
            w wVar = this.f1632a;
            synchronized (wVar) {
                wVar.d = wVar.f1626b.length;
            }
        }
    }

    public y(m mVar, c.b.a.m.u.c0.b bVar) {
        this.f1630a = mVar;
        this.f1631b = bVar;
    }

    @Override // c.b.a.m.q
    public c.b.a.m.u.w<Bitmap> a(InputStream inputStream, int i, int i2, c.b.a.m.o oVar) {
        w wVar;
        boolean z;
        c.b.a.s.d poll;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof w) {
            wVar = (w) inputStream2;
            z = false;
        } else {
            wVar = new w(inputStream2, this.f1631b);
            z = true;
        }
        Queue<c.b.a.s.d> queue = c.b.a.s.d.d;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new c.b.a.s.d();
        }
        poll.f1746b = wVar;
        try {
            return this.f1630a.b(new c.b.a.s.h(poll), i, i2, oVar, new a(wVar, poll));
        } finally {
            poll.a();
            if (z) {
                wVar.b();
            }
        }
    }

    @Override // c.b.a.m.q
    public boolean b(InputStream inputStream, c.b.a.m.o oVar) {
        Objects.requireNonNull(this.f1630a);
        return true;
    }
}

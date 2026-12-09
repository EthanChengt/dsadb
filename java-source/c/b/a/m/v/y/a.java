package c.b.a.m.v.y;

import c.b.a.m.t.j;
import c.b.a.m.v.g;
import c.b.a.m.v.m;
import c.b.a.m.v.n;
import c.b.a.m.v.o;
import c.b.a.m.v.r;
import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;

/* loaded from: classes.dex */
public class a implements n<g, InputStream> {

    /* renamed from: b, reason: collision with root package name */
    public static final c.b.a.m.n<Integer> f1555b = c.b.a.m.n.a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: a, reason: collision with root package name */
    public final m<g, g> f1556a;

    /* renamed from: c.b.a.m.v.y.a$a, reason: collision with other inner class name */
    public static class C0063a implements o<g, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final m<g, g> f1557a = new m<>(500);

        @Override // c.b.a.m.v.o
        public n<g, InputStream> b(r rVar) {
            return new a(this.f1557a);
        }
    }

    public a(m<g, g> mVar) {
        this.f1556a = mVar;
    }

    @Override // c.b.a.m.v.n
    public n.a<InputStream> a(g gVar, int i, int i2, c.b.a.m.o oVar) {
        g gVar2 = gVar;
        m<g, g> mVar = this.f1556a;
        if (mVar != null) {
            m.b<g> a2 = m.b.a(gVar2, 0, 0);
            g a3 = mVar.f1516a.a(a2);
            Queue<m.b<?>> queue = m.b.d;
            synchronized (queue) {
                queue.offer(a2);
            }
            g gVar3 = a3;
            if (gVar3 == null) {
                m<g, g> mVar2 = this.f1556a;
                Objects.requireNonNull(mVar2);
                mVar2.f1516a.d(m.b.a(gVar2, 0, 0), gVar2);
            } else {
                gVar2 = gVar3;
            }
        }
        return new n.a<>(gVar2, new j(gVar2, ((Integer) oVar.c(f1555b)).intValue()));
    }

    @Override // c.b.a.m.v.n
    public /* bridge */ /* synthetic */ boolean b(g gVar) {
        return true;
    }
}

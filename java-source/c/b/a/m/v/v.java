package c.b.a.m.v;

import c.b.a.m.t.d;
import c.b.a.m.v.n;

/* loaded from: classes.dex */
public class v<Model> implements n<Model, Model> {

    /* renamed from: a, reason: collision with root package name */
    public static final v<?> f1545a = new v<>();

    public static class a<Model> implements o<Model, Model> {

        /* renamed from: a, reason: collision with root package name */
        public static final a<?> f1546a = new a<>();

        @Deprecated
        public a() {
        }

        @Override // c.b.a.m.v.o
        public n<Model, Model> b(r rVar) {
            return v.f1545a;
        }
    }

    public static class b<Model> implements c.b.a.m.t.d<Model> {

        /* renamed from: b, reason: collision with root package name */
        public final Model f1547b;

        public b(Model model) {
            this.f1547b = model;
        }

        @Override // c.b.a.m.t.d
        public Class<Model> a() {
            return (Class<Model>) this.f1547b.getClass();
        }

        @Override // c.b.a.m.t.d
        public void b() {
        }

        @Override // c.b.a.m.t.d
        public c.b.a.m.a c() {
            return c.b.a.m.a.LOCAL;
        }

        @Override // c.b.a.m.t.d
        public void cancel() {
        }

        @Override // c.b.a.m.t.d
        public void e(c.b.a.f fVar, d.a<? super Model> aVar) {
            aVar.f(this.f1547b);
        }
    }

    @Deprecated
    public v() {
    }

    @Override // c.b.a.m.v.n
    public n.a<Model> a(Model model, int i, int i2, c.b.a.m.o oVar) {
        return new n.a<>(new c.b.a.r.d(model), new b(model));
    }

    @Override // c.b.a.m.v.n
    public boolean b(Model model) {
        return true;
    }
}

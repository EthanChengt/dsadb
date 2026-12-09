package c.b.a.m.v;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public interface n<Model, Data> {

    public static class a<Data> {

        /* renamed from: a, reason: collision with root package name */
        public final c.b.a.m.m f1520a;

        /* renamed from: b, reason: collision with root package name */
        public final List<c.b.a.m.m> f1521b;

        /* renamed from: c, reason: collision with root package name */
        public final c.b.a.m.t.d<Data> f1522c;

        public a(c.b.a.m.m mVar, c.b.a.m.t.d<Data> dVar) {
            List<c.b.a.m.m> emptyList = Collections.emptyList();
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.f1520a = mVar;
            Objects.requireNonNull(emptyList, "Argument must not be null");
            this.f1521b = emptyList;
            Objects.requireNonNull(dVar, "Argument must not be null");
            this.f1522c = dVar;
        }
    }

    a<Data> a(Model model, int i, int i2, c.b.a.m.o oVar);

    boolean b(Model model);
}

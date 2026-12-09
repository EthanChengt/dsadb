package c.b.a.m.u;

import c.b.a.m.u.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class u<Data, ResourceType, Transcode> {

    /* renamed from: a, reason: collision with root package name */
    public final b.h.i.c<List<Throwable>> f1476a;

    /* renamed from: b, reason: collision with root package name */
    public final List<? extends j<Data, ResourceType, Transcode>> f1477b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1478c;

    public u(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<j<Data, ResourceType, Transcode>> list, b.h.i.c<List<Throwable>> cVar) {
        this.f1476a = cVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f1477b = list;
        StringBuilder e = c.a.a.a.a.e("Failed LoadPath{");
        e.append(cls.getSimpleName());
        e.append("->");
        e.append(cls2.getSimpleName());
        e.append("->");
        e.append(cls3.getSimpleName());
        e.append("}");
        this.f1478c = e.toString();
    }

    public w<Transcode> a(c.b.a.m.t.e<Data> eVar, c.b.a.m.o oVar, int i, int i2, j.a<ResourceType> aVar) {
        List<Throwable> b2 = this.f1476a.b();
        Objects.requireNonNull(b2, "Argument must not be null");
        List<Throwable> list = b2;
        try {
            int size = this.f1477b.size();
            w<Transcode> wVar = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    wVar = this.f1477b.get(i3).a(eVar, i, i2, oVar, aVar);
                } catch (r e) {
                    list.add(e);
                }
                if (wVar != null) {
                    break;
                }
            }
            if (wVar != null) {
                return wVar;
            }
            throw new r(this.f1478c, new ArrayList(list));
        } finally {
            this.f1476a.a(list);
        }
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("LoadPath{decodePaths=");
        e.append(Arrays.toString(this.f1477b.toArray()));
        e.append('}');
        return e.toString();
    }
}

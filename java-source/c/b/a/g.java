package c.b.a;

import c.b.a.m.q;
import c.b.a.m.r;
import c.b.a.m.t.e;
import c.b.a.m.v.n;
import c.b.a.m.v.o;
import c.b.a.m.v.p;
import c.b.a.m.v.r;
import c.b.a.m.w.h.f;
import c.b.a.p.a;
import c.b.a.p.e;
import c.b.a.p.f;
import c.b.a.s.k.a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final p f1264a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.p.a f1265b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.p.e f1266c;
    public final c.b.a.p.f d;
    public final c.b.a.m.t.f e;
    public final c.b.a.m.w.h.f f;
    public final c.b.a.p.b g;
    public final c.b.a.p.d h = new c.b.a.p.d();
    public final c.b.a.p.c i = new c.b.a.p.c();
    public final b.h.i.c<List<Throwable>> j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c(java.lang.Object r2) {
            /*
                r1 = this;
                java.lang.String r0 = "Failed to find any ModelLoaders registered for model class: "
                java.lang.StringBuilder r0 = c.a.a.a.a.e(r0)
                java.lang.Class r2 = r2.getClass()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c.b.a.g.c.<init>(java.lang.Object):void");
        }

        public <M> c(M m, List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public g() {
        a.c cVar = new a.c(new b.h.i.e(20), new c.b.a.s.k.b(), new c.b.a.s.k.c());
        this.j = cVar;
        this.f1264a = new p(cVar);
        this.f1265b = new c.b.a.p.a();
        this.f1266c = new c.b.a.p.e();
        this.d = new c.b.a.p.f();
        this.e = new c.b.a.m.t.f();
        this.f = new c.b.a.m.w.h.f();
        this.g = new c.b.a.p.b();
        List asList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        c.b.a.p.e eVar = this.f1266c;
        synchronized (eVar) {
            ArrayList arrayList2 = new ArrayList(eVar.f1700a);
            eVar.f1700a.clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                eVar.f1700a.add((String) it2.next());
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!arrayList.contains(str)) {
                    eVar.f1700a.add(str);
                }
            }
        }
    }

    public <Data> g a(Class<Data> cls, c.b.a.m.d<Data> dVar) {
        c.b.a.p.a aVar = this.f1265b;
        synchronized (aVar) {
            aVar.f1691a.add(new a.C0069a<>(cls, dVar));
        }
        return this;
    }

    public <TResource> g b(Class<TResource> cls, r<TResource> rVar) {
        c.b.a.p.f fVar = this.d;
        synchronized (fVar) {
            fVar.f1705a.add(new f.a<>(cls, rVar));
        }
        return this;
    }

    public <Model, Data> g c(Class<Model> cls, Class<Data> cls2, o<Model, Data> oVar) {
        p pVar = this.f1264a;
        synchronized (pVar) {
            c.b.a.m.v.r rVar = pVar.f1523a;
            synchronized (rVar) {
                r.b<?, ?> bVar = new r.b<>(cls, cls2, oVar);
                List<r.b<?, ?>> list = rVar.f1531a;
                list.add(list.size(), bVar);
            }
            pVar.f1524b.f1525a.clear();
        }
        return this;
    }

    public <Data, TResource> g d(String str, Class<Data> cls, Class<TResource> cls2, q<Data, TResource> qVar) {
        c.b.a.p.e eVar = this.f1266c;
        synchronized (eVar) {
            eVar.a(str).add(new e.a<>(cls, cls2, qVar));
        }
        return this;
    }

    public List<ImageHeaderParser> e() {
        List<ImageHeaderParser> list;
        c.b.a.p.b bVar = this.g;
        synchronized (bVar) {
            list = bVar.f1694a;
        }
        if (list.isEmpty()) {
            throw new b();
        }
        return list;
    }

    public <Model> List<n<Model, ?>> f(Model model) {
        List<n<?, ?>> list;
        p pVar = this.f1264a;
        Objects.requireNonNull(pVar);
        Class<?> cls = model.getClass();
        synchronized (pVar) {
            p.a.C0062a<?> c0062a = pVar.f1524b.f1525a.get(cls);
            list = c0062a == null ? null : c0062a.f1526a;
            if (list == null) {
                list = Collections.unmodifiableList(pVar.f1523a.c(cls));
                if (pVar.f1524b.f1525a.put(cls, new p.a.C0062a<>(list)) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (list.isEmpty()) {
            throw new c(model);
        }
        int size = list.size();
        List<n<Model, ?>> emptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            n<?, ?> nVar = list.get(i);
            if (nVar.b(model)) {
                if (z) {
                    emptyList = new ArrayList<>(size - i);
                    z = false;
                }
                emptyList.add(nVar);
            }
        }
        if (emptyList.isEmpty()) {
            throw new c(model, (List<n<Model, ?>>) list);
        }
        return emptyList;
    }

    public g g(e.a<?> aVar) {
        c.b.a.m.t.f fVar = this.e;
        synchronized (fVar) {
            fVar.f1326a.put(aVar.a(), aVar);
        }
        return this;
    }

    public <TResource, Transcode> g h(Class<TResource> cls, Class<Transcode> cls2, c.b.a.m.w.h.e<TResource, Transcode> eVar) {
        c.b.a.m.w.h.f fVar = this.f;
        synchronized (fVar) {
            fVar.f1669a.add(new f.a<>(cls, cls2, eVar));
        }
        return this;
    }
}

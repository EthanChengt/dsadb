package c.b.a.m.u;

import android.util.Log;
import c.b.a.g;
import c.b.a.m.u.i;
import c.b.a.m.v.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class j<DataType, ResourceType, Transcode> {

    /* renamed from: a, reason: collision with root package name */
    public final Class<DataType> f1435a;

    /* renamed from: b, reason: collision with root package name */
    public final List<? extends c.b.a.m.q<DataType, ResourceType>> f1436b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.w.h.e<ResourceType, Transcode> f1437c;
    public final b.h.i.c<List<Throwable>> d;
    public final String e;

    public interface a<ResourceType> {
    }

    public j(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends c.b.a.m.q<DataType, ResourceType>> list, c.b.a.m.w.h.e<ResourceType, Transcode> eVar, b.h.i.c<List<Throwable>> cVar) {
        this.f1435a = cls;
        this.f1436b = list;
        this.f1437c = eVar;
        this.d = cVar;
        StringBuilder e = c.a.a.a.a.e("Failed DecodePath{");
        e.append(cls.getSimpleName());
        e.append("->");
        e.append(cls2.getSimpleName());
        e.append("->");
        e.append(cls3.getSimpleName());
        e.append("}");
        this.e = e.toString();
    }

    public w<Transcode> a(c.b.a.m.t.e<DataType> eVar, int i, int i2, c.b.a.m.o oVar, a<ResourceType> aVar) {
        w<ResourceType> wVar;
        c.b.a.m.s sVar;
        c.b.a.m.c cVar;
        c.b.a.m.m eVar2;
        List<Throwable> b2 = this.d.b();
        Objects.requireNonNull(b2, "Argument must not be null");
        List<Throwable> list = b2;
        try {
            w<ResourceType> b3 = b(eVar, i, i2, oVar, list);
            this.d.a(list);
            i.b bVar = (i.b) aVar;
            i iVar = i.this;
            c.b.a.m.a aVar2 = bVar.f1423a;
            Objects.requireNonNull(iVar);
            Class<?> cls = b3.b().getClass();
            c.b.a.m.r rVar = null;
            if (aVar2 != c.b.a.m.a.RESOURCE_DISK_CACHE) {
                c.b.a.m.s f = iVar.f1421b.f(cls);
                sVar = f;
                wVar = f.b(iVar.i, b3, iVar.m, iVar.n);
            } else {
                wVar = b3;
                sVar = null;
            }
            if (!b3.equals(wVar)) {
                b3.e();
            }
            boolean z = false;
            if (iVar.f1421b.f1420c.f1258b.d.a(wVar.d()) != null) {
                rVar = iVar.f1421b.f1420c.f1258b.d.a(wVar.d());
                if (rVar == null) {
                    throw new g.d(wVar.d());
                }
                cVar = rVar.b(iVar.p);
            } else {
                cVar = c.b.a.m.c.NONE;
            }
            c.b.a.m.r rVar2 = rVar;
            h<R> hVar = iVar.f1421b;
            c.b.a.m.m mVar = iVar.y;
            List<n.a<?>> c2 = hVar.c();
            int size = c2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (c2.get(i3).f1520a.equals(mVar)) {
                    z = true;
                    break;
                }
                i3++;
            }
            w<ResourceType> wVar2 = wVar;
            if (iVar.o.d(!z, aVar2, cVar)) {
                if (rVar2 == null) {
                    throw new g.d(wVar.b().getClass());
                }
                int ordinal = cVar.ordinal();
                if (ordinal == 0) {
                    eVar2 = new e(iVar.y, iVar.j);
                } else {
                    if (ordinal != 1) {
                        throw new IllegalArgumentException("Unknown strategy: " + cVar);
                    }
                    eVar2 = new y(iVar.f1421b.f1420c.f1257a, iVar.y, iVar.j, iVar.m, iVar.n, sVar, cls, iVar.p);
                }
                v<Z> f2 = v.f(wVar);
                i.c<?> cVar2 = iVar.g;
                cVar2.f1425a = eVar2;
                cVar2.f1426b = rVar2;
                cVar2.f1427c = f2;
                wVar2 = f2;
            }
            return this.f1437c.a(wVar2, oVar);
        } catch (Throwable th) {
            this.d.a(list);
            throw th;
        }
    }

    public final w<ResourceType> b(c.b.a.m.t.e<DataType> eVar, int i, int i2, c.b.a.m.o oVar, List<Throwable> list) {
        int size = this.f1436b.size();
        w<ResourceType> wVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            c.b.a.m.q<DataType, ResourceType> qVar = this.f1436b.get(i3);
            try {
                if (qVar.b(eVar.a(), oVar)) {
                    wVar = qVar.a(eVar.a(), i, i2, oVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + qVar, e);
                }
                list.add(e);
            }
            if (wVar != null) {
                break;
            }
        }
        if (wVar != null) {
            return wVar;
        }
        throw new r(this.e, new ArrayList(list));
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("DecodePath{ dataClass=");
        e.append(this.f1435a);
        e.append(", decoders=");
        e.append(this.f1436b);
        e.append(", transcoder=");
        e.append(this.f1437c);
        e.append('}');
        return e.toString();
    }
}

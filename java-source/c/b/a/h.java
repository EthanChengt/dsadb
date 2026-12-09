package c.b.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.widget.ImageView;
import c.b.a.m.u.k;
import c.b.a.m.u.l;
import c.b.a.n.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<c.b.a.h<TranscodeType>>] */
/* loaded from: classes.dex */
public class h<TranscodeType> extends c.b.a.q.a<h<TranscodeType>> implements Cloneable {
    public final Context B;
    public final i C;
    public final Class<TranscodeType> D;
    public final d E;
    public j<?, ? super TranscodeType> F;
    public Object G;
    public List<c.b.a.q.e<TranscodeType>> H;
    public h<TranscodeType> I;
    public h<TranscodeType> J;
    public boolean K = true;
    public boolean L;
    public boolean M;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1267a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1268b;

        static {
            f.values();
            int[] iArr = new int[4];
            f1268b = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1268b[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1268b[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1268b[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f1267a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1267a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1267a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1267a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1267a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1267a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1267a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1267a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new c.b.a.q.f().d(k.f1439b).j(f.LOW).n(true);
    }

    @SuppressLint({"CheckResult"})
    public h(b bVar, i iVar, Class<TranscodeType> cls, Context context) {
        c.b.a.q.f fVar;
        this.C = iVar;
        this.D = cls;
        this.B = context;
        d dVar = iVar.f1269b.d;
        j jVar = dVar.f.get(cls);
        if (jVar == null) {
            for (Map.Entry<Class<?>, j<?, ?>> entry : dVar.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    jVar = (j) entry.getValue();
                }
            }
        }
        this.F = jVar == null ? d.k : jVar;
        this.E = bVar.d;
        Iterator<c.b.a.q.e<Object>> it = iVar.j.iterator();
        while (it.hasNext()) {
            r((c.b.a.q.e) it.next());
        }
        synchronized (iVar) {
            fVar = iVar.k;
        }
        a(fVar);
    }

    public h<TranscodeType> r(c.b.a.q.e<TranscodeType> eVar) {
        if (this.w) {
            return clone().r(eVar);
        }
        if (eVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(eVar);
        }
        k();
        return this;
    }

    @Override // c.b.a.q.a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public h<TranscodeType> a(c.b.a.q.a<?> aVar) {
        Objects.requireNonNull(aVar, "Argument must not be null");
        return (h) super.a(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c.b.a.q.c t(Object obj, c.b.a.q.j.h<TranscodeType> hVar, c.b.a.q.e<TranscodeType> eVar, c.b.a.q.d dVar, j<?, ? super TranscodeType> jVar, f fVar, int i, int i2, c.b.a.q.a<?> aVar, Executor executor) {
        c.b.a.q.b bVar;
        c.b.a.q.d dVar2;
        c.b.a.q.c z;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.J != null) {
            dVar2 = new c.b.a.q.b(obj, dVar);
            bVar = dVar2;
        } else {
            bVar = 0;
            dVar2 = dVar;
        }
        h<TranscodeType> hVar2 = this.I;
        if (hVar2 == null) {
            z = z(obj, hVar, eVar, aVar, dVar2, jVar, fVar, i, i2, executor);
        } else {
            if (this.M) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            j<?, ? super TranscodeType> jVar2 = hVar2.K ? jVar : hVar2.F;
            f v = c.b.a.q.a.f(hVar2.f1708b, 8) ? this.I.e : v(fVar);
            h<TranscodeType> hVar3 = this.I;
            int i7 = hVar3.l;
            int i8 = hVar3.k;
            if (c.b.a.s.j.j(i, i2)) {
                h<TranscodeType> hVar4 = this.I;
                if (!c.b.a.s.j.j(hVar4.l, hVar4.k)) {
                    i6 = aVar.l;
                    i5 = aVar.k;
                    c.b.a.q.i iVar = new c.b.a.q.i(obj, dVar2);
                    c.b.a.q.c z2 = z(obj, hVar, eVar, aVar, iVar, jVar, fVar, i, i2, executor);
                    this.M = true;
                    h<TranscodeType> hVar5 = this.I;
                    c.b.a.q.c t = hVar5.t(obj, hVar, eVar, iVar, jVar2, v, i6, i5, hVar5, executor);
                    this.M = false;
                    iVar.f1722c = z2;
                    iVar.d = t;
                    z = iVar;
                }
            }
            i5 = i8;
            i6 = i7;
            c.b.a.q.i iVar2 = new c.b.a.q.i(obj, dVar2);
            c.b.a.q.c z22 = z(obj, hVar, eVar, aVar, iVar2, jVar, fVar, i, i2, executor);
            this.M = true;
            h<TranscodeType> hVar52 = this.I;
            c.b.a.q.c t2 = hVar52.t(obj, hVar, eVar, iVar2, jVar2, v, i6, i5, hVar52, executor);
            this.M = false;
            iVar2.f1722c = z22;
            iVar2.d = t2;
            z = iVar2;
        }
        if (bVar == 0) {
            return z;
        }
        h<TranscodeType> hVar6 = this.J;
        int i9 = hVar6.l;
        int i10 = hVar6.k;
        if (c.b.a.s.j.j(i, i2)) {
            h<TranscodeType> hVar7 = this.J;
            if (!c.b.a.s.j.j(hVar7.l, hVar7.k)) {
                i4 = aVar.l;
                i3 = aVar.k;
                h<TranscodeType> hVar8 = this.J;
                c.b.a.q.c t3 = hVar8.t(obj, hVar, eVar, bVar, hVar8.F, hVar8.e, i4, i3, hVar8, executor);
                bVar.f1712c = z;
                bVar.d = t3;
                return bVar;
            }
        }
        i3 = i10;
        i4 = i9;
        h<TranscodeType> hVar82 = this.J;
        c.b.a.q.c t32 = hVar82.t(obj, hVar, eVar, bVar, hVar82.F, hVar82.e, i4, i3, hVar82, executor);
        bVar.f1712c = z;
        bVar.d = t32;
        return bVar;
    }

    @Override // c.b.a.q.a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public h<TranscodeType> clone() {
        h<TranscodeType> hVar = (h) super.clone();
        hVar.F = (j<?, ? super TranscodeType>) hVar.F.a();
        if (hVar.H != null) {
            hVar.H = new ArrayList(hVar.H);
        }
        h<TranscodeType> hVar2 = hVar.I;
        if (hVar2 != null) {
            hVar.I = hVar2.clone();
        }
        h<TranscodeType> hVar3 = hVar.J;
        if (hVar3 != null) {
            hVar.J = hVar3.clone();
        }
        return hVar;
    }

    public final f v(f fVar) {
        int ordinal = fVar.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return f.IMMEDIATE;
        }
        if (ordinal == 2) {
            return f.HIGH;
        }
        if (ordinal == 3) {
            return f.NORMAL;
        }
        StringBuilder e = c.a.a.a.a.e("unknown priority: ");
        e.append(this.e);
        throw new IllegalArgumentException(e.toString());
    }

    public final <Y extends c.b.a.q.j.h<TranscodeType>> Y w(Y y, c.b.a.q.e<TranscodeType> eVar, c.b.a.q.a<?> aVar, Executor executor) {
        Objects.requireNonNull(y, "Argument must not be null");
        if (!this.L) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        c.b.a.q.c t = t(new Object(), y, eVar, null, this.F, aVar.e, aVar.l, aVar.k, aVar, executor);
        c.b.a.q.c f = y.f();
        if (t.h(f)) {
            if (!(!aVar.j && f.i())) {
                Objects.requireNonNull(f, "Argument must not be null");
                if (!f.isRunning()) {
                    f.f();
                }
                return y;
            }
        }
        this.C.m(y);
        y.j(t);
        i iVar = this.C;
        synchronized (iVar) {
            iVar.g.f1690b.add(y);
            r rVar = iVar.e;
            rVar.f1686a.add(t);
            if (rVar.f1688c) {
                t.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                rVar.f1687b.add(t);
            } else {
                t.f();
            }
        }
        return y;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c.b.a.q.j.i<android.widget.ImageView, TranscodeType> x(android.widget.ImageView r5) {
        /*
            r4 = this;
            c.b.a.s.j.a()
            java.lang.String r0 = "Argument must not be null"
            java.util.Objects.requireNonNull(r5, r0)
            int r0 = r4.f1708b
            r1 = 2048(0x800, float:2.87E-42)
            boolean r0 = c.b.a.q.a.f(r0, r1)
            if (r0 != 0) goto L6d
            boolean r0 = r4.o
            if (r0 == 0) goto L6d
            android.widget.ImageView$ScaleType r0 = r5.getScaleType()
            if (r0 == 0) goto L6d
            int[] r0 = c.b.a.h.a.f1267a
            android.widget.ImageView$ScaleType r1 = r5.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            switch(r0) {
                case 1: goto L5d;
                case 2: goto L4b;
                case 3: goto L39;
                case 4: goto L39;
                case 5: goto L39;
                case 6: goto L2d;
                default: goto L2c;
            }
        L2c:
            goto L6d
        L2d:
            c.b.a.h r0 = r4.clone()
            c.b.a.m.w.c.l r2 = c.b.a.m.w.c.l.f1602b
            c.b.a.m.w.c.j r3 = new c.b.a.m.w.c.j
            r3.<init>()
            goto L56
        L39:
            c.b.a.h r0 = r4.clone()
            c.b.a.m.w.c.l r2 = c.b.a.m.w.c.l.f1601a
            c.b.a.m.w.c.q r3 = new c.b.a.m.w.c.q
            r3.<init>()
            c.b.a.q.a r0 = r0.g(r2, r3)
            r0.z = r1
            goto L6e
        L4b:
            c.b.a.h r0 = r4.clone()
            c.b.a.m.w.c.l r2 = c.b.a.m.w.c.l.f1602b
            c.b.a.m.w.c.j r3 = new c.b.a.m.w.c.j
            r3.<init>()
        L56:
            c.b.a.q.a r0 = r0.g(r2, r3)
            r0.z = r1
            goto L6e
        L5d:
            c.b.a.h r0 = r4.clone()
            c.b.a.m.w.c.l r1 = c.b.a.m.w.c.l.f1603c
            c.b.a.m.w.c.i r2 = new c.b.a.m.w.c.i
            r2.<init>()
            c.b.a.q.a r0 = r0.g(r1, r2)
            goto L6e
        L6d:
            r0 = r4
        L6e:
            c.b.a.d r1 = r4.E
            java.lang.Class<TranscodeType> r2 = r4.D
            c.b.a.q.j.f r1 = r1.f1259c
            java.util.Objects.requireNonNull(r1)
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L85
            c.b.a.q.j.b r1 = new c.b.a.q.j.b
            r1.<init>(r5)
            goto L92
        L85:
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L99
            c.b.a.q.j.d r1 = new c.b.a.q.j.d
            r1.<init>(r5)
        L92:
            r5 = 0
            java.util.concurrent.Executor r2 = c.b.a.s.e.f1748a
            r4.w(r1, r5, r0, r2)
            return r1
        L99:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unhandled class: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", try .as*(Class).transcode(ResourceTranscoder)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.h.x(android.widget.ImageView):c.b.a.q.j.i");
    }

    public final h<TranscodeType> y(Object obj) {
        if (this.w) {
            return clone().y(obj);
        }
        this.G = obj;
        this.L = true;
        k();
        return this;
    }

    public final c.b.a.q.c z(Object obj, c.b.a.q.j.h<TranscodeType> hVar, c.b.a.q.e<TranscodeType> eVar, c.b.a.q.a<?> aVar, c.b.a.q.d dVar, j<?, ? super TranscodeType> jVar, f fVar, int i, int i2, Executor executor) {
        Context context = this.B;
        d dVar2 = this.E;
        Object obj2 = this.G;
        Class<TranscodeType> cls = this.D;
        List<c.b.a.q.e<TranscodeType>> list = this.H;
        l lVar = dVar2.g;
        Objects.requireNonNull(jVar);
        return new c.b.a.q.h(context, dVar2, obj, obj2, cls, aVar, i, i2, fVar, hVar, eVar, list, dVar, lVar, c.b.a.q.k.a.f1732b, executor);
    }
}

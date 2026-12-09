package b.f.a.h;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public List<d> f678a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f679b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f680c;
    public List<d> d;
    public List<d> e;
    public HashSet<d> f;
    public HashSet<d> g;
    public List<d> h;
    public List<d> i;

    public f(List<d> list) {
        this.f679b = false;
        this.f680c = new int[]{-1, -1};
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new HashSet<>();
        this.g = new HashSet<>();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.f678a = list;
    }

    public f(List<d> list, boolean z) {
        this.f679b = false;
        this.f680c = new int[]{-1, -1};
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new HashSet<>();
        this.g = new HashSet<>();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.f678a = list;
        this.f679b = z;
    }

    public void a(d dVar, int i) {
        HashSet<d> hashSet;
        if (i == 0) {
            hashSet = this.f;
        } else if (i != 1) {
            return;
        } else {
            hashSet = this.g;
        }
        hashSet.add(dVar);
    }

    public final void b(ArrayList<d> arrayList, d dVar) {
        d dVar2;
        if (dVar.c0) {
            return;
        }
        arrayList.add(dVar);
        dVar.c0 = true;
        if (dVar.q()) {
            return;
        }
        if (dVar instanceof h) {
            h hVar = (h) dVar;
            int i = hVar.j0;
            for (int i2 = 0; i2 < i; i2++) {
                b(arrayList, hVar.i0[i2]);
            }
        }
        int length = dVar.A.length;
        for (int i3 = 0; i3 < length; i3++) {
            c cVar = dVar.A[i3].d;
            if (cVar != null && (dVar2 = cVar.f667b) != dVar.D) {
                b(arrayList, dVar2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(b.f.a.h.d r7) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.f.a.h.f.c(b.f.a.h.d):void");
    }
}

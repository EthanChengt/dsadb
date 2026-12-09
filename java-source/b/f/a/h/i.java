package b.f.a.h;

import b.f.a.h.d;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static boolean[] f681a = new boolean[3];

    public static boolean a(d dVar, int i) {
        d.a[] aVarArr = dVar.C;
        if (aVarArr[i] != d.a.MATCH_CONSTRAINT) {
            return false;
        }
        if (dVar.G != 0.0f) {
            d.a aVar = aVarArr[i != 0 ? (char) 0 : (char) 1];
            return false;
        }
        if (i == 0) {
            if (dVar.e != 0 || dVar.h != 0 || dVar.i != 0) {
                return false;
            }
        } else if (dVar.f != 0 || dVar.k != 0 || dVar.l != 0) {
            return false;
        }
        return true;
    }

    public static void b(d dVar, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        c[] cVarArr = dVar.A;
        cVarArr[i3].f666a.f = dVar.D.s.f666a;
        cVarArr[i3].f666a.g = i2;
        cVarArr[i3].f666a.f685b = 1;
        cVarArr[i4].f666a.f = cVarArr[i3].f666a;
        cVarArr[i4].f666a.g = dVar.j(i);
        dVar.A[i4].f666a.f685b = 1;
    }
}

package b.f.a;

import java.util.Arrays;

/* loaded from: classes.dex */
public class g {
    public static int j = 1;
    public float d;
    public a f;

    /* renamed from: a, reason: collision with root package name */
    public int f658a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f659b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f660c = 0;
    public float[] e = new float[7];
    public b[] g = new b[8];
    public int h = 0;
    public int i = 0;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public g(a aVar) {
        this.f = aVar;
    }

    public final void a(b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.h;
            if (i >= i2) {
                b[] bVarArr = this.g;
                if (i2 >= bVarArr.length) {
                    this.g = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.g;
                int i3 = this.h;
                bVarArr2[i3] = bVar;
                this.h = i3 + 1;
                return;
            }
            if (this.g[i] == bVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(b bVar) {
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.g[i2] == bVar) {
                for (int i3 = 0; i3 < (i - i2) - 1; i3++) {
                    b[] bVarArr = this.g;
                    int i4 = i2 + i3;
                    bVarArr[i4] = bVarArr[i4 + 1];
                }
                this.h--;
                return;
            }
        }
    }

    public void c() {
        this.f = a.UNKNOWN;
        this.f660c = 0;
        this.f658a = -1;
        this.f659b = -1;
        this.d = 0.0f;
        this.h = 0;
        this.i = 0;
    }

    public final void d(b bVar) {
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            b[] bVarArr = this.g;
            b.f.a.a aVar = bVarArr[i2].f649c;
            b bVar2 = bVarArr[i2];
            while (true) {
                int i3 = aVar.h;
                for (int i4 = 0; i3 != -1 && i4 < aVar.f644a; i4++) {
                    int i5 = aVar.e[i3];
                    g gVar = bVar.f647a;
                    if (i5 == gVar.f658a) {
                        float f = aVar.g[i3];
                        aVar.i(gVar, false);
                        b.f.a.a aVar2 = bVar.f649c;
                        int i6 = aVar2.h;
                        for (int i7 = 0; i6 != -1 && i7 < aVar2.f644a; i7++) {
                            aVar.a(aVar.f646c.f652c[aVar2.e[i6]], aVar2.g[i6] * f, false);
                            i6 = aVar2.f[i6];
                        }
                        bVar2.f648b = (bVar.f648b * f) + bVar2.f648b;
                    } else {
                        i3 = aVar.f[i3];
                    }
                }
            }
        }
        this.h = 0;
    }

    public String toString() {
        return "null";
    }
}

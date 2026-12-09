package b.f.a;

import b.f.a.g;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public final b f645b;

    /* renamed from: c, reason: collision with root package name */
    public final c f646c;

    /* renamed from: a, reason: collision with root package name */
    public int f644a = 0;
    public int d = 8;
    public int[] e = new int[8];
    public int[] f = new int[8];
    public float[] g = new float[8];
    public int h = -1;
    public int i = -1;
    public boolean j = false;

    public a(b bVar, c cVar) {
        this.f645b = bVar;
        this.f646c = cVar;
    }

    public final void a(g gVar, float f, boolean z) {
        if (f == 0.0f) {
            return;
        }
        int i = this.h;
        if (i == -1) {
            this.h = 0;
            this.g[0] = f;
            this.e[0] = gVar.f658a;
            this.f[0] = -1;
            gVar.i++;
            gVar.a(this.f645b);
            this.f644a++;
            if (this.j) {
                return;
            }
            int i2 = this.i + 1;
            this.i = i2;
            int[] iArr = this.e;
            if (i2 >= iArr.length) {
                this.j = true;
                this.i = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f644a; i4++) {
            int[] iArr2 = this.e;
            int i5 = iArr2[i];
            int i6 = gVar.f658a;
            if (i5 == i6) {
                float[] fArr = this.g;
                fArr[i] = fArr[i] + f;
                if (fArr[i] == 0.0f) {
                    if (i == this.h) {
                        this.h = this.f[i];
                    } else {
                        int[] iArr3 = this.f;
                        iArr3[i3] = iArr3[i];
                    }
                    if (z) {
                        gVar.b(this.f645b);
                    }
                    if (this.j) {
                        this.i = i;
                    }
                    gVar.i--;
                    this.f644a--;
                    return;
                }
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f[i];
        }
        int i7 = this.i;
        int i8 = i7 + 1;
        if (this.j) {
            int[] iArr4 = this.e;
            if (iArr4[i7] != -1) {
                i7 = iArr4.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr5 = this.e;
        if (i7 >= iArr5.length && this.f644a < iArr5.length) {
            int i9 = 0;
            while (true) {
                int[] iArr6 = this.e;
                if (i9 >= iArr6.length) {
                    break;
                }
                if (iArr6[i9] == -1) {
                    i7 = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr7 = this.e;
        if (i7 >= iArr7.length) {
            i7 = iArr7.length;
            int i10 = this.d * 2;
            this.d = i10;
            this.j = false;
            this.i = i7 - 1;
            this.g = Arrays.copyOf(this.g, i10);
            this.e = Arrays.copyOf(this.e, this.d);
            this.f = Arrays.copyOf(this.f, this.d);
        }
        this.e[i7] = gVar.f658a;
        this.g[i7] = f;
        int[] iArr8 = this.f;
        if (i3 != -1) {
            iArr8[i7] = iArr8[i3];
            iArr8[i3] = i7;
        } else {
            iArr8[i7] = this.h;
            this.h = i7;
        }
        gVar.i++;
        gVar.a(this.f645b);
        this.f644a++;
        if (!this.j) {
            this.i++;
        }
        int i11 = this.i;
        int[] iArr9 = this.e;
        if (i11 >= iArr9.length) {
            this.j = true;
            this.i = iArr9.length - 1;
        }
    }

    public final void b() {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f644a; i2++) {
            g gVar = this.f646c.f652c[this.e[i]];
            if (gVar != null) {
                gVar.b(this.f645b);
            }
            i = this.f[i];
        }
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.f644a = 0;
    }

    public final float c(g gVar) {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f644a; i2++) {
            if (this.e[i] == gVar.f658a) {
                return this.g[i];
            }
            i = this.f[i];
        }
        return 0.0f;
    }

    public g d(boolean[] zArr, g gVar) {
        g.a aVar;
        int i = this.h;
        g gVar2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f644a; i2++) {
            float[] fArr = this.g;
            if (fArr[i] < 0.0f) {
                g gVar3 = this.f646c.f652c[this.e[i]];
                if ((zArr == null || !zArr[gVar3.f658a]) && gVar3 != gVar && ((aVar = gVar3.f) == g.a.SLACK || aVar == g.a.ERROR)) {
                    float f2 = fArr[i];
                    if (f2 < f) {
                        f = f2;
                        gVar2 = gVar3;
                    }
                }
            }
            i = this.f[i];
        }
        return gVar2;
    }

    public final g e(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f644a; i3++) {
            if (i3 == i) {
                return this.f646c.f652c[this.e[i2]];
            }
            i2 = this.f[i2];
        }
        return null;
    }

    public final float f(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f644a; i3++) {
            if (i3 == i) {
                return this.g[i2];
            }
            i2 = this.f[i2];
        }
        return 0.0f;
    }

    public final boolean g(g gVar) {
        return gVar.i <= 1;
    }

    public final void h(g gVar, float f) {
        if (f == 0.0f) {
            i(gVar, true);
            return;
        }
        int i = this.h;
        if (i == -1) {
            this.h = 0;
            this.g[0] = f;
            this.e[0] = gVar.f658a;
            this.f[0] = -1;
            gVar.i++;
            gVar.a(this.f645b);
            this.f644a++;
            if (this.j) {
                return;
            }
            int i2 = this.i + 1;
            this.i = i2;
            int[] iArr = this.e;
            if (i2 >= iArr.length) {
                this.j = true;
                this.i = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f644a; i4++) {
            int[] iArr2 = this.e;
            int i5 = iArr2[i];
            int i6 = gVar.f658a;
            if (i5 == i6) {
                this.g[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f[i];
        }
        int i7 = this.i;
        int i8 = i7 + 1;
        if (this.j) {
            int[] iArr3 = this.e;
            if (iArr3[i7] != -1) {
                i7 = iArr3.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr4 = this.e;
        if (i7 >= iArr4.length && this.f644a < iArr4.length) {
            int i9 = 0;
            while (true) {
                int[] iArr5 = this.e;
                if (i9 >= iArr5.length) {
                    break;
                }
                if (iArr5[i9] == -1) {
                    i7 = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr6 = this.e;
        if (i7 >= iArr6.length) {
            i7 = iArr6.length;
            int i10 = this.d * 2;
            this.d = i10;
            this.j = false;
            this.i = i7 - 1;
            this.g = Arrays.copyOf(this.g, i10);
            this.e = Arrays.copyOf(this.e, this.d);
            this.f = Arrays.copyOf(this.f, this.d);
        }
        this.e[i7] = gVar.f658a;
        this.g[i7] = f;
        int[] iArr7 = this.f;
        if (i3 != -1) {
            iArr7[i7] = iArr7[i3];
            iArr7[i3] = i7;
        } else {
            iArr7[i7] = this.h;
            this.h = i7;
        }
        gVar.i++;
        gVar.a(this.f645b);
        int i11 = this.f644a + 1;
        this.f644a = i11;
        if (!this.j) {
            this.i++;
        }
        int[] iArr8 = this.e;
        if (i11 >= iArr8.length) {
            this.j = true;
        }
        if (this.i >= iArr8.length) {
            this.j = true;
            this.i = iArr8.length - 1;
        }
    }

    public final float i(g gVar, boolean z) {
        int i = this.h;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f644a) {
            if (this.e[i] == gVar.f658a) {
                if (i == this.h) {
                    this.h = this.f[i];
                } else {
                    int[] iArr = this.f;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    gVar.b(this.f645b);
                }
                gVar.i--;
                this.f644a--;
                this.e[i] = -1;
                if (this.j) {
                    this.i = i;
                }
                return this.g[i];
            }
            i2++;
            i3 = i;
            i = this.f[i];
        }
        return 0.0f;
    }

    public String toString() {
        int i = this.h;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f644a; i2++) {
            StringBuilder e = c.a.a.a.a.e(c.a.a.a.a.o(str, " -> "));
            e.append(this.g[i]);
            e.append(" : ");
            StringBuilder e2 = c.a.a.a.a.e(e.toString());
            e2.append(this.f646c.f652c[this.e[i]]);
            str = e2.toString();
            i = this.f[i];
        }
        return str;
    }
}

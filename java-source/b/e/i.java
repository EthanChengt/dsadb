package b.e;

/* loaded from: classes.dex */
public class i<E> implements Cloneable {
    public static final Object f = new Object();

    /* renamed from: b, reason: collision with root package name */
    public boolean f642b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f643c;
    public Object[] d;
    public int e;

    public i() {
        this(10);
    }

    public i(int i) {
        this.f642b = false;
        if (i == 0) {
            this.f643c = d.f622a;
            this.d = d.f624c;
        } else {
            int e = d.e(i);
            this.f643c = new int[e];
            this.d = new Object[e];
        }
    }

    public void a(int i, E e) {
        int i2 = this.e;
        if (i2 != 0 && i <= this.f643c[i2 - 1]) {
            g(i, e);
            return;
        }
        if (this.f642b && i2 >= this.f643c.length) {
            c();
        }
        int i3 = this.e;
        if (i3 >= this.f643c.length) {
            int e2 = d.e(i3 + 1);
            int[] iArr = new int[e2];
            Object[] objArr = new Object[e2];
            int[] iArr2 = this.f643c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f643c = iArr;
            this.d = objArr;
        }
        this.f643c[i3] = i;
        this.d[i3] = e;
        this.e = i3 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f643c = (int[]) this.f643c.clone();
            iVar.d = (Object[]) this.d.clone();
            return iVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final void c() {
        int i = this.e;
        int[] iArr = this.f643c;
        Object[] objArr = this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f642b = false;
        this.e = i2;
    }

    public E d(int i) {
        return e(i, null);
    }

    public E e(int i, E e) {
        int a2 = d.a(this.f643c, this.e, i);
        if (a2 >= 0) {
            Object[] objArr = this.d;
            if (objArr[a2] != f) {
                return (E) objArr[a2];
            }
        }
        return e;
    }

    public int f(int i) {
        if (this.f642b) {
            c();
        }
        return this.f643c[i];
    }

    public void g(int i, E e) {
        int a2 = d.a(this.f643c, this.e, i);
        if (a2 >= 0) {
            this.d[a2] = e;
            return;
        }
        int i2 = a2 ^ (-1);
        int i3 = this.e;
        if (i2 < i3) {
            Object[] objArr = this.d;
            if (objArr[i2] == f) {
                this.f643c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f642b && i3 >= this.f643c.length) {
            c();
            i2 = d.a(this.f643c, this.e, i) ^ (-1);
        }
        int i4 = this.e;
        if (i4 >= this.f643c.length) {
            int e2 = d.e(i4 + 1);
            int[] iArr = new int[e2];
            Object[] objArr2 = new Object[e2];
            int[] iArr2 = this.f643c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f643c = iArr;
            this.d = objArr2;
        }
        int i5 = this.e;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.f643c;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.d;
            System.arraycopy(objArr4, i2, objArr4, i6, this.e - i2);
        }
        this.f643c[i2] = i;
        this.d[i2] = e;
        this.e++;
    }

    public void h(int i) {
        int a2 = d.a(this.f643c, this.e, i);
        if (a2 >= 0) {
            Object[] objArr = this.d;
            Object obj = objArr[a2];
            Object obj2 = f;
            if (obj != obj2) {
                objArr[a2] = obj2;
                this.f642b = true;
            }
        }
    }

    public int i() {
        if (this.f642b) {
            c();
        }
        return this.e;
    }

    public E j(int i) {
        if (this.f642b) {
            c();
        }
        return (E) this.d[i];
    }

    public String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.e * 28);
        sb.append('{');
        for (int i = 0; i < this.e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(f(i));
            sb.append('=');
            E j = j(i);
            if (j != this) {
                sb.append(j);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}

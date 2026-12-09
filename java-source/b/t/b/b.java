package b.t.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0040b f1068a;

    /* renamed from: b, reason: collision with root package name */
    public final a f1069b = new a();

    /* renamed from: c, reason: collision with root package name */
    public final List<View> f1070c = new ArrayList();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public long f1071a = 0;

        /* renamed from: b, reason: collision with root package name */
        public a f1072b;

        public void a(int i) {
            if (i < 64) {
                this.f1071a &= (1 << i) ^ (-1);
                return;
            }
            a aVar = this.f1072b;
            if (aVar != null) {
                aVar.a(i - 64);
            }
        }

        public int b(int i) {
            long j;
            a aVar = this.f1072b;
            if (aVar == null) {
                if (i >= 64) {
                    j = this.f1071a;
                    return Long.bitCount(j);
                }
            } else if (i >= 64) {
                return Long.bitCount(this.f1071a) + aVar.b(i - 64);
            }
            j = this.f1071a & ((1 << i) - 1);
            return Long.bitCount(j);
        }

        public final void c() {
            if (this.f1072b == null) {
                this.f1072b = new a();
            }
        }

        public boolean d(int i) {
            if (i < 64) {
                return (this.f1071a & (1 << i)) != 0;
            }
            c();
            return this.f1072b.d(i - 64);
        }

        public void e(int i, boolean z) {
            if (i >= 64) {
                c();
                this.f1072b.e(i - 64, z);
                return;
            }
            long j = this.f1071a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f1071a = ((j & (j2 ^ (-1))) << 1) | (j & j2);
            if (z) {
                h(i);
            } else {
                a(i);
            }
            if (z2 || this.f1072b != null) {
                c();
                this.f1072b.e(0, z2);
            }
        }

        public boolean f(int i) {
            if (i >= 64) {
                c();
                return this.f1072b.f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f1071a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (j ^ (-1));
            this.f1071a = j3;
            long j4 = j - 1;
            this.f1071a = (j3 & j4) | Long.rotateRight((j4 ^ (-1)) & j3, 1);
            a aVar = this.f1072b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1072b.f(0);
            }
            return z;
        }

        public void g() {
            this.f1071a = 0L;
            a aVar = this.f1072b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public void h(int i) {
            if (i < 64) {
                this.f1071a |= 1 << i;
            } else {
                c();
                this.f1072b.h(i - 64);
            }
        }

        public String toString() {
            if (this.f1072b == null) {
                return Long.toBinaryString(this.f1071a);
            }
            return this.f1072b.toString() + "xx" + Long.toBinaryString(this.f1071a);
        }
    }

    /* renamed from: b.t.b.b$b, reason: collision with other inner class name */
    public interface InterfaceC0040b {
    }

    public b(InterfaceC0040b interfaceC0040b) {
        this.f1068a = interfaceC0040b;
    }

    public void a(View view, int i, boolean z) {
        int b2 = i < 0 ? ((RecyclerView.e) this.f1068a).b() : f(i);
        this.f1069b.e(b2, z);
        if (z) {
            i(view);
        }
        RecyclerView.e eVar = (RecyclerView.e) this.f1068a;
        RecyclerView.this.addView(view, b2);
        RecyclerView.this.dispatchChildAttached(view);
    }

    public void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int b2 = i < 0 ? ((RecyclerView.e) this.f1068a).b() : f(i);
        this.f1069b.e(b2, z);
        if (z) {
            i(view);
        }
        RecyclerView.e eVar = (RecyclerView.e) this.f1068a;
        Objects.requireNonNull(eVar);
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.o() && !childViewHolderInt.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(c.a.a.a.a.k(RecyclerView.this, sb));
            }
            childViewHolderInt.j &= -257;
        }
        RecyclerView.this.attachViewToParent(view, b2, layoutParams);
    }

    public void c(int i) {
        RecyclerView.d0 childViewHolderInt;
        int f = f(i);
        this.f1069b.f(f);
        RecyclerView.e eVar = (RecyclerView.e) this.f1068a;
        View childAt = RecyclerView.this.getChildAt(f);
        if (childAt != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) != null) {
            if (childViewHolderInt.o() && !childViewHolderInt.u()) {
                StringBuilder sb = new StringBuilder();
                sb.append("called detach on an already detached child ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(c.a.a.a.a.k(RecyclerView.this, sb));
            }
            childViewHolderInt.b(256);
        }
        RecyclerView.this.detachViewFromParent(f);
    }

    public View d(int i) {
        return ((RecyclerView.e) this.f1068a).a(f(i));
    }

    public int e() {
        return ((RecyclerView.e) this.f1068a).b() - this.f1070c.size();
    }

    public final int f(int i) {
        if (i < 0) {
            return -1;
        }
        int b2 = ((RecyclerView.e) this.f1068a).b();
        int i2 = i;
        while (i2 < b2) {
            int b3 = i - (i2 - this.f1069b.b(i2));
            if (b3 == 0) {
                while (this.f1069b.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += b3;
        }
        return -1;
    }

    public View g(int i) {
        return RecyclerView.this.getChildAt(i);
    }

    public int h() {
        return ((RecyclerView.e) this.f1068a).b();
    }

    public final void i(View view) {
        this.f1070c.add(view);
        RecyclerView.e eVar = (RecyclerView.e) this.f1068a;
        Objects.requireNonNull(eVar);
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            RecyclerView recyclerView = RecyclerView.this;
            int i = childViewHolderInt.q;
            if (i == -1) {
                View view2 = childViewHolderInt.f205a;
                WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
                i = view2.getImportantForAccessibility();
            }
            childViewHolderInt.p = i;
            recyclerView.setChildImportantForAccessibilityInternal(childViewHolderInt, 4);
        }
    }

    public int j(View view) {
        int indexOfChild = RecyclerView.this.indexOfChild(view);
        if (indexOfChild == -1 || this.f1069b.d(indexOfChild)) {
            return -1;
        }
        return indexOfChild - this.f1069b.b(indexOfChild);
    }

    public boolean k(View view) {
        return this.f1070c.contains(view);
    }

    public final boolean l(View view) {
        if (!this.f1070c.remove(view)) {
            return false;
        }
        RecyclerView.e eVar = (RecyclerView.e) this.f1068a;
        Objects.requireNonNull(eVar);
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null) {
            return true;
        }
        RecyclerView.this.setChildImportantForAccessibilityInternal(childViewHolderInt, childViewHolderInt.p);
        childViewHolderInt.p = 0;
        return true;
    }

    public String toString() {
        return this.f1069b.toString() + ", hidden list:" + this.f1070c.size();
    }
}

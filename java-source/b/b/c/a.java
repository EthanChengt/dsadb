package b.b.c;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import b.b.h.a;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: b.b.c.a$a, reason: collision with other inner class name */
    public static class C0010a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f288a;

        public C0010a(int i, int i2) {
            super(i, i2);
            this.f288a = 0;
            this.f288a = 8388627;
        }

        public C0010a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f288a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.b.b.f286b);
            this.f288a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0010a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f288a = 0;
        }

        public C0010a(C0010a c0010a) {
            super((ViewGroup.MarginLayoutParams) c0010a);
            this.f288a = 0;
            this.f288a = c0010a.f288a;
        }
    }

    public interface b {
        void a(boolean z);
    }

    @Deprecated
    public static abstract class c {
        public abstract void a();
    }

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c(boolean z);

    public abstract int d();

    public abstract Context e();

    public boolean f() {
        return false;
    }

    public abstract void g(Configuration configuration);

    public void h() {
    }

    public abstract boolean i(int i, KeyEvent keyEvent);

    public boolean j(KeyEvent keyEvent) {
        return false;
    }

    public boolean k() {
        return false;
    }

    public abstract void l(boolean z);

    public abstract void m(boolean z);

    public abstract void n(boolean z);

    public abstract void o(boolean z);

    public abstract void p(int i);

    public abstract void q(CharSequence charSequence);

    public abstract void r(CharSequence charSequence);

    public b.b.h.a s(a.InterfaceC0014a interfaceC0014a) {
        return null;
    }
}

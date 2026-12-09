package b.h.j;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f826a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f827b;

    /* renamed from: c, reason: collision with root package name */
    public final View f828c;
    public boolean d;
    public int[] e;

    public e(View view) {
        this.f828c = view;
    }

    public boolean a(float f, float f2, boolean z) {
        ViewParent f3;
        if (!this.d || (f3 = f(0)) == null) {
            return false;
        }
        return b.h.b.f.F(f3, this.f828c, f, f2, z);
    }

    public boolean b(float f, float f2) {
        ViewParent f3;
        if (!this.d || (f3 = f(0)) == null) {
            return false;
        }
        return b.h.b.f.G(f3, this.f828c, f, f2);
    }

    public boolean c(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent f;
        int i4;
        int i5;
        if (!this.d || (f = f(i3)) == null) {
            return false;
        }
        if (i != 0 || i2 != 0) {
            if (iArr2 != null) {
                this.f828c.getLocationInWindow(iArr2);
                i4 = iArr2[0];
                i5 = iArr2[1];
            } else {
                i4 = 0;
                i5 = 0;
            }
            if (iArr == null) {
                if (this.e == null) {
                    this.e = new int[2];
                }
                iArr = this.e;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            b.h.b.f.H(f, this.f828c, i, i2, iArr, i3);
            if (iArr2 != null) {
                this.f828c.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i4;
                iArr2[1] = iArr2[1] - i5;
            }
            if (iArr[0] != 0 || iArr[1] != 0) {
                return true;
            }
        } else if (iArr2 != null) {
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        return false;
    }

    public boolean d(int i, int i2, int i3, int i4, int[] iArr) {
        return e(i, i2, i3, i4, iArr, 0, null);
    }

    public final boolean e(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent f;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.d || (f = f(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f828c.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            if (this.e == null) {
                this.e = new int[2];
            }
            int[] iArr4 = this.e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        b.h.b.f.I(f, this.f828c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f828c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public final ViewParent f(int i) {
        if (i == 0) {
            return this.f826a;
        }
        if (i != 1) {
            return null;
        }
        return this.f827b;
    }

    public boolean g(int i) {
        return f(i) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(boolean z) {
        if (this.d) {
            View view = this.f828c;
            WeakHashMap<View, String> weakHashMap = m.f833a;
            if (Build.VERSION.SDK_INT >= 21) {
                view.stopNestedScroll();
            } else if (view instanceof d) {
                ((d) view).stopNestedScroll();
            }
        }
        this.d = z;
    }

    public boolean i(int i, int i2) {
        boolean z;
        int i3 = Build.VERSION.SDK_INT;
        if (f(i2) != null) {
            return true;
        }
        if (this.d) {
            View view = this.f828c;
            for (ViewParent parent = this.f828c.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.f828c;
                boolean z2 = parent instanceof f;
                if (z2) {
                    z = ((f) parent).o(view, view2, i, i2);
                } else {
                    if (i2 == 0) {
                        if (i3 >= 21) {
                            try {
                                z = parent.onStartNestedScroll(view, view2, i);
                            } catch (AbstractMethodError e) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                            }
                        } else if (parent instanceof h) {
                            z = ((h) parent).onStartNestedScroll(view, view2, i);
                        }
                    }
                    z = false;
                }
                if (z) {
                    if (i2 == 0) {
                        this.f826a = parent;
                    } else if (i2 == 1) {
                        this.f827b = parent;
                    }
                    View view3 = this.f828c;
                    if (z2) {
                        ((f) parent).h(view, view3, i, i2);
                    } else if (i2 == 0) {
                        if (i3 >= 21) {
                            try {
                                parent.onNestedScrollAccepted(view, view3, i);
                            } catch (AbstractMethodError e2) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                            }
                        } else if (parent instanceof h) {
                            ((h) parent).onNestedScrollAccepted(view, view3, i);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = parent;
                }
            }
        }
        return false;
    }

    public void j(int i) {
        ViewParent f = f(i);
        if (f != null) {
            View view = this.f828c;
            if (f instanceof f) {
                ((f) f).i(view, i);
            } else if (i == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        f.onStopNestedScroll(view);
                    } catch (AbstractMethodError e) {
                        Log.e("ViewParentCompat", "ViewParent " + f + " does not implement interface method onStopNestedScroll", e);
                    }
                } else if (f instanceof h) {
                    ((h) f).onStopNestedScroll(view);
                }
            }
            if (i == 0) {
                this.f826a = null;
            } else {
                if (i != 1) {
                    return;
                }
                this.f827b = null;
            }
        }
    }
}

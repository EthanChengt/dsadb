package b.m.b;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import b.m.b.a0;
import b.m.b.r.f;

/* loaded from: classes.dex */
public class c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler V;
    public Runnable W = new a();
    public DialogInterface.OnCancelListener X = new b();
    public DialogInterface.OnDismissListener Y = new DialogInterfaceOnDismissListenerC0034c();
    public int Z = 0;
    public int a0 = 0;
    public boolean b0 = true;
    public boolean c0 = true;
    public int d0 = -1;
    public boolean e0;
    public Dialog f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            c cVar = c.this;
            cVar.Y.onDismiss(cVar.f0);
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            c cVar = c.this;
            Dialog dialog = cVar.f0;
            if (dialog != null) {
                cVar.onCancel(dialog);
            }
        }
    }

    /* renamed from: b.m.b.c$c, reason: collision with other inner class name */
    public class DialogInterfaceOnDismissListenerC0034c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC0034c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            c cVar = c.this;
            Dialog dialog = cVar.f0;
            if (dialog != null) {
                cVar.onDismiss(dialog);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void F(Bundle bundle) {
        Bundle bundle2;
        this.E = true;
        if (this.c0) {
            View view = this.G;
            if (this.f0 != null) {
                if (view != null) {
                    if (view.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    this.f0.setContentView(view);
                }
                e h = h();
                if (h != null) {
                    this.f0.setOwnerActivity(h);
                }
                this.f0.setCancelable(this.b0);
                this.f0.setOnCancelListener(this.X);
                this.f0.setOnDismissListener(this.Y);
                if (bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
                    return;
                }
                this.f0.onRestoreInstanceState(bundle2);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        if (this.h0) {
            return;
        }
        this.h0 = true;
        this.i0 = false;
        Dialog dialog = this.f0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.V.getLooper()) {
                    onDismiss(this.f0);
                } else {
                    this.V.post(this.W);
                }
            }
        }
        this.g0 = true;
        if (this.d0 >= 0) {
            r r = r();
            int i = this.d0;
            if (i < 0) {
                throw new IllegalArgumentException(c.a.a.a.a.l("Bad id: ", i));
            }
            r.z(r.new f(null, i, 1), false);
            this.d0 = -1;
            return;
        }
        b.m.b.a aVar = new b.m.b.a(r());
        r rVar = this.s;
        if (rVar != null && rVar != aVar.q) {
            StringBuilder e = c.a.a.a.a.e("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
            e.append(toString());
            e.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(e.toString());
        }
        aVar.b(new a0.a(3, this));
        if (z) {
            aVar.i(true);
        } else {
            aVar.c();
        }
    }

    public Dialog H0(Bundle bundle) {
        return new Dialog(q0(), this.a0);
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Context context) {
        super.I(context);
        if (this.i0) {
            return;
        }
        this.h0 = false;
    }

    public final Dialog I0() {
        Dialog dialog = this.f0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // androidx.fragment.app.Fragment
    public void L(Bundle bundle) {
        super.L(bundle);
        this.V = new Handler();
        this.c0 = this.x == 0;
        if (bundle != null) {
            this.Z = bundle.getInt("android:style", 0);
            this.a0 = bundle.getInt("android:theme", 0);
            this.b0 = bundle.getBoolean("android:cancelable", true);
            this.c0 = bundle.getBoolean("android:showsDialog", this.c0);
            this.d0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void R() {
        this.E = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            this.g0 = true;
            dialog.setOnDismissListener(null);
            this.f0.dismiss();
            if (!this.h0) {
                onDismiss(this.f0);
            }
            this.f0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S() {
        this.E = true;
        if (this.i0 || this.h0) {
            return;
        }
        this.h0 = true;
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater T(Bundle bundle) {
        LayoutInflater p = p();
        if (!this.c0 || this.e0) {
            return p;
        }
        try {
            this.e0 = true;
            Dialog H0 = H0(bundle);
            this.f0 = H0;
            int i = this.Z;
            if (i != 1 && i != 2) {
                if (i != 3) {
                    this.e0 = false;
                    return p.cloneInContext(I0().getContext());
                }
                Window window = H0.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            }
            H0.requestWindowFeature(1);
            this.e0 = false;
            return p.cloneInContext(I0().getContext());
        } catch (Throwable th) {
            this.e0 = false;
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void g0(Bundle bundle) {
        Dialog dialog = this.f0;
        if (dialog != null) {
            bundle.putBundle("android:savedDialogState", dialog.onSaveInstanceState());
        }
        int i = this.Z;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.a0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.b0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.c0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.d0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void h0() {
        this.E = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            this.g0 = false;
            dialog.show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void i0() {
        this.E = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.g0) {
            return;
        }
        G0(true, true);
    }
}

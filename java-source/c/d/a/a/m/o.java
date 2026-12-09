package c.d.a.a.m;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import c.d.a.a.m.a;
import com.didjdk.adbhelper.R;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class o<S> extends b.m.b.c {
    public static final /* synthetic */ int z0 = 0;
    public final LinkedHashSet<q<? super S>> j0 = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> k0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnCancelListener> l0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> m0 = new LinkedHashSet<>();
    public int n0;
    public d<S> o0;
    public x<S> p0;
    public c.d.a.a.m.a q0;
    public g<S> r0;
    public int s0;
    public CharSequence t0;
    public boolean u0;
    public TextView v0;
    public CheckableImageButton w0;
    public c.d.a.a.x.g x0;
    public Button y0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<q<? super S>> it = o.this.j0.iterator();
            while (it.hasNext()) {
                it.next().a(o.this.o0.a());
            }
            o.this.G0(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<View.OnClickListener> it = o.this.k0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            o.this.G0(false, false);
        }
    }

    public class c implements w<S> {
        public c() {
        }

        @Override // c.d.a.a.m.w
        public void a(S s) {
            Button button;
            boolean z;
            o oVar = o.this;
            int i = o.z0;
            oVar.M0();
            if (o.this.o0.f()) {
                button = o.this.y0;
                z = true;
            } else {
                button = o.this.y0;
                z = false;
            }
            button.setEnabled(z);
        }
    }

    public static int J0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.er);
        int i = s.p().f;
        return ((i - 1) * resources.getDimensionPixelOffset(R.dimen.fa)) + (resources.getDimensionPixelSize(R.dimen.ex) * i) + (dimensionPixelOffset * 2);
    }

    public static boolean K0(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(c.d.a.a.a.v(context, R.attr.mc, g.class.getCanonicalName()), new int[]{android.R.attr.windowFullscreen});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    @Override // b.m.b.c
    public final Dialog H0(Bundle bundle) {
        Context q0 = q0();
        Context q02 = q0();
        int i = this.n0;
        if (i == 0) {
            i = this.o0.c(q02);
        }
        Dialog dialog = new Dialog(q0, i);
        Context context = dialog.getContext();
        this.u0 = K0(context);
        int v = c.d.a.a.a.v(context, R.attr.e8, o.class.getCanonicalName());
        c.d.a.a.x.g gVar = new c.d.a.a.x.g(c.d.a.a.x.j.b(context, null, R.attr.mc, R.style.qp, new c.d.a.a.x.a(0)).a());
        this.x0 = gVar;
        gVar.f2429b.f2433b = new c.d.a.a.o.a(context);
        gVar.y();
        this.x0.p(ColorStateList.valueOf(v));
        this.x0.o(b.h.j.m.i(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // b.m.b.c, androidx.fragment.app.Fragment
    public final void L(Bundle bundle) {
        super.L(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.n0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.o0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.q0 = (c.d.a.a.m.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.s0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.t0 = bundle.getCharSequence("TITLE_TEXT_KEY");
    }

    public final void L0() {
        x<S> xVar;
        d<S> dVar = this.o0;
        Context q0 = q0();
        int i = this.n0;
        if (i == 0) {
            i = this.o0.c(q0);
        }
        c.d.a.a.m.a aVar = this.q0;
        g<S> gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.d);
        gVar.v0(bundle);
        this.r0 = gVar;
        if (this.w0.isChecked()) {
            d<S> dVar2 = this.o0;
            c.d.a.a.m.a aVar2 = this.q0;
            xVar = new r<>();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            xVar.v0(bundle2);
        } else {
            xVar = this.r0;
        }
        this.p0 = xVar;
        M0();
        b.m.b.a aVar3 = new b.m.b.a(j());
        aVar3.f(R.id.jr, this.p0);
        if (aVar3.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar3.h = false;
        aVar3.q.C(aVar3, false);
        x<S> xVar2 = this.p0;
        xVar2.V.add(new c());
    }

    public final void M0() {
        String b2 = this.o0.b(k());
        this.v0.setContentDescription(String.format(y(R.string.dc), b2));
        this.v0.setText(b2);
    }

    public final void N0(CheckableImageButton checkableImageButton) {
        this.w0.setContentDescription(checkableImageButton.getContext().getString(this.w0.isChecked() ? R.string.e1 : R.string.e3));
    }

    @Override // androidx.fragment.app.Fragment
    public final View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.u0 ? R.layout.ci : R.layout.ch, viewGroup);
        Context context = inflate.getContext();
        if (this.u0) {
            inflate.findViewById(R.id.jr).setLayoutParams(new LinearLayout.LayoutParams(J0(context), -2));
        } else {
            View findViewById = inflate.findViewById(R.id.js);
            View findViewById2 = inflate.findViewById(R.id.jr);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(J0(context), -1));
            Resources resources = q0().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.fc) + resources.getDimensionPixelOffset(R.dimen.fe) + resources.getDimensionPixelSize(R.dimen.fd);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ey);
            int i = t.f;
            findViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.fb) * (i - 1)) + (resources.getDimensionPixelSize(R.dimen.et) * i) + resources.getDimensionPixelOffset(R.dimen.eq));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.k2);
        this.v0 = textView;
        WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
        textView.setAccessibilityLiveRegion(1);
        this.w0 = (CheckableImageButton) inflate.findViewById(R.id.k4);
        TextView textView2 = (TextView) inflate.findViewById(R.id.k8);
        CharSequence charSequence = this.t0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.s0);
        }
        this.w0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.w0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, b.b.d.a.a.b(context, R.drawable.bp));
        stateListDrawable.addState(new int[0], b.b.d.a.a.b(context, R.drawable.br));
        checkableImageButton.setImageDrawable(stateListDrawable);
        b.h.j.m.t(this.w0, null);
        N0(this.w0);
        this.w0.setOnClickListener(new p(this));
        this.y0 = (Button) inflate.findViewById(R.id.d5);
        if (this.o0.f()) {
            this.y0.setEnabled(true);
        } else {
            this.y0.setEnabled(false);
        }
        this.y0.setTag("CONFIRM_BUTTON_TAG");
        this.y0.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(R.id.c_);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return inflate;
    }

    @Override // b.m.b.c, androidx.fragment.app.Fragment
    public final void g0(Bundle bundle) {
        super.g0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.n0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.o0);
        a.b bVar = new a.b(this.q0);
        s sVar = this.r0.Z;
        if (sVar != null) {
            bVar.f2302c = Long.valueOf(sVar.h);
        }
        if (bVar.f2302c == null) {
            long j = s.p().h;
            long j2 = bVar.f2300a;
            if (j2 > j || j > bVar.f2301b) {
                j = j2;
            }
            bVar.f2302c = Long.valueOf(j);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new c.d.a.a.m.a(s.l(bVar.f2300a), s.l(bVar.f2301b), s.l(bVar.f2302c.longValue()), (a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY"), null));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.s0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.t0);
    }

    @Override // b.m.b.c, androidx.fragment.app.Fragment
    public void h0() {
        this.E = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            this.g0 = false;
            dialog.show();
        }
        Window window = I0().getWindow();
        if (this.u0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.x0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = t().getDimensionPixelOffset(R.dimen.ez);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.x0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new c.d.a.a.n.a(I0(), rect));
        }
        L0();
    }

    @Override // b.m.b.c, androidx.fragment.app.Fragment
    public void i0() {
        this.p0.V.clear();
        this.E = true;
        Dialog dialog = this.f0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // b.m.b.c, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.l0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // b.m.b.c, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.m0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.G;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}

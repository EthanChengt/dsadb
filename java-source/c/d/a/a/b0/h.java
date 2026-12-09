package c.d.a.a.b0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.recyclerview.widget.RecyclerView;
import c.d.a.a.x.g;
import c.d.a.a.x.j;
import com.didjdk.adbhelper.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class h extends n {
    public static final boolean o;
    public final TextWatcher d;
    public final TextInputLayout.e e;
    public final TextInputLayout.f f;
    public boolean g;
    public boolean h;
    public long i;
    public StateListDrawable j;
    public c.d.a.a.x.g k;
    public AccessibilityManager l;
    public ValueAnimator m;
    public ValueAnimator n;

    public class a implements TextWatcher {

        /* renamed from: c.d.a.a.b0.h$a$a, reason: collision with other inner class name */
        public class RunnableC0077a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f2212b;

            public RunnableC0077a(AutoCompleteTextView autoCompleteTextView) {
                this.f2212b = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isPopupShowing = this.f2212b.isPopupShowing();
                h.e(h.this, isPopupShowing);
                h.this.g = isPopupShowing;
            }
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            h hVar = h.this;
            AutoCompleteTextView d = h.d(hVar, hVar.f2222a.getEditText());
            d.post(new RunnableC0077a(d));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b extends TextInputLayout.e {
        public b(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, b.h.j.a
        public void d(View view, b.h.j.w.b bVar) {
            boolean z;
            super.d(view, bVar);
            bVar.f853a.setClassName(Spinner.class.getName());
            if (Build.VERSION.SDK_INT >= 26) {
                z = bVar.f853a.isShowingHintText();
            } else {
                Bundle f = bVar.f();
                z = f != null && (f.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
            if (z) {
                bVar.n(null);
            }
        }

        @Override // b.h.j.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            this.f819a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            h hVar = h.this;
            AutoCompleteTextView d = h.d(hVar, hVar.f2222a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && h.this.l.isTouchExplorationEnabled()) {
                h.f(h.this, d);
            }
        }
    }

    public class c implements TextInputLayout.f {
        public c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            LayerDrawable layerDrawable;
            Drawable drawable;
            AutoCompleteTextView d = h.d(h.this, textInputLayout.getEditText());
            h hVar = h.this;
            Objects.requireNonNull(hVar);
            boolean z = h.o;
            if (z) {
                int boxBackgroundMode = hVar.f2222a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    drawable = hVar.k;
                } else if (boxBackgroundMode == 1) {
                    drawable = hVar.j;
                }
                d.setDropDownBackgroundDrawable(drawable);
            }
            h hVar2 = h.this;
            Objects.requireNonNull(hVar2);
            if (d.getKeyListener() == null) {
                int boxBackgroundMode2 = hVar2.f2222a.getBoxBackgroundMode();
                c.d.a.a.x.g boxBackground = hVar2.f2222a.getBoxBackground();
                int g = c.d.a.a.a.g(d, R.attr.dt);
                int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
                if (boxBackgroundMode2 == 2) {
                    int g2 = c.d.a.a.a.g(d, R.attr.e8);
                    c.d.a.a.x.g gVar = new c.d.a.a.x.g(boxBackground.f2429b.f2432a);
                    int p = c.d.a.a.a.p(g, g2, 0.1f);
                    gVar.p(new ColorStateList(iArr, new int[]{p, 0}));
                    if (z) {
                        gVar.setTint(g2);
                        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{p, g2});
                        c.d.a.a.x.g gVar2 = new c.d.a.a.x.g(boxBackground.f2429b.f2432a);
                        gVar2.setTint(-1);
                        layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar, gVar2), boxBackground});
                    } else {
                        layerDrawable = new LayerDrawable(new Drawable[]{gVar, boxBackground});
                    }
                    WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
                    d.setBackground(layerDrawable);
                } else if (boxBackgroundMode2 == 1) {
                    int boxBackgroundColor = hVar2.f2222a.getBoxBackgroundColor();
                    int[] iArr2 = {c.d.a.a.a.p(g, boxBackgroundColor, 0.1f), boxBackgroundColor};
                    if (z) {
                        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, iArr2), boxBackground, boxBackground);
                        WeakHashMap<View, String> weakHashMap2 = b.h.j.m.f833a;
                        d.setBackground(rippleDrawable);
                    } else {
                        c.d.a.a.x.g gVar3 = new c.d.a.a.x.g(boxBackground.f2429b.f2432a);
                        gVar3.p(new ColorStateList(iArr, iArr2));
                        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{boxBackground, gVar3});
                        WeakHashMap<View, String> weakHashMap3 = b.h.j.m.f833a;
                        int paddingStart = d.getPaddingStart();
                        int paddingTop = d.getPaddingTop();
                        int paddingEnd = d.getPaddingEnd();
                        int paddingBottom = d.getPaddingBottom();
                        d.setBackground(layerDrawable2);
                        d.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
                    }
                }
            }
            h hVar3 = h.this;
            Objects.requireNonNull(hVar3);
            d.setOnTouchListener(new i(hVar3, d));
            d.setOnFocusChangeListener(new j(hVar3));
            if (z) {
                d.setOnDismissListener(new k(hVar3));
            }
            d.setThreshold(0);
            d.removeTextChangedListener(h.this.d);
            d.addTextChangedListener(h.this.d);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            textInputLayout.setTextInputAccessibilityDelegate(h.this.e);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.f(h.this, (AutoCompleteTextView) h.this.f2222a.getEditText());
        }
    }

    static {
        o = Build.VERSION.SDK_INT >= 21;
    }

    public h(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.d = new a();
        this.e = new b(this.f2222a);
        this.f = new c();
        this.g = false;
        this.h = false;
        this.i = RecyclerView.FOREVER_NS;
    }

    public static AutoCompleteTextView d(h hVar, EditText editText) {
        Objects.requireNonNull(hVar);
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static void e(h hVar, boolean z) {
        if (hVar.h != z) {
            hVar.h = z;
            hVar.n.cancel();
            hVar.m.start();
        }
    }

    public static void f(h hVar, AutoCompleteTextView autoCompleteTextView) {
        Objects.requireNonNull(hVar);
        if (autoCompleteTextView == null) {
            return;
        }
        if (hVar.h()) {
            hVar.g = false;
        }
        if (hVar.g) {
            hVar.g = false;
            return;
        }
        if (o) {
            boolean z = hVar.h;
            boolean z2 = !z;
            if (z != z2) {
                hVar.h = z2;
                hVar.n.cancel();
                hVar.m.start();
            }
        } else {
            hVar.h = !hVar.h;
            hVar.f2224c.toggle();
        }
        if (!hVar.h) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    @Override // c.d.a.a.b0.n
    public void a() {
        float dimensionPixelOffset = this.f2223b.getResources().getDimensionPixelOffset(R.dimen.h5);
        float dimensionPixelOffset2 = this.f2223b.getResources().getDimensionPixelOffset(R.dimen.g0);
        int dimensionPixelOffset3 = this.f2223b.getResources().getDimensionPixelOffset(R.dimen.g2);
        c.d.a.a.x.g g = g(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        c.d.a.a.x.g g2 = g(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.k = g;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.j = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, g);
        this.j.addState(new int[0], g2);
        this.f2222a.setEndIconDrawable(b.b.d.a.a.b(this.f2223b, o ? R.drawable.c8 : R.drawable.c9));
        TextInputLayout textInputLayout = this.f2222a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.c7));
        this.f2222a.setEndIconOnClickListener(new d());
        this.f2222a.a(this.f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = c.d.a.a.c.a.f2234a;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(67);
        ofFloat.addUpdateListener(new m(this));
        this.n = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(50);
        ofFloat2.addUpdateListener(new m(this));
        this.m = ofFloat2;
        ofFloat2.addListener(new l(this));
        CheckableImageButton checkableImageButton = this.f2224c;
        WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
        checkableImageButton.setImportantForAccessibility(2);
        this.l = (AccessibilityManager) this.f2223b.getSystemService("accessibility");
    }

    @Override // c.d.a.a.b0.n
    public boolean b(int i) {
        return i != 0;
    }

    @Override // c.d.a.a.b0.n
    public boolean c() {
        return true;
    }

    public final c.d.a.a.x.g g(float f, float f2, float f3, int i) {
        j.b bVar = new j.b();
        bVar.e = new c.d.a.a.x.a(f);
        bVar.f = new c.d.a.a.x.a(f);
        bVar.h = new c.d.a.a.x.a(f2);
        bVar.g = new c.d.a.a.x.a(f2);
        c.d.a.a.x.j a2 = bVar.a();
        Context context = this.f2223b;
        Paint paint = c.d.a.a.x.g.w;
        int v = c.d.a.a.a.v(context, R.attr.e8, c.d.a.a.x.g.class.getSimpleName());
        c.d.a.a.x.g gVar = new c.d.a.a.x.g();
        gVar.f2429b.f2433b = new c.d.a.a.o.a(context);
        gVar.y();
        gVar.p(ColorStateList.valueOf(v));
        g.b bVar2 = gVar.f2429b;
        if (bVar2.o != f3) {
            bVar2.o = f3;
            gVar.y();
        }
        gVar.f2429b.f2432a = a2;
        gVar.invalidateSelf();
        g.b bVar3 = gVar.f2429b;
        if (bVar3.i == null) {
            bVar3.i = new Rect();
        }
        gVar.f2429b.i.set(0, i, 0, i);
        gVar.u = gVar.f2429b.i;
        gVar.invalidateSelf();
        return gVar;
    }

    public final boolean h() {
        long currentTimeMillis = System.currentTimeMillis() - this.i;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }
}

package c.d.a.a.b0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.didjdk.adbhelper.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2225a;

    /* renamed from: b, reason: collision with root package name */
    public final TextInputLayout f2226b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f2227c;
    public int d;
    public FrameLayout e;
    public int f;
    public Animator g;
    public final float h;
    public int i;
    public int j;
    public CharSequence k;
    public boolean l;
    public TextView m;
    public int n;
    public ColorStateList o;
    public CharSequence p;
    public boolean q;
    public TextView r;
    public int s;
    public ColorStateList t;
    public Typeface u;

    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2228a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f2229b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2230c;
        public final /* synthetic */ TextView d;

        public a(int i, TextView textView, int i2, TextView textView2) {
            this.f2228a = i;
            this.f2229b = textView;
            this.f2230c = i2;
            this.d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TextView textView;
            o oVar = o.this;
            oVar.i = this.f2228a;
            oVar.g = null;
            TextView textView2 = this.f2229b;
            if (textView2 != null) {
                textView2.setVisibility(4);
                if (this.f2230c == 1 && (textView = o.this.m) != null) {
                    textView.setText((CharSequence) null);
                }
                TextView textView3 = this.d;
                if (textView3 != null) {
                    textView3.setTranslationY(0.0f);
                    this.d.setAlpha(1.0f);
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public o(TextInputLayout textInputLayout) {
        this.f2225a = textInputLayout.getContext();
        this.f2226b = textInputLayout;
        this.h = r0.getResources().getDimensionPixelSize(R.dimen.d1);
    }

    public void a(TextView textView, int i) {
        if (this.f2227c == null && this.e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f2225a);
            this.f2227c = linearLayout;
            linearLayout.setOrientation(0);
            this.f2226b.addView(this.f2227c, -1, -2);
            FrameLayout frameLayout = new FrameLayout(this.f2225a);
            this.e = frameLayout;
            this.f2227c.addView(frameLayout, -1, new FrameLayout.LayoutParams(-2, -2));
            this.f2227c.addView(new Space(this.f2225a), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.f2226b.getEditText() != null) {
                b();
            }
        }
        if (i == 0 || i == 1) {
            this.e.setVisibility(0);
            this.e.addView(textView);
            this.f++;
        } else {
            this.f2227c.addView(textView, i);
        }
        this.f2227c.setVisibility(0);
        this.d++;
    }

    public void b() {
        if ((this.f2227c == null || this.f2226b.getEditText() == null) ? false : true) {
            LinearLayout linearLayout = this.f2227c;
            EditText editText = this.f2226b.getEditText();
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            linearLayout.setPaddingRelative(editText.getPaddingStart(), 0, this.f2226b.getEditText().getPaddingEnd(), 0);
        }
    }

    public void c() {
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i3 == i ? 1.0f : 0.0f);
            ofFloat.setDuration(167L);
            ofFloat.setInterpolator(c.d.a.a.c.a.f2234a);
            list.add(ofFloat);
            if (i3 == i) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.h, 0.0f);
                ofFloat2.setDuration(217L);
                ofFloat2.setInterpolator(c.d.a.a.c.a.d);
                list.add(ofFloat2);
            }
        }
    }

    public boolean e() {
        return (this.j != 1 || this.m == null || TextUtils.isEmpty(this.k)) ? false : true;
    }

    public final TextView f(int i) {
        if (i == 1) {
            return this.m;
        }
        if (i != 2) {
            return null;
        }
        return this.r;
    }

    public int g() {
        TextView textView = this.m;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public void h() {
        this.k = null;
        c();
        if (this.i == 1) {
            this.j = (!this.q || TextUtils.isEmpty(this.p)) ? 0 : 2;
        }
        k(this.i, this.j, j(this.m, null));
    }

    public void i(TextView textView, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f2227c;
        if (linearLayout == null) {
            return;
        }
        if (!(i == 0 || i == 1) || (frameLayout = this.e) == null) {
            linearLayout.removeView(textView);
        } else {
            int i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
                frameLayout.setVisibility(8);
            }
            this.e.removeView(textView);
        }
        int i3 = this.d - 1;
        this.d = i3;
        LinearLayout linearLayout2 = this.f2227c;
        if (i3 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean j(TextView textView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f2226b;
        WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
        return textInputLayout.isLaidOut() && this.f2226b.isEnabled() && !(this.j == this.i && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void k(int i, int i2, boolean z) {
        TextView f;
        TextView f2;
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.g = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.q, this.r, 2, i, i2);
            d(arrayList, this.l, this.m, 1, i, i2);
            c.d.a.a.a.s(animatorSet, arrayList);
            animatorSet.addListener(new a(i2, f(i), i, f(i2)));
            animatorSet.start();
        } else if (i != i2) {
            if (i2 != 0 && (f2 = f(i2)) != null) {
                f2.setVisibility(0);
                f2.setAlpha(1.0f);
            }
            if (i != 0 && (f = f(i)) != null) {
                f.setVisibility(4);
                if (i == 1) {
                    f.setText((CharSequence) null);
                }
            }
            this.i = i2;
        }
        this.f2226b.s();
        this.f2226b.v(z, false);
        this.f2226b.w();
    }
}

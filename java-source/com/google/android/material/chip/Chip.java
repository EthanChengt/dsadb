package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b.b.i.g;
import b.h.b.f;
import b.h.h.c;
import b.h.h.d;
import b.h.h.e;
import b.h.j.m;
import b.h.j.w.b;
import c.d.a.a.k.b;
import c.d.a.a.u.d;
import c.d.a.a.x.g;
import c.d.a.a.x.j;
import c.d.a.a.x.n;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class Chip extends g implements b.a, n {
    public static final Rect u = new Rect();
    public static final int[] v = {R.attr.state_selected};
    public static final int[] w = {R.attr.state_checkable};
    public c.d.a.a.k.b e;
    public InsetDrawable f;
    public RippleDrawable g;
    public View.OnClickListener h;
    public CompoundButton.OnCheckedChangeListener i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public final b q;
    public final Rect r;
    public final RectF s;
    public final d t;

    public class a extends d {
        public a() {
        }

        @Override // c.d.a.a.u.d
        public void a(int i) {
        }

        @Override // c.d.a.a.u.d
        public void b(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            c.d.a.a.k.b bVar = chip.e;
            chip.setText(bVar.C0 ? bVar.E : chip.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends b.j.b.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // b.j.b.a
        public int n(float f, float f2) {
            Chip chip = Chip.this;
            Rect rect = Chip.u;
            return (chip.e() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        @Override // b.j.b.a
        public void o(List<Integer> list) {
            boolean z = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.u;
            if (chip.e()) {
                c.d.a.a.k.b bVar = Chip.this.e;
                if (bVar != null && bVar.K) {
                    z = true;
                }
                if (z) {
                    list.add(1);
                }
            }
        }

        @Override // b.j.b.a
        public boolean r(int i, int i2, Bundle bundle) {
            boolean z = false;
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    chip.q.w(1, 1);
                }
            }
            return z;
        }

        @Override // b.j.b.a
        public void s(b.h.j.w.b bVar) {
            bVar.f853a.setCheckable(Chip.this.f());
            bVar.f853a.setClickable(Chip.this.isClickable());
            if (Chip.this.f() || Chip.this.isClickable()) {
                bVar.f853a.setClassName(Chip.this.f() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                bVar.f853a.setClassName("android.view.View");
            }
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                bVar.f853a.setText(text);
            } else {
                bVar.f853a.setContentDescription(text);
            }
        }

        @Override // b.j.b.a
        public void t(int i, b.h.j.w.b bVar) {
            if (i != 1) {
                bVar.f853a.setContentDescription("");
                bVar.f853a.setBoundsInParent(Chip.u);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                closeIconContentDescription = context.getString(com.didjdk.adbhelper.R.string.d9, objArr).trim();
            }
            bVar.f853a.setContentDescription(closeIconContentDescription);
            bVar.f853a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            b.a aVar = b.a.g;
            if (Build.VERSION.SDK_INT >= 21) {
                bVar.f853a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f856a);
            }
            bVar.f853a.setEnabled(Chip.this.isEnabled());
        }

        @Override // b.j.b.a
        public void u(int i, boolean z) {
            if (i == 1) {
                Chip chip = Chip.this;
                chip.m = z;
                chip.refreshDrawableState();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Chip(android.content.Context r17, android.util.AttributeSet r18) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.s.setEmpty();
        if (e()) {
            c.d.a.a.k.b bVar = this.e;
            bVar.D(bVar.getBounds(), this.s);
        }
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.r.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.r;
    }

    private c.d.a.a.u.b getTextAppearance() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.j0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.l != z) {
            this.l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.k != z) {
            this.k = z;
            refreshDrawableState();
        }
    }

    @Override // c.d.a.a.k.b.a
    public void a() {
        d(this.p);
        i();
        k();
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public boolean d(int i) {
        this.p = i;
        if (!this.n) {
            g();
            return false;
        }
        int max = Math.max(0, i - ((int) this.e.z));
        int max2 = Math.max(0, i - this.e.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            g();
            return false;
        }
        int i2 = max2 > 0 ? max2 / 2 : 0;
        int i3 = max > 0 ? max / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                return true;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.f = new InsetDrawable((Drawable) this.e, i2, i3, i2, i3);
        return true;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Field declaredField;
        boolean z;
        if (motionEvent.getAction() == 10) {
            try {
                declaredField = b.j.b.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            }
            if (((Integer) declaredField.get(this.q)).intValue() != Integer.MIN_VALUE) {
                Method declaredMethod = b.j.b.a.class.getDeclaredMethod("x", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.q, Integer.valueOf(RecyclerView.UNDEFINED_DURATION));
                z = true;
                return !z ? true : true;
            }
        }
        z = false;
        return !z ? true : true;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.q;
        Objects.requireNonNull(bVar);
        boolean z = false;
        int i = 0;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i2 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i2 = 33;
                                } else if (keyCode == 21) {
                                    i2 = 17;
                                } else if (keyCode != 22) {
                                    i2 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z2 = false;
                                while (i < repeatCount && bVar.p(i2, null)) {
                                    i++;
                                    z2 = true;
                                }
                                z = z2;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i3 = bVar.l;
                    if (i3 != Integer.MIN_VALUE) {
                        bVar.r(i3, 16, null);
                    }
                    z = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z = bVar.p(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z = bVar.p(1, null);
            }
        }
        if (!z || this.q.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // b.b.i.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c.d.a.a.k.b bVar = this.e;
        boolean z = false;
        int i = 0;
        z = false;
        if (bVar != null && c.d.a.a.k.b.I(bVar.L)) {
            c.d.a.a.k.b bVar2 = this.e;
            ?? isEnabled = isEnabled();
            int i2 = isEnabled;
            if (this.m) {
                i2 = isEnabled + 1;
            }
            int i3 = i2;
            if (this.l) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.k) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.m) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.l) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.k) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            z = bVar2.d0(iArr);
        }
        if (z) {
            invalidate();
        }
    }

    public final boolean e() {
        c.d.a.a.k.b bVar = this.e;
        return (bVar == null || bVar.G() == null) ? false : true;
    }

    public boolean f() {
        c.d.a.a.k.b bVar = this.e;
        return bVar != null && bVar.Q;
    }

    public final void g() {
        if (this.f != null) {
            this.f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            i();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.S;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.y;
        }
        return null;
    }

    public float getChipCornerRadius() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.F();
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.e;
    }

    public float getChipEndPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.c0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || (drawable = bVar.G) == null) {
            return null;
        }
        return f.d0(drawable);
    }

    public float getChipIconSize() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.I;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.H;
        }
        return null;
    }

    public float getChipMinHeight() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.z;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.V;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.B;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.C;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.G();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.P;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.b0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.O;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.a0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.N;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.B0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        b bVar = this.q;
        if (bVar.l == 1 || bVar.k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public c.d.a.a.c.g getHideMotionSpec() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.U;
        }
        return null;
    }

    public float getIconEndPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.X;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.W;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.D;
        }
        return null;
    }

    public j getShapeAppearanceModel() {
        return this.e.f2429b.f2432a;
    }

    public c.d.a.a.c.g getShowMotionSpec() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.T;
        }
        return null;
    }

    public float getTextEndPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.Z;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            return bVar.Y;
        }
        return 0.0f;
    }

    public final void h() {
        b bVar;
        if (Build.VERSION.SDK_INT >= 24) {
            return;
        }
        if (e()) {
            c.d.a.a.k.b bVar2 = this.e;
            if (bVar2 != null && bVar2.K) {
                bVar = this.q;
                m.t(this, bVar);
            }
        }
        bVar = null;
        m.t(this, bVar);
    }

    public final void i() {
        if (c.d.a.a.v.b.f2420a) {
            j();
            return;
        }
        this.e.n0(true);
        Drawable backgroundDrawable = getBackgroundDrawable();
        WeakHashMap<View, String> weakHashMap = m.f833a;
        setBackground(backgroundDrawable);
        if (getBackgroundDrawable() == this.f && this.e.getCallback() == null) {
            this.e.setCallback(this.f);
        }
    }

    public final void j() {
        this.g = new RippleDrawable(c.d.a.a.v.b.b(this.e.D), getBackgroundDrawable(), null);
        this.e.n0(false);
        RippleDrawable rippleDrawable = this.g;
        WeakHashMap<View, String> weakHashMap = m.f833a;
        setBackground(rippleDrawable);
    }

    public final void k() {
        c.d.a.a.k.b bVar;
        if (TextUtils.isEmpty(getText()) || (bVar = this.e) == null) {
            return;
        }
        int E = (int) (bVar.E() + bVar.c0 + bVar.Z);
        c.d.a.a.k.b bVar2 = this.e;
        int B = (int) (bVar2.B() + bVar2.V + bVar2.Y);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, String> weakHashMap = m.f833a;
        setPaddingRelative(B, paddingTop, E, paddingBottom);
    }

    public final void l() {
        TextPaint paint = getPaint();
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        c.d.a.a.u.b textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.c(getContext(), paint, this.t);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c.d.a.a.a.x(this, this.e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, v);
        }
        if (f()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, w);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        b bVar = this.q;
        int i2 = bVar.l;
        if (i2 != Integer.MIN_VALUE) {
            bVar.k(i2);
        }
        if (z) {
            bVar.p(i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean contains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                contains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(contains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((f() || isClickable()) ? f() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.o != i) {
            this.o = i;
            k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L25;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L45
            if (r0 == r3) goto L2b
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L40
            goto L4c
        L21:
            boolean r0 = r5.k
            if (r0 == 0) goto L4c
            if (r1 != 0) goto L4a
            r5.setCloseIconPressed(r2)
            goto L4a
        L2b:
            boolean r0 = r5.k
            if (r0 == 0) goto L40
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.h
            if (r0 == 0) goto L39
            r0.onClick(r5)
        L39:
            com.google.android.material.chip.Chip$b r0 = r5.q
            r0.w(r3, r3)
            r0 = 1
            goto L41
        L40:
            r0 = 0
        L41:
            r5.setCloseIconPressed(r2)
            goto L4d
        L45:
            if (r1 == 0) goto L4c
            r5.setCloseIconPressed(r3)
        L4a:
            r0 = 1
            goto L4d
        L4c:
            r0 = 0
        L4d:
            if (r0 != 0) goto L55
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L56
        L55:
            r2 = 1
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // b.b.i.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // b.b.i.g, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.L(z);
        }
    }

    public void setCheckableResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.L(bVar.d0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null) {
            this.j = z;
            return;
        }
        if (bVar.Q) {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked == z || (onCheckedChangeListener = this.i) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.M(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.M(b.b.d.a.a.b(bVar.d0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.N(bVar.d0.getResources().getBoolean(i));
        }
    }

    public void setCheckedIconVisible(boolean z) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.N(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || bVar.y == colorStateList) {
            return;
        }
        bVar.y = colorStateList;
        bVar.onStateChange(bVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.O(b.b.d.a.a.a(bVar.d0, i));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.P(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.P(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(c.d.a.a.k.b bVar) {
        c.d.a.a.k.b bVar2 = this.e;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.A0 = new WeakReference<>(null);
            }
            this.e = bVar;
            bVar.C0 = false;
            Objects.requireNonNull(bVar);
            bVar.A0 = new WeakReference<>(this);
            d(this.p);
            i();
        }
    }

    public void setChipEndPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || bVar.c0 == f) {
            return;
        }
        bVar.c0 = f;
        bVar.invalidateSelf();
        bVar.J();
    }

    public void setChipEndPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.Q(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setChipIcon(Drawable drawable) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.R(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.R(b.b.d.a.a.b(bVar.d0, i));
        }
    }

    public void setChipIconSize(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.S(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.S(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.T(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.T(b.b.d.a.a.a(bVar.d0, i));
        }
    }

    public void setChipIconVisible(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.U(bVar.d0.getResources().getBoolean(i));
        }
    }

    public void setChipIconVisible(boolean z) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.U(z);
        }
    }

    public void setChipMinHeight(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || bVar.z == f) {
            return;
        }
        bVar.z = f;
        bVar.invalidateSelf();
        bVar.J();
    }

    public void setChipMinHeightResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.V(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setChipStartPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || bVar.V == f) {
            return;
        }
        bVar.V = f;
        bVar.invalidateSelf();
        bVar.J();
    }

    public void setChipStartPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.W(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.X(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.X(b.b.d.a.a.a(bVar.d0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.Y(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.Y(bVar.d0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.Z(drawable);
        }
        h();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder;
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || bVar.P == charSequence) {
            return;
        }
        c cVar = b.h.h.a.d;
        Locale locale = Locale.getDefault();
        Locale locale2 = e.f812a;
        boolean z = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
        c cVar2 = b.h.h.a.d;
        b.h.h.a aVar = cVar2 == cVar2 ? z ? b.h.h.a.h : b.h.h.a.g : new b.h.h.a(z, 2, cVar2);
        c cVar3 = aVar.f799c;
        if (charSequence == null) {
            spannableStringBuilder = null;
        } else {
            boolean b2 = ((d.c) cVar3).b(charSequence, 0, charSequence.length());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String str = "";
            if ((2 & aVar.f798b) != 0) {
                boolean b3 = ((d.c) (b2 ? b.h.h.d.f807b : b.h.h.d.f806a)).b(charSequence, 0, charSequence.length());
                spannableStringBuilder2.append((CharSequence) ((aVar.f797a || !(b3 || b.h.h.a.a(charSequence) == 1)) ? (!aVar.f797a || (b3 && b.h.h.a.a(charSequence) != -1)) ? "" : b.h.h.a.f : b.h.h.a.e));
            }
            if (b2 != aVar.f797a) {
                spannableStringBuilder2.append(b2 ? (char) 8235 : (char) 8234);
                spannableStringBuilder2.append(charSequence);
                spannableStringBuilder2.append((char) 8236);
            } else {
                spannableStringBuilder2.append(charSequence);
            }
            boolean b4 = ((d.c) (b2 ? b.h.h.d.f807b : b.h.h.d.f806a)).b(charSequence, 0, charSequence.length());
            if (!aVar.f797a && (b4 || b.h.h.a.b(charSequence) == 1)) {
                str = b.h.h.a.e;
            } else if (aVar.f797a && (!b4 || b.h.h.a.b(charSequence) == -1)) {
                str = b.h.h.a.f;
            }
            spannableStringBuilder2.append((CharSequence) str);
            spannableStringBuilder = spannableStringBuilder2;
        }
        bVar.P = spannableStringBuilder;
        bVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.a0(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.a0(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.Z(b.b.d.a.a.b(bVar.d0, i));
        }
        h();
    }

    public void setCloseIconSize(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.b0(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.b0(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.c0(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.c0(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.e0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.e0(b.b.d.a.a.a(bVar.d0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.f0(z);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            g.b bVar2 = bVar.f2429b;
            if (bVar2.o != f) {
                bVar2.o = f;
                bVar.y();
            }
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.B0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.n = z;
        d(this.p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(c.d.a.a.c.g gVar) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.U = gVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.U = c.d.a.a.c.g.b(bVar.d0, i);
        }
    }

    public void setIconEndPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.g0(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.g0(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.h0(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.h0(bVar.d0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.e == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.D0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.i0(colorStateList);
        }
        if (this.e.y0) {
            return;
        }
        j();
    }

    public void setRippleColorResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.i0(b.b.d.a.a.a(bVar.d0, i));
            if (this.e.y0) {
                return;
            }
            j();
        }
    }

    @Override // c.d.a.a.x.n
    public void setShapeAppearanceModel(j jVar) {
        c.d.a.a.k.b bVar = this.e;
        bVar.f2429b.f2432a = jVar;
        bVar.invalidateSelf();
    }

    public void setShowMotionSpec(c.d.a.a.c.g gVar) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.T = gVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.T = c.d.a.a.c.g.b(bVar.d0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(bVar.C0 ? null : charSequence, bufferType);
        c.d.a.a.k.b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.j0(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.j0.b(new c.d.a.a.u.b(bVar.d0, i), bVar.d0);
        }
        l();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || bVar.Z == f) {
            return;
        }
        bVar.Z = f;
        bVar.invalidateSelf();
        bVar.J();
    }

    public void setTextEndPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.l0(bVar.d0.getResources().getDimension(i));
        }
    }

    public void setTextStartPadding(float f) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar == null || bVar.Y == f) {
            return;
        }
        bVar.Y = f;
        bVar.invalidateSelf();
        bVar.J();
    }

    public void setTextStartPaddingResource(int i) {
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.m0(bVar.d0.getResources().getDimension(i));
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        c.d.a.a.k.b bVar = this.e;
        if (bVar != null) {
            bVar.j0.b(new c.d.a.a.u.b(bVar.d0, i), bVar.d0);
        }
        l();
    }

    public void setTextAppearance(c.d.a.a.u.b bVar) {
        c.d.a.a.k.b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.j0.b(bVar, bVar2.d0);
        }
        l();
    }
}

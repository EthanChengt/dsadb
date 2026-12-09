package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import b.b.h.f;
import b.b.h.i.i;
import b.b.i.x0;
import b.h.j.m;
import b.h.j.v;
import c.d.a.a.r.g;
import c.d.a.a.r.h;
import c.d.a.a.r.h.C0085h;
import c.d.a.a.r.h.c;
import c.d.a.a.r.k;
import c.d.a.a.r.n;
import c.d.a.a.x.j;
import com.google.android.material.internal.NavigationMenuView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class NavigationView extends k {
    public static final int[] n = {R.attr.state_checked};
    public static final int[] o = {-16842910};
    public final g g;
    public final h h;
    public a i;
    public final int j;
    public final int[] k;
    public MenuInflater l;
    public ViewTreeObserver.OnGlobalLayoutListener m;

    public interface a {
    }

    public static class b extends b.j.a.a {
        public static final Parcelable.Creator<b> CREATOR = new a();
        public Bundle d;

        public static class a implements Parcelable.ClassLoaderCreator<b> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new b[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readBundle(classLoader);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // b.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f879b, i);
            parcel.writeBundle(this.d);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.didjdk.adbhelper.R.attr.mu);
        int i;
        boolean z;
        h hVar = new h();
        this.h = hVar;
        this.k = new int[2];
        g gVar = new g(context);
        this.g = gVar;
        int[] iArr = c.d.a.a.b.t;
        n.a(context, attributeSet, com.didjdk.adbhelper.R.attr.mu, com.didjdk.adbhelper.R.style.pa);
        n.b(context, attributeSet, iArr, com.didjdk.adbhelper.R.attr.mu, com.didjdk.adbhelper.R.style.pa, new int[0]);
        x0 x0Var = new x0(context, context.obtainStyledAttributes(attributeSet, iArr, com.didjdk.adbhelper.R.attr.mu, com.didjdk.adbhelper.R.style.pa));
        if (x0Var.o(0)) {
            setBackground(x0Var.g(0));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            Drawable background = getBackground();
            c.d.a.a.x.g gVar2 = new c.d.a.a.x.g();
            if (background instanceof ColorDrawable) {
                gVar2.p(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            gVar2.f2429b.f2433b = new c.d.a.a.o.a(context);
            gVar2.y();
            setBackground(gVar2);
        }
        if (x0Var.o(3)) {
            setElevation(x0Var.f(3, 0));
        }
        setFitsSystemWindows(x0Var.a(1, false));
        this.j = x0Var.f(2, 0);
        ColorStateList c2 = x0Var.o(9) ? x0Var.c(9) : b(R.attr.textColorSecondary);
        if (x0Var.o(18)) {
            i = x0Var.l(18, 0);
            z = true;
        } else {
            i = 0;
            z = false;
        }
        if (x0Var.o(8)) {
            setItemIconSize(x0Var.f(8, 0));
        }
        ColorStateList c3 = x0Var.o(19) ? x0Var.c(19) : null;
        if (!z && c3 == null) {
            c3 = b(R.attr.textColorPrimary);
        }
        Drawable g = x0Var.g(5);
        if (g == null) {
            if (x0Var.o(11) || x0Var.o(12)) {
                c.d.a.a.x.g gVar3 = new c.d.a.a.x.g(j.a(getContext(), x0Var.l(11, 0), x0Var.l(12, 0), new c.d.a.a.x.a(0)).a());
                gVar3.p(c.d.a.a.a.i(getContext(), x0Var, 13));
                g = new InsetDrawable((Drawable) gVar3, x0Var.f(16, 0), x0Var.f(17, 0), x0Var.f(15, 0), x0Var.f(14, 0));
            }
        }
        if (x0Var.o(6)) {
            hVar.b(x0Var.f(6, 0));
        }
        int f = x0Var.f(7, 0);
        setItemMaxLines(x0Var.j(10, 1));
        gVar.e = new c.d.a.a.s.a(this);
        hVar.e = 1;
        hVar.g(context, gVar);
        hVar.k = c2;
        hVar.n(false);
        int overScrollMode = getOverScrollMode();
        hVar.u = overScrollMode;
        NavigationMenuView navigationMenuView = hVar.f2379b;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (z) {
            hVar.h = i;
            hVar.i = true;
            hVar.n(false);
        }
        hVar.j = c3;
        hVar.n(false);
        hVar.l = g;
        hVar.n(false);
        hVar.f(f);
        gVar.b(hVar, gVar.f427a);
        if (hVar.f2379b == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) hVar.g.inflate(com.didjdk.adbhelper.R.layout.an, (ViewGroup) this, false);
            hVar.f2379b = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(hVar.new C0085h(hVar.f2379b));
            if (hVar.f == null) {
                hVar.f = hVar.new c();
            }
            int i2 = hVar.u;
            if (i2 != -1) {
                hVar.f2379b.setOverScrollMode(i2);
            }
            hVar.f2380c = (LinearLayout) hVar.g.inflate(com.didjdk.adbhelper.R.layout.ak, (ViewGroup) hVar.f2379b, false);
            hVar.f2379b.setAdapter(hVar.f);
        }
        addView(hVar.f2379b);
        if (x0Var.o(20)) {
            int l = x0Var.l(20, 0);
            hVar.k(true);
            getMenuInflater().inflate(l, gVar);
            hVar.k(false);
            hVar.n(false);
        }
        if (x0Var.o(4)) {
            hVar.f2380c.addView(hVar.g.inflate(x0Var.l(4, 0), (ViewGroup) hVar.f2380c, false));
            NavigationMenuView navigationMenuView3 = hVar.f2379b;
            navigationMenuView3.setPadding(0, 0, 0, navigationMenuView3.getPaddingBottom());
        }
        x0Var.f578b.recycle();
        this.m = new c.d.a.a.s.b(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.m);
    }

    private MenuInflater getMenuInflater() {
        if (this.l == null) {
            this.l = new f(getContext());
        }
        return this.l;
    }

    @Override // c.d.a.a.r.k
    public void a(v vVar) {
        h hVar = this.h;
        Objects.requireNonNull(hVar);
        int d = vVar.d();
        if (hVar.s != d) {
            hVar.s = d;
            hVar.o();
        }
        NavigationMenuView navigationMenuView = hVar.f2379b;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, vVar.a());
        m.d(hVar.f2380c, vVar);
    }

    public final ColorStateList b(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a2 = b.b.d.a.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.didjdk.adbhelper.R.attr.e2, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a2.getDefaultColor();
        int[] iArr = o;
        return new ColorStateList(new int[][]{iArr, n, FrameLayout.EMPTY_STATE_SET}, new int[]{a2.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    public View c(int i) {
        return this.h.f2380c.getChildAt(i);
    }

    public MenuItem getCheckedItem() {
        return this.h.f.d;
    }

    public int getHeaderCount() {
        return this.h.f2380c.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.h.l;
    }

    public int getItemHorizontalPadding() {
        return this.h.m;
    }

    public int getItemIconPadding() {
        return this.h.n;
    }

    public ColorStateList getItemIconTintList() {
        return this.h.k;
    }

    public int getItemMaxLines() {
        return this.h.r;
    }

    public ColorStateList getItemTextColor() {
        return this.h.j;
    }

    public Menu getMenu() {
        return this.g;
    }

    @Override // c.d.a.a.r.k, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof c.d.a.a.x.g) {
            c.d.a.a.a.x(this, (c.d.a.a.x.g) background);
        }
    }

    @Override // c.d.a.a.r.k, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.m);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int min;
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                min = this.j;
            }
            super.onMeasure(i, i2);
        }
        min = Math.min(View.MeasureSpec.getSize(i), this.j);
        i = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f879b);
        g gVar = this.g;
        Bundle bundle = bVar.d;
        Objects.requireNonNull(gVar);
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || gVar.u.isEmpty()) {
            return;
        }
        Iterator<WeakReference<b.b.h.i.m>> it = gVar.u.iterator();
        while (it.hasNext()) {
            WeakReference<b.b.h.i.m> next = it.next();
            b.b.h.i.m mVar = next.get();
            if (mVar == null) {
                gVar.u.remove(next);
            } else {
                int c2 = mVar.c();
                if (c2 > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(c2)) != null) {
                    mVar.h(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable e;
        b bVar = new b(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        bVar.d = bundle;
        g gVar = this.g;
        if (!gVar.u.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<b.b.h.i.m>> it = gVar.u.iterator();
            while (it.hasNext()) {
                WeakReference<b.b.h.i.m> next = it.next();
                b.b.h.i.m mVar = next.get();
                if (mVar == null) {
                    gVar.u.remove(next);
                } else {
                    int c2 = mVar.c();
                    if (c2 > 0 && (e = mVar.e()) != null) {
                        sparseArray.put(c2, e);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return bVar;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.g.findItem(i);
        if (findItem != null) {
            this.h.f.j((i) findItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        c.d.a.a.a.w(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        h hVar = this.h;
        hVar.l = drawable;
        hVar.n(false);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(b.h.c.a.c(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        h hVar = this.h;
        hVar.m = i;
        hVar.n(false);
    }

    public void setItemHorizontalPaddingResource(int i) {
        this.h.b(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        h hVar = this.h;
        hVar.n = i;
        hVar.n(false);
    }

    public void setItemIconPaddingResource(int i) {
        this.h.f(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        h hVar = this.h;
        if (hVar.o != i) {
            hVar.o = i;
            hVar.p = true;
            hVar.n(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        h hVar = this.h;
        hVar.k = colorStateList;
        hVar.n(false);
    }

    public void setItemMaxLines(int i) {
        h hVar = this.h;
        hVar.r = i;
        hVar.n(false);
    }

    public void setItemTextAppearance(int i) {
        h hVar = this.h;
        hVar.h = i;
        hVar.i = true;
        hVar.n(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        h hVar = this.h;
        hVar.j = colorStateList;
        hVar.n(false);
    }

    public void setNavigationItemSelectedListener(a aVar) {
        this.i = aVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        h hVar = this.h;
        if (hVar != null) {
            hVar.u = i;
            NavigationMenuView navigationMenuView = hVar.f2379b;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i);
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.g.findItem(menuItem.getItemId());
        if (findItem == null) {
            throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        }
        this.h.f.j((i) findItem);
    }
}

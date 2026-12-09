package c.d.a.a.r;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b.b.h.i.r;
import b.h.j.w.b;
import b.t.b.u;
import com.didjdk.adbhelper.R;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class h implements b.b.h.i.m {

    /* renamed from: b, reason: collision with root package name */
    public NavigationMenuView f2379b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f2380c;
    public b.b.h.i.g d;
    public int e;
    public c f;
    public LayoutInflater g;
    public int h;
    public boolean i;
    public ColorStateList j;
    public ColorStateList k;
    public Drawable l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public int r;
    public int s;
    public int t;
    public boolean q = true;
    public int u = -1;
    public final View.OnClickListener v = new a();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            h.this.k(true);
            b.b.h.i.i itemData = ((NavigationMenuItemView) view).getItemData();
            h hVar = h.this;
            boolean s = hVar.d.s(itemData, hVar, 0);
            if (itemData != null && itemData.isCheckable() && s) {
                h.this.f.j(itemData);
            } else {
                z = false;
            }
            h.this.k(false);
            if (z) {
                h.this.n(false);
            }
        }
    }

    public static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    public class c extends RecyclerView.g<l> {

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f2382c = new ArrayList<>();
        public b.b.h.i.i d;
        public boolean e;

        public c() {
            i();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int a() {
            return this.f2382c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public long b(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int c(int i) {
            e eVar = this.f2382c.get(i);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).f2385a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void e(l lVar, int i) {
            l lVar2 = lVar;
            int c2 = c(i);
            if (c2 != 0) {
                if (c2 == 1) {
                    ((TextView) lVar2.f205a).setText(((g) this.f2382c.get(i)).f2385a.e);
                    return;
                } else {
                    if (c2 != 2) {
                        return;
                    }
                    f fVar = (f) this.f2382c.get(i);
                    lVar2.f205a.setPadding(0, fVar.f2383a, 0, fVar.f2384b);
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar2.f205a;
            navigationMenuItemView.setIconTintList(h.this.k);
            h hVar = h.this;
            if (hVar.i) {
                navigationMenuItemView.setTextAppearance(hVar.h);
            }
            ColorStateList colorStateList = h.this.j;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = h.this.l;
            Drawable newDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            navigationMenuItemView.setBackground(newDrawable);
            g gVar = (g) this.f2382c.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f2386b);
            navigationMenuItemView.setHorizontalPadding(h.this.m);
            navigationMenuItemView.setIconPadding(h.this.n);
            h hVar2 = h.this;
            if (hVar2.p) {
                navigationMenuItemView.setIconSize(hVar2.o);
            }
            navigationMenuItemView.setMaxLines(h.this.r);
            navigationMenuItemView.d(gVar.f2385a, 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public l f(ViewGroup viewGroup, int i) {
            l iVar;
            if (i == 0) {
                h hVar = h.this;
                iVar = new i(hVar.g, viewGroup, hVar.v);
            } else if (i == 1) {
                iVar = new k(h.this.g, viewGroup);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return new b(h.this.f2380c);
                }
                iVar = new j(h.this.g, viewGroup);
            }
            return iVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void g(l lVar) {
            l lVar2 = lVar;
            if (lVar2 instanceof i) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar2.f205a;
                FrameLayout frameLayout = navigationMenuItemView.A;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                navigationMenuItemView.z.setCompoundDrawables(null, null, null, null);
            }
        }

        public final void i() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.f2382c.clear();
            this.f2382c.add(new d());
            int i = -1;
            int size = h.this.d.l().size();
            boolean z = false;
            int i2 = 0;
            boolean z2 = false;
            int i3 = 0;
            while (i2 < size) {
                b.b.h.i.i iVar = h.this.d.l().get(i2);
                if (iVar.isChecked()) {
                    j(iVar);
                }
                if (iVar.isCheckable()) {
                    iVar.k(z);
                }
                if (iVar.hasSubMenu()) {
                    r rVar = iVar.o;
                    if (rVar.hasVisibleItems()) {
                        if (i2 != 0) {
                            this.f2382c.add(new f(h.this.t, z ? 1 : 0));
                        }
                        this.f2382c.add(new g(iVar));
                        int size2 = rVar.size();
                        int i4 = 0;
                        boolean z3 = false;
                        while (i4 < size2) {
                            b.b.h.i.i iVar2 = (b.b.h.i.i) rVar.getItem(i4);
                            if (iVar2.isVisible()) {
                                if (!z3 && iVar2.getIcon() != null) {
                                    z3 = true;
                                }
                                if (iVar2.isCheckable()) {
                                    iVar2.k(z);
                                }
                                if (iVar.isChecked()) {
                                    j(iVar);
                                }
                                this.f2382c.add(new g(iVar2));
                            }
                            i4++;
                            z = false;
                        }
                        if (z3) {
                            int size3 = this.f2382c.size();
                            for (int size4 = this.f2382c.size(); size4 < size3; size4++) {
                                ((g) this.f2382c.get(size4)).f2386b = true;
                            }
                        }
                    }
                } else {
                    int i5 = iVar.f433b;
                    if (i5 != i) {
                        i3 = this.f2382c.size();
                        z2 = iVar.getIcon() != null;
                        if (i2 != 0) {
                            i3++;
                            ArrayList<e> arrayList = this.f2382c;
                            int i6 = h.this.t;
                            arrayList.add(new f(i6, i6));
                        }
                    } else if (!z2 && iVar.getIcon() != null) {
                        int size5 = this.f2382c.size();
                        for (int i7 = i3; i7 < size5; i7++) {
                            ((g) this.f2382c.get(i7)).f2386b = true;
                        }
                        z2 = true;
                    }
                    g gVar = new g(iVar);
                    gVar.f2386b = z2;
                    this.f2382c.add(gVar);
                    i = i5;
                }
                i2++;
                z = false;
            }
            this.e = false;
        }

        public void j(b.b.h.i.i iVar) {
            if (this.d == iVar || !iVar.isCheckable()) {
                return;
            }
            b.b.h.i.i iVar2 = this.d;
            if (iVar2 != null) {
                iVar2.setChecked(false);
            }
            this.d = iVar;
            iVar.setChecked(true);
        }
    }

    public static class d implements e {
    }

    public interface e {
    }

    public static class f implements e {

        /* renamed from: a, reason: collision with root package name */
        public final int f2383a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2384b;

        public f(int i, int i2) {
            this.f2383a = i;
            this.f2384b = i2;
        }
    }

    public static class g implements e {

        /* renamed from: a, reason: collision with root package name */
        public final b.b.h.i.i f2385a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f2386b;

        public g(b.b.h.i.i iVar) {
            this.f2385a = iVar;
        }
    }

    /* renamed from: c.d.a.a.r.h$h, reason: collision with other inner class name */
    public class C0085h extends u {
        public C0085h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // b.t.b.u, b.h.j.a
        public void d(View view, b.h.j.w.b bVar) {
            super.d(view, bVar);
            c cVar = h.this.f;
            int i = h.this.f2380c.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < h.this.f.a(); i2++) {
                if (h.this.f.c(i2) == 0) {
                    i++;
                }
            }
            bVar.l(new b.C0028b(AccessibilityNodeInfo.CollectionInfo.obtain(i, 0, false)));
        }
    }

    public static class i extends l {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public i(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.view.View.OnClickListener r5) {
            /*
                r2 = this;
                r0 = 2131492910(0x7f0c002e, float:1.8609285E38)
                r1 = 0
                android.view.View r3 = r3.inflate(r0, r4, r1)
                r2.<init>(r3)
                r3.setOnClickListener(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c.d.a.a.r.h.i.<init>(android.view.LayoutInflater, android.view.ViewGroup, android.view.View$OnClickListener):void");
        }
    }

    public static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.al, viewGroup, false));
        }
    }

    public static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.am, viewGroup, false));
        }
    }

    public static abstract class l extends RecyclerView.d0 {
        public l(View view) {
            super(view);
        }
    }

    @Override // b.b.h.i.m
    public void a(b.b.h.i.g gVar, boolean z) {
    }

    public void b(int i2) {
        this.m = i2;
        n(false);
    }

    @Override // b.b.h.i.m
    public int c() {
        return this.e;
    }

    @Override // b.b.h.i.m
    public boolean d() {
        return false;
    }

    @Override // b.b.h.i.m
    public Parcelable e() {
        Bundle bundle = new Bundle();
        if (this.f2379b != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f2379b.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f;
        if (cVar != null) {
            Objects.requireNonNull(cVar);
            Bundle bundle2 = new Bundle();
            b.b.h.i.i iVar = cVar.d;
            if (iVar != null) {
                bundle2.putInt("android:menu:checked", iVar.f432a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = cVar.f2382c.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = cVar.f2382c.get(i2);
                if (eVar instanceof g) {
                    b.b.h.i.i iVar2 = ((g) eVar).f2385a;
                    View actionView = iVar2 != null ? iVar2.getActionView() : null;
                    if (actionView != null) {
                        c.d.a.a.r.j jVar = new c.d.a.a.r.j();
                        actionView.saveHierarchyState(jVar);
                        sparseArray2.put(iVar2.f432a, jVar);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f2380c != null) {
            SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>();
            this.f2380c.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    public void f(int i2) {
        this.n = i2;
        n(false);
    }

    @Override // b.b.h.i.m
    public void g(Context context, b.b.h.i.g gVar) {
        this.g = LayoutInflater.from(context);
        this.d = gVar;
        this.t = context.getResources().getDimensionPixelOffset(R.dimen.cl);
    }

    @Override // b.b.h.i.m
    public void h(Parcelable parcelable) {
        b.b.h.i.i iVar;
        View actionView;
        c.d.a.a.r.j jVar;
        b.b.h.i.i iVar2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f2379b.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                c cVar = this.f;
                Objects.requireNonNull(cVar);
                int i2 = bundle2.getInt("android:menu:checked", 0);
                if (i2 != 0) {
                    cVar.e = true;
                    int size = cVar.f2382c.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            break;
                        }
                        e eVar = cVar.f2382c.get(i3);
                        if ((eVar instanceof g) && (iVar2 = ((g) eVar).f2385a) != null && iVar2.f432a == i2) {
                            cVar.j(iVar2);
                            break;
                        }
                        i3++;
                    }
                    cVar.e = false;
                    cVar.i();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = cVar.f2382c.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        e eVar2 = cVar.f2382c.get(i4);
                        if ((eVar2 instanceof g) && (iVar = ((g) eVar2).f2385a) != null && (actionView = iVar.getActionView()) != null && (jVar = (c.d.a.a.r.j) sparseParcelableArray2.get(iVar.f432a)) != null) {
                            actionView.restoreHierarchyState(jVar);
                        }
                    }
                }
            }
            SparseArray sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f2380c.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // b.b.h.i.m
    public boolean i(b.b.h.i.g gVar, b.b.h.i.i iVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public boolean j(b.b.h.i.g gVar, b.b.h.i.i iVar) {
        return false;
    }

    public void k(boolean z) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.e = z;
        }
    }

    @Override // b.b.h.i.m
    public boolean m(r rVar) {
        return false;
    }

    @Override // b.b.h.i.m
    public void n(boolean z) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.i();
            cVar.f210a.b();
        }
    }

    public final void o() {
        int i2 = (this.f2380c.getChildCount() == 0 && this.q) ? this.s : 0;
        NavigationMenuView navigationMenuView = this.f2379b;
        navigationMenuView.setPadding(0, i2, 0, navigationMenuView.getPaddingBottom());
    }
}

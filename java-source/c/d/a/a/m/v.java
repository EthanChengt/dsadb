package c.d.a.a.m;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c.d.a.a.m.g;
import com.didjdk.adbhelper.R;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class v extends RecyclerView.g<a> {

    /* renamed from: c, reason: collision with root package name */
    public final c.d.a.a.m.a f2340c;
    public final d<?> d;
    public final g.f e;
    public final int f;

    public static class a extends RecyclerView.d0 {
        public final TextView t;
        public final MaterialCalendarGridView u;

        public a(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.ji);
            this.t = textView;
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            b.h.j.p pVar = new b.h.j.p(R.id.nu, Boolean.class, 28);
            Boolean bool = Boolean.TRUE;
            if (Build.VERSION.SDK_INT >= 28) {
                pVar.d(textView, bool);
            } else if (pVar.e(pVar.c(textView), bool)) {
                b.h.j.a f = b.h.j.m.f(textView);
                b.h.j.m.t(textView, f == null ? new b.h.j.a() : f);
                textView.setTag(pVar.f837a, bool);
                b.h.j.m.m(textView, 0);
            }
            this.u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.jd);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public v(Context context, d<?> dVar, c.d.a.a.m.a aVar, g.f fVar) {
        s sVar = aVar.f2298b;
        s sVar2 = aVar.f2299c;
        s sVar3 = aVar.d;
        if (sVar.compareTo(sVar3) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (sVar3.compareTo(sVar2) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i = t.f;
        int i2 = g.g0;
        this.f = (i * context.getResources().getDimensionPixelSize(R.dimen.et)) + (o.K0(context) ? context.getResources().getDimensionPixelSize(R.dimen.et) : 0);
        this.f2340c = aVar;
        this.d = dVar;
        this.e = fVar;
        h(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f2340c.g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long b(int i) {
        return this.f2340c.f2298b.n(i).f2334b.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void e(a aVar, int i) {
        a aVar2 = aVar;
        s n = this.f2340c.f2298b.n(i);
        aVar2.t.setText(n.f2335c);
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar2.u.findViewById(R.id.jd);
        if (materialCalendarGridView.getAdapter() == null || !n.equals(materialCalendarGridView.getAdapter().f2336b)) {
            t tVar = new t(n, this.d, this.f2340c);
            materialCalendarGridView.setNumColumns(n.f);
            materialCalendarGridView.setAdapter((ListAdapter) tVar);
        } else {
            materialCalendarGridView.getAdapter().notifyDataSetChanged();
        }
        materialCalendarGridView.setOnItemClickListener(new u(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a f(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) c.a.a.a.a.b(viewGroup, R.layout.c_, viewGroup, false);
        if (!o.K0(viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f));
        return new a(linearLayout, true);
    }

    public s i(int i) {
        return this.f2340c.f2298b.n(i);
    }

    public int j(s sVar) {
        return this.f2340c.f2298b.o(sVar);
    }
}

package c.d.a.a.m;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import c.d.a.a.m.g;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Iterator;

/* loaded from: classes.dex */
public class u implements AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f2338b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f2339c;

    public u(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f2339c = vVar;
        this.f2338b = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        t adapter = this.f2338b.getAdapter();
        if (i >= adapter.a() && i <= adapter.c()) {
            g.f fVar = this.f2339c.e;
            long longValue = this.f2338b.getAdapter().getItem(i).longValue();
            g.d dVar = (g.d) fVar;
            if (g.this.Y.e.e(longValue)) {
                g.this.X.g(longValue);
                Iterator it = g.this.V.iterator();
                while (it.hasNext()) {
                    ((w) it.next()).a(g.this.X.a());
                }
                g.this.d0.getAdapter().f210a.b();
                RecyclerView recyclerView = g.this.c0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().f210a.b();
                }
            }
        }
    }
}

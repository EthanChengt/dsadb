package c.d.a.a.m;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class h extends RecyclerView.n {

    /* renamed from: a, reason: collision with root package name */
    public final Calendar f2318a = c.d.a.a.a.n();

    /* renamed from: b, reason: collision with root package name */
    public final Calendar f2319b = c.d.a.a.a.n();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2320c;

    public h(g gVar) {
        this.f2320c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void e(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if ((recyclerView.getAdapter() instanceof a0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            Iterator<b.h.i.b<Long, Long>> it = this.f2320c.X.d().iterator();
            while (it.hasNext()) {
                Objects.requireNonNull(it.next());
            }
        }
    }
}

package b.t.b;

import android.view.View;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class w extends RecyclerView.r {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f1123a;

    /* renamed from: b, reason: collision with root package name */
    public Scroller f1124b;

    /* renamed from: c, reason: collision with root package name */
    public final RecyclerView.t f1125c = new a();

    public class a extends RecyclerView.t {

        /* renamed from: a, reason: collision with root package name */
        public boolean f1126a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            if (i == 0 && this.f1126a) {
                this.f1126a = false;
                w.this.c();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f1126a = true;
        }
    }

    public abstract int[] a(RecyclerView.o oVar, View view);

    public abstract View b(RecyclerView.o oVar);

    public void c() {
        RecyclerView.o layoutManager;
        View b2;
        RecyclerView recyclerView = this.f1123a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (b2 = b(layoutManager)) == null) {
            return;
        }
        int[] a2 = a(layoutManager, b2);
        if (a2[0] == 0 && a2[1] == 0) {
            return;
        }
        this.f1123a.smoothScrollBy(a2[0], a2[1]);
    }
}

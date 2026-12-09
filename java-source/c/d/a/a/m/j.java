package c.d.a.a.m;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* loaded from: classes.dex */
public class j extends RecyclerView.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f2321a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f2322b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2323c;

    public j(g gVar, v vVar, MaterialButton materialButton) {
        this.f2323c = gVar;
        this.f2321a = vVar;
        this.f2322b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.f2322b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager G0 = this.f2323c.G0();
        int i1 = i < 0 ? G0.i1() : G0.k1();
        this.f2323c.Z = this.f2321a.i(i1);
        this.f2322b.setText(this.f2321a.f2340c.f2298b.n(i1).f2335c);
    }
}

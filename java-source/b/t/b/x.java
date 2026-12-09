package b.t.b;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class x extends o {
    public final /* synthetic */ w q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(w wVar, Context context) {
        super(context);
        this.q = wVar;
    }

    @Override // b.t.b.o, androidx.recyclerview.widget.RecyclerView.z
    public void c(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        w wVar = this.q;
        RecyclerView recyclerView = wVar.f1123a;
        if (recyclerView == null) {
            return;
        }
        int[] a2 = wVar.a(recyclerView.getLayoutManager(), view);
        int i = a2[0];
        int i2 = a2[1];
        double g = g(Math.max(Math.abs(i), Math.abs(i2)));
        Double.isNaN(g);
        Double.isNaN(g);
        Double.isNaN(g);
        int ceil = (int) Math.ceil(g / 0.3356d);
        if (ceil > 0) {
            aVar.b(i, i2, ceil, this.j);
        }
    }

    @Override // b.t.b.o
    public float f(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}

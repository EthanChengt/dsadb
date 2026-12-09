package b.t.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import b.t.b.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1075b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1076c;

    public d(k kVar, ArrayList arrayList) {
        this.f1076c = kVar;
        this.f1075b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f1075b.iterator();
        while (it.hasNext()) {
            k.a aVar = (k.a) it.next();
            k kVar = this.f1076c;
            Objects.requireNonNull(kVar);
            RecyclerView.d0 d0Var = aVar.f1094a;
            View view = d0Var == null ? null : d0Var.f205a;
            RecyclerView.d0 d0Var2 = aVar.f1095b;
            View view2 = d0Var2 != null ? d0Var2.f205a : null;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(kVar.f);
                kVar.r.add(aVar.f1094a);
                duration.translationX(aVar.e - aVar.f1096c);
                duration.translationY(aVar.f - aVar.d);
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator animate = view2.animate();
                kVar.r.add(aVar.f1095b);
                animate.translationX(0.0f).translationY(0.0f).setDuration(kVar.f).alpha(1.0f).setListener(new j(kVar, aVar, animate, view2)).start();
            }
        }
        this.f1075b.clear();
        this.f1076c.n.remove(this.f1075b);
    }
}

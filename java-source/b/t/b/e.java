package b.t.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class e implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1077b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1078c;

    public e(k kVar, ArrayList arrayList) {
        this.f1078c = kVar;
        this.f1077b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f1077b.iterator();
        while (it.hasNext()) {
            RecyclerView.d0 d0Var = (RecyclerView.d0) it.next();
            k kVar = this.f1078c;
            Objects.requireNonNull(kVar);
            View view = d0Var.f205a;
            ViewPropertyAnimator animate = view.animate();
            kVar.o.add(d0Var);
            animate.alpha(1.0f).setDuration(kVar.f214c).setListener(new g(kVar, d0Var, view, animate)).start();
        }
        this.f1077b.clear();
        this.f1078c.l.remove(this.f1077b);
    }
}

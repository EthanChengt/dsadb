package b.t.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import b.t.b.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1073b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1074c;

    public c(k kVar, ArrayList arrayList) {
        this.f1074c = kVar;
        this.f1073b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f1073b.iterator();
        while (it.hasNext()) {
            k.b bVar = (k.b) it.next();
            k kVar = this.f1074c;
            RecyclerView.d0 d0Var = bVar.f1097a;
            int i = bVar.f1098b;
            int i2 = bVar.f1099c;
            int i3 = bVar.d;
            int i4 = bVar.e;
            Objects.requireNonNull(kVar);
            View view = d0Var.f205a;
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (i5 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i6 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator animate = view.animate();
            kVar.p.add(d0Var);
            animate.setDuration(kVar.e).setListener(new h(kVar, d0Var, i5, view, i6, animate)).start();
        }
        this.f1073b.clear();
        this.f1074c.m.remove(this.f1073b);
    }
}

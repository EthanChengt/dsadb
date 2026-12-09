package c.d.a.a.m;

import android.view.View;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class i extends b.h.j.a {
    public final /* synthetic */ g d;

    public i(g gVar) {
        this.d = gVar;
    }

    @Override // b.h.j.a
    public void d(View view, b.h.j.w.b bVar) {
        g gVar;
        int i;
        this.f819a.onInitializeAccessibilityNodeInfo(view, bVar.f853a);
        if (this.d.f0.getVisibility() == 0) {
            gVar = this.d;
            i = R.string.e4;
        } else {
            gVar = this.d;
            i = R.string.e2;
        }
        bVar.n(gVar.y(i));
    }
}

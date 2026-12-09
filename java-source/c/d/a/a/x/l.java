package c.d.a.a.x;

import android.graphics.Canvas;
import android.graphics.Matrix;
import c.d.a.a.x.m;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class l extends m.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2445b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f2446c;

    public l(m mVar, List list, Matrix matrix) {
        this.f2445b = list;
        this.f2446c = matrix;
    }

    @Override // c.d.a.a.x.m.f
    public void a(Matrix matrix, c.d.a.a.w.a aVar, int i, Canvas canvas) {
        Iterator it = this.f2445b.iterator();
        while (it.hasNext()) {
            ((m.f) it.next()).a(this.f2446c, aVar, i, canvas);
        }
    }
}

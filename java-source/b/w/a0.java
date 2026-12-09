package b.w;

import android.view.View;
import android.view.ViewGroup;
import b.w.i;
import com.didjdk.adbhelper.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a0 extends l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1158b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1159c;
    public final /* synthetic */ b0 d;

    public a0(b0 b0Var, ViewGroup viewGroup, View view, View view2) {
        this.d = b0Var;
        this.f1157a = viewGroup;
        this.f1158b = view;
        this.f1159c = view2;
    }

    @Override // b.w.l, b.w.i.d
    public void a(i iVar) {
        this.f1157a.getOverlay().remove(this.f1158b);
    }

    @Override // b.w.l, b.w.i.d
    public void b(i iVar) {
        if (this.f1158b.getParent() == null) {
            this.f1157a.getOverlay().add(this.f1158b);
            return;
        }
        b0 b0Var = this.d;
        int size = b0Var.n.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                b0Var.n.get(size).cancel();
            }
        }
        ArrayList<i.d> arrayList = b0Var.r;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) b0Var.r.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((i.d) arrayList2.get(i)).d(b0Var);
        }
    }

    @Override // b.w.i.d
    public void e(i iVar) {
        this.f1159c.setTag(R.id.m4, null);
        this.f1157a.getOverlay().remove(this.f1158b);
        iVar.v(this);
    }
}

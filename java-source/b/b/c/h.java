package b.b.c;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class h implements AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController.RecycleListView f301b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController f302c;
    public final /* synthetic */ AlertController.b d;

    public h(AlertController.b bVar, AlertController.RecycleListView recycleListView, AlertController alertController) {
        this.d = bVar;
        this.f301b = recycleListView;
        this.f302c = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        boolean[] zArr = this.d.p;
        if (zArr != null) {
            zArr[i] = this.f301b.isItemChecked(i);
        }
        this.d.t.onClick(this.f302c.f39b, i, this.f301b.isItemChecked(i));
    }
}

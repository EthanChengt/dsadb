package b.b.c;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class g implements AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController f299b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f300c;

    public g(AlertController.b bVar, AlertController alertController) {
        this.f300c = bVar;
        this.f299b = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f300c.n.onClick(this.f299b.f39b, i);
        if (this.f300c.r) {
            return;
        }
        this.f299b.f39b.dismiss();
    }
}

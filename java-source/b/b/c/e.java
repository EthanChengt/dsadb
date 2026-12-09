package b.b.c;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class e implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f295b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f296c;
    public final /* synthetic */ AlertController d;

    public e(AlertController alertController, View view, View view2) {
        this.d = alertController;
        this.f295b = view;
        this.f296c = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.c(this.d.g, this.f295b, this.f296c);
    }
}

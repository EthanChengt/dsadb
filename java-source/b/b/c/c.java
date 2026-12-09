package b.b.c;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f291b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f292c;
    public final /* synthetic */ AlertController d;

    public c(AlertController alertController, View view, View view2) {
        this.d = alertController;
        this.f291b = view;
        this.f292c = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.c(this.d.A, this.f291b, this.f292c);
    }
}

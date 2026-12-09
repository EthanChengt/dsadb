package c.c.a;

import android.content.pm.PackageManager;
import com.didjdk.adbhelper.ConnectActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1915b;

    @Override // java.lang.Runnable
    public final void run() {
        ConnectActivity connectActivity = this.f1915b;
        Objects.requireNonNull(connectActivity);
        try {
            b.s.m.s(connectActivity.getPackageManager().getApplicationInfo(connectActivity.getPackageName(), 0).sourceDir);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }
}

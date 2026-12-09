package c.c.a;

import com.didjdk.adbhelper.ConnectActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1936b;

    @Override // java.lang.Runnable
    public final void run() {
        ConnectActivity connectActivity = this.f1936b;
        connectActivity.registerReceiver(connectActivity.T, connectActivity.S);
    }
}

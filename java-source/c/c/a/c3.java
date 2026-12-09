package c.c.a;

import com.didjdk.adbhelper.ConnectActivity;

/* loaded from: classes.dex */
public class c3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1816b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.s.m.H(c3.this.f1816b, "连接认证失败");
        }
    }

    public c3(ConnectActivity connectActivity) {
        this.f1816b = connectActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Thread.sleep(5000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        ConnectActivity connectActivity = this.f1816b;
        if (connectActivity.y != 1) {
            connectActivity.runOnUiThread(new a());
            this.f1816b.x.sendEmptyMessage(2);
        }
    }
}

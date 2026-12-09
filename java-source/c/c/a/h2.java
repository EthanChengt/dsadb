package c.c.a;

import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class h2 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1848b;

    @Override // java.lang.Runnable
    public final void run() {
        final UnlockActivity unlockActivity = this.f1848b;
        Objects.requireNonNull(unlockActivity);
        b.s.m.H(unlockActivity, "已取消解锁");
        unlockActivity.v.setVisibility(8);
        unlockActivity.w.setVisibility(0);
        unlockActivity.x.setVisibility(8);
        new Thread(new Runnable() { // from class: c.c.a.x1
            @Override // java.lang.Runnable
            public final void run() {
                final UnlockActivity unlockActivity2 = UnlockActivity.this;
                Objects.requireNonNull(unlockActivity2);
                try {
                    String string = b.s.j.a(unlockActivity2).getString("server_url", "");
                    unlockActivity2.r = string;
                    if (string.isEmpty()) {
                        unlockActivity2.r = b.s.m.j(unlockActivity2.x("https://didjdk.github.io/adbhelper/pro/10/server_url"));
                        b.s.j.a(unlockActivity2).edit().putString("server_url", unlockActivity2.r).apply();
                    }
                    JSONObject jSONObject = new JSONObject(unlockActivity2.x(unlockActivity2.r + "/10/info.json"));
                    unlockActivity2.s = jSONObject.getString("price");
                    unlockActivity2.t = jSONObject.getString("notice");
                    unlockActivity2.q = true;
                    unlockActivity2.runOnUiThread(new Runnable() { // from class: c.c.a.a2
                        @Override // java.lang.Runnable
                        public final void run() {
                            UnlockActivity unlockActivity3 = UnlockActivity.this;
                            unlockActivity3.u.setText(unlockActivity3.s);
                        }
                    });
                } catch (Exception unused) {
                    unlockActivity2.runOnUiThread(new Runnable() { // from class: c.c.a.z1
                        @Override // java.lang.Runnable
                        public final void run() {
                            UnlockActivity unlockActivity3 = UnlockActivity.this;
                            Objects.requireNonNull(unlockActivity3);
                            b.s.m.H(unlockActivity3, "网络连接失败");
                        }
                    });
                }
            }
        }).start();
    }
}

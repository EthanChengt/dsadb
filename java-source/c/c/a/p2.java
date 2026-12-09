package c.c.a;

import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class p2 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1908b;

    @Override // java.lang.Runnable
    public final void run() {
        UnlockActivity unlockActivity = this.f1908b;
        Objects.requireNonNull(unlockActivity);
        b.s.m.H(unlockActivity, "解锁失败：网络连接错误");
    }
}

package c.c.a;

import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class e2 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1827b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1828c;

    public /* synthetic */ e2(UnlockActivity unlockActivity, String str) {
        this.f1827b = unlockActivity;
        this.f1828c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnlockActivity unlockActivity = this.f1827b;
        String str = this.f1828c;
        Objects.requireNonNull(unlockActivity);
        b.s.m.H(unlockActivity, "解锁失败：" + str);
    }
}

package c.c.a;

import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class i2 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1854b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1855c;

    public /* synthetic */ i2(UnlockActivity unlockActivity, String str) {
        this.f1854b = unlockActivity;
        this.f1855c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnlockActivity unlockActivity = this.f1854b;
        String str = this.f1855c;
        Objects.requireNonNull(unlockActivity);
        b.s.m.H(unlockActivity, str);
    }
}

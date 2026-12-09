package c.c.a;

import com.didjdk.adbhelper.FastbootActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1819b;

    @Override // java.lang.Runnable
    public final void run() {
        FastbootActivity fastbootActivity = this.f1819b;
        Objects.requireNonNull(fastbootActivity);
        b.s.m.H(fastbootActivity, "非fastboot设备");
    }
}

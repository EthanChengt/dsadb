package c.b.a.s;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final double f1750a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1751b = 0;

    public static double a(long j) {
        double elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() - j;
        double d = f1750a;
        Double.isNaN(elapsedRealtimeNanos);
        return elapsedRealtimeNanos * d;
    }
}

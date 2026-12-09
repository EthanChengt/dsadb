package b.w;

import android.os.Build;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f1202a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f1203b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f1204c;

    static {
        int i = Build.VERSION.SDK_INT;
        f1202a = true;
        f1203b = true;
        f1204c = i >= 28;
    }
}

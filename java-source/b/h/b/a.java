package b.h.b;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class a extends b.h.c.a {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f715b = 0;

    /* renamed from: b.h.b.a$a, reason: collision with other inner class name */
    public static class RunnableC0022a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String[] f716b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f717c;
        public final /* synthetic */ int d;

        public RunnableC0022a(String[] strArr, Activity activity, int i) {
            this.f716b = strArr;
            this.f717c = activity;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f716b.length];
            PackageManager packageManager = this.f717c.getPackageManager();
            String packageName = this.f717c.getPackageName();
            int length = this.f716b.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f716b[i], packageName);
            }
            ((b) this.f717c).onRequestPermissionsResult(this.d, this.f716b, iArr);
        }
    }

    public interface b {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    public interface c {
        void b(int i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Activity activity, String[] strArr, int i) {
        if (Build.VERSION.SDK_INT < 23) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0022a(strArr, activity, i));
        } else {
            ((c) activity).b(i);
            activity.requestPermissions(strArr, i);
        }
    }
}

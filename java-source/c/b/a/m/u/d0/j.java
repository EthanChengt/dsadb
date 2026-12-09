package c.b.a.m.u.d0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f1393a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1394b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f1395c;
    public final int d;

    public static final class a {
        public static final int e;

        /* renamed from: a, reason: collision with root package name */
        public final Context f1396a;

        /* renamed from: b, reason: collision with root package name */
        public ActivityManager f1397b;

        /* renamed from: c, reason: collision with root package name */
        public c f1398c;
        public float d;

        static {
            e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.d = e;
            this.f1396a = context;
            this.f1397b = (ActivityManager) context.getSystemService("activity");
            this.f1398c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !this.f1397b.isLowRamDevice()) {
                return;
            }
            this.d = 0.0f;
        }
    }

    public static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        public final DisplayMetrics f1399a;

        public b(DisplayMetrics displayMetrics) {
            this.f1399a = displayMetrics;
        }
    }

    public interface c {
    }

    public j(a aVar) {
        this.f1395c = aVar.f1396a;
        int i = aVar.f1397b.isLowRamDevice() ? 2097152 : 4194304;
        this.d = i;
        int round = Math.round(r1.getMemoryClass() * 1024 * 1024 * (aVar.f1397b.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = ((b) aVar.f1398c).f1399a;
        float f = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        int round2 = Math.round(aVar.d * f);
        int round3 = Math.round(f * 2.0f);
        int i2 = round - i;
        int i3 = round3 + round2;
        if (i3 <= i2) {
            this.f1394b = round3;
            this.f1393a = round2;
        } else {
            float f2 = i2 / (aVar.d + 2.0f);
            this.f1394b = Math.round(2.0f * f2);
            this.f1393a = Math.round(f2 * aVar.d);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder e = c.a.a.a.a.e("Calculation complete, Calculated memory cache size: ");
            e.append(a(this.f1394b));
            e.append(", pool size: ");
            e.append(a(this.f1393a));
            e.append(", byte array size: ");
            e.append(a(i));
            e.append(", memory class limited? ");
            e.append(i3 > round);
            e.append(", max size: ");
            e.append(a(round));
            e.append(", memoryClass: ");
            e.append(aVar.f1397b.getMemoryClass());
            e.append(", isLowMemoryDevice: ");
            e.append(aVar.f1397b.isLowRamDevice());
            Log.d("MemorySizeCalculator", e.toString());
        }
    }

    public final String a(int i) {
        return Formatter.formatFileSize(this.f1395c, i);
    }
}

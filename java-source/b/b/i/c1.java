package b.b.i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class c1 extends Resources {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f473b;

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f474a;

    public c1(Context context, Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f474a = new WeakReference<>(context);
    }

    public static boolean a() {
        return f473b && Build.VERSION.SDK_INT <= 20;
    }

    public final Drawable b(int i) {
        return super.getDrawable(i);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) {
        Drawable k;
        Context context = this.f474a.get();
        if (context == null) {
            return super.getDrawable(i);
        }
        n0 d = n0.d();
        synchronized (d) {
            Drawable j = d.j(context, i);
            if (j == null) {
                j = b(i);
            }
            k = j != null ? d.k(context, i, false, j) : null;
        }
        return k;
    }
}

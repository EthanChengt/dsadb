package b.h.b;

import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f722b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f723c;

    public d(Object obj, Object obj2) {
        this.f722b = obj;
        this.f723c = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Boolean bool = Boolean.FALSE;
        try {
            Method method = e.d;
            if (method != null) {
                method.invoke(this.f722b, this.f723c, bool, "AppCompat recreation");
            } else {
                e.e.invoke(this.f722b, this.f723c, bool);
            }
        } catch (RuntimeException e) {
            if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                throw e;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}

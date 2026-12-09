package c.c.a;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class v2 {

    /* renamed from: a, reason: collision with root package name */
    public static List<Activity> f1945a = new ArrayList();

    public static void a() {
        for (Activity activity : f1945a) {
            if (!activity.isFinishing()) {
                activity.finish();
            }
        }
        f1945a.clear();
    }
}

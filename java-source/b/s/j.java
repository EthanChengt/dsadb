package b.s;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceScreen;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public Context f1055a;

    /* renamed from: b, reason: collision with root package name */
    public long f1056b = 0;

    /* renamed from: c, reason: collision with root package name */
    public SharedPreferences f1057c = null;
    public SharedPreferences.Editor d;
    public boolean e;
    public String f;
    public PreferenceScreen g;
    public c h;
    public a i;
    public b j;

    public interface a {
    }

    public interface b {
    }

    public interface c {
    }

    public j(Context context) {
        this.f1055a = context;
        this.f = context.getPackageName() + "_preferences";
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public SharedPreferences.Editor b() {
        if (!this.e) {
            return c().edit();
        }
        if (this.d == null) {
            this.d = c().edit();
        }
        return this.d;
    }

    public SharedPreferences c() {
        if (this.f1057c == null) {
            this.f1057c = this.f1055a.getSharedPreferences(this.f, 0);
        }
        return this.f1057c;
    }
}

package b.b.h;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class c extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public int f381a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f382b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f383c;
    public Resources d;

    public c() {
        super(null);
    }

    public c(Context context, int i) {
        super(context);
        this.f381a = i;
    }

    public c(Context context, Resources.Theme theme) {
        super(context);
        this.f382b = theme;
    }

    public final void a() {
        if (this.f382b == null) {
            this.f382b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f382b.setTo(theme);
            }
        }
        this.f382b.applyStyle(this.f381a, true);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.d == null) {
            this.d = super.getResources();
        }
        return this.d;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f383c == null) {
            this.f383c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f383c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f382b;
        if (theme != null) {
            return theme;
        }
        if (this.f381a == 0) {
            this.f381a = R.style.k_;
        }
        a();
        return this.f382b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f381a != i) {
            this.f381a = i;
            a();
        }
    }
}

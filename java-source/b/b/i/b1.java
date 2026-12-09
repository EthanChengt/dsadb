package b.b.i;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f465a;

    /* renamed from: b, reason: collision with root package name */
    public final View f466b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f467c;
    public final WindowManager.LayoutParams d;
    public final Rect e;
    public final int[] f;
    public final int[] g;

    public b1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.g = new int[2];
        this.f465a = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.a1, (ViewGroup) null);
        this.f466b = inflate;
        this.f467c = (TextView) inflate.findViewById(R.id.ja);
        layoutParams.setTitle(b1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.e;
        layoutParams.flags = 24;
    }

    public void a() {
        if (this.f466b.getParent() != null) {
            ((WindowManager) this.f465a.getSystemService("window")).removeView(this.f466b);
        }
    }
}

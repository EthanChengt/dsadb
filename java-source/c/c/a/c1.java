package c.c.a;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.didjdk.adbhelper.MainActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class c1 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f1814b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DrawerLayout drawerLayout = this.f1814b;
        int i = MainActivity.M;
        View d = drawerLayout.d(8388611);
        if (d != null) {
            drawerLayout.n(d, true);
        } else {
            StringBuilder e = c.a.a.a.a.e("No drawer view found with gravity ");
            e.append(DrawerLayout.i(8388611));
            throw new IllegalArgumentException(e.toString());
        }
    }
}

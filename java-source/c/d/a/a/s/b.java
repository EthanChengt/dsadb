package c.d.a.a.s;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.ViewTreeObserver;
import c.d.a.a.r.h;
import com.google.android.material.navigation.NavigationView;

/* loaded from: classes.dex */
public class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NavigationView f2405b;

    public b(NavigationView navigationView) {
        this.f2405b = navigationView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        NavigationView navigationView = this.f2405b;
        navigationView.getLocationOnScreen(navigationView.k);
        NavigationView navigationView2 = this.f2405b;
        boolean z = navigationView2.k[1] == 0;
        h hVar = navigationView2.h;
        if (hVar.q != z) {
            hVar.q = z;
            hVar.o();
        }
        this.f2405b.setDrawTopInsetForeground(z);
        Context context = this.f2405b.getContext();
        if (!(context instanceof Activity) || Build.VERSION.SDK_INT < 21) {
            return;
        }
        Activity activity = (Activity) context;
        this.f2405b.setDrawBottomInsetForeground((activity.findViewById(R.id.content).getHeight() == this.f2405b.getHeight()) && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0));
    }
}

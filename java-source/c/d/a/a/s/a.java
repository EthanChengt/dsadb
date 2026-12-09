package c.d.a.a.s;

import android.content.Intent;
import android.view.MenuItem;
import b.b.h.i.g;
import c.c.a.a4.h;
import c.c.a.g1;
import c.c.a.n3;
import com.didjdk.adbhelper.MainActivity;
import com.didjdk.adbhelper.R;
import com.didjdk.adbhelper.SettingsActivity;
import com.google.android.material.navigation.NavigationView;
import java.util.Objects;

/* loaded from: classes.dex */
public class a implements g.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NavigationView f2404b;

    public a(NavigationView navigationView) {
        this.f2404b = navigationView;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // b.b.h.i.g.a
    public boolean a(g gVar, MenuItem menuItem) {
        int i;
        NavigationView.a aVar = this.f2404b.i;
        if (aVar != null) {
            MainActivity mainActivity = ((g1) aVar).f1838a;
            Objects.requireNonNull(mainActivity);
            switch (menuItem.getItemId()) {
                case R.id.k_ /* 2131296662 */:
                    i = 4;
                    mainActivity.z(i);
                    break;
                case R.id.ka /* 2131296663 */:
                    i = 6;
                    mainActivity.z(i);
                    break;
                case R.id.kb /* 2131296664 */:
                    mainActivity.z(0);
                    break;
                case R.id.kc /* 2131296665 */:
                    h hVar = new h(mainActivity);
                    hVar.e(mainActivity.getString(R.string.h6));
                    hVar.b(mainActivity.getString(R.string.aq));
                    hVar.c(mainActivity.getString(R.string.eg));
                    hVar.e.setOnClickListener(new n3(mainActivity));
                    hVar.f1795a.show();
                    break;
                case R.id.kd /* 2131296666 */:
                    i = 3;
                    mainActivity.z(i);
                    break;
                case R.id.ke /* 2131296667 */:
                    i = 5;
                    mainActivity.z(i);
                    break;
                case R.id.kf /* 2131296668 */:
                    i = 2;
                    mainActivity.z(i);
                    break;
                case R.id.kk /* 2131296673 */:
                    mainActivity.startActivity(new Intent(mainActivity, (Class<?>) SettingsActivity.class));
                    break;
                case R.id.kl /* 2131296674 */:
                    i = 1;
                    mainActivity.z(i);
                    break;
            }
        }
        return false;
    }

    @Override // b.b.h.i.g.a
    public void b(g gVar) {
    }
}

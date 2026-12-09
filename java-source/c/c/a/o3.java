package c.c.a;

import androidx.viewpager.widget.ViewPager;
import com.didjdk.adbhelper.MainActivity;

/* loaded from: classes.dex */
public class o3 implements ViewPager.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1901a;

    public o3(MainActivity mainActivity) {
        this.f1901a = mainActivity;
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void a(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void b(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void c(int i) {
        MainActivity mainActivity = this.f1901a;
        mainActivity.z = i;
        mainActivity.r().p(this.f1901a.H.f1890c.get(i).intValue());
        c.c.a.x3.g0 g0Var = MainActivity.this.H.f1888a.get(i);
        StringBuilder e = c.a.a.a.a.e("onPageSelected ");
        e.append(this.f1901a.H.a(1));
        e.toString();
        if (g0Var.V && g0Var.B()) {
            g0Var.H0();
        }
        c.c.a.x3.k0.t tVar = (c.c.a.x3.k0.t) this.f1901a.H.a(3);
        if (i == 3) {
            this.f1901a.E.setVisibility(8);
            this.f1901a.F.setVisibility(0);
            MainActivity mainActivity2 = this.f1901a;
            tVar.P0(true, mainActivity2.G, mainActivity2.F);
            return;
        }
        if (i != 4) {
            this.f1901a.E.setVisibility(8);
            this.f1901a.F.setVisibility(8);
        } else {
            this.f1901a.F.setVisibility(8);
            this.f1901a.E.setVisibility(0);
        }
        this.f1901a.G.setVisibility(8);
    }
}

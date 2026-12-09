package c.c.a.x3;

import androidx.fragment.app.Fragment;
import com.didjdk.adbhelper.MainActivity;

/* loaded from: classes.dex */
public abstract class g0 extends Fragment {
    public boolean V = true;
    public String W;

    public native MainActivity G0();

    public void H0() {
        this.V = false;
        this.W = G0().u;
    }

    public void I0() {
        if (G0() != null) {
            G0().x();
        } else if (h() != null) {
            h().onBackPressed();
        }
    }
}

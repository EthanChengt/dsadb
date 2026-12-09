package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;
import com.didjdk.adbhelper.R;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class s0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1925b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final FastbootActivity fastbootActivity = this.f1925b;
        Objects.requireNonNull(fastbootActivity);
        final c.c.a.a4.h hVar = new c.c.a.a4.h(fastbootActivity);
        hVar.f1796b.setVisibility(0);
        hVar.f1796b.setText("是否要重启设备？");
        hVar.b(fastbootActivity.getString(R.string.aq));
        hVar.d(fastbootActivity.getString(R.string.eg), new View.OnClickListener() { // from class: c.c.a.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FastbootActivity fastbootActivity2 = FastbootActivity.this;
                c.c.a.a4.h hVar2 = hVar;
                fastbootActivity2.R.c("fastboot reboot");
                fastbootActivity2.N.append(fastbootActivity2.z("fastboot reboot\n", 0));
                hVar2.f1795a.dismiss();
            }
        });
        hVar.f1795a.show();
    }
}

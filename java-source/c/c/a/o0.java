package c.c.a;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.FastbootActivity;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public final /* synthetic */ class o0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1898b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FastbootActivity fastbootActivity = this.f1898b;
        fastbootActivity.w = true;
        i.a aVar = new i.a(fastbootActivity);
        View inflate = View.inflate(fastbootActivity, R.layout.b1, null);
        fastbootActivity.J = (TextView) inflate.findViewById(R.id.q8);
        AlertController.b bVar = aVar.f303a;
        bVar.o = inflate;
        bVar.d = "设备信息";
        aVar.b(R.string.b2, null);
        aVar.h();
        fastbootActivity.J.setText(fastbootActivity.z("fastboot getvar all;fastboot oem device-info\n\n", 0));
        fastbootActivity.N.append(fastbootActivity.z("fastboot getvar all;fastboot oem device-info\n", 0));
        c.a.a.a.a.g(c.a.a.a.a.e("fastboot getvar all;fastboot oem device-info"), fastbootActivity.U, fastbootActivity.R);
    }
}

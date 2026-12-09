package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.ConnectActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1850b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ConnectActivity connectActivity = this.f1850b;
        if (connectActivity.O.size() == 0) {
            b.s.m.H(connectActivity, "历史记录为空");
        } else {
            connectActivity.z.showDropDown();
        }
    }
}

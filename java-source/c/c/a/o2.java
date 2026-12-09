package c.c.a;

import android.view.View;
import android.widget.TextView;
import b.b.c.i;
import com.didjdk.adbhelper.R;
import com.didjdk.adbhelper.UnlockActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class o2 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1900b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        UnlockActivity unlockActivity = this.f1900b;
        if (unlockActivity.t == null) {
            return;
        }
        i.a aVar = new i.a(unlockActivity);
        View inflate = View.inflate(unlockActivity, R.layout.av, null);
        aVar.g(inflate);
        aVar.f303a.d = "解锁说明";
        aVar.b(R.string.b2, null);
        aVar.h();
        ((TextView) inflate.findViewById(R.id.dl)).setText(unlockActivity.t);
    }
}

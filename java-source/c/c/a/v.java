package c.c.a;

import android.app.ProgressDialog;
import android.os.Handler;
import android.view.View;
import com.didjdk.adbhelper.ConnectActivity;
import com.didjdk.adbhelper.R;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class v implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1941b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.e f1942c;

    public /* synthetic */ v(ConnectActivity connectActivity, c.c.a.a4.e eVar) {
        this.f1941b = connectActivity;
        this.f1942c = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final ConnectActivity connectActivity = this.f1941b;
        c.c.a.a4.e eVar = this.f1942c;
        Objects.requireNonNull(connectActivity);
        final String obj = eVar.g.getText().toString();
        String replace = eVar.h.getText().toString().replace("：", ":");
        if (replace.trim().isEmpty() || obj.trim().isEmpty()) {
            return;
        }
        connectActivity.I.c(connectActivity.w + "pair " + replace);
        connectActivity.y = 4;
        new Handler().postDelayed(new Runnable() { // from class: c.c.a.f
            @Override // java.lang.Runnable
            public final void run() {
                ConnectActivity connectActivity2 = ConnectActivity.this;
                connectActivity2.I.c(obj);
            }
        }, 500L);
        eVar.f1786b.dismiss();
        connectActivity.z();
        ProgressDialog progressDialog = new ProgressDialog(connectActivity);
        connectActivity.B = progressDialog;
        progressDialog.setMessage(connectActivity.getString(R.string.ez));
        connectActivity.B.show();
    }
}

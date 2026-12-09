package c.c.a;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import com.didjdk.adbhelper.ConnectActivity;
import com.didjdk.adbhelper.R;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class y implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f2151a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        final ConnectActivity connectActivity = this.f2151a;
        Objects.requireNonNull(connectActivity);
        int i = message.what;
        connectActivity.y = i;
        if (i != 0) {
            if (i != 1 && i != 2 && i != 3) {
                return false;
            }
            connectActivity.z();
            return false;
        }
        connectActivity.z();
        ProgressDialog progressDialog = new ProgressDialog(connectActivity);
        connectActivity.B = progressDialog;
        progressDialog.setTitle(connectActivity.getString(R.string.b8));
        connectActivity.B.setMessage(connectActivity.getString(R.string.b6));
        connectActivity.B.setCancelable(true);
        connectActivity.B.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: c.c.a.w
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                ConnectActivity.this.x.sendEmptyMessage(3);
            }
        });
        connectActivity.B.show();
        return false;
    }
}

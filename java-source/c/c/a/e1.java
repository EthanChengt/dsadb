package c.c.a;

import android.os.Handler;
import android.os.Message;
import com.didjdk.adbhelper.MainActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class e1 implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1826a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        MainActivity mainActivity = this.f1826a;
        Objects.requireNonNull(mainActivity);
        if (((String) message.obj).contains("offline")) {
            mainActivity.f.a();
        }
        mainActivity.q = true;
        return false;
    }
}

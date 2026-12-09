package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class g2 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1839b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final UnlockActivity unlockActivity = this.f1839b;
        Objects.requireNonNull(unlockActivity);
        new Thread(new Runnable() { // from class: c.c.a.d2
            @Override // java.lang.Runnable
            public final native void run();
        }).start();
    }
}

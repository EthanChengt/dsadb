package c.c.a;

import android.view.KeyEvent;
import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class t0 implements View.OnKeyListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1931b;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        FastbootActivity fastbootActivity = this.f1931b;
        Objects.requireNonNull(fastbootActivity);
        String str = "key code:" + i + keyEvent;
        if (i != 66 || keyEvent.getAction() != 0) {
            return false;
        }
        fastbootActivity.A();
        return true;
    }
}

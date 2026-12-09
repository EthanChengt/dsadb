package c.c.a;

import android.view.inputmethod.InputMethodManager;
import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class t2 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1933b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.b.c.i f1934c;

    public /* synthetic */ t2(UnlockActivity unlockActivity, b.b.c.i iVar) {
        this.f1933b = unlockActivity;
        this.f1934c = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnlockActivity unlockActivity = this.f1933b;
        b.b.c.i iVar = this.f1934c;
        Objects.requireNonNull(unlockActivity);
        iVar.dismiss();
        InputMethodManager inputMethodManager = (InputMethodManager) unlockActivity.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(unlockActivity.getWindow().getDecorView().getWindowToken(), 0);
        }
        b.s.m.H(unlockActivity, "已解锁");
        unlockActivity.v.setVisibility(0);
        unlockActivity.w.setVisibility(8);
        unlockActivity.x.setVisibility(0);
    }
}

package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.UnlockActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class r2 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1919b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.h f1920c;

    public /* synthetic */ r2(UnlockActivity unlockActivity, c.c.a.a4.h hVar) {
        this.f1919b = unlockActivity;
        this.f1920c = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        UnlockActivity unlockActivity = this.f1919b;
        c.c.a.a4.h hVar = this.f1920c;
        b.s.j.a(unlockActivity).edit().remove("signed_id").apply();
        hVar.f1795a.dismiss();
    }
}

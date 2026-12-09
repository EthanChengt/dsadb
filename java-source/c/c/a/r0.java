package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class r0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.h f1917c;

    public /* synthetic */ r0(FastbootActivity fastbootActivity, c.c.a.a4.h hVar) {
        this.f1916b = fastbootActivity;
        this.f1917c = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FastbootActivity fastbootActivity = this.f1916b;
        c.c.a.a4.h hVar = this.f1917c;
        fastbootActivity.u = false;
        hVar.f1795a.dismiss();
        fastbootActivity.onBackPressed();
    }
}

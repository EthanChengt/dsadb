package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1851b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.h f1852c;

    public /* synthetic */ i0(FastbootActivity fastbootActivity, c.c.a.a4.h hVar) {
        this.f1851b = fastbootActivity;
        this.f1852c = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FastbootActivity fastbootActivity = this.f1851b;
        c.c.a.a4.h hVar = this.f1852c;
        fastbootActivity.N.setText("");
        fastbootActivity.C();
        hVar.f1795a.dismiss();
    }
}

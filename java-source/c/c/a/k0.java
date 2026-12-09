package c.c.a;

import android.content.Intent;
import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;
import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class k0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1866b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.c.a.a4.h f1867c;

    public /* synthetic */ k0(FastbootActivity fastbootActivity, c.c.a.a4.h hVar) {
        this.f1866b = fastbootActivity;
        this.f1867c = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FastbootActivity fastbootActivity = this.f1866b;
        c.c.a.a4.h hVar = this.f1867c;
        Objects.requireNonNull(fastbootActivity);
        hVar.f1795a.dismiss();
        fastbootActivity.startActivity(new Intent(fastbootActivity, (Class<?>) UnlockActivity.class));
        fastbootActivity.finish();
    }
}

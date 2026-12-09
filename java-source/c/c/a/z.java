package c.c.a;

import android.content.SharedPreferences;
import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class z implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f2177b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f2178c;
    public final /* synthetic */ c.c.a.a4.h d;

    public /* synthetic */ z(FastbootActivity fastbootActivity, SharedPreferences sharedPreferences, c.c.a.a4.h hVar) {
        this.f2177b = fastbootActivity;
        this.f2178c = sharedPreferences;
        this.d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FastbootActivity fastbootActivity = this.f2177b;
        SharedPreferences sharedPreferences = this.f2178c;
        c.c.a.a4.h hVar = this.d;
        Objects.requireNonNull(fastbootActivity);
        sharedPreferences.edit().putBoolean("show_fastboot_dialog", !hVar.d.isChecked()).apply();
        fastbootActivity.u = true;
        fastbootActivity.D();
        hVar.f1795a.dismiss();
    }
}

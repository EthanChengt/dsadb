package c.c.a;

import android.content.Intent;
import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;
import com.didjdk.adbhelper.FilePickerActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1837b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FastbootActivity fastbootActivity = this.f1837b;
        Objects.requireNonNull(fastbootActivity);
        Intent intent = new Intent(fastbootActivity, (Class<?>) FilePickerActivity.class);
        intent.putExtra("picker_mode", 4);
        fastbootActivity.startActivityForResult(intent, 4);
    }
}

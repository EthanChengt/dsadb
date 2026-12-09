package c.c.a;

import android.content.DialogInterface;
import com.didjdk.adbhelper.ConnectActivity;

/* loaded from: classes.dex */
public class a3 implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f1775b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1776c;

    public a3(ConnectActivity connectActivity, String[] strArr) {
        this.f1776c = connectActivity;
        this.f1775b = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String str = this.f1775b[i].split("\\(")[0];
        this.f1776c.z.setText(str);
        this.f1776c.z.setSelection(str.length());
    }
}

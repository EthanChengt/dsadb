package c.c.a.a4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final b.b.c.i f1801a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f1802b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f1803c;

    public j(Context context) {
        b.b.c.i a2 = new i.a(context).a();
        this.f1801a = a2;
        a2.getWindow().setBackgroundDrawableResource(R.color.f3);
        View inflate = View.inflate(context, R.layout.az, null);
        this.f1802b = (TextView) inflate.findViewById(R.id.l9);
        this.f1803c = (TextView) inflate.findViewById(R.id.l8);
        AlertController alertController = a2.d;
        alertController.h = inflate;
        alertController.i = 0;
        alertController.n = false;
    }

    public void a(String str) {
        this.f1803c.setVisibility(0);
        this.f1803c.setText(str);
    }
}

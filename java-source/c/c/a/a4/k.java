package c.c.a.a4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final b.b.c.i f1804a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f1805b;

    public k(Context context) {
        b.b.c.i a2 = new i.a(context).a();
        this.f1804a = a2;
        a2.getWindow().setBackgroundDrawableResource(R.color.f3);
        View inflate = View.inflate(context, R.layout.b0, null);
        this.f1805b = (TextView) inflate.findViewById(R.id.lc);
        AlertController alertController = a2.d;
        alertController.h = inflate;
        alertController.i = 0;
        alertController.n = false;
    }
}

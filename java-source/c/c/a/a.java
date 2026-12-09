package c.c.a;

import android.os.Build;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import b.b.c.i;
import com.didjdk.adbhelper.AboutActivity;
import com.didjdk.adbhelper.R;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AboutActivity f1770b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AboutActivity aboutActivity = this.f1770b;
        Objects.requireNonNull(aboutActivity);
        i.a aVar = new i.a(aboutActivity);
        View inflate = View.inflate(aboutActivity, R.layout.av, null);
        aVar.g(inflate);
        aVar.f(R.string.el);
        aVar.b(R.string.b2, null);
        aVar.h();
        TextView textView = (TextView) inflate.findViewById(R.id.dl);
        int i = Build.VERSION.SDK_INT;
        String x = aboutActivity.x();
        textView.setText(i >= 24 ? Html.fromHtml(x, 63) : Html.fromHtml(x));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}

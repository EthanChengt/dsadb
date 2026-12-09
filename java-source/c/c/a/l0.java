package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.FastbootActivity;
import com.didjdk.adbhelper.R;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class l0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1874b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final FastbootActivity fastbootActivity = this.f1874b;
        Objects.requireNonNull(fastbootActivity);
        final c.c.a.a4.e eVar = new c.c.a.a4.e(fastbootActivity);
        eVar.f1787c.setVisibility(0);
        eVar.f1787c.setText("请输入分区名");
        eVar.g.setText(fastbootActivity.F.getText());
        eVar.b(fastbootActivity.getString(R.string.aq));
        eVar.c(fastbootActivity.getString(R.string.eg));
        eVar.i.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FastbootActivity fastbootActivity2 = FastbootActivity.this;
                c.c.a.a4.e eVar2 = eVar;
                Objects.requireNonNull(fastbootActivity2);
                fastbootActivity2.T = eVar2.g.getText().toString();
                fastbootActivity2.F.setVisibility(0);
                fastbootActivity2.F.setText(fastbootActivity2.T);
                eVar2.f1786b.dismiss();
            }
        });
        eVar.e();
    }
}

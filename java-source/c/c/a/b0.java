package c.c.a;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.FastbootActivity;
import com.didjdk.adbhelper.R;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1808b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        final FastbootActivity fastbootActivity = this.f1808b;
        if (!fastbootActivity.s) {
            str = "设备未连接";
        } else {
            if (!fastbootActivity.E.getText().toString().trim().isEmpty()) {
                final c.c.a.a4.h hVar = new c.c.a.a4.h(fastbootActivity);
                StringBuilder e = c.a.a.a.a.e("刷入");
                e.append(fastbootActivity.T);
                e.append("分区");
                hVar.e(e.toString());
                hVar.a("是否将" + fastbootActivity.E.getText().toString() + "刷入" + fastbootActivity.T + "分区？\n\n一旦刷入，该分区原有数据将被覆盖，请提前备份原分区。");
                hVar.b(fastbootActivity.getString(R.string.aq));
                hVar.d(fastbootActivity.getString(R.string.eg), new View.OnClickListener() { // from class: c.c.a.n0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FastbootActivity fastbootActivity2 = FastbootActivity.this;
                        c.c.a.a4.h hVar2 = hVar;
                        Objects.requireNonNull(fastbootActivity2);
                        hVar2.f1795a.dismiss();
                        fastbootActivity2.w = true;
                        StringBuilder e2 = c.a.a.a.a.e("fastboot flash ");
                        e2.append(fastbootActivity2.T);
                        e2.append(" \"");
                        e2.append(fastbootActivity2.E.getText().toString());
                        e2.append("\"");
                        String sb = e2.toString();
                        i.a aVar = new i.a(fastbootActivity2);
                        View inflate = View.inflate(fastbootActivity2, R.layout.b1, null);
                        fastbootActivity2.J = (TextView) inflate.findViewById(R.id.q8);
                        ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.o1);
                        fastbootActivity2.K = progressBar;
                        progressBar.setVisibility(0);
                        TextView textView = (TextView) inflate.findViewById(R.id.o2);
                        fastbootActivity2.L = textView;
                        textView.setVisibility(0);
                        AlertController.b bVar = aVar.f303a;
                        bVar.o = inflate;
                        bVar.d = "正在刷入";
                        aVar.b(R.string.b2, null);
                        aVar.h();
                        fastbootActivity2.J.setText(fastbootActivity2.z(sb + "\n\n", 0));
                        fastbootActivity2.N.append(fastbootActivity2.z(sb + "\n", 0));
                        c.a.a.a.a.g(c.a.a.a.a.e(sb), fastbootActivity2.U, fastbootActivity2.R);
                    }
                });
                hVar.f1795a.show();
                return;
            }
            str = "请选择镜像文件";
        }
        b.s.m.H(fastbootActivity, str);
    }
}

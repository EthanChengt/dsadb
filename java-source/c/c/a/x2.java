package c.c.a;

import android.content.Intent;
import android.view.View;
import com.didjdk.adbhelper.AppPickerActivity;
import java.util.Objects;

/* loaded from: classes.dex */
public class x2 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppPickerActivity.b f1964b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppPickerActivity.a f1965c;

    public x2(AppPickerActivity.a aVar, AppPickerActivity.b bVar) {
        this.f1965c = aVar;
        this.f1964b = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int e = this.f1964b.e();
        final String str = AppPickerActivity.this.s.get(e).applicationInfo.sourceDir;
        final c.c.a.a4.h hVar = new c.c.a.a4.h(AppPickerActivity.this);
        StringBuilder e2 = c.a.a.a.a.e("确定要安装 ");
        e2.append((Object) AppPickerActivity.this.s.get(e).applicationInfo.loadLabel(AppPickerActivity.this.getPackageManager()));
        e2.append(" ?");
        hVar.a(e2.toString());
        hVar.g.setVisibility(0);
        hVar.g.setText("取消");
        hVar.g.setOnClickListener(new c.c.a.a4.i(hVar));
        hVar.d("确定", new View.OnClickListener() { // from class: c.c.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x2 x2Var = x2.this;
                c.c.a.a4.h hVar2 = hVar;
                String str2 = str;
                Objects.requireNonNull(x2Var);
                hVar2.f1795a.dismiss();
                Intent intent = new Intent();
                intent.putExtra("selectedAPK_return", str2);
                AppPickerActivity.this.setResult(3, intent);
                AppPickerActivity.this.finish();
            }
        });
        hVar.f1795a.show();
    }
}

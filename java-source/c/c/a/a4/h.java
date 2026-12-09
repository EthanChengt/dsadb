package c.c.a.a4;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final b.b.c.i f1795a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f1796b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f1797c;
    public CheckBox d;
    public Button e;
    public Button f;
    public Button g;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.f1795a.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.f1795a.dismiss();
        }
    }

    public h(Context context) {
        b.b.c.i a2 = new i.a(context).a();
        this.f1795a = a2;
        a2.getWindow().setBackgroundDrawableResource(R.color.f3);
        View inflate = View.inflate(context, R.layout.ay, null);
        this.f1796b = (TextView) inflate.findViewById(R.id.jo);
        this.f1797c = (TextView) inflate.findViewById(R.id.jl);
        this.d = (CheckBox) inflate.findViewById(R.id.jj);
        this.e = (Button) inflate.findViewById(R.id.jn);
        this.f = (Button) inflate.findViewById(R.id.jm);
        this.g = (Button) inflate.findViewById(R.id.jk);
        AlertController alertController = a2.d;
        alertController.h = inflate;
        alertController.i = 0;
        alertController.n = false;
    }

    public void a(CharSequence charSequence) {
        this.f1797c.setVisibility(0);
        this.f1797c.setText(charSequence);
    }

    public void b(String str) {
        this.f.setVisibility(0);
        this.f.setText(str);
        this.f.setOnClickListener(new b());
    }

    public void c(String str) {
        this.e.setVisibility(0);
        this.e.setText(str);
        this.e.setOnClickListener(new a());
    }

    public void d(String str, View.OnClickListener onClickListener) {
        this.e.setVisibility(0);
        this.e.setText(str);
        this.e.setOnClickListener(onClickListener);
    }

    public void e(String str) {
        this.f1796b.setVisibility(0);
        this.f1796b.setText(str);
    }
}

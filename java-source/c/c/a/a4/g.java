package c.c.a.a4;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.b.c.i;
import c.c.a.a4.c;
import com.didjdk.adbhelper.R;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public Context f1792a;

    /* renamed from: b, reason: collision with root package name */
    public b.b.c.i f1793b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f1794c;
    public RecyclerView.g d;
    public ImageView e;
    public RecyclerView f;
    public Button g;
    public List<d> h;

    public g(Context context) {
        this.f1792a = context;
        b.b.c.i a2 = new i.a(context).a();
        this.f1793b = a2;
        a2.getWindow().setBackgroundDrawableResource(R.color.f3);
        View inflate = View.inflate(this.f1792a, R.layout.aw, null);
        this.f1794c = (TextView) inflate.findViewById(R.id.hr);
        this.e = (ImageView) inflate.findViewById(R.id.hg);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.hq);
        this.f = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f1792a));
        this.g = (Button) inflate.findViewById(R.id.hp);
        AlertController alertController = this.f1793b.d;
        alertController.h = inflate;
        alertController.i = 0;
        alertController.n = false;
        this.h = new ArrayList();
    }

    public void a(String str, String str2) {
        if (str2 == null || str2.isEmpty() || str2.equals("0")) {
            return;
        }
        this.h.add(new d(str, str2));
    }

    public void b(String str) {
        this.h.add(new d(str));
    }

    public void c(String str, int i) {
        this.h.add(new d(str, i));
    }

    public void d(File file, int i) {
        this.e.setVisibility(0);
        ((file == null || !file.exists()) ? c.b.a.b.e(this.f1792a).o(Integer.valueOf(i)) : c.b.a.b.e(this.f1792a).l().y(file)).x(this.e);
    }

    public void e(c.a aVar) {
        c cVar = new c(this.f1792a, this.h, aVar);
        this.d = cVar;
        this.f.setAdapter(cVar);
    }

    public void f(String str) {
        this.f1794c.setVisibility(0);
        this.f1794c.setText(str);
    }

    public void g() {
        this.f1793b.show();
        this.d.f210a.b();
    }

    public g(Context context, boolean z) {
        this.f1792a = context;
        b.b.c.i a2 = new i.a(context).a();
        this.f1793b = a2;
        a2.getWindow().setBackgroundDrawableResource(R.color.f3);
        View inflate = View.inflate(this.f1792a, R.layout.ax, null);
        this.f1794c = (TextView) inflate.findViewById(R.id.hm);
        this.e = (ImageView) inflate.findViewById(R.id.hh);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.hl);
        this.f = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f1792a));
        this.g = (Button) inflate.findViewById(R.id.hk);
        AlertController alertController = this.f1793b.d;
        alertController.h = inflate;
        alertController.i = 0;
        alertController.n = false;
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        if (z) {
            c cVar = new c(this.f1792a, arrayList);
            this.d = cVar;
            this.f.setAdapter(cVar);
        }
    }
}

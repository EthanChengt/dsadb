package c.c.a.a4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c.c.a.a4.c;
import c.c.a.x3.f0;
import com.didjdk.adbhelper.R;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class c extends RecyclerView.g<C0074c> {

    /* renamed from: c, reason: collision with root package name */
    public List<d> f1781c;
    public a d;
    public b e;
    public boolean f;
    public boolean g;

    public interface a {
        void a(int i);
    }

    public interface b {
    }

    /* renamed from: c.c.a.a4.c$c, reason: collision with other inner class name */
    public class C0074c extends RecyclerView.d0 {
        public View t;
        public ImageView u;
        public TextView v;
        public TextView w;

        public C0074c(c cVar, View view) {
            super(view);
            if (cVar.f) {
                this.v = (TextView) view.findViewById(R.id.hb);
                this.w = (TextView) view.findViewById(R.id.he);
            } else {
                this.t = view.findViewById(R.id.hc);
                this.u = (ImageView) view.findViewById(R.id.ha);
                this.v = (TextView) view.findViewById(R.id.hd);
            }
        }
    }

    public c(Context context, List<d> list) {
        this.f = false;
        this.g = false;
        this.f1781c = list;
        this.f = true;
    }

    public c(Context context, List<d> list, a aVar) {
        this.f = false;
        this.g = false;
        this.f1781c = list;
        this.d = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f1781c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void e(C0074c c0074c, int i) {
        final C0074c c0074c2 = c0074c;
        d dVar = this.f1781c.get(i);
        if (this.f) {
            c0074c2.v.setText(dVar.f1783b);
            c0074c2.w.setText(dVar.e);
            return;
        }
        c0074c2.t.setEnabled(dVar.d);
        if (dVar.f1784c) {
            c0074c2.u.setVisibility(0);
            c0074c2.u.setImageResource(dVar.f1782a);
            c0074c2.u.setEnabled(dVar.d);
        } else {
            c0074c2.u.setVisibility(8);
        }
        c0074c2.v.setText(dVar.f1783b);
        c0074c2.v.setEnabled(dVar.d);
        c0074c2.t.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.a4.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar = c.this;
                c.C0074c c0074c3 = c0074c2;
                Objects.requireNonNull(cVar);
                cVar.d.a(c0074c3.e());
            }
        });
        if (this.g) {
            c0074c2.t.setOnLongClickListener(new View.OnLongClickListener() { // from class: c.c.a.a4.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    c cVar = c.this;
                    c.C0074c c0074c3 = c0074c2;
                    Objects.requireNonNull(cVar);
                    int e = c0074c3.e();
                    c.c.a.x3.k kVar = (c.c.a.x3.k) cVar.e;
                    f0 f0Var = kVar.f2027a;
                    List list = kVar.f2028b;
                    c cVar2 = kVar.f2029c;
                    Objects.requireNonNull(f0Var);
                    if (e < list.size() - 1) {
                        list.remove(e);
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < list.size() - 1; i2++) {
                            sb.append(((d) list.get(i2)).f1783b);
                            sb.append(";qcmd;");
                        }
                        b.s.j.a(f0Var.h()).edit().putString("quick_commands", sb.toString()).apply();
                        cVar2.f210a.b();
                    }
                    return false;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public C0074c f(ViewGroup viewGroup, int i) {
        return new C0074c(this, LayoutInflater.from(viewGroup.getContext()).inflate(this.f ? R.layout.bo : R.layout.bn, viewGroup, false));
    }
}

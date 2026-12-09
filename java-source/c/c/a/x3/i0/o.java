package c.c.a.x3.i0;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c.c.a.a4.c;
import c.c.a.r3;
import c.c.a.x3.i0.o;
import c.c.a.x3.i0.q;
import com.didjdk.adbhelper.FilePickerActivity;
import com.didjdk.adbhelper.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class o extends RecyclerView.g<b> {

    /* renamed from: c, reason: collision with root package name */
    public List<u> f2003c;
    public a d;
    public Context e;

    public interface a {
    }

    public static class b extends RecyclerView.d0 {
        public View t;
        public ImageView u;
        public TextView v;
        public TextView w;
        public TextView x;

        public b(View view) {
            super(view);
            this.t = view;
            this.u = (ImageView) view.findViewById(R.id.h8);
            this.v = (TextView) view.findViewById(R.id.h_);
            this.w = (TextView) view.findViewById(R.id.h9);
            this.x = (TextView) view.findViewById(R.id.h7);
        }
    }

    public o(Context context, List<u> list, a aVar) {
        this.f2003c = list;
        this.d = aVar;
        this.e = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f2003c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void e(b bVar, int i) {
        b bVar2 = bVar;
        u uVar = this.f2003c.get(i);
        c.b.a.b.e(this.e).n(uVar.p).e(R.drawable.aa).x(bVar2.u);
        bVar2.v.setText(uVar.f2018c);
        bVar2.w.setText(uVar.d);
        bVar2.x.setVisibility(uVar.f ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public b f(ViewGroup viewGroup, int i) {
        final b bVar = new b(c.a.a.a.a.b(viewGroup, R.layout.bj, viewGroup, false));
        bVar.t.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.i0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar = o.this;
                o.b bVar2 = bVar;
                Objects.requireNonNull(oVar);
                int e = bVar2.e();
                q.a aVar = (q.a) oVar.d;
                final u uVar = q.this.X.get(e);
                final q qVar = q.this;
                final c.c.a.a4.g gVar = new c.c.a.a4.g(qVar.h());
                gVar.d(uVar.p, R.drawable.aa);
                gVar.f(uVar.d);
                gVar.c(qVar.y(R.string.a8), R.drawable.d2);
                gVar.h.add(new c.c.a.a4.d(qVar.y(R.string.d0), R.drawable.e2, !uVar.h.isEmpty() && uVar.f));
                gVar.c(qVar.y(uVar.f ? R.string.bq : R.string.c0), uVar.f ? R.drawable.cw : R.drawable.dj);
                gVar.c(qVar.y(R.string.hn), R.drawable.dm);
                gVar.c(qVar.y(R.string.ay), R.drawable.cr);
                gVar.c(qVar.y(R.string.bt), R.drawable.cx);
                gVar.e(new c.a() { // from class: c.c.a.x3.i0.k
                    @Override // c.c.a.a4.c.a
                    public final void a(int i2) {
                        StringBuilder sb;
                        String str;
                        q qVar2 = q.this;
                        u uVar2 = uVar;
                        c.c.a.a4.g gVar2 = gVar;
                        qVar2.l0 = uVar2;
                        String str2 = null;
                        if (i2 == 0) {
                            c.c.a.a4.g gVar3 = new c.c.a.a4.g(qVar2.h(), true);
                            gVar3.d(uVar2.p, R.drawable.aa);
                            gVar3.f(uVar2.d);
                            gVar3.a(qVar2.y(R.string.es), uVar2.f2018c);
                            String y = qVar2.y(R.string.f9);
                            long j = uVar2.f2017b;
                            try {
                                if (j >= 1073741824) {
                                    sb = new StringBuilder();
                                    sb.append(String.format("%.2f", Float.valueOf(j / 1.0737418E9f)));
                                    str = " GB";
                                } else if (j >= 1048576) {
                                    sb = new StringBuilder();
                                    sb.append(String.format("%.2f", Float.valueOf(j / 1048576.0f)));
                                    str = " MB";
                                } else if (j >= 1024) {
                                    sb = new StringBuilder();
                                    sb.append(String.format("%.2f", Float.valueOf(j / 1024.0f)));
                                    str = " KB";
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(String.format("%.0f", Float.valueOf(j)));
                                    str = " B";
                                }
                                sb.append(str);
                                str2 = sb.toString();
                            } catch (Exception unused) {
                            }
                            gVar3.a(y, str2);
                            gVar3.a(qVar2.y(R.string.f_), uVar2.i);
                            gVar3.a(qVar2.y(R.string.hd), qVar2.y(uVar2.g ? R.string.i4 : R.string.e9));
                            gVar3.a(qVar2.y(R.string.d4), String.valueOf(uVar2.j));
                            gVar3.a(qVar2.y(R.string.hf), String.valueOf(uVar2.k));
                            gVar3.a(qVar2.y(R.string.ce), new SimpleDateFormat().format(new Date(uVar2.l)));
                            gVar3.a(qVar2.y(R.string.cy), new SimpleDateFormat().format(new Date(uVar2.m)));
                            gVar3.a(qVar2.y(R.string.d3), uVar2.h);
                            String y2 = qVar2.y(R.string.eg);
                            gVar3.g.setVisibility(0);
                            gVar3.g.setText(y2);
                            gVar3.g.setOnClickListener(new c.c.a.a4.f(gVar3));
                            gVar3.g();
                        } else if (i2 == 1) {
                            r3 r3Var = qVar2.j0;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(qVar2.W);
                            sb2.append("shell am start -n ");
                            sb2.append(uVar2.f2018c);
                            sb2.append("/");
                            sb2.append(uVar2.h);
                            sb2.append(" 2>&1;echo $?");
                            c.a.a.a.a.g(sb2, qVar2.m0, r3Var);
                        } else if (i2 == 2) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(qVar2.y(R.string.h8));
                            sb3.append(qVar2.y(uVar2.f ? R.string.bp : R.string.bz));
                            sb3.append(qVar2.y(R.string.hh));
                            String sb4 = sb3.toString();
                            if (uVar2.f && uVar2.g) {
                                str2 = qVar2.y(R.string.af);
                            }
                            qVar2.L0(sb4, str2, new r(qVar2, uVar2));
                        } else if (i2 == 3) {
                            c.c.a.a4.h hVar = new c.c.a.a4.h(qVar2.h());
                            hVar.e(uVar2.g ? "该应用为系统应用，请谨慎卸载" : qVar2.y(R.string.hb));
                            String y3 = qVar2.y(R.string.cx);
                            hVar.d.setVisibility(0);
                            hVar.d.setText(y3);
                            hVar.d.setChecked(false);
                            hVar.d.setOnClickListener(null);
                            hVar.b(qVar2.y(R.string.aq));
                            hVar.c(qVar2.y(R.string.hn));
                            hVar.e.setOnClickListener(new s(qVar2, hVar, uVar2));
                            hVar.f1795a.show();
                        } else if (i2 == 4) {
                            c.c.a.a4.h hVar2 = new c.c.a.a4.h(qVar2.h());
                            hVar2.e(qVar2.y(R.string.h9));
                            hVar2.a(qVar2.y(R.string.bf));
                            hVar2.b(qVar2.y(R.string.aq));
                            hVar2.c(qVar2.y(R.string.eg));
                            hVar2.e.setOnClickListener(new t(qVar2, uVar2, hVar2));
                            hVar2.f1795a.show();
                        } else if (i2 == 5) {
                            String[] strArr = qVar2.v0;
                            strArr[0] = uVar2.f2016a;
                            strArr[1] = uVar2.f2018c;
                            Intent intent = new Intent(qVar2.h(), (Class<?>) FilePickerActivity.class);
                            intent.putExtra("picker_mode", 2);
                            qVar2.F0(intent, 2);
                        }
                        gVar2.f1793b.dismiss();
                    }
                });
                gVar.g();
            }
        });
        bVar.t.setOnLongClickListener(new View.OnLongClickListener() { // from class: c.c.a.x3.i0.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                o oVar = o.this;
                o.b bVar2 = bVar;
                Objects.requireNonNull(oVar);
                bVar2.e();
                Objects.requireNonNull(oVar.d);
                return true;
            }
        });
        return bVar;
    }
}

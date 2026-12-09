package c.c.a.x3.k0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.didjdk.adbhelper.R;
import java.util.List;

/* loaded from: classes.dex */
public class q extends RecyclerView.g<b> {

    /* renamed from: c, reason: collision with root package name */
    public List<v> f2053c;
    public a d;
    public boolean e = false;

    public interface a {
    }

    public static class b extends RecyclerView.d0 {
        public View t;
        public ImageView u;
        public TextView v;
        public TextView w;
        public TextView x;
        public CheckBox y;

        public b(View view) {
            super(view);
            this.t = view;
            this.u = (ImageView) view.findViewById(R.id.gn);
            this.v = (TextView) view.findViewById(R.id.pr);
            this.w = (TextView) view.findViewById(R.id.ps);
            this.x = (TextView) view.findViewById(R.id.pt);
            this.y = (CheckBox) view.findViewById(R.id.cl);
        }
    }

    public q(List<v> list, a aVar) {
        this.f2053c = list;
        this.d = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f2053c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void e(b bVar, int i) {
        b bVar2 = bVar;
        v vVar = this.f2053c.get(i);
        bVar2.u.setImageResource(vVar.o);
        bVar2.v.setText(vVar.i);
        bVar2.w.setText(vVar.k);
        bVar2.x.setText(vVar.g + " " + vVar.h);
        bVar2.y.setChecked(vVar.r);
        bVar2.y.setVisibility(this.e ? 0 : 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public b f(ViewGroup viewGroup, int i) {
        b bVar = new b(c.a.a.a.a.b(viewGroup, R.layout.bp, viewGroup, false));
        bVar.t.setOnClickListener(new n(this, bVar));
        bVar.t.setOnLongClickListener(new o(this, bVar));
        bVar.y.setOnClickListener(new p(this, bVar));
        return bVar;
    }
}

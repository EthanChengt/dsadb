package c.c.a.x3.m0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.didjdk.adbhelper.R;
import java.util.List;

/* loaded from: classes.dex */
public class x extends RecyclerView.g<RecyclerView.d0> {

    /* renamed from: c, reason: collision with root package name */
    public List<y> f2130c;
    public Context d;

    public class a extends RecyclerView.d0 {
        public View t;
        public ImageView u;
        public TextView v;
        public TextView w;
        public Switch x;

        public a(x xVar, View view) {
            super(view);
            this.t = view.findViewById(R.id.ck);
            this.u = (ImageView) view.findViewById(R.id.r5);
            this.v = (TextView) view.findViewById(R.id.r8);
            this.w = (TextView) view.findViewById(R.id.r7);
            this.x = (Switch) view.findViewById(R.id.r6);
        }
    }

    public x(Context context, List<y> list) {
        this.d = context;
        this.f2130c = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f2130c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void e(RecyclerView.d0 d0Var, int i) {
        y yVar = this.f2130c.get(i);
        a aVar = (a) d0Var;
        c.b.a.b.e(this.d).o(Integer.valueOf(yVar.f2131a)).x(aVar.u);
        aVar.v.setText(yVar.f2132b);
        aVar.w.setText(yVar.f2133c);
        aVar.x.setVisibility(yVar.d ? 0 : 8);
        aVar.x.setChecked(yVar.e);
        aVar.x.setOnCheckedChangeListener(yVar.g);
        aVar.t.setOnClickListener(yVar.f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public RecyclerView.d0 f(ViewGroup viewGroup, int i) {
        return new a(this, c.a.a.a.a.b(viewGroup, R.layout.bt, viewGroup, false));
    }
}

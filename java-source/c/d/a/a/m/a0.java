package c.d.a.a.m;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.didjdk.adbhelper.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public class a0 extends RecyclerView.g<a> {

    /* renamed from: c, reason: collision with root package name */
    public final g<?> f2303c;

    public static class a extends RecyclerView.d0 {
        public final TextView t;

        public a(TextView textView) {
            super(textView);
            this.t = textView;
        }
    }

    public a0(g<?> gVar) {
        this.f2303c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f2303c.Y.f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void e(a aVar, int i) {
        a aVar2 = aVar;
        int i2 = this.f2303c.Y.f2298b.e + i;
        String string = aVar2.t.getContext().getString(R.string.dn);
        aVar2.t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        aVar2.t.setContentDescription(String.format(string, Integer.valueOf(i2)));
        c cVar = this.f2303c.b0;
        Calendar m = c.d.a.a.a.m();
        b bVar = m.get(1) == i2 ? cVar.f : cVar.d;
        Iterator<Long> it = this.f2303c.X.i().iterator();
        while (it.hasNext()) {
            m.setTimeInMillis(it.next().longValue());
            if (m.get(1) == i2) {
                bVar = cVar.e;
            }
        }
        bVar.b(aVar2.t);
        aVar2.t.setOnClickListener(new z(this, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a f(ViewGroup viewGroup, int i) {
        return new a((TextView) c.a.a.a.a.b(viewGroup, R.layout.cd, viewGroup, false));
    }

    public int i(int i) {
        return i - this.f2303c.Y.f2298b.e;
    }
}

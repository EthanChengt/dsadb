package c.d.a.a.m;

import android.widget.BaseAdapter;
import java.util.Calendar;

/* loaded from: classes.dex */
public class t extends BaseAdapter {
    public static final int f = c.d.a.a.a.n().getMaximum(4);

    /* renamed from: b, reason: collision with root package name */
    public final s f2336b;

    /* renamed from: c, reason: collision with root package name */
    public final d<?> f2337c;
    public c d;
    public final a e;

    public t(s sVar, d<?> dVar, a aVar) {
        this.f2336b = sVar;
        this.f2337c = dVar;
        this.e = aVar;
    }

    public int a() {
        return this.f2336b.m();
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < this.f2336b.m() || i > c()) {
            return null;
        }
        s sVar = this.f2336b;
        int m = (i - sVar.m()) + 1;
        Calendar j = c.d.a.a.a.j(sVar.f2334b);
        j.set(5, m);
        return Long.valueOf(j.getTimeInMillis());
    }

    public int c() {
        return (this.f2336b.m() + this.f2336b.g) - 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return a() + this.f2336b.g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f2336b.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d9  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View getView(int r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.a.a.m.t.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}

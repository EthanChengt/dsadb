package c.d.a.a.m;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.didjdk.adbhelper.R;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public class f extends BaseAdapter {
    public static final int e;

    /* renamed from: b, reason: collision with root package name */
    public final Calendar f2311b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2312c;
    public final int d;

    static {
        e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public f() {
        Calendar n = c.d.a.a.a.n();
        this.f2311b = n;
        this.f2312c = n.getMaximum(7);
        this.d = n.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2312c;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        int i2 = this.f2312c;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.d;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) c.a.a.a.a.b(viewGroup, R.layout.c6, viewGroup, false);
        }
        Calendar calendar = this.f2311b;
        int i2 = i + this.d;
        int i3 = this.f2312c;
        if (i2 > i3) {
            i2 -= i3;
        }
        calendar.set(7, i2);
        textView.setText(this.f2311b.getDisplayName(7, e, Locale.getDefault()));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.di), this.f2311b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}

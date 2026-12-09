package c.c.a.x3.m0;

import android.view.View;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public int f2131a;

    /* renamed from: b, reason: collision with root package name */
    public String f2132b;

    /* renamed from: c, reason: collision with root package name */
    public String f2133c;
    public boolean d = false;
    public boolean e;
    public View.OnClickListener f;
    public CompoundButton.OnCheckedChangeListener g;

    public y(String str) {
        this.f2132b = str;
    }

    public y(String str, String str2, int i, View.OnClickListener onClickListener) {
        this.f2132b = str;
        this.f2131a = i;
        this.f2133c = str2;
        this.f = onClickListener;
    }
}

package c.c.a.z3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class d extends TimerTask {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2189b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2190c;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f2190c.setFocusable(true);
            d.this.f2190c.setFocusableInTouchMode(true);
            d.this.f2190c.requestFocus();
            ((InputMethodManager) d.this.f2190c.getContext().getSystemService("input_method")).showSoftInput(d.this.f2190c, 0);
        }
    }

    public d(Context context, View view) {
        this.f2189b = context;
        this.f2190c = view;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        ((Activity) this.f2189b).runOnUiThread(new a());
    }
}

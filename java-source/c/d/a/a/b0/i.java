package c.d.a.a.b0;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public class i implements View.OnTouchListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f2216b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f2217c;

    public i(h hVar, AutoCompleteTextView autoCompleteTextView) {
        this.f2217c = hVar;
        this.f2216b = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.f2217c.h()) {
                this.f2217c.g = false;
            }
            h.f(this.f2217c, this.f2216b);
            view.performClick();
        }
        return false;
    }
}

package c.d.a.a.r;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* loaded from: classes.dex */
public class a extends b.h.j.a {
    public final /* synthetic */ CheckableImageButton d;

    public a(CheckableImageButton checkableImageButton) {
        this.d = checkableImageButton;
    }

    @Override // b.h.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f819a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.d.isChecked());
    }

    @Override // b.h.j.a
    public void d(View view, b.h.j.w.b bVar) {
        this.f819a.onInitializeAccessibilityNodeInfo(view, bVar.f853a);
        bVar.f853a.setCheckable(this.d.e);
        bVar.f853a.setChecked(this.d.isChecked());
    }
}

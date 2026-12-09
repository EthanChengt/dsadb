package b.h.j.w;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: b, reason: collision with root package name */
    public final int f851b;

    /* renamed from: c, reason: collision with root package name */
    public final b f852c;
    public final int d;

    public a(int i, b bVar, int i2) {
        this.f851b = i;
        this.f852c = bVar;
        this.d = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f851b);
        b bVar = this.f852c;
        bVar.f853a.performAction(this.d, bundle);
    }
}

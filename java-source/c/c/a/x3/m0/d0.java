package c.c.a.x3.m0;

import android.view.View;
import android.widget.EditText;

/* loaded from: classes.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditText f2100b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EditText f2101c;
    public final /* synthetic */ EditText d;
    public final /* synthetic */ b.b.c.i e;
    public final /* synthetic */ z f;

    public d0(z zVar, EditText editText, EditText editText2, EditText editText3, b.b.c.i iVar) {
        this.f = zVar;
        this.f2100b = editText;
        this.f2101c = editText2;
        this.d = editText3;
        this.e = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f.Z.c(this.f.W + "shell settings put global window_animation_scale " + this.f2100b.getText().toString() + ";" + this.f.W + "shell settings put global transition_animation_scale " + this.f2101c.getText().toString() + ";" + this.f.W + "shell settings put global animator_duration_scale " + this.d.getText().toString() + ";echo " + this.f.i0);
        this.e.dismiss();
    }
}

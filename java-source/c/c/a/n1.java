package c.c.a;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.didjdk.adbhelper.RemoteActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class n1 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f1894b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ConstraintLayout constraintLayout = this.f1894b;
        int i = RemoteActivity.V;
        constraintLayout.setVisibility(constraintLayout.getVisibility() == 8 ? 0 : 8);
    }
}

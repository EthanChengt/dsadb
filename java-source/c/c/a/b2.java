package c.c.a;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.R;
import com.didjdk.adbhelper.UnlockActivity;
import java.util.Objects;
import java.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class b2 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnlockActivity f1810b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final UnlockActivity unlockActivity = this.f1810b;
        if (unlockActivity.q) {
            i.a aVar = new i.a(unlockActivity);
            View inflate = View.inflate(unlockActivity, R.layout.b2, null);
            ((TextView) inflate.findViewById(R.id.dn)).setText(b.s.m.x(unlockActivity));
            final EditText editText = (EditText) inflate.findViewById(R.id.h4);
            AlertController.b bVar = aVar.f303a;
            bVar.d = "解锁高级功能";
            bVar.o = inflate;
            bVar.g = "解锁";
            bVar.h = null;
            bVar.i = "取消";
            bVar.j = null;
            final b.b.c.i a2 = aVar.a();
            a2.show();
            String string = b.s.j.a(unlockActivity).getString("payment", "");
            editText.setText(string);
            editText.setSelection(string.length());
            new Timer().schedule(new c.c.a.z3.d(unlockActivity, editText), 200L);
            AlertController alertController = a2.d;
            Objects.requireNonNull(alertController);
            alertController.o.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.n2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    final UnlockActivity unlockActivity2 = UnlockActivity.this;
                    EditText editText2 = editText;
                    final b.b.c.i iVar = a2;
                    Objects.requireNonNull(unlockActivity2);
                    final String trim = editText2.getText().toString().replace(" ", "").trim();
                    if (trim.length() < 20 || !unlockActivity2.q) {
                        return;
                    }
                    b.s.j.a(unlockActivity2).edit().putString("payment", trim).apply();
                    new Thread(new Runnable() { // from class: c.c.a.m2
                        @Override // java.lang.Runnable
                        public final native void run();
                    }).start();
                }
            });
        }
    }
}

package c.c.a;

import android.view.View;
import com.didjdk.adbhelper.ConnectActivity;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity.c f1843b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1844c;

    public /* synthetic */ h(ConnectActivity.c cVar, String str) {
        this.f1843b = cVar;
        this.f1844c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ConnectActivity.c cVar = this.f1843b;
        String str = this.f1844c;
        Iterator<String> it = ConnectActivity.this.O.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                it.remove();
            }
        }
        ConnectActivity.this.O.size();
        ConnectActivity.this.N.notifyDataSetChanged();
    }
}

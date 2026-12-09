package c.c.a;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.didjdk.adbhelper.ConnectActivity;
import com.didjdk.adbhelper.MainActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class p implements AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1902b;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ConnectActivity connectActivity = this.f1902b;
        c.c.a.w3.a aVar = connectActivity.E.get(i);
        if (aVar.f1958b.equals(connectActivity.t.a("smWBkeFv"))) {
            connectActivity.H = aVar;
            connectActivity.z();
            Intent intent = new Intent(connectActivity, (Class<?>) MainActivity.class);
            intent.putExtra("ADB", connectActivity.w + "-t " + connectActivity.H.d + " ");
            intent.putExtra("deviceFromUSB", connectActivity.H.f1957a.equals(connectActivity.r));
            intent.putExtra("model", connectActivity.H.f1959c);
            intent.putExtra("address", connectActivity.H.f1957a.equals(connectActivity.r) ? "USB" : connectActivity.H.f1957a);
            connectActivity.startActivityForResult(intent, 1);
        }
    }
}

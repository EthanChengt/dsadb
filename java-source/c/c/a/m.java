package c.c.a;

import android.app.ProgressDialog;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.ConnectActivity;
import com.didjdk.adbhelper.R;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1881b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1882c;
    public final /* synthetic */ String d;
    public final /* synthetic */ ProgressDialog e;

    public /* synthetic */ m(ConnectActivity connectActivity, String str, String str2, ProgressDialog progressDialog) {
        this.f1881b = connectActivity;
        this.f1882c = str;
        this.d = str2;
        this.e = progressDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final ConnectActivity connectActivity = this.f1881b;
        final String str = this.f1882c;
        final String str2 = this.d;
        final ProgressDialog progressDialog = this.e;
        Objects.requireNonNull(connectActivity);
        final ArrayList arrayList = new ArrayList();
        final int[] iArr = {0};
        for (int i = 1; i <= 255; i++) {
            try {
                Thread.sleep(5L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            final int i2 = i;
            new Thread(new Runnable() { // from class: c.c.a.j
                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb;
                    ConnectActivity connectActivity2 = ConnectActivity.this;
                    String str3 = str;
                    int i3 = i2;
                    String str4 = str2;
                    List list = arrayList;
                    int[] iArr2 = iArr;
                    Objects.requireNonNull(connectActivity2);
                    Socket socket = new Socket();
                    try {
                        socket.connect(new InetSocketAddress(c.a.a.a.a.l(str3, i3), 5555), 1000);
                        if (str4.equals(str3 + i3)) {
                            sb = new StringBuilder();
                            sb.append(str3);
                            sb.append(i3);
                            sb.append(connectActivity2.getString(R.string.hi));
                        } else {
                            sb = new StringBuilder();
                            sb.append(str3);
                            sb.append(i3);
                        }
                        list.add(sb.toString());
                        socket.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    iArr2[0] = iArr2[0] + 1;
                }
            }).start();
        }
        while (iArr[0] < 255) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        connectActivity.runOnUiThread(new Runnable() { // from class: c.c.a.s
            @Override // java.lang.Runnable
            public final void run() {
                ConnectActivity connectActivity2 = ConnectActivity.this;
                List list = arrayList;
                ProgressDialog progressDialog2 = progressDialog;
                Objects.requireNonNull(connectActivity2);
                if (list.size() <= 0) {
                    progressDialog2.dismiss();
                    b.s.m.H(connectActivity2, connectActivity2.getString(R.string.e_));
                    return;
                }
                String[] strArr = (String[]) list.toArray(new String[0]);
                progressDialog2.dismiss();
                i.a aVar = new i.a(connectActivity2);
                aVar.f303a.d = connectActivity2.getString(R.string.cg);
                ArrayAdapter arrayAdapter = new ArrayAdapter(connectActivity2, android.R.layout.simple_list_item_1, strArr);
                a3 a3Var = new a3(connectActivity2, strArr);
                AlertController.b bVar = aVar.f303a;
                bVar.m = arrayAdapter;
                bVar.n = a3Var;
                aVar.a().show();
            }
        });
    }
}

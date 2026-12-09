package c.c.a;

import android.content.DialogInterface;
import android.text.Html;
import android.text.Spanned;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.ConnectActivity;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Objects;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1873b;

    @Override // java.lang.Runnable
    public final void run() {
        HttpsURLConnection httpsURLConnection;
        BufferedReader bufferedReader;
        final ConnectActivity connectActivity = this.f1873b;
        Objects.requireNonNull(connectActivity);
        BufferedReader bufferedReader2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL("https://didjdk.github.io/adbhelper/privacy_policy.html").openConnection();
            try {
                try {
                    httpsURLConnection.setRequestMethod("GET");
                    httpsURLConnection.setConnectTimeout(5000);
                    httpsURLConnection.setReadTimeout(5000);
                    bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            httpsURLConnection = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else {
                    sb.append(readLine);
                }
            }
            final String sb2 = sb.toString();
            connectActivity.runOnUiThread(new Runnable() { // from class: c.c.a.x
                @Override // java.lang.Runnable
                public final void run() {
                    final ConnectActivity connectActivity2 = ConnectActivity.this;
                    String str = sb2;
                    Objects.requireNonNull(connectActivity2);
                    i.a aVar = new i.a(connectActivity2);
                    aVar.f303a.d = "用户协议和隐私政策";
                    Spanned fromHtml = Html.fromHtml(str);
                    AlertController.b bVar = aVar.f303a;
                    bVar.f = fromHtml;
                    bVar.i = "不同意";
                    bVar.j = null;
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: c.c.a.d
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            b.s.j.a(ConnectActivity.this).edit().putBoolean("accept_policy", true).apply();
                        }
                    };
                    bVar.g = "同意并继续";
                    bVar.h = onClickListener;
                    aVar.h();
                }
            });
            try {
                bufferedReader.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader2 = bufferedReader;
            e.printStackTrace();
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            if (httpsURLConnection == null) {
                return;
            }
            httpsURLConnection.disconnect();
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            if (httpsURLConnection == null) {
                throw th;
            }
            httpsURLConnection.disconnect();
            throw th;
        }
        httpsURLConnection.disconnect();
    }
}

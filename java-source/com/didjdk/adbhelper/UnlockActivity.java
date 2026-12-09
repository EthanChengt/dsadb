package com.didjdk.adbhelper;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import b.b.c.j;
import java.security.cert.X509Certificate;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class UnlockActivity extends j {
    public static final /* synthetic */ int y = 0;
    public boolean q = false;
    public String r;
    public String s;
    public String t;
    public TextView u;
    public View v;
    public View w;
    public View x;

    public class a implements X509TrustManager {
        public a(UnlockActivity unlockActivity) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public native void checkClientTrusted(X509Certificate[] x509CertificateArr, String str);

        @Override // javax.net.ssl.X509TrustManager
        public native void checkServerTrusted(X509Certificate[] x509CertificateArr, String str);

        @Override // javax.net.ssl.X509TrustManager
        public native X509Certificate[] getAcceptedIssuers();
    }

    @Override // b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native boolean onOptionsItemSelected(MenuItem menuItem);

    public final native String x(String str);

    public final native void y(String str);

    public final native void z(HttpsURLConnection httpsURLConnection);
}

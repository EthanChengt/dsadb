package c.c.a;

import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.view.View;
import com.didjdk.adbhelper.ConnectActivity;
import com.didjdk.adbhelper.R;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectActivity f1836b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ConnectActivity connectActivity = this.f1836b;
        if (((ConnectivityManager) connectActivity.getSystemService("connectivity")).getNetworkInfo(1).isConnected()) {
            int ipAddress = ((WifiManager) connectActivity.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getIpAddress();
            str = (ipAddress & 255) + "." + ((ipAddress >> 8) & 255) + "." + ((ipAddress >> 16) & 255) + "." + ((ipAddress >> 24) & 255);
        } else {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                loop0: while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        nextElement.getHostAddress();
                        if (nextElement.getHostAddress().matches("192\\..+")) {
                            str = nextElement.getHostAddress();
                            break loop0;
                        }
                    }
                }
            } catch (SocketException e) {
                e.printStackTrace();
            }
            str = "";
            if (str.isEmpty()) {
                b.s.m.H(connectActivity, connectActivity.getString(R.string.i1));
                return;
            }
        }
        connectActivity.C(str);
    }
}

package c.c.a;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import com.didjdk.adbhelper.ConnectActivity;

/* loaded from: classes.dex */
public class d3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UsbDeviceConnection f1822b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UsbInterface f1823c;
    public final /* synthetic */ ConnectActivity d;

    public d3(ConnectActivity connectActivity, UsbDeviceConnection usbDeviceConnection, UsbInterface usbInterface) {
        this.d = connectActivity;
        this.f1822b = usbDeviceConnection;
        this.f1823c = usbInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            ConnectActivity connectActivity = this.d;
            if (connectActivity.K) {
                connectActivity.x.sendEmptyMessage(0);
                ConnectActivity connectActivity2 = this.d;
                connectActivity2.P = new v3(this.f1822b, this.f1823c, connectActivity2);
                ConnectActivity connectActivity3 = this.d;
                connectActivity3.F = connectActivity3.r;
                return;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

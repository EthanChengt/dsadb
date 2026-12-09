package com.didjdk.adbhelper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import b.b.c.j;
import c.c.a.r3;
import c.c.a.v3;
import c.c.a.z3.f;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FastbootActivity extends j {
    public static final /* synthetic */ int e0 = 0;
    public TextView A;
    public TextView B;
    public ImageView C;
    public ImageView D;
    public TextView E;
    public TextView F;
    public Spinner G;
    public Button H;
    public Button I;
    public TextView J;
    public ProgressBar K;
    public TextView L;
    public boolean M;
    public TextView N;
    public Button O;
    public EditText P;
    public ArrayList<String> Q;
    public r3 R;
    public StringBuilder S;
    public String T;
    public String U;
    public UsbDevice V;
    public UsbManager W;
    public UsbDeviceConnection X;
    public v3 Y;
    public InputStream Z;
    public OutputStream a0;
    public final BroadcastReceiver b0;
    public final Handler c0;
    public boolean d0;
    public final String q = c.a.a.a.a.j();
    public final String r = c.a.a.a.a.j();
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public View x;
    public View y;
    public TextView z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public class b extends Thread {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ UsbDevice f2478b;

        public b(UsbDevice usbDevice) {
            this.f2478b = usbDevice;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public native void run();
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public native void onReceive(Context context, Intent intent);
    }

    public class e extends Handler {
        public e() {
        }

        @Override // android.os.Handler
        public native void handleMessage(Message message);
    }

    public FastbootActivity() {
        new f().toString();
        this.s = true;
        this.t = false;
        this.u = true;
        this.v = false;
        this.w = false;
        this.M = false;
        this.Q = new ArrayList<>();
        this.b0 = new d();
        this.c0 = new e();
    }

    public static native boolean x(FastbootActivity fastbootActivity, UsbDevice usbDevice, UsbInterface usbInterface);

    public native void A();

    public final native boolean B(UsbDevice usbDevice);

    public final native void C();

    public native void D();

    public final native void E(byte[] bArr, int i);

    @Override // b.m.b.e, android.app.Activity
    public native void onActivityResult(int i, int i2, Intent intent);

    @Override // b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native boolean onCreateOptionsMenu(Menu menu);

    @Override // b.b.c.j, b.m.b.e, android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native boolean onOptionsItemSelected(MenuItem menuItem);

    @Override // b.m.b.e, android.app.Activity, b.h.b.a.b
    public native void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);

    public native void y(UsbDevice usbDevice);

    public final native SpannableString z(String str, int i);
}

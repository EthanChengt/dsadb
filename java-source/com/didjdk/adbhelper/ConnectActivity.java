package com.didjdk.adbhelper;

import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import c.c.a.r3;
import c.c.a.v3;
import c.c.a.y2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ConnectActivity extends y2 {
    public static final String U = c.a.a.a.a.j();
    public static final String V = c.a.a.a.a.j();
    public static final String W = c.a.a.a.a.j();
    public static final String X = c.a.a.a.a.j();
    public static final String Y = c.a.a.a.a.j();
    public ProgressDialog B;
    public String G;
    public c.c.a.w3.a H;
    public r3 I;
    public r3 J;
    public TextView L;
    public b M;
    public c N;
    public List<String> O;
    public v3 P;
    public UsbDevice Q;
    public UsbManager R;
    public IntentFilter S;
    public SharedPreferences q;
    public String r;
    public String s;
    public c.c.a.z3.a t;
    public String w;
    public Handler x;
    public AutoCompleteTextView z;
    public boolean u = false;
    public int v = 5037;
    public int y = 0;
    public boolean A = false;
    public final StringBuilder C = new StringBuilder();
    public final StringBuilder D = new StringBuilder();
    public final ArrayList<c.c.a.w3.a> E = new ArrayList<>();
    public String F = "null";
    public boolean K = false;
    public final BroadcastReceiver T = new d();

    public class a extends Thread {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ UsbDevice f2470b;

        public a(UsbDevice usbDevice) {
            this.f2470b = usbDevice;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public native void run();
    }

    public class b extends ArrayAdapter<c.c.a.w3.a> {

        /* renamed from: b, reason: collision with root package name */
        public final int f2472b;

        public b(Context context, int i, List<c.c.a.w3.a> list) {
            super(context, i, list);
            this.f2472b = i;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public native View getView(int i, View view, ViewGroup viewGroup);
    }

    public class c extends ArrayAdapter<String> {

        /* renamed from: b, reason: collision with root package name */
        public final int f2474b;

        public c(Context context, int i, List<String> list) {
            super(context, i, list);
            this.f2474b = i;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public native View getView(int i, View view, ViewGroup viewGroup);
    }

    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public native void onReceive(Context context, Intent intent);
    }

    public static native boolean x(ConnectActivity connectActivity, UsbDevice usbDevice, UsbInterface usbInterface);

    public final native boolean A(UsbDevice usbDevice);

    public final native void B();

    public final native void C(String str);

    @Override // b.m.b.e, android.app.Activity
    public native void onActivityResult(int i, int i2, Intent intent);

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // c.c.a.y2, b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native boolean onCreateOptionsMenu(Menu menu);

    @Override // c.c.a.y2, b.b.c.j, b.m.b.e, android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native boolean onOptionsItemSelected(MenuItem menuItem);

    @Override // b.m.b.e, android.app.Activity
    public native void onResume();

    @Override // b.b.c.j, b.m.b.e, android.app.Activity
    public native void onStop();

    public final native void y(UsbDevice usbDevice);

    public final native void z();
}

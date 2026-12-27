package com.didjdk.adbhelper;

import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import c.c.a.y2;

/**
 * ConnectActivity 的 native 方法全部改成 Java 实现；方法体在 ConnectImpl（原因见那里的注释）。
 *
 * 静态常量 U/V/W/X/Y 保留声明：ConnectImpl 里引用了它们，合并时原类的字段仍然生效，
 * 这里只用于编译。
 */
public class ConnectActivity extends c.c.a.y2 {

    public static final String U = AdbRef.j();
    public static final String V = AdbRef.j();
    public static final String W = AdbRef.j();
    public static final String X = AdbRef.j();
    public static final String Y = AdbRef.j();

    public boolean A;
    public ProgressDialog B;
    public String G;
    public c.c.a.w3.a H;
    public c.c.a.r3 I;
    public c.c.a.r3 J;
    public android.widget.TextView L;
    public ConnectActivity$b M;
    public ConnectActivity$c N;
    public java.util.List<String> O;
    public c.c.a.v3 P;
    public android.hardware.usb.UsbDevice Q;
    public android.hardware.usb.UsbManager R;
    public android.content.IntentFilter S;
    public android.content.BroadcastReceiver T;
    public java.util.ArrayList<c.c.a.w3.a> E;
    public android.content.SharedPreferences q;
    public String r;
    public String s;
    public c.c.a.z3.a t;
    public String w;
    public android.os.Handler x;
    public android.widget.AutoCompleteTextView z;
    public boolean u;
    public boolean K;
    public String F;
    public android.app.PendingIntent Rs;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ConnectImpl.onCreate(this, savedInstanceState);
    }
    public void onResume() {
        super.onResume();
        ConnectImpl.onResume(this);
    }
    public void onStop() {
        super.onStop();
        ConnectImpl.onStop(this);
    }
    public void onDestroy() {
        super.onDestroy();
        ConnectImpl.onDestroy(this);
    }
    public void onBackPressed() {
        // 不调 super：否则第一次按返回就直接退出。真正后退由 ConnectImpl 里的分发器完成
        ConnectImpl.onBackPressed(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        return ConnectImpl.onCreateOptionsMenu(this, menu);
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ConnectImpl.onActivityResult(this, requestCode, resultCode, data);
    }
    public boolean onOptionsItemSelected(MenuItem item) {
        return ConnectImpl.onOptionsItemSelected(this, item);
    }
    public boolean A(UsbDevice device) {
        return ConnectImpl.A(this, device);
    }

    public void B() {
        ConnectImpl.B(this);
    }

    public void C(String s) {
        ConnectImpl.C(this, s);
    }

    public void y(UsbDevice device) {
        ConnectImpl.y(this, device);
    }

    public void z() {
        ConnectImpl.z(this);
    }

    public static boolean x(ConnectActivity act, UsbDevice device, UsbInterface itf) {
        return ConnectImpl.x(act, device, itf);
    }
}

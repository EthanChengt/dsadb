package com.didjdk.adbhelper;

import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.text.Html;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;

import java.io.IOException;
import java.util.Objects;

import b.b.i.c1;
import c.c.a.r3;

public final class ConnectImpl {

    private ConnectImpl() {
    }

    static void onCreate(ConnectActivity act, Bundle savedInstanceState) {
        // super.* 由 ConnectActivity 的委托方法自己调，这里不重复

    c1.b = true;                                        // [高] 0x81230 静态布尔
    act.setContentView(0x7f0c001e);                               // [高] R.layout.a4

    Toolbar toolbar = (Toolbar) act.findViewById(0x7f090250);     // [高] R.id.pb
    act.w(toolbar);

    b.b.c.a actionBar = act.r();
    if (actionBar != null) {
        actionBar.n(false);
    }

    // 原始常量池 0x15b3f0 是 20 字节 "com.didjdk.adbhelper"。
    // 改应用 ID 为 adb.tool 时，so 里的常量和两处长度立即数（新建 byte[20] / SetByteArrayRegion 的 20）
    // 都已原位改成 8，两个 ABI 同改；这里按改后的实际值写。
    byte[] expectedPackage = new byte[]{'a', 'd', 'b', '.', 't', 'o', 'o', 'l'};

    act.q = act.getSharedPreferences("history", 0);              // [高]
    act.O = new java.util.ArrayList();

    String[] items = act.q.getString("history", "").split(",");
    for (int i = 0; i < items.length; i++) {
        if (!items[i].isEmpty()) {
            act.O.add(items[i]);
        }
    }

    act.t = new c.c.a.z3.a(2);                                     // [高] 0x82048
    act.t.b(act);

    if (!act.getPackageName().equals(
            new String(expectedPackage, java.nio.charset.StandardCharsets.UTF_8))) {
        c.c.a.v2.a();                                         // [高] 0x8238c
    }

    act.s = act.t.a("smWBkeFvo/zBcBMtm/WKVA==");            // [高]
    act.r = "localhost:5008";

    // ---- UI 绑定 ----
    act.z = (AutoCompleteTextView) act.findViewById(0x7f0900bf);  // R.id.eg
    act.z.addTextChangedListener(new c.c.a.z2(act));
    act.N = new ConnectActivity$c(act, act, 0x7f0c005a, act.O);   // R.layout.bq
    act.z.setAdapter(act.N);
    act.z.setThreshold(1);

    act.findViewById(0x7f0900f7).setOnClickListener(new c.c.a.i(act));   // R.id.fz
    ((ImageView) act.findViewById(0x7f09011b)).setOnClickListener(new c.c.a.g(act)); // R.id.gy
    ((Button) act.findViewById(0x7f090060)).setOnClickListener(new c.c.a.o(act));    // R.id.bw
    act.L = (TextView) act.findViewById(0x7f090288);             // R.id.qu

    act.M = new ConnectActivity$b(act, act, 0x7f0c0052, act.E);   // R.layout.bi
    ListView list = (ListView) act.findViewById(0x7f090150);      // R.id.id
    list.setAdapter(act.M);
    list.setOnItemClickListener(new c.c.a.p(act));

    Smu.C(act);
    act.runOnUiThread(new c.c.a.r(act));

    // ---- icons 目录 ----
    java.io.File icons = new java.io.File(act.getFilesDir(), "icons");
    if (icons.isDirectory()) icons.delete();
    if (!icons.exists()) icons.mkdir();

    // ---- 版本闸门 ----
    SharedPreferences sp = b.s.j.a(act);
    int version = sp.getInt("app_version", 0);                 // 默认值 0
    boolean force = version != 15;
    if (Smu.g(act, force, act.t.a("t2SV"), act.t.a("t2SV"))
            && Smu.g(act, force, act.t.a("pWOFm/Jzj6+Jbl4tig=="),
                    act.t.a("pWOFm/Jzj6+Jbl4tig=="))
            && b.s.m.h(act, force, 0x7f100003 /* R.raw.d */, act.t.a("pWWFjud4"))
            && b.s.m.h(act, force, 0x7f100000 /* R.raw.a */, act.t.a("tS6WiOk="))
            && Smu.g(act, force, "fastboot", "fastboot")) {
        sp.edit().putInt("app_version", 15).apply();
    }

    // ---- 两条命令通道 ----
    act.I = new r3(act);
    act.I.j = new Handler(new c.c.a.t(act));
    act.J = new r3(act);
    act.J.j = new Handler(new c.c.a.k(act));

    StringBuilder cmd1 = AdbRef.e("pm path adb.tool 2>/dev/null;echo ");
    cmd1.append(act.X);
    AdbRef.g(cmd1, act.X, act.J);

    act.w = act.t.a("t2SV2A==");

    StringBuilder cmd2 = new StringBuilder();
    cmd2.append(act.w).append("kill-server 2>&1;");
    cmd2.append(act.w).append("start-server 2>&1;echo ");
    AdbRef.g(cmd2, act.V, act.I);

    if (!sp.getBoolean("accept_policy", false)) {
        new Thread(new c.c.a.l(act)).start();
    }

    act.x = new Handler(new c.c.a.y(act));

    act.S = new IntentFilter();
    act.S.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
    act.S.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
    act.S.addAction("com.didjdk.adbhelper.usb.permission");

    act.R = (UsbManager) act.getSystemService("usb");

    // ---- 入口一：Intent 带 device ----
    UsbDevice device = (UsbDevice) act.getIntent().getParcelableExtra("device");
    if (device != null) {
        act.A(device);
        act.y(device);
        return;
    }

    // ---- 入口二：遍历当前设备 ----
    if (act.R != null) {
        for (String key : act.R.getDeviceList().keySet()) {
            UsbDevice d = (UsbDevice) act.R.getDeviceList().get(key);
            if (!act.A(d)) {                                      // 见 act.A() 的说明
                return;
            }
            act.x.sendEmptyMessage(0);
            if (!act.R.hasPermission(d)) {
                PendingIntent pi = PendingIntent.getBroadcast(act.getApplicationContext(), 0,
                        new Intent("com.didjdk.adbhelper.usb.permission"), 0);
                act.R.requestPermission(d, pi);
                return;
            }
            act.y(d);
        }
    }
    }

    static void onResume(ConnectActivity act) {
        // super.* 由 ConnectActivity 的委托方法自己调，这里不重复
    act.u = true;                                            // [高] 0x9ed4c
    if (act.K) {                                             // [高] 0x9edb8 GetBooleanField K
        // 拼  adb 路径 + 服务器地址  交给同一个执行器
        StringBuilder sb = new StringBuilder();
        sb.append(act.w).append(act.s);
        AdbRef.g(sb, act.W, act.I);
    }
    new Handler().postDelayed(new c.c.a.u(act), 2000);       // [高] 0x9f3fc
    }

    static void onStop(ConnectActivity act) {
        // super.* 由 ConnectActivity 的委托方法自己调，这里不重复
    act.u = false;                                           // [高] 0xa0e88
    act.B();                                                      // [高] 0xa0ef4 存历史
    }

    static void onDestroy(ConnectActivity act) {
        // super.* 由 ConnectActivity 的委托方法自己调，这里不重复

    act.unregisterReceiver(act.T);                               // [高] 0x93c28

    // 删除 act.getFilesDir()/t.a("pWWFjud4")，密钥文件
    java.io.File f = new java.io.File(act.getFilesDir().getAbsolutePath(), act.t.a("pWWFjud4"));
    f.delete();                                               // [高] 0x93f80

    Smu.c(act);                                            // [高] 0x93fec
    android.os.Process.killProcess(android.os.Process.myPid());   // [高] 0x940cc 退出即自杀
    }

    static void onBackPressed(ConnectActivity act) {
    act.B();                                                      // [中] 0x7f24c 先存历史
    if (act.A) {                                             // [高] 0x7f1d8 GetBooleanField A
        act.f.a();                                           // [高] 0x7f328 真后退（OnBackPressedDispatcher）
        return;
    }
    act.A = true;                                            // [高] 0x7f39c
    Smu.H(act, act.getString(0x7f11005b));                     // [高] Toast("再按一次退出程序")
    new Handler().postDelayed(new c.c.a.n(act), 2000);       // [高] 0x7f684，2 秒后重置 A
    }

    static boolean onCreateOptionsMenu(ConnectActivity act, Menu menu) {
    act.getMenuInflater().inflate(0x7f0d0006, menu);              // [高] R.menu.g
    return true;                                              // [中] 返回值由 0x92e94 的常量决定
    }

    static void onActivityResult(ConnectActivity act, int requestCode, int resultCode, Intent data) {
        // super.* 由 ConnectActivity 的委托方法自己调，这里不重复
    }

    static boolean onOptionsItemSelected(ConnectActivity act, MenuItem item) {
    int id = item.getItemId();

    // 源码里写的是 `switch (item.getItemId())` 配 5 个 case；因为 R.id.az..R.id.b9
    // 只差 7~10，javac 把它编成了「减 R.id.az 再查表」的 tableswitch（见方法注释）。
    switch (id) {

        case 0x7f09003e:                               // R.id.az「fastboot命令」
            act.startActivity(new Intent(act, FastbootActivity.class));   // [高] 0x96248
            return true;

        case 0x7f090045: {                             // R.id.b6
            if (!act.K) return true;                              // [高] 0x97258 K，未就绪不弹
            // 无线调试配对对话框（c.c.a.a4.e），源码在 java-source/c/c/a/a4/e.java：
            //   d(String) = 设标题、c(String) = 设「确定」按钮、e() = 延时 200ms 后 show
            c.c.a.a4.e dlg = new c.c.a.a4.e(act);                 // [高] 0x972c4
            dlg.d(act.getString(0x7f1100ce));                          // [高] 0x9743c R.string.ev「配对设备」
            dlg.d.setVisibility(View.VISIBLE);                     // [高] 0x97544 参数 0
            dlg.d.setText(0x7f1100d0);                             // [高] 0x97650 R.string.ex「用于配对安卓11…」
            dlg.e.setHint(act.getString(0x7f1100e2));                  // [高] 0x977d4 R.string.fe「请输入配对码」
            dlg.g.setInputType(2);                                 // [高] 0x978dc TYPE_CLASS_NUMBER
            dlg.f.setVisibility(View.VISIBLE);                     // [高] 0x979e0
            dlg.f.setHint(act.getString(0x7f1100cd));                  // [高] 0x97b68 R.string.eu「请输入 IP地址:端口」
            dlg.c(act.getString(0x7f1100cc));                          // [高] 0x97c74 R.string.et「配对」
            // c(String) 内部已经挂了「点了就 dismiss」，这里再覆盖成真正的处理器
            dlg.i.setOnClickListener(new c.c.a.v(act, dlg));       // [高] 0x97dcc / 0x97e60
            dlg.e();                                               // [高] 0x97ec0 e() → show
            return true;
        }

        case 0x7f090046: {                             // R.id.b7
            // 和 onResume 里那条命令同一形状：<adb> <服务器地址>，走通道 I、标签 W
            if (!act.K) return true;                              // [高] 0x96d80 GetBooleanField K
            c.c.a.r3 shell = act.I;                               // [高] 0x96dfc
            StringBuilder sb = new StringBuilder();                // [高] 0x96e60
            sb.append(act.w);                                     // [高] 0x96fc8
            sb.append(act.s);                                     // [高] 0x970e8
            AdbRef.g(sb, ConnectActivity.W, shell);             // [高] 0x971fc→0x96d08
            return true;
        }

        case 0x7f090047: {                             // R.id.b8
            act.K = false;                                        // [高] 0x97f20 SetBooleanField K
            act.L.setText(0x7f1100fa);                            // [高] 0x9802c R.string.g2「正在重启adb服务...」
            StringBuilder sb = new StringBuilder();                // [高] 0x98100
            sb.append(act.w);                                     // [高] 0x98268
            sb.append(act.t.a("vWmblK95ta6aeVpz"));               // [高] 0x983a8 ← 密文未解
            sb.append(act.w);                                     // [高] 0x98558
            sb.append(act.t.a("pXSWivYno7meak06w/iGHIc+"));       // [高] 0x986b0 ← 密文未解
            // 和 onCreate 里 kill-server/start-server 那条一样，走通道 I、标签 V
            AdbRef.g(sb, ConnectActivity.V, act.I);            // [高] 0x987cc→0x971fc→0x96d08
            return true;
        }

        case 0x7f090048:                               // R.id.b9
            act.startActivity(new Intent(act, SettingsActivity.class));   // [高] 0x96c8c
            return true;

        default:
            if (id == android.R.id.home) {                  // [高] 0x96274 常量 0x01020000
                return showHelpDialog(act);
            }
            return false;   // 原实现这里调 super.onOptionsItemSelected，静态类里拿不到 super，退化为 false
        }
    }

    /**
     * A(UsbDevice)：判断设备是不是 AOA（class 255 / subclass 66 / protocol 1）。
     * [高] 0x7935c 起：getInterfaceCount 循环，逐个 getInterface(i) 后连比三个常量。
     */
    static boolean A(ConnectActivity act, UsbDevice device) {
        int count = device.getInterfaceCount();
        for (int i = 0; i < count; i++) {
            UsbInterface itf = device.getInterface(i);
            if (itf == null) {
                throw new NullPointerException();
            }
            if (itf.getInterfaceClass() == 255
                    && itf.getInterfaceSubclass() == 66
                    && itf.getInterfaceProtocol() == 1) {
                return true;
            }
        }
        return false;
    }

    /**
     * B()：把历史记录列表拼成逗号串，写进 SharedPreferences("history")。
     * [高] 0x7a430 StringBuilder -> this.O 迭代 -> append + "," -> q.edit().putString("history").apply()
     */
    static void B(ConnectActivity act) {
        StringBuilder sb = new StringBuilder();
        for (Object o : act.O) {
            String s = (String) o;
            sb.append(s);
            sb.append(",");
        }
        act.q.edit().putString("history", sb.toString()).apply();
    }

    /**
     * C(String)：弹进度框，取地址里最后一个 '.' 之前的部分，起 c.c.a.m 线程去连。
     * [高] 0x7ca80 ProgressDialog(this) -> setMessage(R.string 0x7f110102「正在扫描局域网中的设备」) -> show()
     *      0x7cc84 lastIndexOf(".") -> substring -> new Thread(new c.c.a.m(this, prefix, s, dlg))
     */
    static void C(ConnectActivity act, String s) {
        ProgressDialog dlg = new ProgressDialog(act);
        dlg.setMessage(act.getString(0x7f110102));
        dlg.show();
        // 0x7ccf8：mov w9,#1; sub w8,w9,(-lastIndexOf)  →  substring(0, idx + 1)
        // 前缀必须带结尾的点：c.c.a.m 里是 prefix + i（不补点），少了这一点就变成 192.168.1 + 7 = 192.168.17
        int idx = s.lastIndexOf(".");
        String prefix = s.substring(0, idx + 1);
        new Thread(new c.c.a.m(act, prefix, s, dlg)).start();
    }

    /**
     * y(UsbDevice)：起 $a 线程去连设备。
     * [高] 0xa3560 new ConnectActivity$a -> <init> -> start()（另外两处是 NPE 检查）
     */
    static void y(ConnectActivity act, UsbDevice device) {
        new ConnectActivity$a(act, device).start();
    }

    /**
     * z()：关掉进度框（空判后 dismiss）。
     * [高] 0xa4034 两处空判 -> this.B.dismiss()
     */
    static void z(ConnectActivity act) {
        if (act.B != null) {
            act.B.dismiss();
        }
    }

    static boolean showHelpDialog(ConnectActivity act) {
    b.b.c.i.a builder = new b.b.c.i.a(act);
    View v = View.inflate(act, 0x7f0c003a /* R.layout.av */, null);
    builder.g(v).f(0x7f110078 /* R.string.cj「帮助」 */).b(0x7f110041 /* R.string.b2「关闭」 */, null).h();

    TextView tv = (TextView) v.findViewById(0x7f09009f /* R.id.dl */);
    InputStream in = act.getResources().openRawResource(0x7f100002 /* R.raw.c */);
    BufferedReader br = new BufferedReader(new InputStreamReader(in));
    StringBuilder sb = new StringBuilder();
    try {
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line).append("\n");
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    try {
        in.close();
    } catch (IOException ignored) {
    }
    tv.setText(Html.fromHtml(sb.toString()));
    return true;
    }

    static boolean x(ConnectActivity act, UsbDevice device, UsbInterface itf) {
    UsbDeviceConnection conn = null;
    try {
        conn = act.R.openDevice(device);
        if (conn != null && conn.claimInterface(itf, true)) {
            new Thread(new c.c.a.d3(act, conn, itf)).start();
            act.Q = device;
            return true;
        }
        if (conn != null) {
            conn.close();
        }
        act.Q = null;
        return false;
    } catch (Throwable e) {
        act.Q = null;
        throw e;
    }
    }

}

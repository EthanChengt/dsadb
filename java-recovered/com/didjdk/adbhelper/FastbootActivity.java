package com.didjdk.adbhelper;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/**
 * FastbootActivity 的 native 还原（本轮做五个小方法，onCreate / onOptionsItemSelected /
 * A / B / C / D / E / z / x 与 $d / $e 在后续批次）。
 *
 * 字段按 smali 原样保留；注入时字段与构造器都取原 smali 的，这里的声明只服务编译期。
 *
 * y(UsbDevice)              依据 0xdcef0：`if (this.u) new FastbootActivity$b(this, device).start();`
 * onActivityResult          依据 0xc11e0：结果码 4 时把 intent 的 selectedFile_return 写进 this.E
 *                           （同样是「结果码当动作码」，与 MainActivity 一致），最后转给 super
 * onCreateOptionsMenu       依据 0xd0f80：inflate(0x7f0d0007) 后，b.s.m.J(this) 为真时
 *                           把 0x7f090168 的菜单项标题改成「使用ROOT运行」，返回 true
 * onDestroy                 依据 0xd275c：super.onDestroy() → J(this) 为真才起 $c 线程，
 *                           最后 unregisterReceiver(this.b0)
 * onRequestPermissionsResult 依据 0xd96d8：requestCode 为 1 且（没有授权结果或 grantResults[0] != 0）
 *                           时弹 getString(0x7f1100ba)
 */
public class FastbootActivity extends b.b.c.j {

    public static final int e0 = 0;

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
    public ArrayList Q;
    public c.c.a.r3 R;
    public StringBuilder S;
    public String T;
    public String U;
    public UsbDevice V;
    public UsbManager W;
    public UsbDeviceConnection X;
    public c.c.a.v3 Y;
    public InputStream Z;
    public OutputStream a0;
    public BroadcastReceiver b0;
    public Handler c0;
    public boolean d0;
    public String q;
    public String r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public View x;
    public View y;
    public TextView z;

    /** 0xd390 处只是把 device 交给内部类线程去枚举接口；是否起线程由 u 决定。 */
    public void y(UsbDevice device) {
        if (this.u) {
            new FastbootActivity$b(this, device).start();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == 4) {
            this.E.setText(data.getStringExtra("selectedFile_return"));
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(0x7f0d0007, menu);
        if (Smu.J(this)) {
            MenuItem item = menu.findItem(0x7f090168);
            if (item != null) {
                item.setTitle("使用ROOT运行");
            }
        }
        return true;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (!Smu.J(this)) {
            return;
        }
        new Thread(new FastbootActivity$c(this)).start();
        unregisterReceiver(this.b0);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode != 1) {
            return;
        }
        if (permissions.length > 0 && grantResults[0] == 0) {
            return;
        }
        Smu.H(this, getString(0x7f1100ba));
    }

    /**
     * 依据 0xb81bc（294 insns）：判断这个 USB 设备是不是 fastboot 设备。
     * 接口数必须正好是 1（0xb8294 的 cmp #1），再看该接口的
     * class==255 / subclass==66 / protocol==3，全中才返回 true。
     */
    public final boolean B(UsbDevice device) {
        int count = device.getInterfaceCount();
        if (count != 1) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            UsbInterface intf = device.getInterface(i);
            if (intf.getInterfaceClass() == 255
                    && intf.getInterfaceSubclass() == 66
                    && intf.getInterfaceProtocol() == 3) {
                return true;
            }
        }
        return false;
    }

    /**
     * 依据 0xb91a4（407 insns）：进入 fastboot 模式前的一次性准备。
     * 先摆好四个状态位（t=false、u=true、v=false、s=false），
     * 让 c0 这个 Handler 发个空消息把界面刷成「正在切换」，
     * 再往 shell 通道写 "su"，200ms 后起 $a 线程去探 5007 端口。
     */
    public final void C() {
        this.t = false;
        this.u = true;
        this.v = false;
        this.s = false;
        if (this.c0 == null) {
            throw new NullPointerException();
        }
        this.c0.sendEmptyMessage(0);
        this.R.c("su");
        new android.os.Handler().postDelayed(new FastbootActivity$a(this), 200);
    }

    /**
     * 依据 0xbf03c（423 insns）：fastboot 协议封包 —— 8 字节大端长度 + 原始载荷。
     *
     * allocate 的实参在原代码里被拆成了 `(len + 8)` 的常量算式（movz/movk 0x1D297930 再加减），
     * putLong 的实参是 `(long) len`，最后整块写进 a0 再 flush。
     * 开头的 `new String(data, 0, len)` 是原实现里的死代码（结果没被用），保留以示对照。
     */
    public final void E(byte[] data, int len) {
        new String(data, 0, len);
        java.nio.ByteBuffer buf = java.nio.ByteBuffer.allocate(len + 8)
                .order(java.nio.ByteOrder.BIG_ENDIAN);
        buf.putLong((long) len);
        buf.put(data, 0, len);
        try {
            this.a0.write(buf.array());
            this.a0.flush();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 依据 0xda184（793 insns）：真正打开 fastboot 的 bulk 通道，整段在 synchronized (act) 里。
     *
     *   X = W.openDevice(device)；拿不到连接 → 发 0（界面回到「无设备插入」）、V 置空、返回 false；
     *   X.claimInterface(intf, true) 失败 → X.close()，同样发 0、V 置空、返回 false；
     *   成功 → 发 1、Y = new c.c.a.v3(X, intf)（bulk 收发封装）、V = device、发 2
     *   （$e 收到后显示「检测到fastboot设备」）、最后 runOnUiThread(new c.c.a.j3(act)) 收尾。
     */
    public static boolean x(FastbootActivity act, UsbDevice device, UsbInterface intf) {
        synchronized (act) {
            act.X = act.W.openDevice(device);
            if (act.X == null) {
                act.c0.sendEmptyMessage(0);
                act.V = null;
                return false;
            }
            if (!act.X.claimInterface(intf, true)) {
                act.X.close();
                act.c0.sendEmptyMessage(0);
                act.V = null;
                return false;
            }
            act.c0.sendEmptyMessage(1);
            act.Y = new c.c.a.v3(act.X, intf);
            act.V = device;
            act.c0.sendEmptyMessage(2);
            act.runOnUiThread(new c.c.a.j3(act));
            return true;
        }
    }

    /**
     * 依据 0xddcf8（272 insns）：给一行日志上色。
     * color == 0 → #FFFF0000（红，用户自己敲的命令），
     * color == 2 → #FF3AA23A（绿，成功），其余 → #FFFFFF（白，普通输出）。
     * span 标志写死 33（SPAN_EXCLUSIVE_EXCLUSIVE），范围 0..length。
     */
    public final android.text.SpannableString z(String text, int color) {
        android.text.SpannableString ss = new android.text.SpannableString(text);
        String value;
        if (color == 0) {
            value = "#FFFF0000";
        } else if (color == 2) {
            value = "#FF3AA23A";
        } else {
            value = "#FFFFFF";
        }
        ss.setSpan(new android.text.style.ForegroundColorSpan(
                android.graphics.Color.parseColor(value)), 0, ss.length(), 33);
        return ss;
    }

    /**
     * 依据 0xc2b00（4068 insns）：刷机页的界面搭建与 USB 注册。
     *
     *   1. setContentView(0x7f0c001f) → 设 Toolbar → 关掉标题；
     *   2. 按 res/layout 的 id 依次取控件（B/x/y/z/A/C/D/E/H/G/F/I/N/P/O），
     *      C/D 是两张图片（o0/s0），H/G/F/I/O 各挂一个监听器，P 挂 KeyListener 并抢焦点；
     *   3. 注册 USB 广播（attach / detach / 自定义权限 action）；
     *   4. W = getSystemService("usb")；
     *   5. Intent 里带 "device" 且 B(dev) 为真 → y(dev)；否则遍历 getDeviceList()，
     *      找到 fastboot 设备后：有权限就 y(dev)，没权限且 u 为真就 requestPermission；
     *   6. s = false（等广播来置位）；
     *   7. 已解锁（b.s.m.J）→ u 为真时 D() 建通道；d0 只跑一次，起 e0 读取线程；
     *      SDK ≥ 23 时补申请读写存储权限，然后结束；
     *   8. 未解锁 → 读 show_fastboot_dialog，没设过才弹「您还没有解锁高级功能…」的付费提示。
     */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(0x7f0c001f);
        w((androidx.appcompat.widget.Toolbar) findViewById(0x7f090251));
        r().m(true);

        this.B = (TextView) findViewById(0x7f09027f);

        this.x = findViewById(0x7f09014b);
        this.x.setVisibility(0);
        this.y = findViewById(0x7f090143);
        this.y.setVisibility(4);

        this.z = (TextView) findViewById(0x7f0900ca);
        this.A = (TextView) findViewById(0x7f0900cb);

        this.C = (ImageView) findViewById(0x7f0900cc);
        this.C.setOnClickListener(new c.c.a.o0(this));
        this.D = (ImageView) findViewById(0x7f0900cd);
        this.D.setOnClickListener(new c.c.a.s0(this));

        this.E = (TextView) findViewById(0x7f09011f);
        this.H = (Button) findViewById(0x7f0901f5);
        this.H.setOnClickListener(new c.c.a.g0(this));
        this.G = (Spinner) findViewById(0x7f0900e2);
        this.G.setOnItemSelectedListener(new c.c.a.h3(this));
        this.F = (TextView) findViewById(0x7f0900cf);
        this.F.setOnClickListener(new c.c.a.l0(this));
        this.I = (Button) findViewById(0x7f0900ce);
        this.I.setOnClickListener(new c.c.a.b0(this));

        this.N = (TextView) findViewById(0x7f0900c9);
        this.P = (EditText) findViewById(0x7f0900c6);
        this.P.setOnKeyListener(new c.c.a.t0(this));
        this.P.requestFocus();
        this.O = (Button) findViewById(0x7f0900c8);
        this.O.setOnClickListener(new c.c.a.i3(this));

        android.content.IntentFilter filter = new android.content.IntentFilter();
        filter.addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED);
        filter.addAction(UsbManager.ACTION_USB_DEVICE_DETACHED);
        filter.addAction("com.didjdk.adbconnect.usb.permission");
        registerReceiver(this.b0, filter);

        this.W = (UsbManager) getSystemService("usb");

        UsbDevice dev = (UsbDevice) getIntent().getParcelableExtra("device");
        if (dev != null && B(dev)) {
            y(dev);
        } else {
            java.util.HashMap<String, UsbDevice> map = this.W.getDeviceList();
            UsbDevice target = null;
            for (String key : map.keySet()) {
                UsbDevice candidate = map.get(key);
                if (candidate != null && B(candidate)) {
                    target = candidate;
                    break;
                }
            }
            if (target != null) {
                if (this.W.hasPermission(target)) {
                    y(target);
                } else if (this.u) {
                    android.content.Intent intent = new android.content.Intent(
                            "com.didjdk.adbconnect.usb.permission");
                    this.W.requestPermission(target, android.app.PendingIntent.getBroadcast(
                            getApplicationContext(), 0, intent, 0));
                }
            }
        }

        this.s = false;

        if (Smu.J(this)) {
            if (this.u) {
                D();
            }
            if (!this.d0) {
                this.d0 = true;
                new Thread(new c.c.a.e0(this)).start();
            }
            if (android.os.Build.VERSION.SDK_INT >= 23) {
                String[] perms = {
                        "android.permission.READ_EXTERNAL_STORAGE",
                        "android.permission.WRITE_EXTERNAL_STORAGE"
                };
                if (Smu.permissionCheck(this, perms[0]) != 0
                        || Smu.permissionCheck(this, perms[1]) != 0) {
                    Smu.requestPermissions(this, perms, 1);
                }
            }
            return;
        }

        android.content.SharedPreferences prefs = Smu.prefs(this);
        if (!prefs.getBoolean("show_fastboot_dialog", false)) {
            c.c.a.a4.h dialog = new c.c.a.a4.h(this);
            dialog.a.setCancelable(false);
            dialog.b.setVisibility(0);
            dialog.b.setText("您还没有解锁高级功能，只能以root权限运行fastboot命令。");
            dialog.d.setVisibility(0);
            dialog.d.setText("不再提示");
            dialog.d.setChecked(false);
            dialog.d.setOnClickListener(new c.c.a.r0(this, dialog));
            dialog.b(getString(0x7f110035));                                 // 取消
            dialog.d(getString(0x7f1100bf), new c.c.a.j0(this, dialog));      // 确定 → 解锁页
            dialog.f.setVisibility(0);
            dialog.f.setText("解锁");
            dialog.f.setOnClickListener(new c.c.a.j0(this, dialog));
            dialog.g.setVisibility(0);
            dialog.g.setText("使用root运行");
            dialog.g.setOnClickListener(new c.c.a.z(this, prefs, dialog));
            dialog.a.show();
        }
    }

    /**
     * 依据 0xd4160（1487 insns）：刷机页右上角菜单。三个 id 来自 res/menu/h.xml：
     *   0x7f090166 /iz「清空输出」、0x7f090167 /j0「重启终端」、0x7f090168 /j1「免ROOT运行」。
     *
     *   home → onBackPressed；
     *   清空输出 → s 为真（已连着设备）时什么都不做，否则 N.setText("") 并补一条
     *        `echo <标记>$(whoami)` 让输出框有个新提示；
     *   重启终端 → N.setText("")、R.d() 关掉旧 shell、D() 重新建通道；
     *   免ROOT运行 → 没解锁（b.s.m.J 为假）弹「您还没有解锁高级功能，只能以root权限运行fastboot命令。」
     *        带「取消」「解锁」（k0 跳 UnlockActivity）；已解锁且当前是免ROOT模式（u 为真）时弹
     *        「要使用ROOT权限运行吗？」，确定（i0）会清空输出并 C() 切 root shell。
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;

            case 0x7f090166: {          // 清空输出
                if (this.s) {
                    return true;
                }
                this.N.setText("");
                this.R.c(AdbRef.q(AdbRef.e("echo "), this.q, "$(whoami)"));
                return true;
            }

            case 0x7f090167: {          // 重启终端
                this.N.setText("");
                this.R.d();
                this.D();
                return true;
            }

            case 0x7f090168: {          // 免ROOT运行 / 使用ROOT运行
                if (!Smu.J(this)) {
                    c.c.a.a4.h dialog = new c.c.a.a4.h(this);
                    dialog.b.setVisibility(0);
                    dialog.b.setText("您还没有解锁高级功能，只能以root权限运行fastboot命令。");
                    dialog.c("取消");
                    c.c.a.k0 unlock = new c.c.a.k0(this, dialog);
                    dialog.f.setVisibility(0);
                    dialog.f.setText("解锁");
                    dialog.f.setOnClickListener(unlock);
                    dialog.a.show();
                    return true;
                }
                if (!this.u) {
                    return true;
                }
                c.c.a.a4.h dialog = new c.c.a.a4.h(this);
                dialog.b.setVisibility(0);
                dialog.b.setText("要使用ROOT权限运行吗？");
                dialog.d(getString(0x7f1100bf), new c.c.a.i0(this, dialog));
                dialog.b(getString(0x7f110035));
                dialog.a.show();
                return true;
            }

            default:
                return true;
        }
    }

    /**
     * 依据 0xb41f4（1042 insns）：刷机页输入框的「发送」。
     *
     *   1. 取 P 里的文本；s 为假（没连设备）就弹「设备未连接」直接返回。
     *   2. trim 后为空什么都不做。
     *   3. 输入正好是 "su" → C()（切 root shell）；否则必须以 ';' 结尾，
     *      不然弹「非法命令」——因为命令后面要统一追加 U（" 2>&1;echo <标记>$(whoami)"），
     *      用户命令里带分号会把这条尾巴切断。
     *   4. 通过检查的：先把 `命令 + "\n"` 用红色写进输出框 N，压进历史 Q，
     *      清空输入框，最后 c.a.a.a.a.g(e(命令), U, R) 把 "命令 + U" 送进 shell 通道。
     */
    public final void A() {
        String text = this.P.getText().toString();
        if (!this.s) {
            Smu.H(this, "设备未连接");
            return;
        }
        String cmd = text.trim();
        if (cmd.isEmpty()) {
            return;
        }
        if (cmd.equals("su")) {
            this.C();
        } else if (!cmd.matches(".*;")) {
            Smu.H(this, "非法命令");
            return;
        } else {
            AdbRef.g(AdbRef.e(cmd), this.U, this.R);
        }
        this.N.append(this.z(cmd + "\n", 0));
        this.Q.add(cmd);
        this.Q.size();
        this.P.setText("");
    }

    /**
     * 依据 0xbad60（1487 insns）：打开刷机页的 shell 通道。
     *
     *   U = " 2>&1;echo " + 标记 + "$(whoami)"   —— 每条命令统一追加的尾巴，
     *       标记用于切分输出，$(whoami) 用于判断是否 root；
     *   R = new r3(this, false)，h = true（原实现就是走的裸字节调试分支）；
     *   S = new StringBuilder()（输出累积缓冲）；
     *   R.j = new Handler(new c.c.a.m0(this))（输出解析回调）；
     *   R.c("chmod 755 " + filesDir + "/fastboot")；
     *   u 为假（还没切过 fastboot 模式）时先 C()；
     *   b.s.m.J(this) 为真（root 可用）时再补一条 alias，把 fastboot 指到 5007 端口；
     *   最后 R.c("echo " + 标记 + 标记) 打一条哨兵，等 m0 认出来。
     */
    public final void D() {
        this.U = AdbRef.q(AdbRef.e(" 2>&1;echo "), this.q, "$(whoami)");
        c.c.a.r3 channel = new c.c.a.r3(this, false);
        this.R = channel;
        channel.h = true;
        this.S = new StringBuilder();
        channel.j = new Handler(new c.c.a.m0(this));
        channel.c("chmod 755 " + getFilesDir().getAbsolutePath() + "/fastboot");
        if (!this.u) {
            this.C();
        }
        if (Smu.J(this)) {
            channel.c("alias fastboot='" + getFilesDir().getAbsolutePath()
                    + "/fastboot -s tcp:localhost:5007'");
        }
        channel.c(AdbRef.q(AdbRef.e("echo "), this.q, this.q));
    }
}

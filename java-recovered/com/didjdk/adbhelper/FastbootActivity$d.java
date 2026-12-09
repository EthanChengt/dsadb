package com.didjdk.adbhelper;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.util.Log;

/**
 * 拆成独立顶层类（原名 FastbootActivity$d）：刷机页的 USB 广播接收器。
 *
 * 依据 0xab580（2834 insns，45 个异常处理块）：三路 action，用 `action.equals(常量)` 串联。
 *
 *   1. USB_DEVICE_DETACHED —— 取出 "device"；是 fastboot 设备且 s 为真时弹「设备已断开」并
 *      c0.sendEmptyMessage(0)（把界面切回「无设备插入」）；如果拔掉的正是当前占用的 V，
 *      先 Y.c() 关掉通道、把 Y 置空，再发一条消息刷新。
 *   2. USB_DEVICE_ATTACHED —— 打一行调试日志，取出 "device"；B(device) 为假就弹
 *      「插入的设备不是fastboot设备」直接返回；否则发消息、y(device) 起 $b 线程枚举接口，
 *      再用 FLAG_ONE_SHOT 的 PendingIntent 请求权限（action 是自定义的 com.didjdk.adbconnect.usb.permission）。
 *   3. com.didjdk.adbconnect.usb.permission —— 权限回执：getBooleanExtra("permission", false)
 *      为假直接返回；否则 `fastboot devices` 探一次，然后调 x(this, device, 接口) 打开 bulk 通道。
 *
 * 三处 sendEmptyMessage 的实参：detach 分支是 0，attach 与权限回执是 1（$e 只处理 0 和 2，
 * 1 在原实现里就是空转，这里保持原样）。
 */
public class FastbootActivity$d extends BroadcastReceiver {

    /** 请求 USB 权限时用的自定义 action。 */
    static final String ACTION_USB_PERMISSION = "com.didjdk.adbconnect.usb.permission";

    public final FastbootActivity a;

    public FastbootActivity$d(FastbootActivity p0) {
        this.a = p0;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }

        if (action.equals(UsbManager.ACTION_USB_DEVICE_DETACHED)) {
            UsbDevice device = (UsbDevice) intent.getParcelableExtra("device");
            if (device == null) {
                return;
            }
            if (this.a.B(device)) {
                if (this.a.s) {
                    Smu.H(this.a, "设备已断开");
                    this.a.c0.sendEmptyMessage(0);
                }
            }
            if (this.a.V != null && this.a.V.getDeviceName().equals(device.getDeviceName())) {
                if (this.a.Y != null) {
                    this.a.Y.c();
                    this.a.Y = null;
                }
                this.a.c0.sendEmptyMessage(1);
            }
            return;
        }

        if (action.equals(UsbManager.ACTION_USB_DEVICE_ATTACHED)) {
            Log.d("1", "ATTACHED-device");
            UsbDevice device = (UsbDevice) intent.getParcelableExtra("device");
            if (device == null) {
                return;
            }
            if (!this.a.B(device)) {
                Smu.H(this.a, "插入的设备不是fastboot设备");
                return;
            }
            this.a.c0.sendEmptyMessage(1);
            this.a.y(device);
            Intent perm = new Intent(ACTION_USB_PERMISSION);
            perm.putExtra("device", device);
            this.a.W.requestPermission(device,
                    PendingIntent.getBroadcast(this.a, 0, perm, PendingIntent.FLAG_ONE_SHOT));
            return;
        }

        if (action.equals(ACTION_USB_PERMISSION)) {
            Log.d("1", "PERMISSION-device");
            if (!intent.getBooleanExtra("permission", false)) {
                return;
            }
            UsbDevice device = (UsbDevice) intent.getParcelableExtra("device");
            if (device == null) {
                return;
            }
            if (!this.a.B(device)) {
                Smu.H(this.a, "插入的设备不是fastboot设备");
                return;
            }
            this.a.c0.sendEmptyMessage(1);
            this.a.R.c("fastboot devices 2>&1;echo " + this.a.r);
            FastbootActivity.x(this.a, device, device.getInterface(0));
        }
    }
}

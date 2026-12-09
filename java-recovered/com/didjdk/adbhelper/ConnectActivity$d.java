package com.didjdk.adbhelper;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;

/**
 * 拆成独立顶层类（原名 ConnectActivity$d）：USB 广播接收器。
 * 原 so 里 this$a 就是外层 ConnectActivity（javap 的 this$0），这里用字段 a 显式持有。
 */
public class ConnectActivity$d extends android.content.BroadcastReceiver {
    public final ConnectActivity a;

    public ConnectActivity$d(ConnectActivity p0) {
        this.a = p0;
    }


        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();

            if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                synchronized (this) {
                    try {
                        UsbDevice device = (UsbDevice) intent.getParcelableExtra("device");
                        if (device.getDeviceName().equals(this.a.Q.getDeviceName())) {
                            if (this.a.P != null) {
                                this.a.P.c();                    // 断开 USB 桥
                            }
                            this.a.I.c(this.a.w + "disconnect "
                                    + this.a.r);                 // adb disconnect <addr>
                            this.a.I.c(this.a.w + "devices -l;echo "
                                    + ConnectActivity.W);                      // adb devices -l
                            b.q.a.a.a(this.a).b(                 // 本地广播，UI 侧刷新
                                    new Intent("com.didjdk.adbhelper.USB_DEVICE_DETACHED"));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

            } else if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action)) {
                synchronized (this) {
                    try {
                        if (!this.a.u) return;                    // 只在界面可见时处理
                        UsbDevice device = (UsbDevice) intent.getParcelableExtra("device");
                        if (!Smu.J(this.a)) return;             // 恒真桩
                        if (!this.a.A(device)) return;            // 非 AOA 设备
                        this.a.x.sendEmptyMessage(0);             // 通知 UI 刷新
                        this.a.R.requestPermission(device,        // 申请 USB 权限
                                PendingIntent.getBroadcast(this.a, 0,
                                        new Intent("com.didjdk.adbhelper.usb.permission"), 0));
                    } catch (Throwable t) {
                    }
                }

            } else if ("com.didjdk.adbhelper.usb.permission".equals(action)) {
                synchronized (this) {
                    try {
                        if (!this.a.u) return;
                        UsbDevice device = (UsbDevice) intent.getParcelableExtra("device");
                        if (!Smu.J(this.a)) return;             // 恒真桩
                        boolean granted = intent.getBooleanExtra("permission", false);
                        if (!this.a.A(device)) return;            // 再确认一次 AOA
                        if (granted) {
                            this.a.y(device);                     // 拿到权限 → 起连接线程
                        } else {
                            this.a.x.sendEmptyMessage(0);
                            this.a.R.requestPermission(device,
                                    PendingIntent.getBroadcast(this.a, 0,
                                            new Intent("com.didjdk.adbhelper.usb.permission"), 0));
                        }
                    } catch (Throwable t) {
                    }
                }
            }
        }
    }

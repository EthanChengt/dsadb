package com.didjdk.adbhelper;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;

/**
 * 拆成独立顶层类（原名 FastbootActivity$b）：在后台枚举设备接口，找出 fastboot 用的那个。
 *
 * 依据 0xa5b60（859 insns，2 个异常处理块）：
 *   requireNonNull(activity)；
 *   从 0 开始遍历 device.getInterfaceCount()，每个接口先 Log.d("cnn",
 *     "intf.getInterfaceClass()+intf.getInterfaceSubclass()+intf.getInterfaceProtocol()==" + 三个值)，
 *   class==255 && subclass==66 && protocol==3 （就是 fastboot/Android Bootloader Interface）时跳出；
 *   一个都没匹配：activity.runOnUiThread(new c.c.a.d0(activity))（切 UI 提示）；
 *   匹配到：try { FastbootActivity.x(activity, device, intf) } catch (Exception e) {}。
 */
public class FastbootActivity$b extends Thread {

    public final UsbDevice b;
    public final FastbootActivity c;

    public FastbootActivity$b(FastbootActivity p0, UsbDevice p1) {
        this.c = p0;
        this.b = p1;
    }

    @Override
    public void run() {
        FastbootActivity act = this.c;
        java.util.Objects.requireNonNull(act);
        UsbDevice device = this.b;
        if (device == null) {
            throw new NullPointerException();
        }

        int count = device.getInterfaceCount();
        UsbInterface target = null;
        if (count > 0) {
            int i = 0;
            while (true) {
                UsbInterface intf = device.getInterface(i);
                android.util.Log.d("cnn",
                        "intf.getInterfaceClass()+intf.getInterfaceSubclass()+intf.getInterfaceProtocol()=="
                                + intf.getInterfaceClass() + intf.getInterfaceSubclass()
                                + intf.getInterfaceProtocol());
                if (intf.getInterfaceClass() == 255
                        && intf.getInterfaceSubclass() == 66
                        && intf.getInterfaceProtocol() == 3) {
                    target = intf;
                    break;
                }
                i++;
                if (i >= count) {
                    break;
                }
            }
        }

        if (target == null) {
            act.runOnUiThread(new c.c.a.d0(act));
            return;
        }

        try {
            FastbootActivity.x(act, device, target);
        } catch (Exception e) {
            // 原实现就是空 catch：USB 打开失败交给 x() 内部的回调去提示
        }
    }
}

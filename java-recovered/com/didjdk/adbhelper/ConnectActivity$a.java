package com.didjdk.adbhelper;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;

import java.util.Objects;

/**
 * 拆成独立顶层类（原名 ConnectActivity$a）：它继承 Thread，字段 b=UsbDevice、c=外层 Activity。
 * 拆出来的原因见 docs/noso-pipeline.md：Java 源码里内部类名 a/b/c/d 会把根包 c/b/d 遮蔽，
 * 导致 c.c.a.* / b.s.* 这类引用无法书写。
 */
public class ConnectActivity$a extends Thread {
    public final UsbDevice b;
    public final ConnectActivity c;

    public ConnectActivity$a(ConnectActivity p0, UsbDevice p1) {
        this.c = p0;
        this.b = p1;
    }

    @Override
    public void run() {
        Objects.requireNonNull(this.c.U);
        UsbDevice dev = this.b;
        if (dev == null) {
            throw new NullPointerException();
        }
        int count = dev.getInterfaceCount();
        for (int i = 0; i < count; i++) {
            UsbInterface itf = dev.getInterface(i);
            if (itf.getInterfaceClass() == 255
                    && itf.getInterfaceSubclass() == 66
                    && itf.getInterfaceProtocol() == 1) {
                ConnectActivity.x(this.c, this.b, itf);
                return;
            }
        }
    }
}

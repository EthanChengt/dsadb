package com.didjdk.adbhelper;

import java.io.IOException;
import java.net.Socket;

/**
 * 拆成独立顶层类（原名 FastbootActivity$a）：探测 5007 端口上有没有 fastboot 转发服务。
 *
 * 依据 0xa4910（249 insns，3 个异常处理块）：
 *   this.b.d0 = false;
 *   new Socket("localhost", 5007).close();      // 能连上就说明服务已起
 *   catch (IOException e) { e.printStackTrace(); }
 */
public class FastbootActivity$a implements Runnable {
    public final FastbootActivity b;

    public FastbootActivity$a(FastbootActivity p0) {
        this.b = p0;
    }

    @Override
    public void run() {
        try {
            if (this.b == null) {
                throw new NullPointerException();
            }
            this.b.d0 = false;
            new Socket("localhost", 5007).close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

package c.c.a;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/**
 * 从 libadbhelper.so（dex2c 生成）反推回来的 Java 实现，整类已无 native 方法。
 *
 * 还原依据：analysis/listings/Java_c_c_a_r3_*.txt（逐指令反汇编）、
 *           analysis/recovered-calls.md（引用清单）、tools/cfg.py（基本块视图）。
 *
 * 置信度：
 *   <init> / c / d / e / run  —— 逐条语句对照过机器码，高
 *   a()                      —— 读流→按行切分→投递 Message，结构高；循环嵌套形式为等价写法
 *   b()                      —— 读流→整块转字符串→加 "TT: stdOUT/stdErr" 前缀投递，中
 */
public class r3 extends Thread implements Runnable {

    public DataOutputStream b;
    public DataInputStream c;
    public DataInputStream d;
    public Process e;
    public ArrayList<Byte> f;
    public boolean g;
    public boolean h;
    public Context i;
    public Handler j;

    public r3(Context context) {
        super();
        this.f = new ArrayList<Byte>();
        this.g = false;
        this.h = false;
        this.j = new Handler();
        this.i = context;
        try {
            this.e = Runtime.getRuntime().exec("/system/bin/sh");
            this.b = new DataOutputStream(this.e.getOutputStream());
            this.c = new DataInputStream(this.e.getInputStream());
            this.d = new DataInputStream(this.e.getErrorStream());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        start();
        e();
    }

    public r3(Context context, boolean run) {
        super();
        this.f = new ArrayList<Byte>();
        this.g = false;
        this.h = false;
        this.j = new Handler();
        this.i = context;
        try {
            this.e = Runtime.getRuntime().exec("/system/bin/sh");
            this.b = new DataOutputStream(this.e.getOutputStream());
            this.c = new DataInputStream(this.e.getInputStream());
            this.d = new DataInputStream(this.e.getErrorStream());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        start();
        if (run) {
            e();
        }
    }

    /**
     * 读 stdout：按字节累进 f，遇到以 '\n' 结尾的一批就整行转字符串，
     * 以 what=1 投递给 Handler；随后对 stderr 做同样的事，what=2。
     */
    public void a() {
        try {
            while (this.c.available() > 0) {
                int len = this.c.available();
                byte[] buf = new byte[len];
                int n = this.c.read(buf);
                // 0x42270 的 cmp w24,w25 用的是 read() 的返回值：available() 常常大于实际读到的字节数，
                // 按 available() 拷贝会把缓冲区尾部的 0 也塞进 f，ls 输出里就混进 NUL，切词全乱。
                for (int k = 0; k < n; k++) {
                    this.f.add(Byte.valueOf(buf[k]));
                }
                if (n <= 0 || buf[n - 1] != '\n') {
                    continue;
                }
                byte[] line = new byte[this.f.size()];
                for (int k = 0; k < this.f.size(); k++) {
                    line[k] = this.f.get(k).byteValue();
                }
                this.f.clear();
                Message msg = this.j.obtainMessage();
                msg.what = 1;
                msg.obj = new String(line, "utf-8");
                this.j.sendMessage(msg);
            }
            while (this.d.available() > 0) {
                int len = this.d.available();
                byte[] buf = new byte[len];
                int n = this.d.read(buf);
                for (int k = 0; k < n; k++) {
                    this.f.add(Byte.valueOf(buf[k]));
                }
                if (n <= 0 || buf[n - 1] != '\n') {
                    continue;
                }
                byte[] line = new byte[this.f.size()];
                for (int k = 0; k < this.f.size(); k++) {
                    line[k] = this.f.get(k).byteValue();
                }
                this.f.clear();
                Message msg = this.j.obtainMessage();
                msg.what = 2;
                msg.obj = new String(line, "utf-8");
                this.j.sendMessage(msg);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * 调试版读取：不切行，读多少发多少，前面拼 "TT: stdOUT: " / "TT: stdErr: " 前缀。
     * 由 run() 在 h == true 时调用。
     */
    public final void b() {
        try {
            while (this.c.available() > 0) {
                byte[] buf = new byte[this.c.available()];
                int n = this.c.read(buf);
                if (n <= 0) {
                    continue;
                }
                String s = new String(buf, 0, n, "utf-8");
                Message msg = this.j.obtainMessage();
                msg.what = 1;
                msg.obj = "TT: stdOUT: " + s;
                this.j.sendMessage(msg);
            }
            while (this.d.available() > 0) {
                byte[] buf = new byte[this.d.available()];
                int n = this.d.read(buf);
                if (n <= 0) {
                    continue;
                }
                String s = new String(buf, 0, n, "utf-8");
                Message msg = this.j.obtainMessage();
                msg.what = 2;
                msg.obj = "TT: stdErr: " + s;
                this.j.sendMessage(msg);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /** 向 shell 写一行命令：write((cmd + "\n").getBytes("utf-8")); flush(); */
    public void c(String cmd) {
        try {
            this.b.write((cmd + "\n").getBytes("utf-8"));
            this.b.flush();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /** 关闭三个流并结束 shell 进程 */
    public void d() {
        this.g = true;
        try {
            this.b.close();
            this.d.close();
            this.c.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        this.e.destroy();
    }

    /** shell 初始化：给内置 adb 加执行权限、设 alias 和环境变量 */
    public void e() {
        String home = this.i.getFilesDir().getParent();
        String bin = this.i.getFilesDir().getAbsolutePath();
        c("chmod 755 " + bin + "/adb 2>/dev/null");
        c("alias adb=" + bin + "/adb");
        c("export HOME=" + home);
        c("export TMPDIR=" + home);
    }

    /** 轮询线程：每 10ms 检查一次输出流是否有数据，有就交给 a()/b() 处理 */
    public void run() {
        try {
            Thread.sleep(100L);
            while (true) {
                if (this.g) {
                    return;
                }
                Thread.sleep(10L);
                if (this.c.available() > 0 || this.d.available() > 0) {
                    if (this.h) {
                        b();
                    } else {
                        a();
                    }
                }
            }
        } catch (InterruptedException | IOException ex) {
            ex.printStackTrace();
        }
    }
}

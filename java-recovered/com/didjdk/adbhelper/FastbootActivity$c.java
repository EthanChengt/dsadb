package com.didjdk.adbhelper;

/**
 * 拆成独立顶层类（原名 FastbootActivity$c）：退出前用 root 身份问一句是谁，
 * 借此把 shell 通道的输出接到 R 上（onDestroy 起这个线程）。
 *
 * 依据 0xa9a70（345 insns）：
 *   this.b.R.c(new StringBuilder("echo ").append(this.b.q).append("$(whoami)").toString());
 */
public class FastbootActivity$c implements Runnable {
    public final FastbootActivity b;

    public FastbootActivity$c(FastbootActivity p0) {
        this.b = p0;
    }

    @Override
    public void run() {
        StringBuilder sb = new StringBuilder("echo ");
        sb.append(this.b.q).append("$(whoami)");
        this.b.R.c(sb.toString());
    }
}

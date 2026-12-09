package com.didjdk.adbhelper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/**
 * MainActivity 的动态广播接收器（原 smali 类名 MainActivity$a）。
 *
 * 依据 0xe6a88..0xe6ea0：
 *   读 MainActivity.v（boolean，0x300 GetBooleanField）；
 *   汇编上是 cset ne / cset eq 后 xor 判等 —— 只有「取字段没异常且 v 为真」才往下走：
 *   b.s.m.H(ctx, activity.getString(0x7f11013a))（自定义布局 Toast）
 *   new Handler().postDelayed(new c.c.a.a1(this), 1000)
 */
public class MainActivity$a extends BroadcastReceiver {

    public final MainActivity a;

    public MainActivity$a(MainActivity activity) {
        this.a = activity;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (this.a.v) {
            Smu.H(this.a, this.a.getString(2131820858));
            new Handler().postDelayed(new c.c.a.a1(this), 1000);
        }
    }
}

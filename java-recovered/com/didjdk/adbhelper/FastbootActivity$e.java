package com.didjdk.adbhelper;

import android.os.Handler;
import android.os.Message;

/**
 * 拆成独立顶层类（原名 FastbootActivity$e）：刷机页的消息循环，负责「插入/拔出」两态切换。
 *
 * 依据 0xb202c（642 insns）：
 *   what == 0 → s=false；B 显示「无设备插入」；x 显示(0)、y 隐藏(4)；
 *   what == 2 → x 隐藏(4)、y 显示(0)；弹「检测到fastboot设备」。
 * （b.s.m.H 是自定义布局的 Toast，走 Smu.H 转发。）
 */
public class FastbootActivity$e extends Handler {

    public final FastbootActivity a;

    public FastbootActivity$e(FastbootActivity p0) {
        this.a = p0;
    }

    @Override
    public void handleMessage(Message msg) {
        switch (msg.what) {
            case 0: {
                FastbootActivity act = this.a;
                act.s = false;
                act.B.setText("无设备插入");
                act.x.setVisibility(0);
                act.y.setVisibility(4);
                break;
            }
            case 2: {
                FastbootActivity act = this.a;
                act.x.setVisibility(4);
                act.y.setVisibility(0);
                Smu.H(act, "检测到fastboot设备");
                break;
            }
            default:
                break;
        }
    }
}

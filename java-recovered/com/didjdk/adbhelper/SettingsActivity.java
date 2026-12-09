package com.didjdk.adbhelper;

import android.os.Bundle;

/**
 * SettingsActivity.onCreate 的还原。
 *
 * 依据 0x11a340..0x11a8b0：
 *   super.onCreate；setContentView(0x7f0c0024，即 R.layout.a_)；
 *   q = new SettingsActivity$a()（偏好页 Fragment）；
 *   0x11a528 的 cbz x21 → 只有 savedInstanceState 为 null 时才挂 Fragment：
 *     new b.m.b.a(m()).f(2131296759, this.q).c()   // 容器 id + Fragment，最后 commit
 *   之后 r() 非空就 m(true) 显示返回箭头。
 */
public class SettingsActivity extends c.c.a.y2 {

    public SettingsActivity$a q;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2131492900);

        this.q = new SettingsActivity$a();

        if (savedInstanceState == null) {
            b.m.b.a tx = new b.m.b.a(m());
            tx.f(2131296759, this.q).c();
        }

        b.b.c.a bar = r();
        if (bar != null) {
            bar.m(true);
        }
    }
}

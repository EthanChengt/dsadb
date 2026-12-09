package com.didjdk.adbhelper;

import android.os.Bundle;

/**
 * FeedbackActivity.onCreate 的还原。
 *
 * 依据 0xdf488..0xdf7d0：super.onCreate；setContentView(0x7f0c0020，即 R.layout.a6)；
 * r() 拿标题栏后 m(true) 显示返回箭头；2131296464 这个按钮挂 c.c.a.v0 监听器。
 */
public class FeedbackActivity extends c.c.a.y2 {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2131492896);

        b.b.c.a bar = r();
        if (bar != null) {
            bar.m(true);
        }
        findViewById(2131296464).setOnClickListener(new c.c.a.v0(this));
    }
}

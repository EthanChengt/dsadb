package com.didjdk.adbhelper;

import android.os.Bundle;
import android.widget.TextView;

/**
 * AboutActivity.onCreate 的还原。
 *
 * 依据 0x64d40..0x653e8：super.onCreate；setContentView(0x7f0c001c，即 R.layout.a2)；标题栏 m(true)；
 * 2131296273 这个 TextView 写死版本号 "1.2.9"；
 * 2131296272 挂 AboutActivity$a，2131296271 挂 c.c.a.a（两个点击监听器）。
 */
public class AboutActivity extends c.c.a.y2 {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2131492892);

        b.b.c.a bar = r();
        if (bar != null) {
            bar.m(true);
        }

        ((TextView) findViewById(2131296273)).setText("1.2.9");
        findViewById(2131296272).setOnClickListener(new AboutActivity$a(this));
        findViewById(2131296271).setOnClickListener(new c.c.a.a(this));
    }
}

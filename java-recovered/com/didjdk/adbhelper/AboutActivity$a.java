package com.didjdk.adbhelper;

import android.view.View;

/**
 * AboutActivity 里 2131296257 按钮的点击监听器（原 smali 类名 AboutActivity$a）。
 * onClick 在 dex 里本来就是 Java，这里只补类型声明供 AboutActivity 编译。
 */
public class AboutActivity$a implements View.OnClickListener {

    public final AboutActivity b;

    public AboutActivity$a(AboutActivity activity) {
        this.b = activity;
    }

    @Override
    public void onClick(View v) {
        throw new UnsupportedOperationException("声明占位，dex 里有真实实现");
    }
}

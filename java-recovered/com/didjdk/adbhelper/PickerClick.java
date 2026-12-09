package com.didjdk.adbhelper;

/**
 * 纯粹为了让 FilePickerActivity 的 onCreate 能把点击事件接回它自己的 onClick
 * （onClick 留在 dex 里没被 dex2c 搬走，本文件的 Java 源码里没有它，写 `setOnClickListener(this)`
 * 编译不过）。运行时行为就是一次反射转发，和原来把 this 当监听器完全一致。
 */
public final class PickerClick implements android.view.View.OnClickListener {

    private final FilePickerActivity a;

    public PickerClick(FilePickerActivity target) {
        this.a = target;
    }

    @Override
    public void onClick(android.view.View view) {
        try {
            FilePickerActivity.class.getMethod("onClick", android.view.View.class).invoke(this.a, view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

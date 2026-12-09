package com.didjdk.adbhelper;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.widget.TextView;

/**
 * FilePickerActivity 的 native 还原（只剩 onCreate；其余方法在 dex 里本来就是 Java）。
 *
 * 依据 0xe0d60（1652 insns）：
 *   super(c.c.a.y2).onCreate → setContentView(0x7f0c0021) →
 *   q = getIntent().getIntExtra("picker_mode", 0) →
 *   w = prefs.getString("last_used_directory" + q, Environment.getExternalStorageDirectory().getAbsolutePath()) →
 *   Toolbar(0x7f090252) + 关标题 →
 *   0x7f090285 是「选择当前目录」按钮（TextView，setText(0x7f1100db)，点它走本类的 onClick）→
 *   s = (TextView) findViewById(0x7f090284) →
 *   0x7f09028b 是「上级目录」按钮（同样挂 onClick）→
 *   SDK ≥ 23 时补申请读写存储权限 →
 *   标题 r().p(0x7f1100e5) 和副标题 r().q("请选择文件") →
 *   z() 刷新列表。
 *
 * 两点说明：
 *   1. 原实现把 `this` 当 OnClickListener（类实现了 View.OnClickListener，onClick/ z 都留在 dex 里没被 dex2c 搬走）。
 *      这里不重写它们：点击通过 PickerClick 转发到本类的 onClick，刷新用反射调 z()。
 *   2. 原实现里 q ∈ 0..4 有一张跳转表，几个分支最后都落到同一个 `setText(0x7f1100db)`，
 *      差别只体现在文案上，这里按公共分支写；结尾那个 setVisibility(8) 作用在「上级目录」按钮上。
 */
public class FilePickerActivity extends c.c.a.y2 {

    public static final int B = 0;

    public int q;
    public TextView s;
    public String w;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(0x7f0c0021);

        this.q = getIntent().getIntExtra("picker_mode", 0);

        SharedPreferences prefs = Smu.prefs(this);
        this.w = prefs.getString(
                AdbRef.e("last_used_directory").append(this.q).toString(),
                Environment.getExternalStorageDirectory().getAbsolutePath());

        w((androidx.appcompat.widget.Toolbar) findViewById(0x7f090252));
        r().m(true);

        TextView chooseHere = (TextView) findViewById(0x7f090285);
        chooseHere.setOnClickListener(new PickerClick(this));
        chooseHere.setText(0x7f1100db);

        this.s = (TextView) findViewById(0x7f090284);

        TextView up = (TextView) findViewById(0x7f09028b);
        up.setOnClickListener(new PickerClick(this));

        if (Build.VERSION.SDK_INT >= 23) {
            String[] perms = {
                    "android.permission.READ_EXTERNAL_STORAGE",
                    "android.permission.WRITE_EXTERNAL_STORAGE"
            };
            if (Smu.permissionCheck(this, perms[0]) != 0
                    || Smu.permissionCheck(this, perms[1]) != 0) {
                Smu.requestPermissions(this, perms, 1);
            }
        }

        r().p(0x7f1100e5);
        up.setVisibility(8);
        r().q("请选择文件");

        try {
            FilePickerActivity.class.getMethod("z").invoke(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

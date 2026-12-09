package com.didjdk.adbhelper;

import android.os.Bundle;
import android.widget.ProgressBar;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * AppPickerActivity 的 native 还原（只剩 onCreate）。
 *
 * 依据 0x66fd0（752 insns）：setContentView(0x7f0c001d) → 关标题 →
 * t = (ProgressBar) findViewById(0x7f0901bc) → q = (RecyclerView) findViewById(0x7f0901ca) →
 * q.setLayoutManager(new LinearLayoutManager(1, false)) → r = new AppPickerActivity$a(this) →
 * s = new ArrayList() → new Thread(new c.c.a.w2(this)).start()（后台扫已安装应用）。
 *
 * 适配器 r 的类型是 AppPickerActivity$a（RecyclerView.g 的子类）。Java 源码里写
 * `AppPickerActivity$a` 会被 ecj 当成嵌套类型名去解析，而 $a 这一轮并没有还原成源码，
 * 所以这里用反射构造并写回字段 r —— 类本身没动，跑起来和原实现一样。
 */
public class AppPickerActivity extends b.b.c.j {

    public static final int u = 0;

    public RecyclerView q;
    public List<android.content.pm.PackageInfo> s;
    public ProgressBar t;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(0x7f0c001d);
        r().m(true);

        this.t = (ProgressBar) findViewById(0x7f0901bc);
        this.q = (RecyclerView) findViewById(0x7f0901ca);
        this.q.setLayoutManager(new LinearLayoutManager(1, false));

        try {
            Class<?> cls = Class.forName("com.didjdk.adbhelper.AppPickerActivity$a");
            Object adapter = cls.getConstructor(AppPickerActivity.class).newInstance(this);
            AppPickerActivity.class.getField("r").set(this, adapter);
        } catch (Exception e) {
            e.printStackTrace();
        }

        this.s = new ArrayList();
        new Thread(new c.c.a.w2(this)).start();
    }
}

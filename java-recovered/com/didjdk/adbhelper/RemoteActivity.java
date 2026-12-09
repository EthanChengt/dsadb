package com.didjdk.adbhelper;

import android.content.Intent;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.didjdk.adbhelper.view.ControlView;

/**
 * RemoteActivity 的 native 还原（只有 onCreate 是 native，其余方法留在 dex 里）。
 *
 * 依据 0x111348（3489 条指令）与 analysis/calls/RemoteActivity_onCreate.txt。
 *
 * 入口顺序：
 *   super.onCreate(bundle) → 从 Intent 取九项参数 → getIntent().getBooleanExtra("fullScreen")
 *   → savedInstanceState 非空时用它的 "fullScreen" 覆盖 w
 *   → w 为真时 getWindow().getDecorView().setSystemUiVisibility(0x1706)
 *   → setContentView(0x7f0c0023)（res/layout/a9.xml）
 *   → 两个画面层 m7/nm、状态文字 ly、转圈 lj、控制层 d9
 *   → 右侧工具条 lv（gm 展开/收起）+ 五个按钮 gx..gu + 底部条 lw（kj..kg 四个按钮）
 *   → 依 t（Intent 里的 navigation）决定 d9 与 lw 的可见性。
 *
 * 资源 id 是 dex2c 用「基准 movk + add 偏移」折叠出来的，不能直接抄伪代码里的数：
 * 这里的 id 已经按 res/layout/a9.xml 逐个核对过。
 *
 * 无 so 变体只替换方法体，字段与构造器仍取原 smali，下面的字段声明只服务编译期。
 */
public class RemoteActivity extends c.c.a.y2 {

    public String q;
    public String r;
    public int s;
    public int t;
    public String u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public boolean A;
    public int B;
    public SurfaceView Q;
    public ControlView R;
    public TextView S;
    public ProgressBar T;
    public ImageView U;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();
        this.q = intent.getStringExtra("ADB");
        this.r = intent.getStringExtra("SERVER_DIR");
        this.A = intent.getBooleanExtra("COMPATIBLE_MODE", false);
        this.B = intent.getIntExtra("API", 21);
        this.s = intent.getIntExtra("maxSize", 0);
        this.u = intent.getStringExtra("bitRate");
        this.v = intent.getBooleanExtra("keepAspectRatio", false);
        this.t = intent.getIntExtra("navigation", 0);
        this.x = intent.getBooleanExtra("turnScreenOff", false);
        this.y = intent.getBooleanExtra("renderAll", false);
        this.z = intent.getBooleanExtra("stayAwake", false);

        this.w = getIntent().getBooleanExtra("fullScreen", false);
        if (savedInstanceState != null) {
            this.w = savedInstanceState.getBoolean("fullScreen");
        }

        if (this.w) {
            // LAYOUT_STABLE | LAYOUT_HIDE_NAVIGATION | LAYOUT_FULLSCREEN
            // | HIDE_NAVIGATION | FULLSCREEN | IMMERSIVE_STICKY
            getWindow().getDecorView().setSystemUiVisibility(0x1706);
        }

        setContentView(0x7f0c0023);

        // 兼容模式（A）下用 ImageView 显示整帧，否则直接画到 SurfaceView。
        this.U = (ImageView) findViewById(0x7f0901dd);
        this.Q = (SurfaceView) findViewById(0x7f090212);
        this.Q.getHolder().addCallback(new c.c.a.q3(this));
        this.U.setVisibility(this.A ? View.VISIBLE : View.GONE);
        this.Q.setVisibility(this.A ? View.GONE : View.VISIBLE);

        this.S = (TextView) findViewById(0x7f0901d4);
        this.T = (ProgressBar) findViewById(0x7f0901c5);
        this.R = (ControlView) findViewById(0x7f090092);

        // 右侧工具条：lv 自身作为参数传给 n1（展开/收起），按钮各自一个监听器。
        ConstraintLayout panel = (ConstraintLayout) findViewById(0x7f0901d1);
        ((ImageView) findViewById(0x7f09010f)).setOnClickListener(new c.c.a.n1(panel));
        ((ImageView) findViewById(0x7f09011a)).setOnClickListener(new c.c.a.q1(this));
        ((ImageView) findViewById(0x7f090119)).setOnClickListener(new c.c.a.o1(this));
        ((ImageView) findViewById(0x7f090118)).setOnClickListener(new c.c.a.h1(this));
        ((ImageView) findViewById(0x7f090117)).setOnClickListener(new c.c.a.l1(this));

        // 底部条：kj 是右对齐的返回/关闭，另外三个是功能键。
        View bottom = findViewById(0x7f0901d2);
        ((ImageView) findViewById(0x7f0901a0)).setOnClickListener(new c.c.a.t1(this));
        ((ImageView) findViewById(0x7f09019e)).setOnClickListener(new c.c.a.v1(this));
        ((ImageView) findViewById(0x7f09019d)).setOnClickListener(new c.c.a.r1(this));
        ((ImageView) findViewById(0x7f09019f)).setOnClickListener(new c.c.a.w1(this));

        // navigation：0 显示控制层与底部条，1 只显示底部条，2 两个都藏起来。
        View nav = findViewById(0x7f0900ae);
        switch (this.t) {
            case 0:
                nav.setVisibility(View.VISIBLE);
                bottom.setVisibility(View.GONE);
                break;
            case 1:
                nav.setVisibility(View.GONE);
                bottom.setVisibility(View.VISIBLE);
                break;
            case 2:
                nav.setVisibility(View.GONE);
                bottom.setVisibility(View.GONE);
                break;
            default:
                break;
        }
    }
}

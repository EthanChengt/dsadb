package com.didjdk.adbhelper;

/**
 * 页签适配器的计数实现（原 smali 类名 MainActivity$c，父类 b.m.b.w）。
 *
 * 依据 0xe9930..0xe9a2c：return this.h.H.b();
 */
public class MainActivity$c extends b.m.b.w {

    public final MainActivity h;

    public MainActivity$c(MainActivity activity) {
        this.h = activity;
    }

    /** 原构造器：先把 MainActivity 存进 h，再 super(FragmentManager)。dex 里已有，这里只为编译。 */
    public MainActivity$c(MainActivity activity, b.m.b.r fm) {
        super(fm);
        this.h = activity;
    }

    @Override
    public int c() {
        return this.h.H.b();
    }
}

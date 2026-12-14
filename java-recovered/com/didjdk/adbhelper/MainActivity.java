package com.didjdk.adbhelper;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

/**
 * MainActivity 的 native 还原（本轮先做小方法，onCreate / onActivityResult / y / onDestroy 在下一批）。
 * 类结构照抄 smali：父类 c.c.a.y2，字段 A~M 与 q~z 原样保留。
 *
 * onStop                    依据 0x106a48：只有 super.onStop()。
 * onKeyDown                 依据 0x1046e0：super.onKeyDown(keyCode, event) 直接返回。
 * onConfigurationChanged    依据 0xf3d54：super 调用后读 newConfig.orientation（结果未使用）。
 * onCreateOptionsMenu       依据 17 insns 单块：返回 true。
 * onBackPressed             依据 0xf30c8..0xf3230：this.H.a(this.z).I0()（关掉当前页签的 fragment）。
 */
public class MainActivity extends c.c.a.y2 {

    public static final int M = 0;

    public ViewPager A;
    public com.google.android.material.tabs.TabLayout B;
    public TextView C;
    public TextView D;
    public com.google.android.material.floatingactionbutton.FloatingActionButton E;
    public com.google.android.material.floatingactionbutton.FloatingActionButton F;
    public android.widget.LinearLayout G;
    public c.c.a.m3 H;
    public MainActivity$c I;
    public c.c.a.r3 J;
    public android.content.BroadcastReceiver K;
    public b.q.a.a L;

    public boolean q;
    public boolean r;
    public long s;
    public String t;
    public String u;
    public boolean v;
    public String w;
    public String x;
    public String y;
    public int z;

    @Override
    public void onStop() {
        super.onStop();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int orientation = newConfig.orientation;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override
    public void onBackPressed() {
        this.H.a(this.z).I0();
    }

    /**
     * 依据 0xeac48..0xeb124（结果码 0）、0xea754..0xeac44（1）、
     * 0xeb124..0xebe48（2）、0xebe4c..0xec6c4（3），收尾统一在 0xec6c4..0xec744 调 super。
     *
     * 分派的键是 resultCode，不是 requestCode —— 0xe6fc 处 `cbz w20` / 0xea750 处 `cmp w20,#1`
     * 用的 w20 来自入口 0xea5a8 的 `mov w20, w3`（w3 = 第二个 jint）。三点旁证：
     *   - FilePickerActivity 的 picker_mode 决定返回码：0 → 多选文件 + selectedFiles_return，
     *     1 / 2 → 当前目录 + currentDirectory_return；
     *   - SettingsActivity.onActivityResult 里是 `if-ne p2, 1`（p2 = resultCode）再读同一个 extra；
     *   - FastbootActivity 的同一个 native 用 `cmp w20, #4` 读 selectedFile_return。
     * 也就是这个 App 把结果码当动作码，requestCode 一路没用上，只在末尾转给 super。
     *
     * 四个分支都是「拼一条 adb 命令 → 交给该页签的 r3 通道 → 弹提示」：
     *   0  selectedFiles_return（ArrayList）：逐个 "push <文件> <page.d0>"，最后整批一次发出；
     *   1  currentDirectory_return：把 page.X 里选中的设备文件逐个 "pull" 到该目录，完事 page.O0(false)；
     *   2  currentDirectory_return + App 页签：把 page.v0 里的 apk（v0[0] 设备路径、v0[1] 文件名）
     *      拉成 "<目录>/<v0[1]>.apk 2>&1;echo $?"；
     *   3  selectedAPK_return：对本地 apk 发 "install -r <path> 2>&1;echo $?"。
     * 每个分支末尾都追加 "echo $?" + 该页签的随机标记串（a.j() 生成），供 r3 切分输出。
     */
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (resultCode) {
            case 0: {
                java.util.ArrayList files = data.getStringArrayListExtra("selectedFiles_return");
                c.c.a.x3.k0.t page = (c.c.a.x3.k0.t) this.H.a(3);
                java.util.Objects.requireNonNull(page);
                StringBuilder sb = new StringBuilder();
                page.B0 = files.size();
                for (Object o : files) {
                    String file = (String) o;
                    sb.append(page.W).append("push ").append(file).append(" ")
                            .append(page.d0).append(";echo $?").append(page.g0).append(";");
                }
                page.l0.c(sb.toString() + "echo $?" + page.h0);
                Smu.G(page, page.y(2131820857) + page.B0 + page.y(2131820675));
                break;
            }
            case 1: {
                String dir = data.getStringExtra("currentDirectory_return");
                c.c.a.x3.k0.t page = (c.c.a.x3.k0.t) this.H.a(3);
                String target = Smu.q(dir);
                StringBuilder sb = new StringBuilder();
                page.B0 = 0;
                for (Object o : page.X) {
                    c.c.a.x3.k0.v item = (c.c.a.x3.k0.v) o;
                    page.B0 = page.B0 + 1;
                    sb.append(page.W).append("pull ").append(item.l).append(" ")
                            .append(target).append(";echo $?").append(page.g0).append(";");
                }
                page.l0.c(sb.toString() + "echo $?" + page.h0);
                Smu.G(page, page.y(2131820640) + page.B0 + page.y(2131820675));
                page.O0(false);
                break;
            }
            case 2: {
                String dir = data.getStringExtra("currentDirectory_return");
                c.c.a.x3.i0.q page = (c.c.a.x3.i0.q) this.H.a(4);
                String target = Smu.q(dir);
                StringBuilder sb = new StringBuilder();
                sb.append(page.W).append("pull ").append(page.v0[0]).append(" ")
                        .append(target).append("/").append(page.v0[1]).append(".apk")
                        .append(" 2>&1;echo $?").append(page.r0);
                page.j0.c(sb.toString());
                page.M0(page.y(2131820640));
                break;
            }
            case 3: {
                String apk = data.getStringExtra("selectedAPK_return");
                c.c.a.x3.i0.q page = (c.c.a.x3.i0.q) this.H.a(4);
                String path = Smu.q(apk);
                StringBuilder sb = new StringBuilder();
                sb.append(page.W).append("install -r ").append(path)
                        .append(" 2>&1;echo $?");
                sb.append(page.p0);
                page.j0.c(sb.toString());
                page.M0(page.y(2131820671));
                break;
            }
            default:
                break;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    /**
     * 依据 0x108e9c..0x10a460：整个界面骨架的搭法。
     *   H = new c.c.a.m3()（页签数据源）；
     *   紧接着一段 new StringBuilder("mFragmentList").append(H.a(1)).toString() 是反射残留，
     *   结果被丢弃（原样的空转代码，见 docs/noso-status.md 里 z3.g 的同类说明）；
     *   I = new MainActivity$c(this, m())（m() 是 FragmentManager）；
     *   A/B/E/F/G 依次 findViewById 并配置；E、F 两个 FAB 先隐藏；
     *   A.setOffscreenPageLimit(H.b())；
     *   末尾给 ViewPager 的 S（混淆后的 onPageChangeListeners）补一个 ArrayList 再 add(o3)。
     */
    public final void y() {
        this.H = new c.c.a.m3();

        StringBuilder unused = new StringBuilder("mFragmentList");
        unused.append(this.H.a(1));
        unused.toString();

        this.I = new MainActivity$c(this, m());
        this.A = (ViewPager) findViewById(0x7f090299);
        this.A.setAdapter(this.I);
        this.B = (com.google.android.material.tabs.TabLayout) findViewById(0x7f090217);
        this.B.setupWithViewPager(this.A);
        this.E = (com.google.android.material.floatingactionbutton.FloatingActionButton) findViewById(0x7f0900c3);
        this.F = (com.google.android.material.floatingactionbutton.FloatingActionButton) findViewById(0x7f0900c4);
        this.E.setVisibility(View.GONE);
        this.F.setVisibility(View.GONE);
        this.G = (android.widget.LinearLayout) findViewById(0x7f0900d9);
        this.A.setOffscreenPageLimit(this.H.b());

        c.c.a.o3 listener = new c.c.a.o3(this);
        if (this.A.S == null) {
            this.A.S = new java.util.ArrayList();
        }
        this.A.S.add(listener);
    }


    /**
     * 依据 0xf4a3c..0xf87fc（4068 insns，13 个异常处理块）。流程：
     *   1) b.b.i.c1.b = true（全局标记）；
     *   2) savedInstanceState 非空走恢复：u/v/y 从 Bundle 取；否则从 Intent 取 ADB / deviceFromUSB；
     *   3) setContentView(0x7f0d0000) → setRequestedOrientation(1) → y()；
     *   4) NavigationView(2131296577) 头部两个 TextView（2131296801/2131296800）写 model/address，
     *      头部按钮 2131296256 挂 d1，Toolbar(2131296749) 交给 w()，导航键挂 c1(drawer)，
     *      头部图片 2131296406 挂 f1(drawer)，菜单项选择挂 g1；
     *   5) 注册 LocalBroadcastManager 接收器 K，动作 com.didjdk.adbhelper.USB_DEVICE_DETACHED。
     *      注意 0xf6780..0xf73e0 是 LBM.registerReceiver 被内联后的样子（b/c 两层 HashMap），
     *      这里按内联前的等价逻辑还原；
     *   6) savedInstanceState 非空：z = Bundle.getInt("FragmentIndex")；
     *      否则：建 r3 通道（h=true、j=Handler(e1)）、发 u + "shell"、
     *      Handler().postDelayed(b1, 1000)、z = parseInt(偏好 default_fragment, "0")（异常打印）；
     *   7) 适配器刷新（0xf83d4 是 PagerAdapter.notifyDataSetChanged 内联：b.onChanged + a.notifyChanged）；
     *   8) 最后 z(z) 定位到该页签。
     */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Smu.markStarted();

        if (savedInstanceState != null) {
            this.u = savedInstanceState.getString("ADB");
            this.v = savedInstanceState.getBoolean("deviceFromUSB");
            this.y = savedInstanceState.getString("API_LEVEL");
        } else {
            this.u = getIntent().getStringExtra("ADB");
            this.v = getIntent().getBooleanExtra("deviceFromUSB", false);
        }

        setContentView(0x7f0c0022);
        setRequestedOrientation(1);
        y();

        com.google.android.material.navigation.NavigationView nav =
                (com.google.android.material.navigation.NavigationView) findViewById(0x7f0901a3);
        androidx.drawerlayout.widget.DrawerLayout drawer =
                (androidx.drawerlayout.widget.DrawerLayout) findViewById(0x7f0900af);

        this.C = (TextView) nav.c(0).findViewById(0x7f090283);
        this.D = (TextView) nav.c(0).findViewById(0x7f090282);
        this.C.setText(getIntent().getStringExtra("model"));
        this.D.setText(getIntent().getStringExtra("address"));

        nav.c(0).findViewById(0x7f090062).setOnClickListener(new c.c.a.d1(this));

        androidx.appcompat.widget.Toolbar toolbar =
                (androidx.appcompat.widget.Toolbar) findViewById(0x7f09024f);
        w(toolbar);
        toolbar.setNavigationOnClickListener(new c.c.a.c1(drawer));
        ((android.widget.ImageView) nav.c(0).findViewById(0x7f0900f8))
                .setOnClickListener(new c.c.a.f1(drawer));
        // 桩里的 NavigationView$a 带 InnerClasses、c.c.a.g1 按二进制名引用同一接口，
        // ecj 把两者认成不同类型（传参和强转都报错），改用反射挂载。
        try {
            nav.getClass()
                    .getMethod("setNavigationItemSelectedListener",
                            com.google.android.material.navigation.NavigationView.a.class)
                    .invoke(nav, new c.c.a.g1(this));
        } catch (Exception e) {
            e.printStackTrace();
        }

        android.content.IntentFilter filter = new android.content.IntentFilter();
        filter.addAction("com.didjdk.adbhelper.USB_DEVICE_DETACHED");
        this.K = new MainActivity$a(this);
        this.L = Smu.localBroadcastManager(this);

        b.q.a.a.c record = new b.q.a.a.c(filter, this.K);
        java.util.ArrayList list = (java.util.ArrayList) this.L.b.get(this.K);
        if (list == null) {
            list = new java.util.ArrayList(1);
            this.L.b.put(this.K, list);
        }
        list.add(record);
        for (int i = 0; i < filter.countActions(); i++) {
            String action = filter.getAction(i);
            java.util.ArrayList actionList = (java.util.ArrayList) this.L.c.get(action);
            if (actionList == null) {
                actionList = new java.util.ArrayList(1);
                this.L.c.put(action, actionList);
            }
            actionList.add(record);
        }

        if (savedInstanceState != null) {
            this.z = savedInstanceState.getInt("FragmentIndex");
        } else {
            this.J = new c.c.a.r3(this);
            this.J.h = true;
            this.J.j = new android.os.Handler(new c.c.a.e1(this));
            this.J.c(this.u + "shell");
            new android.os.Handler().postDelayed(new c.c.a.b1(this), 1000);
            try {
                this.z = Integer.parseInt(Smu.prefs(this).getString("default_fragment", "0"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (this.I != null) {
            // PagerAdapter.notifyDataSetChanged 被内联：先通知 ViewPager 的观察者，再通知数据集观察者
            this.I.b.onChanged();
            this.I.a.notifyChanged();
        }

        // 页签图标：setupWithViewPager 建出来的 tab 没有文本也没有图标，图标只由 z(i) 一个一个补
        // （全工程唯一调用 TabLayout$g.a(Drawable) 的地方）。只走 z(z) 的话，只有当前页签有图标，
        // 其余页签是空白——这里按 H.b 里的图标表把每个页签都补一遍。
        if (this.B != null && this.H != null) {
            int tabCount = this.H.b();
            for (int i = 0; i < tabCount; i++) {
                com.google.android.material.tabs.TabLayout.g tab = this.B.g(i);
                if (tab == null || tab.f == null) {
                    continue;
                }
                tab.a(Smu.icon(tab.f.getContext(), ((Integer) this.H.b.get(i)).intValue()));
            }
        }

        z(this.z);
    }

    /**
     * 依据 0x105064..0x1054c0：super 之后依次写 FragmentIndex / deviceFromUSB / ADB / API_LEVEL。
     * 布尔量取自字段 v（0x1051d8 GetBooleanField v）。
     */
    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("FragmentIndex", this.z);
        outState.putBoolean("deviceFromUSB", this.v);
        outState.putString("ADB", this.u);
        outState.putString("API_LEVEL", this.y);
    }

    /**
     * 依据 0x1070b4..0x1076c0：弹一个确认对话框。
     * 三个文案是 getString(0x7f110124 / 0x7f110035 / 0x7f1100bf)：
     * 分别进 e(String)（副标题位）、b(String)（正文）、c(String)（主按钮文案）；
     * 主按钮 e 挂 MainActivity$b（setResult(-1) + dismiss + 返回上一页），最后 show()。
     */
    public void x() {
        c.c.a.a4.h dialog = new c.c.a.a4.h(this);
        dialog.e(getString(2131820836));
        dialog.b(getString(2131820597));
        dialog.c(getString(2131820735));
        dialog.e.setOnClickListener(new MainActivity$b(this, dialog));
        dialog.a.show();
    }

    /**
     * 依据 0x10df68..0x10e4a4：切页签。
     *   A.setCurrentItem(i)；
     *   r() 非空时 p(((Integer) H.c.get(i)).intValue())（标题栏跟着换）；
     *   0x10e464 处 ccmp w23,w21 + b.ge → i >= H.b() 就直接返回；
     *   否则取 B.g(i) 这个 Tab，用 H.b.get(i) 的图标资源设背景。
     */
    public void z(int i) {
        this.A.setCurrentItem(i);

        b.b.c.a bar = r();
        if (bar != null) {
            bar.p(((Integer) this.H.c.get(i)).intValue());
        }

        if (i >= this.H.b()) {
            return;
        }
        com.google.android.material.tabs.TabLayout.g tab = this.B.g(i);
        tab.a(Smu.icon(tab.f.getContext(),
                ((Integer) this.H.b.get(i)).intValue()));
    }

    /**
     * 依据 0x100304..0x1019d0：
     *   J 非空时通过 shell 通道 c(String) 发一条清理命令：
     *     "rm -rf " + t + "/adbhelper_server.apk;rm -rf " + t + "/scrcpy_server.apk;rm -rf " + t + "/oat"
     *   L 非空时注销 K 这个 LocalBroadcastManager 接收器 —— 注意这段在 so 里被 dex2c 内联了
     *   （0x100b94..0x101940 全是 b.q.a.a 的 mReceivers/mActions 操作），这里按内联前的等价逻辑重写：
     *     filters = L.b.remove(K)；倒序遍历，把 ReceiverRecord.dead 置真，
     *     再按 filter 的每个 action 从 L.c 取下表、倒序摘掉指向 K 的记录，表空了就把 action 也删掉。
     *   最后 super.onDestroy()。
     */
    @Override
    public void onDestroy() {
        if (this.J != null) {
            this.J.c("rm -rf " + this.t + "/adbhelper_server.apk;rm -rf "
                    + this.t + "/scrcpy_server.apk;rm -rf " + this.t + "/oat");
        }
        if (this.L != null) {
            java.util.ArrayList filters = (java.util.ArrayList) this.L.b.remove(this.K);
            if (filters != null) {
                for (int i = filters.size() - 1; i >= 0; i--) {
                    b.q.a.a.c record = (b.q.a.a.c) filters.get(i);
                    record.d = true;
                    android.content.IntentFilter filter = record.a;
                    for (int j = filter.countActions() - 1; j >= 0; j--) {
                        String action = filter.getAction(j);
                        java.util.ArrayList list = (java.util.ArrayList) this.L.c.get(action);
                        if (list == null) {
                            continue;
                        }
                        for (int k = list.size() - 1; k >= 0; k--) {
                            b.q.a.a.c item = (b.q.a.a.c) list.get(k);
                            if (item.b == this.K) {
                                item.d = true;
                                list.remove(k);
                            }
                        }
                        if (list.size() <= 0) {
                            this.L.c.remove(action);
                        }
                    }
                }
            }
        }
        super.onDestroy();
    }
}

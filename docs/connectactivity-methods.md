# ConnectActivity 其余方法

接 `docs/connectactivity-oncreate.md`。`ConnectActivity` 的 18 个方法（含 4 个内部类的方法）
已全部过了一遍：先是除 `onOptionsItemSelected`（2904 条指令）和 `$d.onReceive`（3461 条）
之外的 16 个，最后一轮把这两个大的也补齐了。

产物：`java-recovered/com/didjdk/adbhelper/ConnectActivity.java`
新证据：`analysis/resolve-map-all.txt`（91 个函数的解析目标全表，2916 行）

## 方法清单

| 方法 | 地址 | 指令 | 结论 |
| --- | --- | --- | --- |
| `onCreate` | 0x80f5c | 6403 | 见另一份笔记 |
| `onResume` | 0x9ec2c | 535 | 置前台标志；`K` 为真时发一条 adb 命令；2 秒后回调 |
| `onStop` | 0xa0db0 | 111 | `super.onStop()`；`u = false`；`B()` 存历史 |
| `onDestroy` | 0x93ac0 | 420 | 注销广播、删密钥文件、`killProcess(myPid())` |
| `onBackPressed` | 0x7f158 | 360 | 双击退出（2 秒窗口） |
| `onCreateOptionsMenu` | 0x92d20 | 104 | `inflate(R.menu.a, menu)` |
| `onActivityResult` | 0x7e964 | 70 | 只调 `super` |
| `A(UsbDevice)` | 0x7935c | 223 | AOA 检测（255/66/1） |
| `y(UsbDevice)` | 0xa34ec | 114 | 起 `$a` 线程 |
| `z()` | 0xa3fc8 | 88 | `this.B.dismiss()` |
| `C(String)` | 0x7c984 | 389 | 进度框 + 取「最后一个点之前」的前缀 + 起 `c.c.a.m` 线程 |
| `B()` | 0x7a344 | 503 | 历史列表拼成 `a,b,c,` 存进 SharedPreferences |
| `x(...)` | 0xa17b0 | 473 | `openDevice` → `claimInterface` → 起 `c.c.a.d3` 线程 |
| `$a.run` | 0x6a04c | 423 | 再判一次 AOA，然后交给 `x` |
| `$b.getView` | 0x6bfd4 | 779 | 列表行：图标 + 两行文字，按当前连接地址高亮 |
| `$c.getView` | 0x6f018 | 473 | 下拉行：文字 + 删除按钮（`c.c.a.h`） |
| `onOptionsItemSelected` | 0x95f94 | 2904 | `switch(id - R.id.az)` 五项分发 + home 弹说明框 |
| `$d.onReceive` | 0x71a30 | 3461 | 拔出 / 插入 / 授权三类广播 |

## 生命周期

**onResume** 是「回来就把 adb 拉起来」：

```java
super.onResume();
this.u = true;
if (this.K) {                                  // 0x9edb8 GetBooleanField K
    StringBuilder sb = new StringBuilder();
    sb.append(this.w).append(this.s);           // adb 路径 + 服务器地址
    c.a.a.a.a.g(sb, this.W, this.I);           // 走命令通道 1
}
new Handler().postDelayed(new c.c.a.u(this), 2000);
```

`this.s` 就是 onCreate 里解密的 `smWBkeFvo/zBcBMtm/WKVA==`，默认值 `"localhost:5008"`。
也就是说这条命令是 `<adb> <addr>`，2 秒后再由 `c.c.a.u` 收尾（大概是 `adb devices` 之类的回读）。

**onDestroy 会自杀**：

```java
super.onDestroy();
unregisterReceiver(this.T);
new File(getFilesDir().getAbsolutePath(), this.t.a("pWWFjud4")).delete();   // 删密钥文件
b.s.m.c(this);
android.os.Process.killProcess(android.os.Process.myPid());                 // 0x940cc
```

这对改造是关键约束：`ConnectActivity` 一旦 destroy，整个 App 进程就没了。
调试时如果改完代码看不到日志，先确认不是走到这里被杀的。要临时观察，可以先把
`killProcess` 那一行换成 try/catch 或日志。

**双击退出**：

```java
public void onBackPressed() {
    B();                                  // 先落盘历史
    if (this.A) { this.f.a(); return; }   // 第二次：真正后退
    this.A = true;                        // 第一次：提示，2 秒后由 c.c.a.n 重置
    b.s.m.H(this, getString(0x7f110000)); // Toast，文案是 "Navigate home"
    new Handler().postDelayed(new c.c.a.n(this), 2000);
}
```

`getString(0x7f110000)` 对应 `res/values/strings.xml` 里 `name="a"` 的
`"Navigate home"` —— 这是 Toolbar 返回键的无障碍描述被误用成了提示语，
原文大概是想用「再按一次退出」但引用错了资源。改文案时注意这里是硬引用。

## USB 调用链

```
onCreate / onReceive
   └─ y(device)                        new ConnectActivity$a(this, device).start()
        └─ $a.run()                    重新判 AOA
             └─ x(act, device, itf)    openDevice → claimInterface → new d3(...).start()
```

`x` 的签名带 `ConnectActivity` 参数（`Java_..._x__Lcom_didjdk_adbhelper_ConnectActivity_2...`），
说明它是静态方法；失败路径会把 `this.Q` 置空并关连接：

```java
static boolean x(ConnectActivity act, UsbDevice device, UsbInterface itf) {
    UsbDeviceConnection conn = act.R.openDevice(device);
    if (conn != null && conn.claimInterface(itf, true)) {
        new Thread(new c.c.a.d3(act, conn, itf)).start();
        act.Q = device;
        return true;
    }
    if (conn != null) conn.close();
    act.Q = null;
    return false;
}
```

`$a.run` 里那句 `Objects.requireNonNull(this.c.U)` 说明 `U` 是个必须存在的字符串，
为空直接抛 —— 大概率是 adb 路径或工作目录，赋值点在别的函数。

## 适配器

`$b` / `$c` 都继承 `android.widget.ArrayAdapter`（不是 BaseAdapter），
各自有一个 `int b` 字段存行布局：

| 内部类 | 行布局 | 控件 | 用途 |
| --- | --- | --- | --- |
| `$b` | `R.layout.ap` | `R.id.gk`(ImageView) `R.id.qa`(TextView) `R.id.qb`(TextView) | 设备/包列表，按 `this.c.r` 高亮当前连接 |
| `$c` | `R.layout.ax` | `R.id.m2`(TextView) `R.id.a`(ImageView) | 下拉历史，点 `R.id.a` 触发 `c.c.a.h(this, item)` 删除 |

`$b` 的元素类型是 `c.c.a.w3.a`（有 `a`、`c` 两个 String 字段），
比较的是 `item.a.equals(this.c.r)` 和 `item.c.equals(this.c.r)` —— 即包名或地址与当前
连接目标相同就换图标/文字。具体 drawable 常量是 `0x7f08xxxx` 段，没逐个取值。

## C(String) 的一个细节

```java
int idx = msg.lastIndexOf(".");
String prefix = msg.substring(0, idx + 1);
```

机器码 0x7ccf8–0x7cd00 是 `neg w8, w24; mov w9,#1; sub w8, w9, w8`，
配合 jvalue 里第一槽为 0，得到 `substring(0, idx + 1)` —— 保留到最后一个点为止。
传进来的 `msg` 应该是文件名/路径，`prefix` 拿去给 `c.c.a.m` 做后续处理。

## onOptionsItemSelected（0x95f94，2904 条）

### 先纠正一件事：菜单是 R.menu.g

前几轮一直写的是「`inflate(R.menu.a, menu)`」，实际常量在 0x92e38：

```
0x92e34  mov  w8, #0x7f0d0000
0x92e38  movk w8, #6            ; w8 = 0x7f0d0006 = R.menu.g
0x92e58  MenuInflater.inflate(w8, menu)
```

`R.menu.g`（`project/res/menu/g.xml`）只有五项：`b6`、`az`、`b7`、`b8`、`b9`。
之前对到 `a.xml` 的九个 id（`kb…kc`）是错的，`a.xml` 根本不是这个 Activity 的菜单。

### switch 是「减基址 + 跳转表」

编译器把 `switch (id - R.id.az)` 编成了查表形式：

```
0x96104  mov  w8, #0x80f60000     ; MOVZ  0x80f6, lsl 16
0x96108  movk w8, #0xffc2         ; w8 = 0x80f6ffc2 = -0x7f09003e (R.id.az)
0x9610c  add  w8, w21, w8         ; w8 = itemId - R.id.az
0x96114  cmp  w8, #0xa
0x9611c  b.hi 0x96274             ; 越界 → 默认分支
0x96128  ldrsw x8, [x9, x8, lsl #2]   ; x9 = 0x15b404
0x96130  br   x8
```

`R.id.az = 0x7f09003e` 与 `R.id.b6/b7/b8/b9 = 0x7f090045..0x48` 之间只差 7~10，
所以这段连续编号正好覆盖 11 项——1..6 项（`b0..b5`）在这份菜单里不存在，落回 default。

跳转表在 `0x15b404`，11 个 int32 相对偏移，读出来是：

| index | 目标 | 菜单项 | 做什么 |
| --- | --- | --- | --- |
| 0 | 0x96134 | `az`「fastboot命令」 | `startActivity(new Intent(this, FastbootActivity.class))` |
| 1..6 | 0x96af4 | （`b0..b5`，无） | `super.onOptionsItemSelected(item)` |
| 7 | 0x97200 | `b6` | 弹 `c.c.a.a4.e` 参数对话框 |
| 8 | 0x96d28 | `b7` | `<adb> <服务器地址>` → 通道 I、标签 W |
| 9 | 0x97ec4 | `b8` | 断开状态 + `<adb> <密文1> <adb> <密文2>` → 通道 I、标签 V |
| 10 | 0x96b78 | `b9` | `startActivity(new Intent(this, SettingsActivity.class))` |

默认分支（0x96274）只多做一件事：`itemId == android.R.id.home`（0x01020000）时弹「说明」框，
其余直接 `super`。

### 每个 case 的细节

`b6`（0x972c4 起）用 `c.c.a.a4.e` 这个对话框。这个类是**纯 Java**，源码就在
`java-source/c/c/a/a4/e.java`，所以每个调用都能对着看：

```java
c.c.a.a4.e dlg = new c.c.a.a4.e(this);
dlg.d(getString(R.string.d4));         // d(String)：设标题
dlg.d.setVisibility(View.VISIBLE);
dlg.d.setText(R.string.d6);
dlg.e.setHint(getString(R.string.dn)); // e 是 TextInputLayout
dlg.g.setInputType(2);                 // TYPE_CLASS_NUMBER
dlg.f.setVisibility(View.VISIBLE);
dlg.f.setHint(getString(R.string.d2));
dlg.c(getString(R.string.d3));         // c(String)：设「确定」按钮
dlg.i.setOnClickListener(new c.c.a.v(this, dlg));   // 覆盖 c() 里的默认 dismiss
dlg.e();                               // Timer 200ms 后 show()
```

`c.c.a.v`（源码 `java-source/c/c/a/v.java`）拿到「确定」后做的是：取 `dlg.g` 和 `dlg.h`
两个输入框内容，`connectActivity.I.c(connectActivity.w + "pair " + 输入)`、`y = 4`、
500ms 后把另一个输入框的内容当命令执行，然后 dismiss、`z()`、弹进度框。

`b8`（0x97f20 起）先 `K = false`、`L.setText(R.string.ea)`（「未连接到任何设备。」），
再拼 `w + t.a("vWmblK95ta6aeVpz") + w + t.a("pXSWivYno7meak06w/iGHIc+")`。
两段密文的明文**没解出来**（`z3.a.a()` = Base64 → Cipher.doFinal → UTF-8，模式与密钥
还没还原），但形状和 onCreate 里那条 `kill-server/start-server` 完全一致，
按位置推断是「重启 adb server」；写代码时保留 `t.a(密文)` 原样调用即可。

`home` 分支（0x962c8 起）读 `R.raw.a` 当 HTML 显示：

```java
b.b.c.i.a builder = new b.b.c.i.a(this);            // AlertDialog.Builder 的混淆名
View v = View.inflate(this, R.layout.a, null);      // 静态方法（w3=1）
builder.g(v)          // setView
       .f(R.string.as) // setTitle
       .b(R.string.a, null)  // setPositiveButton
       .h();          // build + show（源码 java-source/b/b/c/i.java）
TextView tv = (TextView) v.findViewById(R.id.a);
BufferedReader br = new BufferedReader(new InputStreamReader(
        getResources().openRawResource(R.raw.a)));
try { while ((line = br.readLine()) != null) sb.append(line).append("\n"); }
catch (IOException e) { e.printStackTrace(); }
in.close();
tv.setText(Html.fromHtml(sb.toString()));
```

注意 `b(int, OnClickListener)` 会强制把 listener 置空（`bVar.j = null`），
所以「确定」按钮点下去只是关框。

## $d.onReceive（0x71a30，3461 条）

### 为什么这么大

三个分支各自包在 `synchronized (this)` 里：入口 `MonitorEnter`（vt 0x6c8）、
出口 `MonitorExit`（vt 0x6d0），dex2c 为每个 try 区域都生成了配对的
monitorexit 异常块，于是 3461 条指令摊成 722 个基本块、44 个异常区。
真正有语义的调用只有二十来处。

### 三类广播

```java
String action = intent.getAction();
if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) { … }
else if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action)) { … }
else if ("com.didjdk.adbhelper.usb.permission".equals(action)) { … }
```

**拔出**（0x71bdc 起）：只有 `device.getDeviceName().equals(this.Q.getDeviceName())`
（当前连接的那台）才动作：

```java
if (P != null) P.c();                          // c.c.a.v3.c()：releaseInterface + close + 关 ServerSocket
I.c(w + "disconnect " + r);                    // adb disconnect <addr>
I.c(w + "devices -l;echo " + W);               // adb devices -l
LocalBroadcastManager.getInstance(this).b(     // b.q.a.a：本地广播给 UI
        new Intent("com.didjdk.adbhelper.USB_DEVICE_DETACHED"));
```
异常分支只有 `e.printStackTrace()`（catch java.lang.Exception）。

**插入**（0x735a8 起）：`u`（前台标志）为假就直接返回；`b.s.m.J(ctx)` 是个
**恒真的桩**（`java-source/b/s/m.java` 里就一行 `return true;`），所以那层判断没有实际作用；
接着 `A(device)` 再过一遍 AOA 三元组，然后 `x.sendEmptyMessage(0)`、
`PendingIntent.getBroadcast(... "com.didjdk.adbhelper.usb.permission" ..., 0)`、
`R.requestPermission(device, pi)`。

**授权结果**（0x73920 起）：`intent.getBooleanExtra("permission", false)` 为真时
`y(device)`（起 `$a` 线程去连）；为假时重新发一次 `sendEmptyMessage` + `requestPermission`。
两条路径都要先过 `u` 与 `A(device)`。

### 两处没完全定下来的

1. `0x73a8c` 与 `0x73ce0` 各有一处 `ArrayList.size()` 调用，随后 `cmp wN, #2; b.ge`。
   槽位解析确认方法就是 `java.util.ArrayList.size()`，但调用点夹在异常分派块之间，
   receiver 到底是 `this.E`（设备项列表）还是 handler 里的临时引用，没能唯一确定。
   猜测是「列表里已有 ≥2 项就别重复连」这类门限，未采信。
2. `0x720e4` 起还有第二个 try 区，里面出现 `P.c()`、`I`、以及一次静态
   `ConnectActivity.x(act, device, itf)`（开设备、claimInterface）。它和第一个 try
   的汇合点交织，谁先谁后没能定序。

这两处都按「保留原调用、不臆造条件」处理，代码里用 `[待定]` 标注。

## 工具链这一轮的改动

新文件 `tools/decompile2.py`（v1.1，v1.0 原样保留，避免影响已核过的产物），三处加法：

1. **switch 跳转表**：识别 `cmp wN,#n; b.hi; adrp/add; ldrsw; add; br`，
   把表项读成基本块入边。没有这一步，`onOptionsItemSelected` 的五个 case 体全是
   「不可达」，数据流给不出寄存器值；加上之后未解析值从 76 处降到 2 处。
2. **`d2c_resolve_class` 的出参槽取 x1**（v1.0 取的是 x2，那是类名字符串），
   `new x1` 这类退化名才变回真实类名。
3. **槽位按块记录**（`defs` 按地址序 + `blk_ref` 按块）：
   同一个栈槽在不同分支会被复用放不同的 jmethodID，v1.0 的全局槽表会串味
   （`getItemId` 的槽被后来的 `StringBuilder.<init>` 覆盖）。

配套的小工具：`tools/trace.py`（压缩轨迹：只打调用/分支/常量）、
`tools/callmap.py`（调用点 ← 最近解析目标）、`tools/annrange.py`（区间反汇编带注释）、
`tools/case_trace.py`（按 case 入口遍历 CFG）、`tools/resmap.py`（0x7f…… → R.type.name`）。

产物目录：`analysis/pseudo2/`（这两个方法的新伪代码）。

## java-source 是这一轮的关键证据

`java-source/` 是同一 APK 的 jadx 产物，**所有没被 dex2c 的类都在里面**：
`b.b.c.i`（AlertDialog.Builder）、`c.c.a.a4.e`（参数对话框）、`c.c.a.v`（确定按钮）、
`c.c.a.v3`（USB 桥接）、`b.s.m`（工具类）、`b.q.a.a`（LocalBroadcastManager）……

所以跨类调用的语义不用猜：`P.c()` 到底做什么、`b(int,listener)` 会不会保留 listener、
`J(ctx)` 是不是桩，都能直接读源码确认。这一轮之后，`ConnectActivity` 里
凡是「调外部类」的部分可信度都是 [高]，需要推断的只剩本类内部的顺序。

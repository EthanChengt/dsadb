# 无 so 变体：逐类迁移状态

已全量换成 Java 的类（`ci/noso-classes.txt`）：
`r3`、`b.s.m`、`c.a.a.a.a`、`c.c.a.s3`、`c.c.a.z3.a`、`c.c.a.x3.g0`、`c.c.a.x3.i0.p`、
`ConnectActivity` 与它的 `$a`~`$d`、`z3.f`、`z3.g`、`UnlockActivity` 与它的 `$a`，
以及新增中转类 `ConnectImpl`/`AdbRef`/`Smu`。

剩余 **4 个 native** 分布在 **4 个类**（构建产物里是有默认返回值的占位实现）。
`MainActivity` 已全部完成（含 4347 insns 的 `onActivityResult`）。

## 先纠正一处早先的误判

`d2`、`m2` 不是 USB 读写线程，`m0` 也不是。按调用表看：

| 类 | 实际内容 |
|---|---|
| `c.c.a.d2` | UnlockActivity 里「提交支付单号」的线程：读 `server_url`、POST `version=10&code=2&msg=<AES(payment + " " + b.s.m.x(ctx) + " " + new z3.f(6))>`、解析 `result_code`/`result`、写 `verify_code`、删 `filesDir/sign` |
| `c.c.a.m2` | 同一套流程的另一份（code 不同、多一次 `z3.f` 与偏好 `remove`），是「兑换/校验」按钮的线程 |
| `c.c.a.m0` | `FastbootActivity` 的 `Handler.handleMessage`：解析 fastboot 输出、刷 TextView、弹 Toast |

三者的共同点：都不碰 `UsbDeviceConnection` / `UsbManager`。真正的 USB 传输在
`ConnectActivity.x(ConnectActivity, UsbDevice, UsbInterface)` 里，而那个类上一轮已经全量换成 Java 了。

另外 `c.c.a.x1`（dex 里本来就是 Java）是 `d2` 那一支的同构实现：读 `server_url`、
GET `<server_url>/10/info.json`、解析 `price`/`notice`、`runOnUiThread(a2)`。
它没被 dex2c 编译进 so，可以直接当 `d2` 的参照物。

## 剩余清单

| 类 | 剩余 native | 说明 |
|---|---|---|
| `c/c/a/d2` | 1 | 提交支付单号线程（4268 insns，但流量是线性的 HTTP POST） |
| `c/c/a/m0` | 1 | FastbootActivity 的 handleMessage（1366 insns） |
| `c/c/a/m2` | 1 | 另一份提交线程（1320 insns） |
| `com/didjdk/adbhelper/RemoteActivity` | 1 | onCreate 1013 insns（投屏控制页）|

## 本轮完成（AppPickerActivity / FilePickerActivity，86/90）

`AppPickerActivity.onCreate`（752 insns）：`setContentView(0x7f0c001d)` → 关标题 →
`t = ProgressBar(0x7f0901bc)`、`q = RecyclerView(0x7f0901ca)` + `LinearLayoutManager(1, false)` →
`r = new AppPickerActivity$a(this)` → `s = new ArrayList()` → `new Thread(new c.c.a.w2(this)).start()`。

适配器 `$a` 没还原成源码，而 Java 里写 `AppPickerActivity$a` 会被 ecj 当成嵌套类型名，
所以改成 `Class.forName(...).getConstructor(AppPickerActivity.class).newInstance(this)` 再反射写回字段 `r`。

`FilePickerActivity.onCreate`（1652 insns）：`picker_mode` 决定模式 → 上次目录从
`last_used_directory<mode>` 读（缺省是外置存储根）→ Toolbar → 「选择当前目录」(0x7f090285) 与
「上级目录」(0x7f09028b) 两个按钮 → SDK ≥ 23 申请读写存储 → 标题/副标题 → `z()` 刷新列表。
`onClick` 与 `z` 都留在 dex 里没被搬走，所以点击用新增的 `PickerClick` 转发、刷新用反射调 `z()`。

## 上一轮（FastbootActivity.onCreate / onOptionsItemSelected）

`onCreate`（4068 insns）把刷机页整条建起来：

- `setContentView(0x7f0c001f)` → `w(toolbar)` → `r().m(true)`；
- 控件按 layout 的 id 依次取（`0x7f09018b` toolbar、`1b9` B、`085` x、`07d` y、`004` z、`005` A、
  `006` C、`007` D、`059` E、`12f` H、`01c` G、`009` F、`008` I、`003` N、`000` P、`002` O），
  x 显示 0 / y 隐藏 4，C/D 挂 o0/s0，H/G/F/I/O 各挂监听器，P 挂 t0 键监听并抢焦点；
- 注册三路 USB 广播；`W = getSystemService("usb")`；
- 起页时若 Intent 带 `device` 且 `B(dev)` → `y(dev)`；否则遍历 `getDeviceList()` 找 fastboot 设备，
  有权限直接 `y(dev)`，没权限且 `u` 为真就 `requestPermission`；
- `s = false`；
- `b.s.m.J` 为真 → `u` 为真时 `D()`；`d0` 只跑一次，起 `e0` 读取线程；SDK ≥ 23 补申请读写存储权限；
- 未解锁时读 `show_fastboot_dialog`，没设过才弹付费提示（不再提示 / 取消 / 解锁 / 使用root运行）。

`onOptionsItemSelected`（1487 insns）三个菜单项：`/iz` 清空输出（`s` 为真时不动）、
`/j0` 重启终端（清屏 + `R.d()` + `D()`）、`/j1` 免ROOT/使用ROOT（未解锁弹付费提示，
已解锁且 `u` 时弹「要使用ROOT权限运行吗？」，确定走 `i0` → `C()`）。

顺带给 `Smu` 加了 `permissionCheck` / `requestPermissions` 两个转发（`b.h.c.a` / `b.h.b.a` 在
FastbootActivity 里会被继承链上的字段截断）。

## 上一轮（x / E）

`E(byte[], int)` 是 fastboot 的封包：`allocate(len+8)`（原代码把 `len+8` 拆成了 movz/movk 常量算式）、
`putLong((long) len)`、`put(data,0,len)`，整块写进 `a0` 再 flush；开头的 `new String(data,0,len)` 是死代码，保留对照。

`x(act, device, intf)` 是真正打开通道的那一步，整段 `synchronized (act)`：

| 步骤 | 失败时 |
|---|---|
| `X = W.openDevice(device)` | X 为空 → 发 0、`V = null`、返回 false |
| `X.claimInterface(intf, true)` | 返回 false → `X.close()`，发 0、`V = null`、返回 false |
| 成功 | 发 1 → `Y = new c.c.a.v3(X, intf)` → `V = device` → 发 2（$e 显示「检测到fastboot设备」）→ `runOnUiThread(new c.c.a.j3(act))`，返回 true |

`x` 落地后，`$b.run` 与 `$d` 里的反射调用已改回直接 `FastbootActivity.x(...)`。

## 上一轮（$d / A / D / z）

`FastbootActivity$d`（2834 insns，45 个异常处理块）是三路 USB 广播，用 `action.equals(常量)` 串联；
三处 `sendEmptyMessage` 的实参实际操作时是 0（detach）与 1（attach / 权限回执），
而 `$e` 只处理 0 和 2 —— 消息 1 在原实现里就是空转，本轮按原样保留。

| 分支 | 动作 |
|---|---|
| `USB_DEVICE_DETACHED` | 是 fastboot 设备且 `s` 为真 → 弹「设备已断开」+ 发 0；拔掉的正是当前 `V` 时先 `Y.c()`、`Y=null` 再发 1 |
| `USB_DEVICE_ATTACHED` | `Log.d("1","ATTACHED-device")`；`B(device)` 为假 → 弹「插入的设备不是fastboot设备」返回；否则发 1、`y(device)`（起 `$b` 枚举接口）、`W.requestPermission(device, PendingIntent.getBroadcast(..., FLAG_ONE_SHOT))`，action 是自定义的 `com.didjdk.adbconnect.usb.permission` |
| 权限回执 | `Log.d("1","PERMISSION-device")`；`getBooleanExtra("permission", false)` 为假直接返回；通过后再过一遍 `B(device)`，然后 `fastboot devices 2>&1;echo <标记>` 探一次并调 `x(this, device, interface)` 打开 bulk 通道 |

`A()`（1042 insns）是刷机页输入框的发送：`s` 为假弹「设备未连接」；trim 后为空直接返回；
输入正好 `"su"` → `C()`（切 root shell）；其余必须以 `;` 结尾，否则弹「非法命令」——
因为通道会在命令尾部追加 `U`（`" 2>&1;echo " + 标记 + "$(whoami)"`），用户命令里带分号会把这条尾巴切断。
通过检查的命令用红色（`z(cmd+"\n", 0)`）写进输出框、压进历史 `Q`、清空输入，再
`c.a.a.a.a.g(e(cmd), U, R)` 送进 shell。

`D()`（1487 insns）建通道：`U` 先拼好命令尾巴；`R = new c.c.a.r3(this, false)`（第二参是字面 false）、
`R.h = true`（走裸字节分支）、`S = new StringBuilder()`、`R.j = new Handler(new c.c.a.m0(this))`；
随后 `chmod 755 <filesDir>/fastboot`；`u` 为假时补一次 `C()`；`b.s.m.J` 为真（root 可用）时再补
`alias fastboot='<filesDir>/fastboot -s tcp:localhost:5007'`；最后写 `echo <标记><标记>` 当哨兵。

`z(String,int)`（272 insns）是上色：`color==0` 红 `#FFFF0000`、`==2` 绿 `#FF3AA23A`、其余白 `#FFFFFF`，
`setSpan(new ForegroundColorSpan(Color.parseColor(...)), 0, length, 33)`。

`x()` 这一批仍是 native，所以 `$d` 与 `$b` 一样用反射调它；等 `x` 还原后要改回直接调用。

## 上一轮（FastbootActivity$e）

`$e.handleMessage`（642 insns）只有两态：

| what | 动作 |
|---|---|
| 0 | `s=false`；`B` 写「无设备插入」；`x` 显示(0)、`y` 隐藏(4) |
| 2 | `x` 隐藏(4)、`y` 显示(0)；弹「检测到fastboot设备」（`b.s.m.H`） |

`x` / `y` 是刷机页两块状态面板，`B` 是设备名标签，两个消息由 `$d` 的 USB 广播驱动。

## 上一批（FastbootActivity 主体与 $a~$c）

`y(UsbDevice)`（u 为真才起 `$b` 线程）、`onActivityResult`（结果码 4 → 把 `selectedFile_return` 写进 E）、
`onCreateOptionsMenu`（inflate + `b.s.m.J` 为真时把菜单项改成「使用ROOT运行」）、
`onDestroy`（super → J 为真才起 `$c` → 注销 b0）、`onRequestPermissionsResult`（requestCode 1 且未授权就弹提示）、
`B(UsbDevice)`（接口数必须为 1，class 255 / subclass 66 / protocol 3 才算 fastboot 设备）、
`C()`（摆状态位 → `sendEmptyMessage(0)` → 往 shell 写 `su` → 200ms 后起 `$a` 探 5007 端口），
以及三个内部类：`$a.run`（连 `localhost:5007` 探服务）、`$b.run`（遍历接口找 bootloader 接口 → 转 UI 或调 `x()`）、
`$c.run`（`echo <q>$(whoami)` 经 R 发出）。

`x()` 这一轮仍是 native：如果在 FastbootActivity.java 里写它的 native 声明，合并脚本会把
「有声明无指令」的方法写进 smali 导致 apktool 报错（non-abstract/non-native method must have
at least 1 instruction）。所以 `$b` 用反射调 `FastbootActivity.x(...)`，等 x 还原后再改回直接调用。

## 上一轮完成（MainActivity.onActivityResult）

四个分支按 **resultCode** 分发（不是 requestCode —— 文件选择器把「动作 id」放在结果码里，
`SettingsActivity.onActivityResult` 里也是 `if-ne p2, 1`）：

| 结果码 | extra | 动作 |
|---|---|---|
| 0 | `selectedFiles_return` | 每个选中文件拼 `adb push <本地> <page.d0>`，整批一次发；`page.B0 = size()` |
| 1 | `currentDirectory_return` | 选中设备文件逐个 `adb pull` 到该目录，计数进 `page.B0`，完事 `page.O0(false)` |
| 2 | `currentDirectory_return` | App 页签：`adb pull <page.v0[0]> <目录>/<page.v0[1]>.apk 2>&1;echo $?` |
| 3 | `selectedAPK_return` | `adb install -r <本地 apk> 2>&1;echo $?` |

每个分支末尾追加 `echo $?` + 页签的随机标记串（`a.j()`），交给 `r3.c(...)`；提示条走
`b.s.m.G(page, 文案)`。全部落完后统一 `super.onActivityResult(...)`。

顺带补了两块编译期依赖：`c.c.a.x3.g0` 补 `W`/`V` 字段声明（真实字段在 smali 里、
合并时保留），`Smu` 新增 `G(k0.t, String)` 与 `q(String)` 两个转发 ——
`b.s.m` 与 `c.c.a.x3.k0.v` 都从桩 jar 里排除，直接在 MainActivity 里写全名会被继承链上的字段截断。

## 上一轮完成（MainActivity 主体）

`onStop` / `onKeyDown` / `onConfigurationChanged` / `onCreateOptionsMenu` / `onBackPressed` /
`onSaveInstanceState` / `x()`（确认对话框）/ `z(int)`（切页签）/ `y()`（ViewPager + TabLayout 骨架）/
`onDestroy`（清理命令 + 内联的 unregisterReceiver）/ `$a.onReceive` / `$b.onClick` / `$c.c`，
外加 `FeedbackActivity`、`SettingsActivity`、`AboutActivity` 三个单页。

## 本轮完成（RemoteActivity.onCreate，87/90）

投屏页只有一个 native（onCreate），3489 条指令，几乎全是 Intent 取值 + findViewById + 挂监听：

| 顺序 | 内容 |
|---|---|
| Intent | `ADB`/`SERVER_DIR`/`COMPATIBLE_MODE`/`API`(默认 21)/`maxSize`/`bitRate`/`keepAspectRatio`/`navigation`/`turnScreenOff`/`renderAll`/`stayAwake`/`fullScreen` |
| 恢复态 | `savedInstanceState` 非空时用其中的 `fullScreen` 覆盖 `w` |
| 全屏 | `w` 为真 → `getWindow().getDecorView().setSystemUiVisibility(0x1706)` |
| 布局 | `setContentView(0x7f0c0023)`（`res/layout/a9.xml`） |
| 画面 | `m7` 进 `U`(ImageView)、`nm` 进 `Q`(SurfaceView) + `q3` 作 SurfaceHolder 回调；`A` 真时显示 `U` 藏 `Q`，否则反过来 |
| 控件 | `ly`→`S`(TextView)、`lj`→`T`(ProgressBar)、`d9`→`R`(ControlView) |
| 工具条 | `lv` 作参数给 `n1`；`gm`→`n1`、`gx`→`q1`、`gw`→`o1`、`gv`→`h1`、`gu`→`l1` |
| 底部条 | `lw` 本地变量；`kj`→`t1`、`kh`→`v1`、`kg`→`r1`、`ki`→`w1` |
| navigation | `t`=0 显示 `e0` 藏 `lw`；`t`=1 相反；`t`=2 两者都藏 |

**资源 id 的坑**：dex2c 把常量折成「`mov w25,#0x7f09xxxx` + `add w8,w25,#偏移`」，
伪代码只取了那个偏移，所以 `analysis/pseudo` 里的 id 一律不可信（本例里 `0x7f0c0023`
被写成 `0x7f0c0000`）。本文件按 `res/layout/a9.xml` 逐个核对 id。

顺带修了上一轮 `FilePickerActivity` 的一处 id：`this.s` 应为 `qq`（`0x7f090284`），
原写的 `0x7f09025c`（`pn`）不在 `res/layout/a7.xml` 里，运行期会是 null。

剩余 3 个：`c.c.a.m0`（fastboot 输出解析 Handler）、`c.c.a.d2`、`c.c.a.m2`（付费解锁用）。

## 资源 id 的折叠坑（本轮修正）

dex2c 写资源常量不是一条指令，而是 `mov w25,#0x7f09xxxx` + `add w8,w25,#偏移`
（或者 `movk` 补高位）。早先的伪代码只取了 `add` 的偏移，所以**之前几轮还原的 onCreate
里的 id 全部是错的**——错得还都是合法 id，运行期不会立刻炸，只会拿错控件 / 抛
ClassCastException / NPE。

本轮按 listing 的寄存器折叠逐条重算，并用「checkcast 类型 + 该 activity 的布局 XML」
交叉验证后修正：

| 类 | 修正数 | 例子 |
|---|---|---|
| `FilePickerActivity` | 1 | `this.s`：`0x7f09025c`(pn) → `0x7f090284`(qq) |
| `FastbootActivity` | 16 | Toolbar `0x7f09018b` → `0x7f090251`(pc)，EditText → `0x7f0900c6`(en) |
| `MainActivity` | 13 | 布局 `0x7f0c0000` → `0x7f0c0022`(a8)，ViewPager → `0x7f090299`(ra)，TabLayout → `0x7f090217`(nr)，FAB → `0x7f0900c3`/`0x7f0900c4`，Toolbar → `0x7f09024f`(pa)，头部按钮 → `0x7f090062`(by) |

验证方式：`MainActivity` 的 id 全部落在 `res/layout/bf.xml`（正文）与 `bw.xml`（抽屉头部）里，
类型与 checkcast 一致（`ra`=ViewPager、`nr`=TabLayout、`ek/el`=FAB、`f6`=LinearLayout、
`km`=NavigationView、`e1`=DrawerLayout）。

新增两个工具：
* `tools/constscan.py`：按寄存器折叠把 listing 里的常量算出来（含 movk）；
* `tools/idargs.py`：按「栈槽常量 + 随后的 d2c_resolve_class」输出「findViewById 实参 + 转型类型」，
  可直接和源码逐条对照。

`tools/decompile2.py` 也补了 `movk` / `tst` / `cset` 三条，之后生成的伪代码常量不再偏移。

### 第二轮：把同类错常量一次清干净

同一条折叠规则把「偏移量」和「基址」都算错的时候，`add w8, w24, #imm` 里的 `w24`
（= `mov w24,#0x7f110000` + `movk w24,#0x41`）只被取了 `0x7f110000`，于是整组常量统一少了
`基址低 16 位`。这类错误值全部是合法 id，运行期不炸，只会静默取错控件 / 显示错文案。

清完之后按类统计（值 → 资源名，均与布局 XML 的控件类型和文案语义对得上）：

| 类 | 修正数 | 例子 |
|---|---|---|
| `ConnectImpl`（ConnectActivity 全部方法） | 24 | 布局 `0x7f0c0000`→`0x7f0c001e`(a4)、Toolbar→`pb`、输入框→`eg`、历史列表→`id`、菜单→`0x7f0d0006`(g)、配对对话框文案 `d4/d6/dn/d2/d3`→`ev/ex/fe/eu/et`、帮助框 `as`+`a`+`raw.a`→`cj`+`b2`+`raw.c` |
| `UnlockActivity` | 9 | 布局→`0x7f0c0025`(aa)、`v/w/x`→`i8/ce/cd`、`u`→`qs`、四个按钮→`c6/qw/c7/c8` |
| `MainActivity.onActivityResult` | 4 | `正在上传`+计数+`项` = `0x7f110139`/`0x7f110083`；`正在下载` = `0x7f110060`；`正在安装…` = `0x7f11007f` |
| `SettingsActivity` | 2 | 布局→`0x7f0c0024`(a_)、容器 `0x7f090000`→`mw`(FrameLayout) |
| `FeedbackActivity` / `AboutActivity` | 2 / 4 | 布局→`a6`/`a2`，`Button ex`、`TextView r`（版本号）、`q`/`p` |
| `ConnectActivity$b` / `$c` | 1 / 2 | 图标 `0x7f080000`→`0x7f080102`(ei)；行布局 `bq` 里 `p3`(TextView)/`fr`(ImageView) |

核对手段：`tools/resmap2.py` 把伪代码常量按 `public.xml` 翻成名字（未命中的打 `???`，
出现 `???` 就说明折叠还错），再和布局 XML 的元素类型逐条比对。整套 129 个常量里只剩 6 个
不在伪代码里，都可解释：4 个是 `tableswitch` 的 case 值（由 `R.id.az` + 偏移推出）、
`FilePickerActivity` 的标题串（手工按 `0x7f1100db + 0xa` 核过）、`Smu.G` 的 `剩余`（smali 原文）。

## 建议顺序（按「能不能用起来」）

1. `FastbootActivity` 与 `$a`~`$e`、`m0`：刷机页。
2. `FilePickerActivity` / `AppPickerActivity` / `RemoteActivity`：单页 UI。
3. `d2` / `m2`：只影响「输入支付单号解锁」，服务器早已下线，放最后。

## m0.handleMessage 还原（88/90 → 见文末 d2/m2）

`c.c.a.m0` 是刷机页的输出解析回调（`FastbootActivity.D()` 里 `new Handler(new m0(this))`），
4790 条指令 / 896 个基本块。它是「把 shell 裸字节拼成终端」的那一段：

| 状态 | 动作 |
|---|---|
| 任何消息 | `S.append(msg.obj)`，S 是输出累积缓冲 |
| `s` 为真（已连设备） | S 含标记 `q` → `L` 显示「刷入完成 (100%)」、`w` 复位、`split(q)` 后把 `[0]` 铺进控制台、`[1]` 去尾换行+`replace("0|","")` 得 whoami，按 root 与否追加红色 `"# "`/`"$ "` 提示符；不含标记 → 命中 `waiting for tcp:localhost` / `not support TCP fastboot` 就弹「设备连接异常，请退出软件再试」（`R.layout.by` + `qv` + `setDuration(1)`），否则原样续显（`w` 为真时同时喂 `J`） |
| `s` 为假 | S 含哨兵 `r` 才算「已连接」：`A.setText("已连接")`，逐行扫 —— `u && v` 时认 `fastboot devices` 的行（去掉 `fastboot` 后 trim 就是序列号，`c0.sendEmptyMessage(2)`），否则认 `serialno:`（`split(":")[1].trim()`，不足两段显示「无法获取序列号」）；随后清缓冲 |
| 首次认出身份（`t` 只放行一次） | 输出里有 `#` → `v=true`、提示「已获取root权限」、写 `alias fastboot=<filesDir>/fastboot`、右上角 `B` 显示 `#`；否则 `Smu.J` 为真写 `alias fastboot='<filesDir>/fastboot -s tcp:localhost:5007'`，为假提示「未获取root权限」，`B` 显示 `$` |
| 收尾 | `findViewById(0x7f0901e2)`(mb) 上 `post(new k3(act, NestedScrollView))` 把输出滚到底 |

**注入约束（本轮踩到的坑）**：`tools/make_noso.py` 对「目标工程里已存在的类」只按同名同签名
替换 native 方法体，还原文件里新增的私有方法会被静默丢掉 —— 编译能过、合并也能过，但运行期
`invoke-virtual m0->flush()` 直接 `NoSuchMethodError`。所以 `m0` 的辅助逻辑全部内联进
`handleMessage`；以后写 `c.c.a.*` 里已存在的类都要注意这条（新增类 `ConnectImpl`/`AdbRef` 不受限，
它们是整类拷入）。

证据链：`tools/semview.py` 把 listing 压成「一行一个语义操作」（保留 `cbz/cbnz/tbz/b.xx` 的极性、
把 `d2c_resolve_*` 折叠进后继调用的名字），`analysis/sem/m0.txt` 866 行；`analysis/pseudo6` 补语句顺序，
`analysis/calls/m0_handleMessage.txt` 的 155 处调用/字段逐条比对。字符串与 id 全部回查 `public.xml`：
`0x7f0c0062`=`layout/by`、`0x7f090289`=`id/qv`、`0x7f0901e2`=`id/mb`（Toast 与滚动容器的两个 id
同样是 `mov #0x7f090000` + `movk` 折叠出来的，老伪代码只取基址）。

构建：885 条目、`lib/` 0 文件、注入 39 个类 / 7263 条指令、替换 88 个方法、占位 2（`d2`/`m2`，下一节补齐）、
v1/v2/v3 通过。

剩下 `d2`（`run()`）与 `m2`（`run()`）——都只服务「输入支付单号解锁」，服务器已下线。

## d2 / m2 还原：90/90，全 native 清零

两个类都是 `UnlockActivity` 里的 HTTP 线程，只服务「支付单号解锁」，服务器（`didjdk.github.io` 上的
`/v` 接口）早已下线。骨架完全一样，只有两处差别：`body` 里的 `code` 与成功分支的落地动作。

| | 触发点 | body | 成功 |
|---|---|---|---|
| `c.c.a.m2` | `n2.onClick`（输入框旁的确定），先把输入 `replace(" ","")`+`trim()`，长度 ≥ 20 且 `act.q` 为真时存偏好 `payment` | `version=10&code=1&msg=` + `m(data)`，`data = 单号 + " " + x(act) + " " + new z3.f(6)` | 写 `verify_code`、写 `payment`、`act.y(result)`（签名落到 `filesDir/sign`）、`t2` 收键盘弹「已解锁」 |
| `c.c.a.d2` | `g2.onClick`（另一个按钮，取消/解绑） | `version=10&code=2&msg=` + `m(data)`，`data = payment + " " + x(act) + " " + new z3.f(6)` | 删 `filesDir/sign`、写 `verify_code`、`h2` 提示「已取消解锁」并重启 `x1` 线程刷新 |

公共部分：`server_url` 偏好为空时先 `act.x("https://didjdk.github.io/adbhelper/pro/10/server_url")`
拉一次并回写；POST `act.r + "/v"`，连接/读取超时都是 `0x1388`=5000，`act.z(conn)` 装自定义信任链；
非 200 → `l2`「请求失败」/`s2`「解锁失败：错误请求」；`result_code != 0` → `k2`「服务器错误」/
`f2`「解锁失败：服务器错误」；`b.s.m.K(data, result)`（RSA-SHA1 验签）不通过 → `u2`「验证不通过」/
`c2`「解锁失败：验证不通过」；异常 → `j2`「网络连接错误」/`p2`「解锁失败：网络连接错误」。

**实现上的两个坑**（写这类 `c.c.a.*` 时都会碰到）：

1. 同包有类 `b`、类 `z3`、类 `c`，所以源码里既不能写 `b.s.m.xxx`，也不能写 `z3.f` 限定名 ——
   前者走 `Smu` 转发（本轮新增 `Smu.deviceId(Context)`、`Smu.K(String,String)` 两个转发），
   后者用 `import c.c.a.z3.f;` 再写 `new f(6)`。`b.b.c.i`（进度对话框）同理必须 import。
2. 这两个类在目标 APK 里已经存在，`make_noso.py` 只替换同名同签名的 native 方法体，
   新增私有方法会被静默丢弃 —— 逻辑全部内联进 `run()`，与 `m0` 同一条纪律。

**置信度**：请求骨架、字符串模板、超时、提示类归属、偏好键名逐条对过机器码，高；
`K(data, result)` 的待验数据取「本次提交的同一串」、以及非 200 / `result_code` 两个错误各对应哪个
toast（`s2`/`f2` 在同一分支块内相邻构造），属协议推定；`d2` 里 `0x2549c` 的 `cmp w26,#1/#2`
两处目标都不落在可达块，按「删旧签名后继续」收成一行 `delete()`。以上都在服务器下线后不可达。

构建：885 条目、`lib/` 0 文件、注入 41 个类 / 7734 条指令、**占位 0、残留 native 声明 0**、
v1/v2/v3 通过。

## 运行期兜底：静态链接校验（`tools/linkcheck.py`）

90/90 是「每个 native 都有 Java 实现」，但「能编译、能回编译、能签名」不等于「方法引用能解析」。
这条流水线有一个已经踩过的坑：目标 APK 里本来就存在的类，`make_noso.py` 只替换同名同签名的 native
方法体，还原文件里新增的私有方法会被静默丢弃（`m0` 第一版把逻辑拆成 `flush()` 就炸过）。
那种缺口在 ecj、d8、`apktool b`、签名四道关口里全是绿的，只有运行到那条 `invoke` 才
`NoSuchMethodError`。所以补了一道静态链接校验，两块内容：

**1. 全量引用解析。** 把最终 APK 的 `classes.dex` 用 baksmali 反编译（本次 2238 个类、96699 条成员引用），
建类索引（父类/接口/方法 `name+proto`/字段 `name:type`），再逐条解析每条 `invoke-*` 与字段访问。
`android.jar`、`app-stubs.jar` 一并索引，这样「继承自框架的方法」是真解析而不是一律放过。
判定分三档：

| 结果 | 含义 |
|---|---|
| found | 沿继承链命中，正常 |
| missing | 链上碰到的类全在 dex 里，确证不存在 —— **报错** |
| external | 链断在不透明类库上（辅助 jar、`Object`），dex 内无法判定 —— 只记录 |

`invoke-direct` / `invoke-static` / `invoke-super` 走强解析：私有、静态、构造器只能落在声明类本身，
不许沿继承链漂移 —— `m0->flush()` 这类事故正是被这一条抓住的。

**2. 丢弃成员对账。** 用 `build/java2smali/smali`（ecj+d8+baksmali 得到的「我们以为会进包的全部成员」）
和最终 dex 逐一比对，列出「编译进去但没进包」的方法/字段，并回查全 dex 是否还有引用：
**被引用 = 运行期必炸（报错）**，无引用 = 可接受的死代码（只记录）。

本次结果：

```
[*] 反编译 adb-tool-1.2.9-noso-signed.apk -> 2238 个类
[*] 索引 2238 个类，96699 条成员引用
[*] 合并外部类库 6513 个类（android.jar, app-stubs.jar）
[*] 编译版类 41 个；整类缺失 0 个；被丢弃的成员 8 个（其中仍被引用 0 个）
[=] 可解析引用 61261 条；错误 0 条；不可判定 35438 条
    （类在 dex 内、父链断在外部件 249 条；目标类本就不在 dex 35189 条）
```

那 8 个被丢弃的成员全是无害项：5 个是 ecj 生成的默认构造器（`b.s.m.<init>()`、`c.a.a.a.a.<init>()` 等，
源码没写、也没人调），2 个是常量（`ConnectActivity.Rs`、`FastbootActivity$d.ACTION_USB_PERMISSION`，
实际使用的是同名字面量），1 个是匿名内部类的合成构造器（`MainActivity$c.<init>(MainActivity)`）。

**盲区**（写在明处，不假装覆盖）：`external` 那 35438 条里，涉及 dex 内类的 249 条（父链走到
`android.view.View`、`androidx.*` 之类后断开）理论上仍可能藏问题；目标类本就不在 dex 的 35189 条
是框架/可选库调用，dex 里无法判定。所以这道检查是「证明没有确证的缺口」，不是「证明全对」。
真机回归仍然是最后一道。

**验证过它会报错**：往 `ConnectImpl` 里插一条 `invoke-direct {p0}, Lc/c/a/m0;->flush()V`，报
`确证不存在（dex 内继承链已查尽）`；插一条指向被丢弃构造器 `Lb/s/m;-><init>()V` 的调用，同时报出
`被丢弃但有 1 处引用，运行期必炸`。两条都是先红后绿地试过的，不是写完就算通过。

用法与接线：

```bash
python3 tools/linkcheck.py build-noso/out/adb-tool-1.2.9-noso-signed.apk \
        --expect-smali build/java2smali/smali
```

`ci/build-noso.sh` 在签名自检之后调用它（失败即 `set -e` 中断构建），`ci/verify.sh <apk>` 也会带上；
CI 新增 `noso` job：`ci/fetch-tools.sh` → `ci/build-noso.sh` → `check_apk --no-so` → 上传产物。
`check_apk.py` 顺带补了无 so 支持（不再要求 `lib/*.so`，改为断言一个都没有），并修了 `minSdkVersion`
解析（新版 aapt2 输出的是 `minSdkVersion:'19'` 而不是 `sdkVersion:'19'`，之前一直判「未解析」）。

## 还原源码审计（字面量 / 资源 id）

`tools/audit_restored.py` 把 `java-recovered/` 的 41 个文件、302 个字符串字面量、141 处资源 id
全部对着原始产物核对：字符串必须出现在原始 so（解密后的 `libadbhelper.dec.so`，ASCII + UTF-8 + UTF-16）、
`project/smali` 的 `const-string`、或机器码清单的常量注释里；资源 id 必须存在于 `public.xml`。

跑出来的真问题只有一个：`c.c.a.r3.b()` 的调试前缀写成了 `"TT: stdOut: "`，原始机器码是
`"TT: stdOUT: "`（0x47d3c 的 `add x1, x1, #0x8a4  ; "TT: stdOUT: "`）。已按机器码改正。这个前缀在 App 内部
没人解析（`m0` 只按 `msg.what` 分流），所以不影响功能，但会骗过按该前缀 grep 的外部调试脚本。

其余 13 项都在脚本里带原因登记，不是放过：6 处空 catch（原始就吞异常，例如 `close()` 的 IOException、
`ConnectActivity$d` 的 `catch (Throwable)`）、2 处占位文案（成员本来就不进包，linkcheck 已证明无引用）、
1 处包名改写（`pm path adb.tool ...`，原包名 `com.didjdk.adbhelper`）、1 处反射类名
（`com.didjdk.adbhelper.AppPickerActivity$a` 的 `$` 无法写成源码嵌套类，改用 `Class.forName`）。

审计已接进 `ci/verify.sh` 与 CI 的 `静态校验` job，之后修改还原源码会被同一把尺子量。

## 真机反馈：启动页卡死 + `c.c.a.m0` 抛 -1

两次真机现象是**两个独立问题**，都已处理：

1. **启动页停在「启动adb服务...」** —— 改应用 ID 后 AES 密钥跟着变了，密文全解成乱码，
   `adb` 没被复制出来、`start-server` 没真跑起来，见 `docs/package-rename.md` 第 3 节。
   修在 `java-recovered/c/c/a/z3/a.java`：密钥固定为 `com.didjdk.adbhe`。
2. **`StringIndexOutOfBoundsException: String index out of range: -1`，
   `at c.c.a.m0.handleMessage`** —— `FastbootActivity.D()` 末尾会打一条哨兵 `echo <标记><标记>`
   （`analysis/calls/FastbootActivity_D__.txt` 的 `bc224`/`bc2b4` 两次读字段 `q` 可证）。
   这条命令的输出是 `qq\n`，按标记 split 得到 `["", "", "\n"]`，`parts[1]` 是空串；而 2d9fc 的
   `substring(0, who.length() - 1)` 在空串上就是 `substring(0, -1)`，直接把进程交给 `g3`
   崩溃处理器。修在 `java-recovered/c/c/a/m0.java`：只在真的以换行结尾时去尾，且没有 whoami 段
   （哨兵）时不猜身份、不打提示符，等真正的命令回来再判 root。

顺带确认：`q`/`r` 不是写死的哨兵，是 `new c.c.a.z3.f()` 生成的 10 位随机小写串，每个 Activity 实例各一套，
所以不能靠「找到固定标记」来绕过切分。

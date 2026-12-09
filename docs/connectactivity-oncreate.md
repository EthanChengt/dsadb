# ConnectActivity.onCreate 还原

函数：`Java_com_didjdk_adbhelper_ConnectActivity_onCreate__Landroid_os_Bundle_2`
地址 0x80f5c，25612 字节，6403 条指令，1228 个基本块，9 个异常处理块。
是 so 里最大的一个 Java_* 函数，也是 dex2c 在 UI 代码上的第一个检验对象。

产物：`java-recovered/com/didjdk/adbhelper/ConnectActivity.java`

## 证据

| 来源 | 用途 |
| --- | --- |
| `analysis/listings/Java_..._onCreate...txt` | 逐指令清单（`tools/listing.py` 生成） |
| `analysis/resolve-map-ConnectActivity.txt` | 每条 JNI 解析的类/方法/签名（`tools/resolve_map.py` 生成） |
| `analysis/pseudo/Java_..._onCreate...pseudo.java` | 生成器 v1.0 的伪 Java，用来定位块与结构 |
| `project/res/values/public.xml` | 数值 ID → 混淆资源名 |

前两次产物里出现的 `new x1`、`l88.b`、`l370.g(...)` 这类退化名，全部靠 resolve-map 补回：
`x1` 是 `d2c_resolve_class`/`resolve_field` 写进槽的 jclass，槽值在合流点丢掉了类名，
但解析调用本身带着字符串常量，可以按地址反查。

## 结构

```
super.onCreate(savedInstanceState)
c1.b = true                                   // b.b.i.c1 静态布尔
setContentView(R.layout.a)
Toolbar mp → w(Toolbar)                       // 基类里的 setSupportActionBar 包装
actionBar = r(); actionBar.n(false)
byte[20] = "com.didjdk.adbhelper"             // 常量池 0x15b3f0
q  = getSharedPreferences("history", 0)
O  = new ArrayList()
history.split(",") → 非空项 add 进 O
t  = new z3.a(2); t.b(this)
if (!getPackageName().equals(new String(bytes, UTF_8))) v2.a()
s = t.a("smWBkeFvo/zBcBMtm/WKVA==")
r = "localhost:5008"
--- UI 绑定（见下表）---
b.s.m.C(this); runOnUiThread(new r(this))
File(getFilesDir(), "icons"): isDirectory→delete；!exists→mkdir
sp = b.s.j.a(this); version = sp.getInt("app_version", 0); force = version != 15
if (g && g && h && h && g) sp.edit().putInt("app_version", 15).apply()
I = new r3(this); I.j = new Handler(new t(this))     // 命令通道 1
J = new r3(this); J.j = new Handler(new k(this))     // 命令通道 2
pm path … → 通道 J；kill-server/start-server → 通道 I
if (!sp.getBoolean("accept_policy", false)) new Thread(new l(this)).start()
x = new Handler(new y(this))
S = IntentFilter(USB_ATTACHED, USB_DETACHED, com.didjdk.adbhelper.usb.permission)
R = (UsbManager) getSystemService("usb")
--- 入口分派（见下）---
```

## UI 绑定

| 数值 ID | public.xml 名 | 控件 | 字段 | 监听器/适配器 |
| --- | --- | --- | --- | --- |
| 0x7f0901f0 | `mp` | Toolbar | — | `w(toolbar)` |
| 0x7f09005f | `bv` | AutoCompleteTextView | `this.z` | `c.c.a.z2`（TextWatcher） |
| 0x7f090097 | `dd` | View | — | `c.c.a.i`（OnClickListener） |
| 0x7f0900bb | `ec` | ImageView | — | `c.c.a.g` |
| 0x7f090000 | `a` | Button | — | `c.c.a.o` |
| 0x7f090228 | `o8` | TextView | `this.L` | — |
| 0x7f0900f0 | `fs` | ListView | — | 适配器 `this.M`；`c.c.a.p`（OnItemClickListener） |

两个适配器：

- `N = new ConnectActivity$c(this, this, R.layout.ax, this.O)`，喂给 AutoCompleteTextView，`setThreshold(1)`
- `M = new ConnectActivity$b(this, this, R.layout.ap, this.E)`，喂给 ListView

两者构造签名一致 `(ConnectActivity, Context, int, List)`，是「列表项布局 + 数据源」的标准写法。

## 三处值得记的结论

**1. 包名硬校验。** 0x15b3f0 的 20 字节常量就是 `com.didjdk.adbhelper`（20 个字符，
恰好等于 `new byte[20]` 的长度）。校验失败调 `c.c.a.v2.a()`，随后仍然继续执行 ——
不是返回，说明 `v2.a()` 自己负责处理（上报/退出）。重打包时改包名会走到这条路径。

**2. 版本闸门是「全成立才写回」。** 五个 `b.s.m.g/h` 判断用短路链串起来，任一为假直接跳到
0x859d0 跳过写回；全为真才 `putInt("app_version", 15)`。第一个参数都是 `version != 15`
（`cmp w22,#0xf` + `cset ne`），即「强制重新释放」标志。所以升级后第一次启动会重放资产文件。

**3. 两条命令通道各管一摊。** `this.J` 跑 `pm path com.didjdk.adbhelper 2>/dev/null;echo `，
`this.I` 跑 `<adb> kill-server 2>&1;<adb> start-server 2>&1;echo `。
两者都是 `new r3(Context)` + `new Handler(回调)`，回调类不同（`c.c.a.t` / `c.c.a.k`），
对应 `r3.run()` 里按消息类型分发的两套解析。`this.w = t.a("t2SV2A==")` 就是 adb 路径。

## 入口分派

```
device = getIntent().getParcelableExtra("device")
if (device != null) { A(device); y(device); return; }        // 广播/权限回调进来
for (String key : R.getDeviceList().keySet()) {              // 冷启动
    UsbDevice d = R.getDeviceList().get(key);
    if (!A(d)) return;                                       // ← 待定
    x.sendEmptyMessage(0);
    if (!R.hasPermission(d)) {
        PendingIntent pi = PendingIntent.getBroadcast(ctx, 0, new Intent("…usb.permission"), 0);
        R.requestPermission(d, pi);
        return;
    }
    y(d);
}
```

## 已结案：A(UsbDevice) 是 AOA 检测

上一轮标为「待定」的 `if (!this.A(d)) return;` 已经查清。`A` 本身只有 223 条指令，
单独还原后语义明确：

```java
boolean A(UsbDevice device) {
    int count = device.getInterfaceCount();
    for (int i = 0; i < count; i++) {
        UsbInterface itf = device.getInterface(i);
        if (itf.getInterfaceClass() == 255          // 0x79578 cmp #0xff
                && itf.getInterfaceSubclass() == 66  // 0x795e8 cmp #0x42
                && itf.getInterfaceProtocol() == 1)  // 0x79658 cmp #1
            return true;                            // 0x796cc
    }
    return false;
}
```

255/66/1 是 AOA（Android Open Accessory）的 class/subclass/protocol 三元组。
所以「A 为假就 return」不是异常路径，而是「这设备不支持 AOA，直接放弃整轮遍历」。
0x866e0 处忽略返回值也说得通：那里已经从 Intent 拿到设备，判定结果无所谓，
真正干活的是紧随其后的 `y(device)`。

原先那段 `cset / eor / tbnz` 归一化，是 dex2c 把布尔结果和 `ExceptionCheck`
合并的固定模板 —— 业务分支确实存在，只是被模板包了一层。这类形态可以作为
以后识别「被吞掉的 if」的样板：看到 `cset …; cset …; eor …; tbnz` 就不要当成纯异常边。

## 存疑

**`this.X` / `this.V` / `this.W` 的明文。** 三个都是 `String` 字段，跟命令一起传给
`c.a.a.a.a.g(StringBuilder, String, r3)` 作第二参，但常量池里没有对应明文，
赋值点在别的函数里。查 `analysis/recovered-calls.md` 里对这三个字段的写入即可补全。

**`c.a.a.a.a.g` 的第二参作用。** 从调用形状看像「命令标签/起始标记」，
但 `r3` 的两套解析只认 `TT: stdOut/stdErr` 前缀，两者关系待确认。

## 生成器在这个函数上的表现

v1.0 的三步改进在 UI 代码上基本够用：懒解析折叠拿掉了全部 `resolve` 噪声，
`findViewById` + 强转 + `setOnClickListener` 的三段式都能连起来，异常边聚合成
try 区间后也没有把正常分支吃掉（全函数只剩 9 个 handler 块，实际被包进 try 的只有 2 段）。

退化主要两种：

1. **`new x1`**：`AllocObject` 的 cls 参数是槽里加载的 jclass，合流后槽值退化成寄存器名，
   输出就成了 `new x1`。本轮没有改生成器（避免动已验证的 v1.0），改用 resolve-map 按地址补；
   若要根治，应在 `AllocObject`/`NewObject` 分支上按「最近一次 resolve 该槽的类名」回填。
2. **布尔返回值与异常检查融合**：`cset/cset/eor/tbnz` 序列里业务判断和异常判断共用一个
   `tbnz`，生成器识别不出哪个是业务分支，干脆都当异常边，于是出现「`boolean v = m.g(...)` 之后
   没有 if」的断片。上面「版本闸门」和 `A(d)` 都属于这类，只能回机器码人工判。

## 新增工具

- `tools/listing.py <so> <关键字|*> <输出目录>`：按函数导出逐指令清单，格式同
  `analysis/listings/` 下已有文件。`docs/r3-recovered.md` 早就引用了这个脚本但文件缺失，本轮补上。
- `tools/resolve_map.py <so> <关键字|*> <输出文件>`：扫描函数内所有
  `d2c_resolve_*` / `FindClass` / `Get*MethodID`，回填 adrp+add 的字符串常量，输出
  「地址 → 类/方法/签名」。伪 Java 里任何退化名都能按地址查回真名。

两者都只读 so，不改生成器代码，可对全部 91 个函数跑。

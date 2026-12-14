# 真机反馈的四个问题：根因与修法

版本：`adb.tool` 1.2.9(15)，无 so 变体。四条都在无 so 重建里"不报错、只在真机上表现成怪现象"，
每条都回到 `analysis/libadbhelper.dec.so` 的机器码核过再改。

| # | 现象 | 根因 | 修法 | 依据 |
|---|---|---|---|---|
| 1 | 点"扫描局域网"直接失败 | 扫描前缀少一个点 | `substring(0, idx + 1)` | ConnectActivity.C 0x7ccf8 |
| 2 | 顶部页签只显示当前那个的图标 | 图标只由 `z(i)` 逐个补，没人给其余页签补 | onCreate 末尾遍历所有 tab 补图标 | 全工程唯一 `TabLayout$g.a(Drawable)` 调用点是 `z(I)` |
| 3 | 文件管理每次刷新名称/大小/时间都乱跳 | 读 shell 输出按 `available()` 拷贝，没用 `read()` 的返回值 | 按 `n = read(buf)` 取字节 | r3.a 0x42270 `cmp w24,w25` |
| 4 | 设备列表显示成 "TextView" 和设备型号 | 上行/下行两个 TextView 绑反了，下行根本没写 | qb=型号，qa=地址（本机端点写 "USB"） | ConnectActivity$b.getView 0x6c6e4 / 0x6c7c8 / 0x6cb58 |

## 1. 局域网扫描：`substring(0, idx)` 少了 `+1`

扫描线程 `c.c.a.m` / `c.c.a.j` 拼主机名用的是 `c.a.a.a.a.l(prefix, i)`，而 `l` 只做
`prefix + i`（**不补点**）。所以 `C(String)` 传出去的前缀必须自带结尾的点：

```
0x7ccf8   neg  w8, w24          ; w24 = s.lastIndexOf(".")
0x7cfc    mov  w9, #1
0x7d00    sub  w8, w9, w8       ; w8 = 1 - (-idx) = idx + 1
0x7d04    stur wzr, [x29,#-0x68]   ; substring 的第一个参数 0
0x7d08    stur w8,  [x29,#-0x60]   ; 第二个参数 idx + 1
0x7d0c    CallObjectMethodA(String.substring)
```

原来写成 `substring(0, idx)`，前缀变成 `192.168.1`，于是扫的是 `192.168.17:5555`、
`192.168.123:5555` 这种拼出来的地址，一台都连不上，`c.c.a.s` 拿到空列表 → 走
`0x7f1100b8`「扫描失败」。

## 2. 页签图标：只有当前页签被 `z(i)` 补过

`TabLayout.setupWithViewPager` 建出来的 tab 既没有文本也没有图标（`MainActivity$c` 只实现了
`c()`，基类 `b.m.b.w` 没有 `getPageTitle`），图标全靠 `MainActivity.z(i)`：

```
0x10e528  TabLayout.g(i)                       ; 取第 i 个 tab
0x10e99c  TabLayout$g.a(Drawable)              ; setIcon
```

而 `z(I)` 的调用点只有 onCreate 结尾的一次 `z(this.z)` 和侧边栏几项。所以进页面后只有
"当前那个页签"有图标，其余是空白。修法：onCreate 末尾（notifyDataSetChanged 之后）按
`H.b` 这张图标表把每个 tab 都 `a(Smu.icon(...))` 一遍。

## 3. 文件管理：`available()` 当长度用

`r3.a()` 原来是：

```java
int len = this.c.available();
byte[] buf = new byte[len];
this.c.read(buf);
for (int k = 0; k < len; k++) this.f.add(buf[k]);   // ← 错在这里
```

机器码里循环的边界是 `read()` 的返回值：

```
0x42054   CallIntMethodA(c.read(buf))   ; n = read(buf)
0x4208c   cmp w25, #1 ; b.lt            ; n < 1 → 不处理
0x42270   cmp w24, w25                  ; i < n 才继续
```

`available()` 只保证"至少这么多字节可以读"，`read()` 返回值可能更小；多出来的位置是 0。
这些 0 被塞进 `f` 之后，`ls -lL` 的输出里就混进了 NUL：`split("\\s+")` 不把 NUL 当空白，
一行里的列会粘连、错位，`c.c.a.x3.k0.v` 按 token 下标取权限/大小/时间/名字时全部错位；
而每次刷新读到的字节数不同，错位方式也不同 —— 表现就是"名称、大小、时间都在变"。

`b()`（`h == true` 的裸字节模式）同一处也一起改成按 `n` 解码。

## 4. 设备列表两行绑反

行布局 `res/layout/bi.xml` 里有两个 TextView：`@id/qb`（16sp，上行）、`@id/qa`（下行）。
机器码：

```
0x6c6e4  findViewById(gk + 0x168)  → qb
0x6c930  qb.setText(item.c)                 ; c = 型号（w3.a 从 "model:xxx" 里 substring(6)）
0x6c7c8  findViewById(gk + 0x167)  → qa
0x6caa8  item.a.equals(this.c.r)            ; a = adb devices -l 的 serial，r = localhost:5008
0x6cb58  qa.setText(<"USB" 或 item.a>)
```

原来写的是 `qa.setText(item.c)`、`qb` 一个字节没写 —— 所以上行留着布局里的占位文案
`android:text="TextView"`，下行显示型号，正好是"textview 和设备型号"。

`act.r` 是"本机 adb 端点"（onCreate 里 0x818b4 的 `localhost:5008`）：经 USB/AOA 连上的那台
设备在 `adb devices -l` 里的 serial 就是这个串，所以它的下行显示 `USB`，网络设备显示
`ip:port`。

## 门禁

`ci/checks/check_repo.py` 新增四条语义锚点（在"语义锚点"小节），任何一条被改回去都会红：
前缀带点、qb/qa 的绑定、按 `read()` 返回值取字节、页签图标遍历。

# c.c.a.m2 / c.c.a.d2：结构分析与待裁决点

这两个类是 `UnlockActivity` 里的两个 `Runnable`，做的是**同一件事的两个变体**：
向 `act.r + "/v"` 发一个 `application/x-www-form-urlencoded` 的 POST，拿 JSON 里的
`result_code` / `result`，再决定要不要写 `verify_code`、清 `signed_id`、回调 UI。

- `d2`：先确保 `server_url` 存在（SharedPreferences 没有就去 `https://didjdk.github.io/adbhelper/pro/10/server_url` 拉），然后发 `code=2`
- `m2`：直接发 `code=1`，带上构造方法传进来的 `msg`

## 规模对比（说明为什么没直接写成 Java）

| 类 | 指令数 | 基本块 | 跳转 | 涉及外部类型 |
|---|---|---|---|---|
| `r3`（已完成） | 6072 | 242 | — | ArrayList / Handler / Message / DataStream |
| `m2.run()` | 3803 | 917 | 482 | HttpsURLConnection、JSONObject、SharedPreferences、6 个 Runnable、`b.s.j`、`b.s.m`、`z3.f` |
| `d2.run()` | 4268 | 1024 | 553 | 同上，另加 URL 探测与 `b.s.m.j` |

两条 `run()` 都是 **try / catch / finally 三层嵌套**（`finally` 里先 `br.close()` 再 `conn.disconnect()`），
中间还有 5~6 处条件分支。r3 那种"顺序读流"的写法在这里不成立，凭调用序列猜会写出错版。

## m2.run() 已核实的骨架

```java
public final void run() {
    UnlockActivity act = this.b;
    String msg = this.c;           // 构造参数
    b.b.c.i cb = this.d;           // 构造参数
    Objects.requireNonNull(act);
    HttpsURLConnection conn = null;
    BufferedReader br = null;
    try {
        conn = (HttpsURLConnection) new URL(act.r + "/v").openConnection();
        conn.setRequestMethod("POST");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        conn.setDoOutput(true);
        conn.setDoInput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        act.z(conn);                                   // 加签名头

        // 0x386a4 新建 StringBuilder，5 次 append（顺序已由机器码核实）
        String sign = this.c                            // 0x3877c append(this.c)
                    + " "                               // 0x38808
                    + b.s.m.x(act)                      // 0x38894 → 0x38908
                    + " "                               // 0x38998
                    + new c.c.a.z3.f(6).toString();     // 0x38620 算好、0x38a24 最后 append
        String body = "version=10&code=1&msg=" + b.s.m.m(sign);

        BufferedWriter w = new BufferedWriter(
                new OutputStreamWriter(conn.getOutputStream(), StandardCharsets.UTF_8));
        w.write(body); w.flush(); w.close();

        int code = conn.getResponseCode();
        br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        // 读响应 → new String → JSONObject
        int rc = json.optInt("result_code");
        String result = json.optString("result");
        act.runOnUiThread(new c.c.a.e2(act, result));

        if (b.s.m.K(b.s.m.x(act) + /* ? */, /* ? */)) {
            b.s.j.a(act).edit().putString("verify_code", /* ? */).apply();
            b.s.j.a(act).edit().putString("payment", /* ? */).apply();
            new c.c.a.c2(act);                          // 0x3a654
            b.s.j.a(act).edit().remove("signed_id").apply();
            act.y(result);
            act.runOnUiThread(new c.c.a.t2(act, cb));
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try { if (br != null) br.close(); } catch (IOException e) { e.printStackTrace(); }
        conn.disconnect();
    }
}
```

## 待裁决点（必须逐块看，不能猜）

1. ~~签名串的 5 段 append~~ **已裁决（v1.0 生成器）**：顺序是
   `this.c` → `" "` → `b.s.m.x(act)` → `" "` → `z3.f(6).toString()`。
   注意此处**修正了先前的读法**——之前把 `z3.f(6).toString()` 当成第 1 段，实际它只是最早被算出，
   在 append 链里是最后一段（`0x38620` 算出，`0x38a24` 追加）。
2. **`b.s.m.K(...)` 的两个参数**（0x3a160）：第一个是拼接串，第二个是 `msg` 还是 `result`，影响校验结果。
3. ~~`putString("verify_code", ?)` 与 `putString("payment", ?)`~~ **已裁决**：
   `verify_code` 写的就是那个 6 位随机串（`z3.f(6).toString()`，与签名串第 5 段同一份），
   `payment` 写的是 `this.c`。
4. **`new c.c.a.s2(act)` 与 `new c.c.a.f2(act)` 的先后**（0x3954c–0x39738）：两个对象在同一条路径上创建，
   只有 `f2` 进了 `runOnUiThread`，`s2` 的去向要确认（可能被赋值给 act 的字段）。
5. **`d2` 的 `server_url` 分支**：`getString("server_url","")` 为空时才走 `act.x(url)` + `b.s.m.j(...)`，
   `.isEmpty()` 的判断位置和 `act.r` 的赋值时机要逐块确认。

## 建议的处理方式

- 方案一（继续手写）：按这两份清单逐点裁决，预计 2~3 个回合，能把 m2 + d2 做到 r3 的置信度。
- 方案二（先做工具）：把 `cfg.py` 扩成语句级生成器（寄存器→表达式、栈槽→局部变量、`d2c_resolve_*`→字段/方法引用），
  自动产出带 `goto` 的伪 Java，再人工结构化。一次性投入大，但剩下 88 个方法都能受益。

`analysis/cfg/Java_c_c_a_m2_run__.cfg.txt`、`Java_c_c_a_d2_run__.cfg.txt` 是完整的基本块视图，
`analysis/listings/` 下可再生成对应的逐指令清单，两者对照就能裁决上面 5 点。

## v1.0 生成器跑完后的状态

`analysis/pseudo/Java_c_c_a_m2_run__.pseudo.java`（538 行）与
`analysis/pseudo/Java_c_c_a_d2_run__.pseudo.java`（669 行）已经把原来五个待裁决点
里的四个直接读出来了：

| 原待裁决点 | 现在的结论 |
|---|---|
| 签名串是不是 5 段 append | 是。`append(this.c)` → `append(" ")` → `append(la8.x(this.b))` → `append(" ")` → `append(v10f0)`，分隔符是单个空格 |
| `b.s.m.K` 的实参 | `la8.m(v1580)`，v1580 是前一段 `toString()` 的结果 |
| `d2` 的 server_url 分支 | `server_url` 缺失时取的常量就是 `https://didjdk.github.io/adbhelper/pro/10/server_url` |
| `signed_id` 去向 | `v32a4.remove("signed_id")`，作用在 `le8.a(this.b).edit()` 上 |
| putString 写入的值 | `putString("verify_code", new c.c.a.z3.f(6).toString())` 与 `putString("payment", this.c)`。`c.c.a.z3.f` 是随机串生成器（`new Random().nextInt(26)+'a'` 拼 10 位，`(I)` 构造可指定长度），所以 verify_code 是一个 **6 位随机串** |

同一个 6 位随机串还出现在签名串的第 5 段（`append(this.c)` → `append(" ")` → `append(la8.x(this.b))`
→ `append(" ")` → `append(非随机串指针 v10f0)`），也就是「客户端生成 nonce → 一起签名 → 一并上报」。

伪代码里 `L_xxx:` 密集出现是正常的——dex2c 把 javac 的异常分派块编译成了显式跳转，
`try/catch` 已经在文件头按 handler 聚合成区间了。

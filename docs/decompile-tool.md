# 语句级伪 Java 生成器（v1.0）

`tools/decompile.py`：把 `libadbhelper.so` 里任意 `Java_*` 函数翻译成「带 goto 的伪 Java」。
产物在 `analysis/pseudo/`，91 个函数各一份，共 10043 行（v0.9 是 19500 行——少掉的部分是噪声）。

## 用法

```bash
# 先解密 so（之前那一步，产物 libadbhelper.dec.so）
python3 tools/decrypt_so.py project/lib/arm64-v8a/libadbhelper.so out/
# 单个函数
python3 tools/decompile.py out/libadbhelper.dec.so Java_c_c_a_m2_run__ pseudo/
# 全部（'*' 是通配）
python3 tools/decompile.py out/libadbhelper.dec.so '*' pseudo/
```

依赖 `capstone`。沙箱里装在 `dependencies/envs/unpack`。

## v1.0 做了什么

v0.9 只会「线性扫一遍指令」，所以 resolve 的缓存守卫变成了大量 `if (b != 0) goto use`，
寄存器在中途被复用还会把 receiver 串味。这一版加了三件事：

### 1. 懒解析折叠

dex2c 每个字段/方法引用都是这个模板：

```
ldr   x2, [sp, #0x38]        ; 缓存里有没有
cbnz  x2, 0x4c7cc            ; 有 → 直接用
adrp/add x4,x5,x6 ...        ; "c/c/a/r3" / "b" / "Ljava/io/DataOutputStream;"
sub   x1, x29, #0x38         ; &cls
add   x2, sp, #0x38          ; &fid
bl    d2c_resolve_field
ldr   x2, [sp, #0x38]        ; 重载
0x4c7cc: ...
```

整段被折叠掉，`x2` 直接取成 `b`。判断依据是「守卫 ldr 的槽 + 后面的 resolve 调用 + 守卫目标」，
两个槽（cls 槽由 `x1` 指、id 槽由 `x2` 指）都建模。

### 2. 基本块数据流

先把函数切成基本块（含条件分支的落下边），再做前向数据流：
每块从「前驱交汇后的寄存器/栈槽状态」开始模拟，块内做定值传播。
这样 `mov x0, x19` 之类的中转不会跨块污染。

合流点上取值不同时按两条规则降级，避免假装知道：

- 有顺序落下的前驱 → 优先用它的值（javac 风格的异常分派块正是靠这条才读得通）
- 否则记成寄存器名（`x21`），不做猜测

### 3. 异常边与 try/catch

两个来源：

- `and w8, w0, #0xff` + `cbnz w8, L` → ExceptionCheck，跳转目标就是 handler
- resolve / check_cast / is_instance_of 之后的 `tbnz w0, #0` → 失败分支

按 handler 聚合后，只对**做分派的 handler**（块里有 `ExceptionOccurred` 或 `d2c_is_instance_of`）
生成 `try { ... } catch (X e) { goto L_h; }`；纯向上传播的 handler 不包，否则整个函数都会被包进一个 try。

`.gcc_except_table` 在这个 so 里只有 C++ 运行库自己用（48 条 LSDA，全在 `libc++`/`__cxa_*` 上），
dex2c 生成的 Java 代码不用 C++ 异常，所以 try/catch 只能从 ExceptionCheck 边还原——`tools/lsda.py`
保留着 LSDA 解析器，将来处理别的 so 可能用得上。

## 输出长什么样

`r3.d()` 的实际产物：

```java
// Java_c_c_a_r3_d__  384 insns, 76 blocks, 6 个异常处理块
//   异常 L_4c7fc: catch java.io.IOException
this.g = 1
L_4c7fc:
Object v138 = exception
if (!v138 instanceof java.io.IOException) goto L_4c9f4
...
v138.printStackTrace()
...
    try {   // 受检区间 4ca58..4cca4，handler L_4c7fc
        this.b.close()
        this.d.close()
        this.c.close()
    } catch (java.io.IOException e) {   // 4ca58
        goto L_4c7fc;
    }
this.e.destroy()
```

对照人工还原的 `java-recovered/c/c/a/r3.java`：

```java
this.g = true;
try { this.b.close(); this.d.close(); this.c.close(); }
catch (IOException ex) { ex.printStackTrace(); }
this.e.destroy();
```

语句、顺序、异常范围全部一致。差别只在 javac 把 catch 编译成「跳到公共分派块」，
所以伪 Java 里是一个 `try` + 若干 `goto`，不是嵌套的 try 块。

## 准确性边界（重要）

可靠的：字段/方法引用名、字符串字面量、调用目标、实参顺序、分支目标、`new` 的类名、
try 受检区间、catch 类型。

实参绑定 v1.0 已经修好：jvalue 数组的写法是「先 `stp`/`stur` 填槽，再 `sub x3, x29, #N` 取地址」，
槽从 base 往**高地址**排（`base`、`base+8`…），且只认本基本块内写过的槽——这样相邻调用复用同一块
scratch 区也不会串。`m2.run()` 里的 `putString` 现在两个实参都在：

```
v2d50.putString(v2db0, v10f0)     // v2db0 = "verify_code"
v2f90.putString(v2ff0, this.c)    // v2ff0 = "payment"
```

仍然要人来看的一处：**合流点的 receiver**。异常分派块会被十几条边汇入，值不一致时退化成
寄存器名（`x21.close()`），此时要回 `analysis/listings/` 对着机器码确认。

统计：全部 91 个函数、9905 条语句里，含 `?`（完全未知）的行占 2.4%。

## 相关工具

| 工具 | 作用 |
|---|---|
| `tools/extract_refs.py` | ELF/符号/JNI 表映射，被本工具 import |
| `tools/lsda.py` | `.eh_frame` + `.gcc_except_table` 解析（本 so 的 Java 函数用不到） |
| `tools/cfg.py` | 基本块级语义清单，人工核对时用 |
| `tools/recover.py` | 路线 C 的 dump 回填（已被证伪，仅存档） |

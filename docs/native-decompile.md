# 两份 dump 的结论：不是加固，是 Java2C（dex2c）

## 一句话

你给的两份 dump 证明**这个 App 根本没加壳**——那 90 个方法从来就不是 Java 字节码，
而是编译期被 dex2c 转成了 C 代码编进 `libadbhelper.so`。
所以「内存里捞回原始字节码」这条路（路线 C）走不通；但同一批证据也说明，这个 so 是
**机器从 Java 生成的**，可以按规则反推回 Java，路线 D 因此成立。

## 证据

### 1. 两份 dump 的类数与原包完全一致，覆盖率 0

| 来源 | dex | 类数 | 90 个 native 的覆盖率 |
|---|---|---|---|
| DexRipper | `dump_0000007d9b01f028_MISMATCH.dex` | 2234 | **0 / 90** |
| BlackDex64 | `cookie_1849688.dex`（= `hook_1849688.dex`，内容相同） | 2233 | **2 / 90** |
| BlackDex64 | `cookie_192572.dex` / `cookie_5376.dex` | 233 / 1 | 0（junit、top 之类，无关） |
| BlackDex64 | `hook_9032564.dex` | 6721 | 0（另一个 App 的 dump，含 kotlin，与本草无关） |

工程里一共 2234 个类，DexRipper dump 出来也是 2234 个，**一个不差**。
这说明内存里没有任何「解密后才出现」的额外 dex——有壳的话必然多出几份。

而把 dump 里的 `b/s/m.smali`、`c/c/a/r3.smali` 与工程里的同类逐行对比，
唯一差异是 baksmali 的标签命名（`:cond_0` vs `:cond_10`）和 `.locals/.registers` 写法，
**方法体一个字都没变，那 90 个方法在 dump 里照样是 `native` 声明**。

### 2. so 里实现的是纯 Java 回调

91 个 `Java_*` 导出符号里包括：

```
Java_com_didjdk_adbhelper_MainActivity_onCreate__Landroid_os_Bundle_2
Java_com_didjdk_adbhelper_ConnectActivity_00024b_getView__ILandroid_view_View_2Landroid_view_ViewGroup_2
Java_com_didjdk_adbhelper_FastbootActivity_onOptionsItemSelected__Landroid_view_MenuItem_2
Java_com_didjdk_adbhelper_MainActivity_onActivityResult__IILandroid_content_Intent_2
```

`onCreate`、`getView`、`onClick`、`onActivityResult`、`handleMessage` 这类纯 UI 回调出现在
C 里，不可能是手写 JNI（没人会手写 JNI 去 setContentView），只会是「Java 被整体翻译成 C」。

### 3. so 里带着 dex2c 的运行时符号

```
_Z18d2c_is_instance_ofP7_JNIEnvP8_jobjectPKc
_Z16d2c_resolve_classP7_JNIEnvPP7_jclassPKc
_Z18d2c_resolve_methodP7_JNIEnvPP7_jclassPP10_jmethodIDbPKcS8_S8_
_Z17d2c_resolve_fieldP7_JNIEnvPP7_jclassPP9_jfieldIDbPKcS8_S8_
_Z14d2c_check_castP7_JNIEnvP8_jobjectP8_jclassPKc
_ZN3d2c16WellKnownClasses4InitEP7_JNIEnv
```

`d2c_*` / `d2c::WellKnownClasses` 是开源项目 **dex2c** 的固定命名，不是"某个加固厂商"的私有实现。
再往下一层，所有 Java 语义都退化成 JNIEnv 函数表的间接调用：

```asm
ldr x8, [x19]        ; x19 = JNIEnv*
ldr x8, [x8, #0x2f8] ; 0x2f8/8 = 95 = GetObjectField
blr x8
```

这就是 dex2c 的代码生成模板，逐条可逆。

### 4. 字符串被 OLLVM 的 Datadiv 加密

so 里有 **93 个 `.datadiv_decode*` 函数**（`.init_array` 里逐个调用），
把 `.data` 里的常量字符串（类名、方法名、签名、UI 文案）按字节异或还原。
原始的 `.data` 段落全是密文，例如：

```
\b6\bd\aa\bd\f3\b0\bd\b2\bb\f3\92\a9\b0\b0\8c...   →  “已连接”
G]Z.@K\\K\x05_^CF\x05fCY^*                          →  “java/io/File”
```

## 所以路线 C 为什么失败

脱壳工具捞的是「内存里的 dex」。这个方法抽取型加固会把原方法体藏起来、运行时再填回 dex，
所以内存 dump 能拿到明文。但这里 dex 里**本来就只有 native 声明**，
真正的实现从安装那天起就在 so 里，dump 一百次也只会得到同样的 native 声明。

## 但路线 D 成立：dex2c 的输出是可以反推的

dex2c 不是人写的 C，是编译器按固定模板生成的：

| Java 写法 | dex2c 生成的 C |
|---|---|
| `obj.field` | `GetObjectField(env, obj, fieldID)` |
| `obj.method(a)` | `CallXxxMethod(env, obj, methodID, a)` |
| `new Foo()` | `NewObject(env, cls, mid)` |
| `(Foo) x` | `d2c_check_cast(env, x, "Lcom/...;")` |
| `x instanceof Foo` | `d2c_is_instance_of(env, x, "Lcom/...;")` |
| 类/方法/字段引用 | `d2c_resolve_class/method/field(..., "cls", "name", "sig")` |

也就是说，**每个 `Java_*` 函数就是一段 Java 的线性展开**：JNIEnv 表序号 → JNI 函数名，
再配合解密出来的字符串常量，就能还原成"这个方法依次调了谁、用了哪些字段"。

## 已经做完的还原（本轮产出）

### `tools/decrypt_so.py`：离线跑 OLLVM 解密

用 unicorn 在 base=vaddr 的平坦地址空间里按 `PT_LOAD` 正确加载镜像，
依次执行 93 个 `.datadiv_decode`（93/93 正常返回），导出：

- `analysis/strings.txt` —— 11148 条 ASCII 常量（类名/方法名/签名/协议字段）
- `analysis/strings_zh.txt` —— 27 条中文 UI 文案（「已连接」「刷入完成 (100%)」「插入的设备不是fastboot设备」…）
- `analysis/libadbhelper.dec.so` —— 解密后的 so，可以直接丢进 IDA/Ghidra，字符串不再是乱码

### `tools/extract_refs.py`：把机器码还原成 Java 级调用清单

按 JNIEnv 表序号 + `d2c_resolve_*` 的字符串参数，逐函数输出调用序列，
产物 `analysis/recovered-calls.md`（人读）+ `analysis/calls.json`（喂给后续生成器）。

统计：

| 指标 | 数量 |
|---|---|
| 处理函数 | 91 |
| 还原出的方法引用 | 1592 处 |
| 还原出的字段引用 | 615 处 |
| 还原出的 JNI 直调 | 7080 处 |
| UI/Activity 相关函数 | 66 个（1055 处方法引用） |
| 核心协议相关函数 | 25 个（537 处方法引用） |

样例，`Java_b_s_m_a__I_3B`（1104 字节）完整还原成：

```java
static native byte[] a(int mode, byte[] data) {
    Charset cs = StandardCharsets.UTF_8;
    byte[] key = "...".getBytes(cs);              // 常量已解密
    Cipher c = Cipher.getInstance("AES/...");     // 常量已解密
    SecretKeySpec spec = new SecretKeySpec(key, "...");
    c.init(mode, spec);
    return c.doFinal(data);
}
```

样例，`Java_c_c_a_r3_a__`（7464 字节，ADB 输出读取线程）还原出的前几条：

```java
DataInputStream in = this.c;      // c/c/a/r3->c : Ljava/io/DataInputStream;
in.available();
new String(bytes, "utf-8");
...
```

## 还差什么

清单给的是"调了谁"，还缺"怎么算"：

1. **控制流**：`cmp/b.cc` + `b/br` 折叠成 `if/else/while`（dex2c 的跳转是结构化的，可折叠）
2. **局部变量与表达式**：栈槽 + 寄存器传播还原成局部变量，`iadd/imul` 之类的算术要还原成表达式
3. **异常**：`d2c_throw_exception` → `throw new XxxException(...)`
4. **字符串字面量**：已经能拿到，但要按调用点判断是 `NewStringUTF` 还是 `Cipher.getInstance` 的算法名

这四步能做到"能编译、能跑通主流程"，但**不能保证 100% 与原始 Java 逐行一致**——
dex2c 编译过程本身会丢（比如变量名、注释、泛型）。要"功能一个不差"，最后仍需按功能做真机验证。

## 建议的执行顺序

1. **先做 25 个核心函数**（`c/c/a/*`）：ADB 协议、终端会话、Fastboot 流程。这部分行为可观测（连真机看命令交互），
   也有大量开源实现（AdbLib / ddmlib / madb）可以对照，最容易验证正确性。
2. **再做 66 个 UI 函数**：`onCreate/onClick/getView` 本质是"findViewById + setListener + setText"，
   加上资源文件（layout/strings 全在工程里）对照，可靠度很高。
3. **每替换一个类就删对应的 `native` 声明**，全部删完后 `libadbhelper.so` 自然可以移除，
   `finalize.sh` 会做最后把关（native 非 0 拒绝打包）。

工作量参考：360 KB ARM64 代码 ≈ 7000 条 JNI 调用，核心 25 个函数约占 40%，
按人工逐函数搬 + 编译验证，属于"能做完但需要多轮"的量级。

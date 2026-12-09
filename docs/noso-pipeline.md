# 无 so 变体：Java 实现怎么进 APK

目标是把 `libadbhelper.so` 里由 dex2c 编译过去的 90 个 native 方法全部换回 Java 实现，
最终产出一个 `lib/` 下没有任何 `.so`、功能与原生版本一致的 APK。

链路：

```
java-recovered/*.java
      │  ecj（classpath = android.jar + ci/tools/app-stubs.jar）
      ▼
   .class ──d8──▶ classes.dex ──baksmali──▶ smali
      │
      ▼  merge_java.py：只按「同名同签名」替换 native 方法体（新增类整类拷入）
build-noso/project/smali ──apktool b──▶ ──zipalign──▶ ──apksig v1/v2/v3──▶ 交付
```

## 为什么需要「桩 jar」，而不是 Java 源码桩

ecj 要编译还原出来的类，必须看见它的父类、以及它调用的其他类。`android.jar` 只覆盖系统类，
App 自己的类和 androidx 都在 `classes.dex` 里，没有 `.class` 可给编译器看。

第一版试过「从 smali 生成 Java 源码桩」，被混淆命名彻底挡住：

| 现象 | 原因 |
| --- | --- |
| `c.c cannot be resolved to a type` | 混淆后包和类互相截断：有类 `c.a.a.a`，那么 `c.a.a.a.a` 会被解析成 `c.a.a.a` 的字段 `a` |
| 移除同包类后恢复正常 | 同包里有类叫 `c` 时，`c.c.a.*` 里的第一个 `c` 会先命中这个类，而不是根包 |
| `import` 也失败 | 单类型导入同样按「作用域优先」解析，同包同名类会截断 |
| 内部类必须按 Java 嵌套语法写 | 源码里不能出现 `View$OnClickListener` 这种二进制名，但嵌套语法又要求 `Outer.Inner` 可解析 |

结论：**这个包的类名在 Java 源码层面根本无法表达**（obfuscation 之后没有对应的 Java 源），
所以改为 `tools/gen_stub_jar.py` 直接按 JVM class 文件格式写字节码，打成
`ci/tools/app-stubs.jar` 当 classpath。classpath 里的名字是原样的，不存在遮蔽问题。

桩的内容：字段/方法签名照抄 smali，方法体一律返回默认值；每个类补一个 `<init>()V`
（让还原类能写 `super()`）；字段保留 `static`（静态常量访问才编得过）；方法保留可见性
（父类 `public` 的不能被还原类降成 `protected`）。

## 遮蔽不止一层

桩 jar 建好后仍有 100 个编译错误，逐个排掉后总共三层：

1. **继承来的嵌套类型**：androidx 被混淆后 `ComponentActivity` 有内部类叫 `a`/`b`/`c`，
   继承到 ConnectActivity 里，`b.s.m`、`c.c.a.*` 全被解释成成员访问。
   处理：生成桩时**不给还原类的继承链上的类输出 InnerClasses 属性**（`gen_stub_jar.py` 会沿
   `noso-classes.txt` 里的类走一遍 supers/interfaces 得到这条链），这样它们不再作为继承类型出现，
   而 `c.c.a.z3.a` 这类真正要用的嵌套类仍然可解析。
2. **本类字段/内部类**：`ConnectActivity` 里有字段 `b`、`c`（设备列表适配器），
   内部类 `a`/`b`/`c`/`d` 也会遮蔽根包。
   处理：四个内部类拆成独立顶层文件（`ConnectActivity$a.java` … `ConnectActivity$d.java`，
   `$` 在标识符里合法），字段类型写全名。
3. **父类字段**：`c.c.a.y2` 这条混淆链上有字段叫 `b`/`j`/`m`，`b.s.m.C(this)` 又被打断，
   连 `import b.s.m; m.C(...)` 也救不了（`m` 也是字段名）。
   处理：把逻辑整体搬到 `ConnectImpl`（继承 Object、没有继承字段的干净类），
   `ConnectActivity` 里每个 native 只剩一行转发。`c.a.a.a.a` 在本类里同样写不出来，
   于是加了 `AdbRef` 做转发（它的继承链也是干净的）。

## 合并规则

* 只替换 native 方法体，保留原类的字段、构造器、注解、访问标志 —— 这样跨类的字段名/方法签名
  不会被动到（JNI/反射都靠这些名字）。
* 引用自检：方法体里引用**本类字段**必须在目标类里存在，否则运行期 `NoSuchFieldError`，直接失败；
  方法引用缺失只告警（可能是继承来的 `getContext()` / `getItem()`）。
* 新增类（`ConnectImpl`、`AdbRef`）在目标工程里不存在时整类拷入 —— 不注入就会`NoClassDefFoundError`。

## 自检

`ci/build-noso.sh` 末尾会断言：

* `lib/` 下 0 个文件、`classes.dex` 存在；
* 清单里每个注入类都没有 `native` 残留；
* 每个注入类的方法体里至少有一次调用/字段访问（占位实现只有 `return`/`const`，会被抓出来）；
* 签名 v1/v2/v3 全过，`zipalign` 未对齐 0 个。

## 当前进度

已完成 **35/90** 个方法（15 个类注入，含 3 个新增的中转类）：

| 类 | native | 状态 |
| --- | --- | --- |
| `c.c.a.r3` | 6 | 全量注入（shell 通道） |
| `com.didjdk.adbhelper.ConnectActivity` | 14 | 全量注入（逻辑在 `ConnectImpl`） |
| `ConnectActivity$a` / `$b` / `$c` / `$d` | 4 | 全量注入 |
| `c.a.a.a.a` | 1 | 全量注入（命令追加 + 写通道） |
| `c.c.a.x3.g0` | 1 | 全量注入（取宿主 Activity） |
| `b.s.m` | 5 | 全量注入（AES 解密 / adb 落盘 / 指纹 / 验签 / 完整性检查） |
| `c.c.a.s3` | 1 | 全量注入（延时后发 `connect localhost:5008`） |
| `c.c.a.x3.i0.p` | 1 | 全量注入（四条 `pm list packages` 合批） |
| `c.c.a.z3.a` | 2 | 全量注入（偏好解密 / 按包名派生密钥） |

剩余 55 个方法分布在 23 个类，逐类清单与建议顺序见 `docs/noso-status.md`。

## 已知偏离

* `ConnectImpl.onOptionsItemSelected` 的 default 分支原来调 `super.onOptionsItemSelected(item)`，
  静态中转类里拿不到 `super`，退化成 `return false`（ActionBar 的默认处理逻辑因此不走）。
* `ConnectActivity$b.getView` 里「是否当前连接」的两个分支原本设置不同图标，现在两处都是同一个
  drawable 常量 `0x7f080000`，具体资源 id 未逐个取。

## 新坑：清单里的类，其内部类会被桩 jar 剔除

把某个类写进 `ci/noso-classes.txt` 后，`gen_stub_jar.py` 会连同它的 `$a`、`$b`… 一起从
classpath 里剔掉（按前缀匹配），于是「父类 Java 里 new 它的内部类」这一步编不过，报
`XxxActivity$a cannot be resolved to a type`。

处理办法（`SettingsActivity$a`、`AboutActivity$a` 都是这么做的）：

1. 在 `java-recovered/` 里补一份同名文件，类名照二进制名写（`public class AboutActivity$a implements View.OnClickListener`）；
2. 把这个内部类也追加进 `ci/noso-classes.txt`（否则构建只编译清单里的源文件，补的文件不参与编译）；
3. 它没有 native 方法，`merge_java.py` 会打印「没有可替换的 native 方法（目标 native 0 个）」并跳过 ——
   正是想要的：只为编译期提供类型，运行时仍用 dex 里的真实实现。

## 桩的类型身份问题：material 的 NavigationView$a

`mainActivity` 挂抽屉菜单监听时踩到一种新的编译失败：

```
The method setNavigationItemSelectedListener(NavigationView.a) ... is not applicable for the arguments (g1)
Cannot cast from g1 to NavigationView.a
```

原因是桩里的 `com.google.android.material.navigation.NavigationView.class` **带 InnerClasses 属性**
（把 `$a` 声明成自己的成员类型），而 `c/c/a/g1.class` 是按二进制名 `NavigationView$a` 引用同一接口、
自身没有 InnerClasses —— ecj 于是把它们当成两个不同的类型，传参和强转都过不去。

现用做法：对这一个调用改用反射挂载（`getMethod("setNavigationItemSelectedListener", NavigationView.a.class).invoke(...)`），
运行期两者是同一个类，invoke 成立。同类问题如果出现在别处，优先考虑反射而不是硬转。

另一个同类坑：`b.b.i.c1.b`、`b.q.a.a.a(...)` 这类全名在 Activity 里可能被继承来的字段 `b` 截断
（报 `q cannot be resolved or is not a field`），解决办法是加到 `Smu` 里做转发。

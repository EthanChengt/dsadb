package com.didjdk.adbhelper;

import c.a.a.a.a;

/**
 * 访问 c.a.a.a.a 的中转类 —— 不是还原代码的一部分，纯粹是 Java 语言的限制绕不过去。
 *
 * 为什么不能直接调：
 *   ConnectActivity 的祖父链里有一个嵌套类型叫 `a`（ecj 解析成 e.a），Java 规定继承来的
 *   嵌套类型优先于包名，于是 ConnectActivity 里写 `a.j()` 会命中那个嵌套类型，写
 *   `c.a.a.a.a.j()` 又会在 `c.a.a.a` 处被同名的类截断（这个包被混淆成 a/b/c 这种单字母，
 *   类名和包名互相截断）。结果是 c.a.a.a.a 这个类在 ConnectActivity 里无法书写。
 *
 *   这个中转类继承链是干净的（直接继承 Object），没有继承来的 `a` 类型，所以在这里
 *   `import c.a.a.a.a;` + `a.j()` 能正常解析。方法语义就是原样转发，没有额外行为。
 *
 * 这三个方法是 dex2c 之前就存在的普通 Java 方法（没有被搬到 so 里），所以直接调原实现，
 * 不是重新实现。
 */
public final class AdbRef {

    private AdbRef() {
    }

    /** c.a.a.a.a.j()：解出一个静态字符串常量。 */
    public static String j() {
        return a.j();
    }

    /** c.a.a.a.a.e(String)：拼一条命令前缀。 */
    public static StringBuilder e(String prefix) {
        return a.e(prefix);
    }

    /** c.a.a.a.a.g(StringBuilder, String, c.c.a.r3)：往某条 shell 通道写入一行。 */
    public static void g(StringBuilder sb, String key, c.c.a.r3 channel) {
        a.g(sb, key, channel);
    }

    /** c.a.a.a.a.q(StringBuilder, String, String)：把两段接到前缀后面并返回字符串。 */
    public static String q(StringBuilder sb, String second, String third) {
        return c.a.a.a.a.q(sb, second, third);
    }
}

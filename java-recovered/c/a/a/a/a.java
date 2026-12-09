package c.a.a.a;

/**
 * c.a.a.a.a 的 Java 还原（原类只有 g 是 native，其余方法 dex 里本来就有）。
 *
 * g 的依据：反汇编 0x211a8..0x213e0
 *   StringBuilder.append(Ljava/lang/String;)Ljava/lang/StringBuilder;  (0x178458/0x178460)
 *   StringBuilder.toString()Ljava/lang/String;                          (0x178490/0x1784a0)
 *   c.c.a.r3.c(Ljava/lang/String;)V                                     (0x1784c4/0x1784d0)
 * 语义：把命令追加到 sb，再整串写入 shell 通道；三个入参各判一次空。
 *
 * e / j 不是 native，把 smali 里那几行照抄成 Java（合并时这两个方法体不会被使用，
 * 但 AdbRef 编译要引用它们，留空实现会掩盖问题）。
 */
public class a {

    /** 命令前缀：new StringBuilder().append(prefix)。 */
    public static StringBuilder e(String prefix) {
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        return sb;
    }

    /** 静态字符串常量：new c.c.a.z3.f().toString()。 */
    public static String j() {
        return new c.c.a.z3.f().toString();
    }

    /** 追加一段命令并写入 shell 通道。 */
    public static void g(StringBuilder sb, String s, c.c.a.r3 channel) {
        sb.append(s);
        channel.c(sb.toString());
    }

    /** 拼两段：sb.append(a).append(b).toString()。 */
    public static String q(StringBuilder sb, String s, String s2) {
        sb.append(s);
        sb.append(s2);
        return sb.toString();
    }
}

package c.c.a.z3;

import java.util.Random;

/**
 * c.c.a.z3.f 的三个 native。
 *
 * toString()   依据 0x5e188..0x5e2a0：this.a.toString()，无异常处理，直接返回。
 *
 * b()          依据 0x5d36c..0x5d600：
 *   StringBuilder sb = new StringBuilder();
 *   for (char c = 'a'; c <= 'z'; c++) sb.append(c);      // 0x5d4ac w25=0x61，0x5d550 cmp #0x19（c-'a' <= 25）
 *   return sb.toString();                                 // 即 26 个小写字母，不是随机串
 *
 * a(String)    依据 0x5af58..0x5b9f0：
 *   alpha = b().toUpperCase() + b()                       // 0x5b158 toUpperCase、0x5b2f0 第二次 append
 *   table = c.a.a.a.a.e("QWERTYUIOPASDFGHJKLZXCVBNM").append(同上小写).toString()
 *   for (i < s.length()) out.append(table.charAt(alpha.indexOf(s.charAt(i))));
 *   return out.toString();
 *
 * 也就是「把下标换成 QWERTY 键盘序」的字母换表：明文下标 → 键盘序字符。
 * 判定依据是几处调用方常量必须解出有意义的 Java 标识符 / shell 词：
 *   "hoykegdcl" -> "ignatures"（与 f.a("l")="s" 拼成字段名 "signatures"）
 *   "zL"        -> "mS"        （拼成 "mSignatures"，PackageInfo 的隐藏字段）
 *   "pklpVimc"  -> "hashCode"
 *   "jrhss"     -> "pkill"、"bpikzh" -> "whoami"、"cvpi" -> "echo"
 * 注意 table 是 52 个字符（大写键盘序 + 小写键盘序），而 alpha 也是 52 个字符
 * （A-Z + a-z）：大写字母落在 table 的前半段、小写落在后半段，两边正好对齐。
 * 换表对 'z' 这类边界不会抛异常（indexOf 必命中，因为 alpha/table 都含全部 52 个字符）。
 */
public class f {

    public final StringBuilder a;

    public f() {
        this(10);
    }

    public f(int n) {
        this.a = new StringBuilder(n);
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            this.a.append((char) (r.nextInt(26) + 'a'));
        }
    }

    /** 静态：26 个小写字母，作为换表的下标基准。 */
    public static String b() {
        StringBuilder sb = new StringBuilder();
        for (char c = 'a'; c <= 'z'; c++) {
            sb.append(c);
        }
        return sb.toString();
    }

    /** 静态：按 QWERTY 键盘序换表解码。 */
    public static String a(String s) {
        StringBuilder alpha = new StringBuilder();
        alpha.append(b().toUpperCase());
        alpha.append(b());
        String idx = alpha.toString();

        // 原实现是 c.a.a.a.a.e("QWERTY...")，而 e() 只是 new StringBuilder().append(前缀)，
        // 这里直接内联：本类有字段 a，写全名会与包 c.a.a.a 打架。
        String table = new StringBuilder()
                .append("QWERTYUIOPASDFGHJKLZXCVBNM")
                .append("QWERTYUIOPASDFGHJKLZXCVBNM".toLowerCase())
                .toString();

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            out.append(table.charAt(idx.indexOf(s.charAt(i))));
        }
        return out.toString();
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

package c.c.a.z3;

import android.content.Context;

import java.nio.charset.StandardCharsets;

/**
 * c.c.a.z3.a 的两个 native：偏好项的 AES 解密与初始化。
 *
 * a(String)  依据 0x573e8..0x576c4
 *   new String(this.a.doFinal(Base64.decode(str, 0)), UTF_8)，异常时 printStackTrace 并返回 null。
 *
 * b(Context) 依据 0x58b74..0x59260
 *   key = getPackageName().substring(0, 16)   // 0x58cb0 处压栈的是 int[]{0, 16}
 *   new SecretKeySpec(key.getBytes(UTF_8), "AES")
 *   this.a.init(this.b, spec, new IvParameterSpec(new byte[this.a.getBlockSize()]))
 *   （mode 来自字段 b，由构造器传入；IV 全 0，长度取 Cipher 的分组大小）
 *
 * ⚠ 一处必要的偏离：原实现直接 substring(0, 16)，包名短于 16 就会抛
 *   StringIndexOutOfBoundsException。这个包的应用 ID 改成了 adb.tool（8 个字符），
 *   照抄会让偏好初始化不了、服务器地址读不出来。这里改成「超过 16 取前 16，不足补 0」——
 *   对原包名（21 个字符）行为完全一致，只有改名后的包才会走到补零分支。
 */
public class a {

    public javax.crypto.Cipher a;
    public int b;

    /** 构造器在 dex 里本来就有（Cipher.getInstance + 记下 mode），这里只为编译能 new。 */
    public a(int mode) {
        this.b = mode;
    }

    public String a(String s) {
        try {
            return new String(this.a.doFinal(android.util.Base64.decode(s, 0)),
                    StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void b(Context ctx) {
        try {
            String name = ctx.getPackageName();
            if (name.length() > 16) {
                name = name.substring(0, 16);
            }
            byte[] raw = name.getBytes(StandardCharsets.UTF_8);
            byte[] key = new byte[16];
            System.arraycopy(raw, 0, key, 0, Math.min(raw.length, key.length));

            javax.crypto.spec.SecretKeySpec spec =
                    new javax.crypto.spec.SecretKeySpec(key, "AES");
            this.a.init(this.b, spec,
                    new javax.crypto.spec.IvParameterSpec(new byte[this.a.getBlockSize()]));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

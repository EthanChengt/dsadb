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
 * ⚠ 关键偏离：密钥必须固定在「加密时那个包名」上。
 *   密文是原发行版生成的，密钥是 com.didjdk.adbhelper 的前 16 字节（"com.didjdk.adbhe"）。
 *   应用 ID 改成 adb.tool 之后，getPackageName() 已经不再是那把钥匙：按它派生出来的
 *   16 字节密钥解出来的全是乱码（实测 "t2SV" 解成 0xac 0x57 0xfb 而不是 "adb"），
 *   于是 assets 里的 adb 拷不出来、shell 里跑的是一条乱码命令、adb 服务永远起不来 ——
 *   表现就是启动页停在「启动adb服务...」不动。
 *   这里直接写死原始密钥，与密文来源一致；包名再改也不受影响。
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
            // 加密时的包名 com.didjdk.adbhelper 的前 16 字节。
            // 原实现是 ctx.getPackageName().substring(0, 16)，应用 ID 改成 adb.tool 后
            // 这把钥匙就变了，密文全部解成乱码（adb 拷不出来、启动页停在「启动adb服务...」）。
            byte[] key = "com.didjdk.adbhe".getBytes(StandardCharsets.UTF_8);

            javax.crypto.spec.SecretKeySpec spec =
                    new javax.crypto.spec.SecretKeySpec(key, "AES");
            this.a.init(this.b, spec,
                    new javax.crypto.spec.IvParameterSpec(new byte[this.a.getBlockSize()]));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

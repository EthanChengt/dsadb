package c.c.a.z3;

import java.nio.charset.StandardCharsets;

/**
 * c.c.a.z3.g 的 native a(String)。
 *
 * 依据 0x5ed78..0x61380（2481 insns）里真正参与产出的调用链：
 *   sb.append(f.a("jrhss"));                 // "pkill"
 *   sb.append(" -u $(");
 *   sb.append(f.a("bpikzh"));                // "whoami"
 *   sb.append("");
 *   sb.append(f.a("cvpi"));                  // "echo"
 *   sb.append(" ");
 *   sb.append(new z3.f().toString());        // 10 个随机小写字母
 *   sb.append("");
 *   return sb.toString().getBytes("utf-8");
 *
 * 区间 0x5f334..0x60bd0 那一大段是反射脚手架（z3.b/z3.e 按名取 Class.getConstructor、
 * Integer.valueOf、File、Build$VERSION.SDK_INT、c.a.a.a.a 的静态字段等），
 * 整段没有任何 StringBuilder.append 调用，取到的值最终都被丢弃 —— 它是混淆器塞进来的
 * 空转代码，对返回值没有影响，因此这里不复制。入参 path 在原实现里也只被喂给
 * new File(path) 这类空转调用，不参与拼串。
 *
 * 拼出的字符串本身是残缺的 shell 片段（"pkill -u $(whoamiecho xxxxxxxxxx"），
 * 设备端执行只会报语法错误，和原版行为一致。
 */
public class g {

    public static final int a = 0;
    public static final String b = null;
    public static final String c = null;
    public static final String d = null;
    public static final String e = null;

    public static byte[] a(String path) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(f.a("jrhss"));
            sb.append(" -u $(");
            sb.append(f.a("bpikzh"));
            sb.append("");
            sb.append(f.a("cvpi"));
            sb.append(" ");
            sb.append(new f().toString());
            sb.append("");
            return sb.toString().getBytes(StandardCharsets.UTF_8);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}

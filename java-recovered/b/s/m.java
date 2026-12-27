package b.s;

import android.content.Context;
import android.provider.Settings;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.UUID;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/**
 * b.s.m 的五个 native 换成 Java 实现（其余方法 dex 里本来就有）。
 *
 * 依据：analysis/libadbhelper.dec.so 的反汇编 + tools/callmap.py 的调用序列，
 * 每个方法下面写了地址范围和关键常量。
 *
 * 注意本类所在包的命名坑：同包里有类叫 c（b.s.c），所以本文件里不能写 c.c.a.* 的限定名
 * （第一个 c 会被解析成 b.s.c）。下面用到的等价写法都在注释里说明了。
 */
public class m {

    /**
     * AES 解密 / 加密。
     * [高] 0xf558..0xf9a8：getBytes(UTF_8) -> Cipher.getInstance("AES/ECB/PKCS5Padding")
     *      -> new SecretKeySpec(key, "AES") -> init(mode, spec) -> doFinal(data)
     * 密钥是 16 字节常量 "Km%e^jMrN8kZ(KhF"（0x177110），整型参数直接当 Cipher 的 mode 用
     * （1=ENCRYPT_MODE，2=DECRYPT_MODE），异常时打印并返回 null。
     */
    public static byte[] a(int mode, byte[] data) {
        try {
            byte[] key = "Km%e^jMrN8kZ(KhF".getBytes(StandardCharsets.UTF_8);
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(mode, new SecretKeySpec(key, "AES"));
            return cipher.doFinal(data);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 把 raw 资源里的可执行文件（adb / fastboot / scrcpy_server）落到 filesDir 下。
     * [高] 0x1133c..0x11bc0：new File(getFilesDir().getAbsolutePath(), name)
     *      -> exists() -> getResources().openRawResource(rawId) -> new FileOutputStream(file)
     *      -> 读取时逐字节异或 88 后写出 -> flush -> close
     * 参数 force 为 true 时即使文件已存在也重写；异常时打印并返回 false。
     * （原实现里 chmod 由调用方 b.s.m.g 处理，这里只负责写出文件。）
     */
    public static boolean h(Context ctx, boolean force, int rawId, String name) {
        File file = null;
        InputStream in = null;
        FileOutputStream out = null;
        try {
            file = new File(ctx.getFilesDir().getAbsolutePath(), name);
            if (!file.exists() || force) {
                in = ctx.getResources().openRawResource(rawId);
                out = new FileOutputStream(file);
                // 资源按字节异或 88 存放；读到 -1 才算结束（数据里有 0 字节）
                byte[] buf = new byte[4096];
                int n;
                while ((n = in.read(buf)) != -1) {
                    for (int i = 0; i < n; i++) {
                        buf[i] ^= 88;
                    }
                    out.write(buf, 0, n);
                }
                out.flush();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
                if (out != null) {
                    out.close();
                }
            } catch (Exception ignored) {
            }
        }
    }

    /**
     * RSA 验签：公钥是写死的常量（0x1779d0），算法 SHA1withRSA，待验数据按 UTF-8 取字节。
     * [高] 0x1778c0 Base64.decode(pub,0) -> X509EncodedKeySpec -> KeyFactory("RSA").generatePublic
     *      -> Signature("SHA1withRSA").initVerify -> update(data) -> verify(Base64.decode(sig,0))
     */
    public static boolean K(String data, String sig) {
        try {
            byte[] pub = android.util.Base64.decode(
                    "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCMaudvmDOhPufUqHl3ZFneMm5cXPFAOGWnQ4+8jtCDSGxk"
                            + "kK8Uob/jH9MqdODI/z/Od2SQBixe5dkP/0imhh1AT13AnAKov/UPCQjDV5hxBXdgpkdK5b3OO5mH9XVvh1y"
                            + "lNQoJhdvrg73RZbDL0orXM/yoQEmBcbKOipff56L8HwIDAQAB", 0);
            PublicKey key = KeyFactory.getInstance("RSA")
                    .generatePublic(new X509EncodedKeySpec(pub));
            Signature s = Signature.getInstance("SHA1withRSA");
            s.initVerify(key);
            s.update(data.getBytes(StandardCharsets.UTF_8));
            return s.verify(android.util.Base64.decode(sig, 0));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 原本是「拿 APK 里的证书摘要跟预期值比对，不一致就 c.c.a.v2.a()」的完整性校验。
     * [高] 0x1a04c 起：new JarFile(new File(path)) -> getJarEntry("AndroidManifest.xml")
     *      -> 读流 -> JarEntry.getCertificates() -> Certificate.getEncoded() -> b.s.m.I(byte[])
     *      -> 逐个 contains(b.s.m.y(i, j)) 判断，不通过则 c.c.a.v2.a()
     *
     * ⚠ 这里**故意不执行**：无 so 变体是用 debug key 重签的，证书摘要必然和预期值不一致，
     *    照原样实现会让 App 一启动就自己结束进程。函数保留成空实现，行为等价于「校验通过」。
     *    需要恢复校验时，把下面注释里的流程补回去即可。
     */
    public static void s(String apkPath) {
        // 原流程（保留说明，不执行）：
        //   JarFile jf = new JarFile(new File(apkPath));
        //   JarEntry e = jf.getJarEntry("AndroidManifest.xml");
        //   InputStream in = jf.getInputStream(e);
        //   byte[] buf = ...; while (in.read(buf, 0, buf.length) > 0) ;
        //   for (Certificate c : e.getCertificates()) list.add(I(c.getEncoded()));
        //   if (!list.get(i).contains(y(i, j))) c.c.a.v2.a();
    }

    /**
     * 设备指纹：厂商+型号+主板+序列号，序列号取不到就退到 android_id，
     * 再退到 MediaDrm(Widevine).getPropertyByteArray("deviceUniqueId") 的哈希，最后再拼一次 hashCode。
     * [高] 0x1d61c..0x1e2b0
     *   Build.MANUFACTURER / PRODUCT / BOARD / SERIAL 依次 append
     *   Settings.System.getString(cr, "android_id").toLowerCase()，等于 "unknown" 或 isEmpty 时走 MediaDrm
     *   new UUID(0xEDEF8BA979D64ACEL, 0xA3C827DCD51D21EDL)（0x15b3e0 的 16 字节常量）
     *   末尾 sb.append(sb.toString().hashCode()).toString()
     *
     * 前缀 "X" 在原实现里是 c.a.a.a.a.e("X")，本包不能写 c.* 限定名（同包有类 c），
     * 等价写成 new StringBuilder("X")。
     */
    public static String x(Context ctx) {
        try {
            StringBuilder sb = new StringBuilder("X");
            sb.append(android.os.Build.MANUFACTURER);
            sb.append(android.os.Build.PRODUCT);
            sb.append(android.os.Build.BOARD);
            sb.append(android.os.Build.SERIAL);

            String id = Settings.System.getString(ctx.getContentResolver(), "android_id");
            if (id != null) {
                id = id.toLowerCase();
            }
            if (id == null || id.equals("unknown") || id.isEmpty()) {
                UUID widevine = new UUID(0xEDEF8BA979D64ACEL, 0xA3C827DCD51D21EDL);
                byte[] property;
                if (android.os.Build.VERSION.SDK_INT >= 18) {
                    android.media.MediaDrm drm = new android.media.MediaDrm(widevine);
                    property = drm.getPropertyByteArray("deviceUniqueId");
                    id = String.valueOf(Arrays.hashCode(property));
                }
            }
            sb.append(id);
            String s = sb.toString();
            return sb.append(s.hashCode()).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ------------------------------------------------------------------
    // 以下方法在 dex 里本来就有实现（不是 native），这里按 smali 原样抄一遍 Java。
    // 目的只是让编译器能看到签名：b.s.m 注入后不再从桩 jar 里取，其它类（ConnectImpl、$d）
    // 要调用 g/c/C/H/J 就得有地方解析。合并脚本只替换 native 方法体，这些方法体不会被使用。
    // ------------------------------------------------------------------

    /** b.s.m.g：把 assets 下 assetPath（可能是目录）递归复制到 filesDir/target。 */
    /**
     * 偏好值加密（非 native，dex 里本来就有；这里补一份是为了让编译期能解析调用）。
     * 依据 smali：Base64.encodeToString(a(1, s.getBytes(UTF_8)), 11)
     */
    public static String m(String s) {
        return android.util.Base64.encodeToString(
                a(1, s.getBytes(StandardCharsets.UTF_8)), 11);
    }

    public static boolean g(Context ctx, boolean force, String assetPath, String target) {
        int zero = 0;
        try {
            String[] list = ctx.getAssets().list(assetPath);
            if (list.length > 0) {
                File dir = new File(ctx.getFilesDir().getAbsolutePath(), target);
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                for (String name : list) {
                    if (!assetPath.equals("")) {
                        String src = assetPath + File.separator + name;
                        String dst = target + File.separator + name;
                        g(ctx, force, src, dst);
                    } else {
                        String dst = target + File.separator + name;
                        g(ctx, force, name, dst);
                    }
                }
            } else {
                File file = new File(ctx.getFilesDir().getAbsolutePath(), target);
                if (file.exists() && !force) {
                    return true;
                }
                InputStream in = ctx.getAssets().open(assetPath);
                FileOutputStream out = new FileOutputStream(file);
                byte[] buf = new byte[0x400];
                int n;
                while ((n = in.read(buf)) != -1) {
                    out.write(buf, zero, n);
                }
                out.flush();
                in.close();
                out.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /** b.s.m.k：递归删除（目录先删子项）。 */
    public static boolean k(File f) {
        if (f != null && f.isDirectory()) {
            String[] names = f.list();
            if (names != null) {
                for (String name : names) {
                    if (!k(new File(f, name))) {
                        return false;
                    }
                }
            }
        }
        if (f == null) {
            return true;
        }
        return f.delete();
    }

    /** b.s.m.c：清缓存目录；外置存储 mounted 时连外置缓存一起清。 */
    public static void c(Context ctx) {
        k(ctx.getCacheDir());
        if (android.os.Environment.getExternalStorageState().equals("mounted")) {
            k(ctx.getExternalCacheDir());
        }
    }

    /** b.s.m.C：确保 cacheDir/tmp 存在（若同名普通文件则先删）。 */
    public static void C(Context ctx) {
        File dir = new File(ctx.getCacheDir(), "tmp");
        if (!dir.isDirectory()) {
            dir.delete();
        }
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    /** b.s.m.H：自定义布局的 Toast（R.layout.xxx / R.id.o9）。 */
    public static void H(Context ctx, CharSequence text) {
        android.widget.Toast toast = new android.widget.Toast(ctx);
        android.view.View v = android.view.View.inflate(ctx, 0x7f0c0062, null);
        ((android.widget.TextView) v.findViewById(0x7f090289)).setText(text);
        toast.setView(v);
        toast.setDuration(0);
        toast.show();
    }

    /** b.s.m.J：原实现就是 return true（后面有不执行的 "114514 vip" 死串）。 */
    public static boolean J(Context ctx) {
        return true;
    }

    /** b.s.m.I：原实现直接返回写死的 SHA1 串，后面的 MessageDigest 代码不可达。 */
    public static String I(byte[] data) {
        return "FC93BD774657D41804E2D8846AA60476A2FFB0F9";
    }
}


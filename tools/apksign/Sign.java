import com.android.apksig.ApkSigner;

import java.io.File;
import java.io.FileInputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/**
 * APK 签名器（apksigner 的等价物）。
 *
 * 沙箱里没有 Android build-tools，直接调 apksig 库。
 *
 *   java -cp apksig.jar:sign.jar Sign <in.apk> <out.apk> <keystore> <storePass> <alias> <keyPass> <minSdk>
 */
public final class Sign {
    public static void main(String[] args) throws Exception {
        if (args.length < 7) {
            System.err.println("用法: Sign <in.apk> <out.apk> <keystore> <storePass> <alias> <keyPass> <minSdk>");
            System.exit(2);
        }
        KeyStore ks = KeyStore.getInstance("JKS");
        FileInputStream fin = new FileInputStream(args[2]);
        try {
            ks.load(fin, args[3].toCharArray());
        } finally {
            fin.close();
        }
        PrivateKey key = (PrivateKey) ks.getKey(args[4], args[5].toCharArray());
        Certificate[] chain = ks.getCertificateChain(args[4]);
        if (key == null || chain == null) {
            System.err.println("[x] keystore 里没有 alias " + args[4]);
            System.exit(1);
        }
        List<X509Certificate> certs = new ArrayList<X509Certificate>();
        for (Certificate c : chain) {
            certs.add((X509Certificate) c);
        }
        ApkSigner.SignerConfig sc = new ApkSigner.SignerConfig.Builder("CERT", key, certs).build();
        List<ApkSigner.SignerConfig> scs = new ArrayList<ApkSigner.SignerConfig>();
        scs.add(sc);

        new ApkSigner.Builder(scs)
                .setInputApk(new File(args[0]))
                .setOutputApk(new File(args[1]))
                .setMinSdkVersion(Integer.parseInt(args[6]))
                .setV1SigningEnabled(true)
                .setV2SigningEnabled(true)
                .setV3SigningEnabled(true)
                .build()
                .sign();
        System.out.println("[+] 已签名: " + args[1]);
    }
}

import com.android.apksig.ApkVerifier;

import java.io.File;
import java.util.List;
import java.security.cert.X509Certificate;

/**
 * APK 签名校验（apksigner verify 的等价物）。
 *
 *   java -cp apksig.jar:sign.jar Verify <apk> [minSdk]
 */
public final class Verify {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("用法: Verify <apk> [minSdk]");
            System.exit(2);
        }
        int minSdk = args.length > 1 ? Integer.parseInt(args[1]) : 19;
        ApkVerifier.Result r = new ApkVerifier.Builder(new File(args[0]))
                .setMinCheckedPlatformVersion(minSdk)
                .build()
                .verify();
        System.out.println("v1=" + r.isVerifiedUsingV1Scheme()
                + " v2=" + r.isVerifiedUsingV2Scheme()
                + " v3=" + r.isVerifiedUsingV3Scheme());
        List<X509Certificate> certs = r.getSignerCertificates();
        System.out.println("signers=" + certs.size()
                + (certs.isEmpty() ? "" : " subject=" + certs.get(0).getSubjectDN()));
        if (!r.isVerified()) {
            System.out.println("[x] 校验失败：");
            for (Object i : r.getErrors()) {
                System.out.println("   " + i);
            }
            System.exit(1);
        }
        System.out.println("[+] 签名校验通过");
    }
}

package com.didjdk.adbhelper;

import java.security.cert.X509Certificate;

import javax.net.ssl.X509TrustManager;

/**
 * UnlockActivity 里的匿名 X509TrustManager（原 smali 类名 UnlockActivity$a）。
 *
 * 依据 0x12c000 附近三个函数体：
 *   checkClientTrusted / checkServerTrusted 只有 return（23 insns，无任何调用）；
 *   getAcceptedIssuers 返回 new X509Certificate[0]（44 insns，仅 NewObjectArray）。
 * 也就是「全部放行」的信任管理器，配合 UnlockActivity.z 里的 SSLContext.init 使用。
 */
public class UnlockActivity$a implements X509TrustManager {

    public UnlockActivity$a(UnlockActivity activity) {
    }

    @Override
    public void checkClientTrusted(X509Certificate[] chain, String authType) {
    }

    @Override
    public void checkServerTrusted(X509Certificate[] chain, String authType) {
    }

    @Override
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}

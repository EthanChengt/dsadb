package com.didjdk.adbhelper;

import android.content.Context;

/**
 * 调用 b.s.m 里「非 native」那几个工具方法的中转类。
 *
 * 为什么需要：b.s.m 只注入了五个 native，其余方法（g/c/C/H/J）留在 dex 里不动。
 * 但一旦 b.s.m 从桩 jar 里排除，编译器就看不到它们了；而直接把声明写进 b/s/m.java
 * 又会连锁（g 递归调用自己，c 调 k，k 又调别的）。
 *
 * 这里继承链干净（没有叫 b/c 的字段），可以直接写 b.s.m.xxx 的限定名。
 * 每个方法都是原样转发，没有额外逻辑。
 */
public final class Smu {

    private Smu() {
    }

    /** b.s.m.g：把 assets 下的文件（含子目录）复制到 filesDir。 */
    public static boolean g(Context ctx, boolean force, String assetPath, String target) {
        return b.s.m.g(ctx, force, assetPath, target);
    }

    /** b.s.m.c：清理 cacheDir（外置存储挂载时连外置缓存一起清）。 */
    public static void c(Context ctx) {
        b.s.m.c(ctx);
    }

    /** b.s.m.C：确保 cacheDir/tmp 存在。 */
    public static void C(Context ctx) {
        b.s.m.C(ctx);
    }

    /** b.s.m.H：用自定义布局弹 Toast。 */
    public static void H(Context ctx, CharSequence text) {
        b.s.m.H(ctx, text);
    }

    /** b.s.m.J：原实现直接 return true（内存里留着 "114514 vip" 的死串）。 */
    public static boolean J(Context ctx) {
        return b.s.m.J(ctx);
    }

    /** b.s.j.a(Context)：偏好管理器。UnlockActivity 的继承链上有叫 b 的字段，写全名会被遮蔽。 */
    public static android.content.SharedPreferences prefs(Context ctx) {
        return b.s.j.a(ctx);
    }

    /** b.s.m.m(String)：偏好值加密（AES + Base64）。 */
    public static String m(String s) {
        return b.s.m.m(s);
    }

    /** b.s.m.x(Context)：设备指纹（厂商+型号+主板+序列号/android_id+哈希）。 */
    public static String deviceId(Context ctx) {
        return b.s.m.x(ctx);
    }

    /** b.s.m.K(String,String)：RSA-SHA1 验签，data 为待验数据，sig 为 Base64 签名。 */
    public static boolean K(String data, String sig) {
        return b.s.m.K(data, sig);
    }

    /** b.q.a.a.a(Context)：LocalBroadcastManager 单例。 */
    public static b.q.a.a localBroadcastManager(Context ctx) {
        return b.q.a.a.a(ctx);
    }

    /** b.q.a.a$c(IntentFilter, BroadcastReceiver)：内部收件记录。 */
    public static Object newReceiverRecord(android.content.IntentFilter filter,
                                           android.content.BroadcastReceiver receiver) {
        return new b.q.a.a.c(filter, receiver);
    }

    /** b.b.i.c1.b = true：App 侧的一个全局启动标记。 */
    public static void markStarted() {
        b.b.i.c1.b = true;
    }

    /** b.b.d.a.a.b(Context,int)：按资源 id 取 Drawable（ContextCompat 那套）。 */
    public static android.graphics.drawable.Drawable icon(Context ctx, int resId) {
        return b.b.d.a.a.b(ctx, resId);
    }

    /** c.c.a.y1.a：放行一切的 HostnameVerifier 单例。 */
    public static javax.net.ssl.HostnameVerifier hostnameVerifier() {
        return c.c.a.y1.a;
    }

    /**
     * b.s.m.G(page, text)：文件页签的进度提示条（非 native，dex 里有实现，合并时不会被这里覆盖）。
     * 加这一层是因为 b.s.m 从桩 jar 里排除后，MainActivity 写 b.s.m.G 会被继承链上的字段截断。
     */
    public static void G(c.c.a.x3.k0.t page, String text) {
        c.c.a.a4.j bar = new c.c.a.a4.j(page.h());
        page.F0 = bar;
        bar.b.setVisibility(0);
        bar.b.setText(text);
        android.app.Activity act = page.h();
        bar.a(act.getString(0x7f1100f1) + page.B0 + act.getString(0x7f110083));
        page.F0.a.show();
    }

    /** c.c.a.x3.k0.v.a(String)：把 shell 命令里要用的路径转义（空白、括号、&、' 前加反斜杠）。 */
    public static String q(String path) {
        return c.c.a.x3.k0.v.a(path);
    }

    /** b.h.c.a.a(Context, String)：检查运行时权限，返回 0 表示已授予。 */
    public static int permissionCheck(Context ctx, String permission) {
        return b.h.c.a.a(ctx, permission);
    }

    /** b.h.b.a.d(Activity, String[], int)：批量申请运行时权限。 */
    public static void requestPermissions(android.app.Activity act, String[] permissions, int code) {
        b.h.b.a.d(act, permissions, code);
    }
}

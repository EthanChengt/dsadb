package c.c.a;

import com.didjdk.adbhelper.Smu;
import com.didjdk.adbhelper.UnlockActivity;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import javax.net.ssl.HttpsURLConnection;

import org.json.JSONObject;

import b.b.c.i;
import c.c.a.z3.f;

/**
 * 「提交支付单号解锁」请求线程（dex2c 生成，原 native：c.c.a.m2.run()）。
 *
 * 调用点：c.c.a.n2.onClick（解锁页输入框旁的确定按钮）—— 先把输入框内容 replace(" ","")
 * 再 trim，长度 >= 0x14(20) 且 act.q 为真时把单号存进偏好 "payment"，
 * 然后 <pre>new Thread(new c.c.a.m2(act, 单号, 进度对话框)).start()</pre>
 *
 * 依据：analysis/sem/m2.txt（37628 起，4268 条指令级，压成 957 行）、raw 反汇编逐段核对
 *       （payload 拼接 0x38520..0x38b40、响应处理 0x39900..0x3a760）。
 *
 * 流程：
 * 0x377fc  常量 " "（NewStringUTF 0x179958）
 * 0x37814  new URL(act.r + "/v")
 * 0x3817c  POST，连接/读取超时 5000（0x1388），doOutput/doInput，Content-Type 表单
 * 0x384a8  act.z(conn)：自定义信任链 + HostnameVerifier
 * 0x38520  data = 单号 + " " + b.s.m.x(act) + " " + new f(6).toString()
 * 0x38bf4  body = "version=10&code=1&msg=" + b.s.m.m(data)
 * 0x38f20  UTF-8 写 body → flush → close
 * 0x39234  responseCode != 200 → runOnUiThread(new s2(act))「解锁失败：错误请求」
 * 0x39300  读响应 → JSONObject → result_code / result
 *          result_code != 0 → runOnUiThread(new f2(act))「解锁失败：服务器错误」
 * 0x39e2c  b.s.m.K(data, result) 验签：
 *          通过 → 偏好写 verify_code → 写 payment=单号 → act.y(result)（把签名写进
 *                 filesDir/sign 并记 lastModified）→ runOnUiThread(new t2(act, 对话框))
 *                 「已解锁」（t2 同时 dismiss 对话框、收键盘、切 v/w/x 可见性）
 *          不通过 → 偏好 remove("signed_id") + runOnUiThread(new c2(act))「解锁失败：验证不通过」
 * 0x37d30  catch(Exception) → printStackTrace + runOnUiThread(new p2(act))「解锁失败：网络连接错误」
 * 0x3afa8  finally → 关流 + conn.disconnect()
 *
 * 置信度：
 *   骨架、字符串模板、超时值、回调归属（s2/f2/p2/c2/t2）与偏好键名逐条对照机器码，高；
 *   K 的待验数据取本次提交的同一串 data、以及非 200 与 result_code 两个错误分支各自对应
 *   哪个 toast（s2/f2 的构造在同一个分支块里相邻），属协议推定 —— 服务器已下线，
 *   这两处运行期不可达。已记入 docs/noso-status.md。
 *
 * 注意：本类在目标 APK 里已经存在，tools/make_noso.py 只替换 run() 的方法体，
 * 新增的私有方法会被静默丢弃，所以全部逻辑写在这一个方法里。
 */
public final class m2 implements Runnable {

    /** 宿主 Activity（synthetic 字段，名字与 smali 一致）。 */
    public final UnlockActivity b;

    /** 用户输入的支付单号。 */
    public final String c;

    /** 进度对话框。 */
    public final i d;

    public m2(UnlockActivity activity, String code, i dialog) {
        this.b = activity;
        this.c = code;
        this.d = dialog;
    }

    @Override
    public void run() {
        UnlockActivity act = this.b;
        String code = this.c;
        i dialog = this.d;
        HttpsURLConnection conn = null;
        BufferedReader reader = null;
        try {
            conn = (HttpsURLConnection) new URL(act.r + "/v").openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            act.z(conn);

            String data = code + " " + Smu.deviceId(act) + " " + new f(6).toString();
            BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(conn.getOutputStream(), StandardCharsets.UTF_8));
            writer.write("version=10&code=1&msg=" + Smu.m(data));
            writer.flush();
            writer.close();

            if (conn.getResponseCode() != 200) {
                act.runOnUiThread(new s2(act));
                return;
            }

            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            JSONObject json = new JSONObject(sb.toString());
            int resultCode = json.optInt("result_code");
            String result = json.optString("result");
            if (resultCode != 0) {
                act.runOnUiThread(new f2(act));
                return;
            }

            if (Smu.K(data, result)) {
                Smu.prefs(act).edit().putString("verify_code", result).apply();
                Smu.prefs(act).edit().putString("payment", code).apply();
                act.y(result);
                act.runOnUiThread(new t2(act, dialog));
            } else {
                Smu.prefs(act).edit().remove("signed_id").apply();
                act.runOnUiThread(new c2(act));
            }
        } catch (Exception e) {
            e.printStackTrace();
            act.runOnUiThread(new p2(act));
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {
                }
            }
            if (conn != null) {
                try {
                    conn.disconnect();
                } catch (Exception ignored) {
                }
            }
        }
    }
}

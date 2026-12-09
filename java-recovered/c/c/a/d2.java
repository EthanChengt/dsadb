package c.c.a;

import com.didjdk.adbhelper.Smu;
import com.didjdk.adbhelper.UnlockActivity;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import javax.net.ssl.HttpsURLConnection;

import org.json.JSONObject;

import c.c.a.z3.f;

/**
 * 「取消解锁」请求线程（dex2c 生成，原 native：c.c.a.d2.run()）。
 *
 * 调用点：UnlockActivity 的第四个按钮监听器 c.c.a.g2.onClick —— 点一下就
 * <pre>new Thread(new c.c.a.d2(act)).start()</pre>
 *
 * 依据：analysis/sem/d2.txt（tools/semview.py，4268 条指令压成 1081 行）、
 *       analysis/pseudo6/Java_c_c_a_d2_run__.pseudo.java、指令级 raw 反汇编
 *       （分析时用的临时脚本见 docs/noso-status.md 的说明）。
 *
 * 流程（地址 → 动作）：
 * 0x22194  取偏好 server_url（默认 " "）；为空则 act.x(默认 github 地址) 拉一次并回写
 * 0x22d54  new URL(act.r + "/v")，POST，连接/读取超时 5000（0x1388），
 *          doOutput/doInput=true，Content-Type: application/x-www-form-urlencoded
 * 0x23724  act.z(conn)：装自定义信任链 + HostnameVerifier（UnlockActivity.z）
 * 0x2383c  payment = 偏好 "payment"
 * 0x23944  body = "version=10&code=2&msg=" + b.s.m.m(payment + " " + b.s.m.x(act) + " " + new f(6))
 *          （z3.f(6) 是 6 位随机串，b.s.m.m 是 AES+Base64；code=2 与 m2 的 code=1 对应
 *            「取消」与「提交单号」两个动作）
 * 0x24684  responseCode != 200 → runOnUiThread(new l2(act))「请求失败」并结束
 * 0x24944  读响应 → JSONObject → result_code / result
 * 0x252fc  new File(act.getFilesDir().getAbsolutePath(), "sign").delete()：删本地旧签名
 * 0x2588c  b.s.m.K(data, result)：RSA-SHA1 验签（见 java-recovered/b/s/m.java）
 *          通过 → 偏好写 verify_code + runOnUiThread(new h2(act))「已取消解锁」+ 刷新线程
 *          不通过 → runOnUiThread(new u2(act))「验证不通过」
 * 0x22944  catch(Exception) → printStackTrace + runOnUiThread(new j2(act))「网络连接错误」
 * 0x26158  finally → 关流 + conn.disconnect()
 *
 * 置信度：
 *   请求骨架（URL/POST/超时/头/act.z/读响应/JSON 键/异常提示/l2-j2-k2-u2-h2 的归属）、
 *   偏好键名、body 模板与实参顺序 —— 逐条对照机器码，高；
 *   0x2549c 那处 cmp w26,#1 / #2 的跳转（文件存在性分支）在伪代码里两个目标都不落在
 *   可达块上，按「删掉旧 signing 文件后继续」收敛成一行 sign.delete()，属形式等价；
 *   K 的待验数据取「本次提交给服务器的同一串」（data），是协议推定 —— 服务器已下线，
 *   该分支实际不可达。以上两点在 docs/noso-status.md 里也记了一笔。
 *
 * 注意：本类在目标 APK 里已经存在，tools/make_noso.py 只替换 run() 的方法体，
 * 新增的私有方法会被静默丢弃，所以全部逻辑写在这一个方法里。
 */
public final class d2 implements Runnable {

    /** 宿主 Activity（synthetic 字段，名字与 smali 一致）。 */
    public final UnlockActivity b;

    public d2(UnlockActivity activity) {
        this.b = activity;
    }

    @Override
    public void run() {
        UnlockActivity act = this.b;
        HttpsURLConnection conn = null;
        BufferedReader reader = null;
        try {
            // 0x22250：服务器地址，空则从写死的 github 地址拉一次并回写偏好
            String serverUrl = Smu.prefs(act).getString("server_url", " ");
            act.r = serverUrl;
            if (serverUrl == null || serverUrl.trim().isEmpty()) {
                String fetched = act.x("https://didjdk.github.io/adbhelper/pro/10/server_url");
                if (fetched == null || fetched.trim().isEmpty()) {
                    // 拉不到就用不上服务器了，原实现在这里会带着 " " 继续拼 URL 然后抛异常
                    return;
                }
                act.r = fetched.trim();
                Smu.prefs(act).edit().putString("server_url", act.r).apply();
            }

            String payment = Smu.prefs(act).getString("payment", "");

            conn = (HttpsURLConnection) new URL(act.r + "/v").openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            act.z(conn);

            String data = payment + " " + Smu.deviceId(act) + " " + new f(6).toString();
            BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(conn.getOutputStream(), StandardCharsets.UTF_8));
            writer.write("version=10&code=2&msg=" + Smu.m(data));
            writer.flush();
            writer.close();

            if (conn.getResponseCode() != 200) {
                act.runOnUiThread(new l2(act));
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
                act.runOnUiThread(new k2(act));
                return;
            }

            // 0x252fc：取消成功后本地不再保留签名文件
            new File(act.getFilesDir().getAbsolutePath(), "sign").delete();

            if (Smu.K(data, result)) {
                Smu.prefs(act).edit().putString("verify_code", result).apply();
                act.runOnUiThread(new h2(act));
            } else {
                act.runOnUiThread(new u2(act));
            }
        } catch (Exception e) {
            e.printStackTrace();
            act.runOnUiThread(new j2(act));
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

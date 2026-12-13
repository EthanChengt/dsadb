package c.c.a;

import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.widget.NestedScrollView;

import com.didjdk.adbhelper.FastbootActivity;
import com.didjdk.adbhelper.Smu;

/**
 * FastbootActivity 控制台输出解析回调（dex2c 生成，整类无 native）。
 *
 * 依据：analysis/listings/Java_c_c_a_m0_handleMessage__Landroid_os_Message_2.txt（4790 条指令）、
 *       analysis/sem/m0.txt（tools/semview.py 按块压出的语义视图）、
 *       analysis/calls/m0_handleMessage.txt（155 处调用/字段）。注释里的 0x2d1b4 之类是
 *       libadbhelper.so 里的偏移，便于回查。
 *
 * 它做的是「把 shell 通道吐出来的裸字节拼成终端」：
 *
 *   S 缓冲     每条命令的尾巴是 `echo <标记>$(whoami)`，所以一次命令的输出 =
 *              [输出文本] + <标记> + "root|shell"。按标记 split 后前段铺进控制台，
 *              后段解析出 "# " / "$ " 提示符（2d9d0 的 substring 去尾换行、
 *              2da74 的 replace("0|","") 去 echo 的退出码残留）。
 *   s 已连接    标记出现 → L 显示「刷入完成 (100%)」、w 复位，再切输出；
 *              标记没出现 → 判定在等 tcp 端口 / 不支持 tcp，弹提示或原样续显。
 *   未连接      r（"已连接" 哨兵）出现才认连接：A 显示「已连接」，逐行扫 fastboot 设备号 /
 *              serialno，最后按 whoami 结果装 alias、刷新右上角身份提示。
 *
 * 置信度：
 *   缓冲拼接、两条主线分支、全部字符串与资源 id、字段读写位置、alias 拼装 —— 逐条对照过机器码，高；
 *   控制台/提示两段在真机上由多路共用同一段尾码，反编译器在寄存器复用处会给出多条入口，
 *   这里按「哪一路需要它」收敛成单方法内的线性写法：语句顺序、实参与分支条件不变，
 *   只是把共用尾块合并到一处 —— 结构高，形式为等价写法。
 *
 * 为什么全写在一个方法里：注入脚本（tools/make_noso.py）对「目标工程里已存在的类」只按
 * 同名同签名替换 native 方法体，新增的私有方法不会被带进 APK，所以辅助逻辑必须内联。
 */
public final class m0 implements Handler.Callback {

    /** 宿主 Activity，构造时注入（FastbootActivity.D() 里 new Handler(new c.c.a.m0(this))）。 */
    public FastbootActivity a;

    public m0(FastbootActivity activity) {
        this.a = activity;
    }

    @Override
    public boolean handleMessage(Message msg) {
        FastbootActivity act = this.a;
        if (act.S == null) {                        // 2cec8 / 2cf38 空判，落 317fc 收尾
            return false;
        }
        Object obj = msg.obj;                       // 2cf84 Message.obj
        if (obj == null) {                          // 2d010
            return false;
        }
        act.S.append((String) obj);                 // 2d064 StringBuilder.append

        // ---------------------------------------------------------------- 已连接设备
        if (act.s) {                                // 2d1b4
            String all = act.S.toString();
            if (all.contains(act.q)) {              // 2d380 标记出现 = 这条命令跑完了
                if (act.L != null) {                // 2d42c
                    act.L.setText("刷入完成 (100%)");  // 2d450
                }
                act.w = false;                      // 2d520
                // 2d544..2dc84：切成 [输出][whoami] 两段，输出铺到控制台、提示符用红色
                String[] parts = all.split(act.q);  // 2d724
                boolean hasWho = false;
                String who = "";
                if (parts.length >= 2) {
                    act.N.append(parts[0]);         // 2d86c
                    who = parts[1];                 // 2d8bc / 2d8e4
                    // 2d9fc 是 substring(0, len-1)，去掉 echo 带回的换行。
                    // D() 末尾那条「echo <标记><标记>」哨兵切出来 parts[1] 是空串，
                    // 照抄就成了 substring(0, -1)，真机上抛
                    // StringIndexOutOfBoundsException，整个进程被 CrashHandler 收掉。
                    if (who.endsWith("\n")) {
                        who = who.substring(0, who.length() - 1);
                    }
                    who = who.replace("0|", "");    // 2da88
                    hasWho = !who.isEmpty();
                    if (hasWho) {
                        String prompt = who.contains("root") ? "# " : "$ ";  // 2db14 / 2db3c
                        act.N.append(act.z(prompt, 0)); // 2dc48 / 317d8
                    }
                }
                act.S.delete(0, act.S.length());    // 2f790 那条共用清缓冲尾块
                // 首次认出 shell 身份时的一次性动作（t 挡住，只跑一次）：2f640 / 307cc。
                // 没有 whoami 段（哨兵）就不猜身份，等真正的命令回来再判。
                if (hasWho && !act.t) {
                    act.t = true;                   // 3081c
                    if (all.contains("#")) {        // 308bc 输出里有 root 提示符
                        act.v = true;               // 30934
                        Smu.H(act, "已获取root权限");  // 309d8
                        act.R.c("alias fastboot=" + act.getFilesDir().getPath()
                                + "/fastboot");     // 30b00..30e5c
                        act.B.setText("#");         // 31644
                    } else {
                        if (Smu.J(act)) {           // 30eb8
                            act.R.c("alias fastboot='" + act.getFilesDir().getPath()
                                    + "/fastboot -s tcp:localhost:5007'");  // 31020..31390
                        } else {
                            Smu.H(act, "未获取root权限");   // 3155c
                        }
                        act.B.setText("$");         // 31654
                    }
                }
            } else {
                // 2f7f0：还没等到标记 —— 在等 tcp 端口/不支持 tcp 就提示，否则原样续显
                if (all.contains("waiting for tcp:localhost")            // 2f980
                        || all.contains("not support TCP fastboot")) {  // 2ff9c
                    Toast toast = new Toast(act);                       // 2f9ec
                    View view = View.inflate(act, 0x7f0c0062, null);    // 2fafc（res/layout/by）
                    TextView tv = (TextView) view.findViewById(0x7f090289);  // qv
                    tv.setText("设备连接异常，请退出软件再试");              // 2fc98
                    toast.setView(view);                                // 2fd08
                    toast.setDuration(1);                               // 2fd7c
                    toast.show();                                       // 2fde8
                } else {
                    act.N.append(all);                                  // 301a8
                    if (act.w) {                                        // 30210
                        act.J.append(all);                              // 303d8
                    }
                }
            }
            View sv = act.findViewById(0x7f0901e2);     // 305d8 mb：滚到底再返回
            if (sv != null) {
                ((FrameLayout) sv).post(new k3(act, (NestedScrollView) sv));  // 307b4
            }
            return false;
        }

        // ---------------------------------------------------------------- 尚未认到设备
        String snapshot = act.S.toString();
        if (snapshot.contains(act.r)) {             // 2de3c r = 「已连接」哨兵
            act.A.setText("已连接");                 // 2e028 / 2e090
            // 2e2cc..2ed24 逐行扫：u、v 都置位才看 fastboot 设备号，否则看 adb 的 serialno
            String[] lines = snapshot.split("\n");  // 2e240
            for (int i = 0; i < lines.length; i++) {
                String line = lines[i];             // 2e2e0
                if (act.u && act.v) {               // 2e388 / 2e3fc
                    if (line.contains("fastboot")) {        // 2e494
                        act.s = true;                   // 2e50c
                        act.c0.sendEmptyMessage(2);     // 2e60c
                        // fastboot devices 的行是「序列号\tfastboot」
                        act.z.setText(line.replace("fastboot", "").trim());  // 2e700 / 2ec48
                    }
                } else if (line.contains("serialno:")) {  // 2e7d4
                    act.s = true;                       // 2e84c
                    String[] kv = line.split(":");      // 2e8fc
                    if (kv.length >= 2) {               // 2e978
                        act.z.setText(kv[1].trim());    // 2ec48 / 2ecd8
                    } else {
                        act.z.setText("无法获取序列号");  // 2ea20
                    }
                }
            }
            act.S.delete(0, act.S.length());        // 2edb0..2ee74
        }

        // 2eeac：未连接时也可能已经拿到过标记（切 su 前就排进队列的命令）
        if (snapshot.contains(act.q)) {
            String[] parts = snapshot.split(act.q); // 2f2ac
            if (parts.length >= 2) {
                String who = parts[1];              // 2f344
                if (who.endsWith("\n")) {           // 2f45c，同 2d9fc，空段不能进 substring
                    who = who.substring(0, who.length() - 1);
                }
                who = who.replace("0|", "");        // 2f4e8
                String prompt = who.contains("root") ? "# " : "$ ";  // 2f574 / 2f5c8
                if (!who.isEmpty() && !act.t) {     // 2f640，哨兵没有 whoami 段，不猜身份
                    act.t = true;                   // 3081c
                    if (snapshot.contains("#")) {   // 308bc
                        act.v = true;               // 30934
                        Smu.H(act, "已获取root权限");  // 309d8
                        act.R.c("alias fastboot=" + act.getFilesDir().getPath()
                                + "/fastboot");     // 30b00..30e5c
                        act.B.setText("#");         // 31644
                    } else {
                        if (Smu.J(act)) {           // 30eb8
                            act.R.c("alias fastboot='" + act.getFilesDir().getPath()
                                    + "/fastboot -s tcp:localhost:5007'");
                        } else {
                            Smu.H(act, "未获取root权限");   // 3155c
                        }
                        act.B.setText("$");         // 31654
                    }
                }
                act.N.append(act.z(prompt, 0));     // 31678 / 317d8
            }
            act.S.delete(0, act.S.length());        // 2f790
        }

        View sv2 = act.findViewById(0x7f0901e2);    // 305d8
        if (sv2 != null) {
            ((FrameLayout) sv2).post(new k3(act, (NestedScrollView) sv2));  // 307b4
        }
        return false;
    }
}

package c.c.a;

import com.didjdk.adbhelper.AdbRef;
import com.didjdk.adbhelper.ConnectActivity;

/**
 * c.c.a.s3 的 native run() 还原：延时 1 秒后把「connect localhost:5008」写进 shell 通道。
 *
 * 依据：反汇编 0x52480..0x52c40（3 个异常处理块）
 *   Thread.sleep(1000)，InterruptedException 只 printStackTrace
 *   new StringBuilder().append(b.i.w).append("connect localhost:5008 2>&1;echo ")
 *     .append(ConnectActivity.U)                       // 命令里带一个标记串，用于切分回显
 *   c.a.a.a.a.g(sb, U, b.h)                            // 追加并写入通道
 *
 * 本包（c.c.a）里同包有类叫 c，所以不能写 c.a.a.a.a 的限定名，统一走 AdbRef 转发；
 * 字段 b 的类型 v3 是同包类，直接用简单名。
 */
public class s3 {

    public v3 b;

    public void run() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.i.w);
        sb.append("connect localhost:5008 2>&1;echo ");
        sb.append(ConnectActivity.U);
        AdbRef.g(sb, ConnectActivity.U, this.b.h);
    }
}

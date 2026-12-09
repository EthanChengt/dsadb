package c.c.a.x3.i0;

import com.didjdk.adbhelper.AdbRef;
import c.c.a.r3;

/**
 * c.c.a.x3.i0.p 的 native c(r3) 还原：一次把四条「列已安装应用」的命令拼起来写进通道。
 *
 * 依据：反汇编 0x54fa8..0x55dbc（1 个异常处理块）
 *   先 this.o = false、this.s = false（两个状态位复位）
 *   然后按 j + 命令 + c/d/e + ";" 的顺序拼四条：
 *     shell pm list packages -f -e -s;echo  <c> ;
 *     shell pm list packages -f -e -3;echo  <d> ;
 *     shell pm list packages -f -d -s;echo  <e> ;
 *     shell pm list packages -f -d -3;echo  <f>   ← g 里会 append f 并写通道
 *   echo 后面那串是分隔标记，回显时用来切分四段结果。
 *
 * 本包的类里有字段叫 c，所以不能写 c.a.a.a.a.g 的限定名，走 AdbRef 转发。
 */
public class p {

    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String j;
    public boolean o;
    public boolean s;

    public void c(r3 channel) {
        this.o = false;
        this.s = false;

        StringBuilder sb = new StringBuilder();
        sb.append(this.j);
        sb.append("shell pm list packages -f -e -s;echo ");
        sb.append(this.c);
        sb.append(";");
        sb.append(this.j);
        sb.append("shell pm list packages -f -e -3;echo ");
        sb.append(this.d);
        sb.append(";");
        sb.append(this.j);
        sb.append("shell pm list packages -f -d -s;echo ");
        sb.append(this.e);
        sb.append(";");
        sb.append(this.j);
        sb.append("shell pm list packages -f -d -3;echo ");

        AdbRef.g(sb, this.f, channel);
    }
}

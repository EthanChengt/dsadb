package c.c.a.x3;

import com.didjdk.adbhelper.MainActivity;

/**
 * c.c.a.x3.g0 的 native G0() 还原（其余方法 dex 里本来就有）。
 *
 * 依据：反汇编 0x54500..0x54644，2 个异常处理块
 *   0x5456c  this.h()            —— Fragment 的 getActivity()（混淆后叫 h）
 *   0x54610  check_cast 到 com.didjdk.adbhelper.MainActivity
 * 语义：取宿主 Activity 并强转成 MainActivity。
 */
public abstract class g0 extends androidx.fragment.app.Fragment {

    /** 这两个字段 dex 里本来就有（H0() 里把 MainActivity.u 存进 W），这里补声明让子类能引用。 */
    public String W;
    public boolean V;

    public MainActivity G0() {
        return (MainActivity) h();
    }

    /**
     * I0() 在 dex 里本来就是 Java（0x48 起的 smali 方法），这里只为让编译期能解析调用：
     * 原实现是「G0() 非空时 popBackStack」式的收尾，合并时不会被本方法覆盖。
     */
    public void I0() {
        throw new UnsupportedOperationException("声明占位，dex 里有真实实现");
    }
}

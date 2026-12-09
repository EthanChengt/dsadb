import com.android.tools.smali.baksmali.Baksmali;
import com.android.tools.smali.baksmali.BaksmaliOptions;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedDexFile;

import java.io.File;
import java.nio.file.Files;

/**
 * baksmali 调用器。
 *
 * apktool.jar 里 shade 进来的是 R8 处理过的 smali：Main 没有 main，静态工厂被裁掉，
 * 只留下 Opcodes(int,int) 与 DexBackedDexFile(Opcodes,byte[],int)。所以直接按保留的
 * 构造器调用：
 *
 *   java -cp apktool.jar:bak.jar Bak <classes.dex> <输出目录> [api]
 */
public final class Bak {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("用法: Bak <classes.dex> <outDir> [api]");
            System.exit(2);
        }
        int api = args.length > 2 ? Integer.parseInt(args[2]) : 19;
        byte[] buf = Files.readAllBytes(new File(args[0]).toPath());
        Opcodes opcodes = new Opcodes(api, 0);
        DexBackedDexFile df = new DexBackedDexFile(opcodes, buf, 0);
        BaksmaliOptions opts = new BaksmaliOptions();
        Baksmali.disassembleDexFile(df, new File(args[1]), 1, opts);
    }
}

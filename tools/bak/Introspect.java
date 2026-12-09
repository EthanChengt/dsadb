import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/** 反射列出 R8 处理后 dexlib2 里还留着哪些构造器/静态工厂。 */
public final class Introspect {
    public static void main(String[] args) throws Exception {
        for (String name : args) {
            Class<?> c = Class.forName(name);
            System.out.println("=== " + name);
            for (Constructor<?> k : c.getDeclaredConstructors()) {
                System.out.println("  ctor " + k);
            }
            for (Method m : c.getDeclaredMethods()) {
                if (true) {
                    System.out.println("  static " + m);
                }
            }
        }
    }
}

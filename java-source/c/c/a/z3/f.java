package c.c.a.z3;

import java.util.Random;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f2193a;

    public f() {
        this.f2193a = new StringBuilder(10);
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            this.f2193a.append((char) (random.nextInt(26) + 97));
        }
    }

    public f(int i) {
        this.f2193a = new StringBuilder(i);
        Random random = new Random();
        for (int i2 = 0; i2 < i; i2++) {
            this.f2193a.append((char) (random.nextInt(26) + 97));
        }
    }

    public static native String a(String str);

    public static native String b();

    public native String toString();
}

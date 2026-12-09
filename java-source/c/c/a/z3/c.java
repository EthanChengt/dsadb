package c.c.a.z3;

import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    public static final String f2186b = f.a("hoykegdcl");

    /* renamed from: c, reason: collision with root package name */
    public static final String f2187c = f.a("zL");
    public static final String d = f.a("l");
    public static final String e = f.a("pklpVimc");

    /* renamed from: a, reason: collision with root package name */
    public Field f2188a;

    public c(Class cls, String str) {
        try {
            this.f2188a = cls.getField(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int b(Object obj) {
        Object obj2 = ((Object[]) new c(obj.getClass(), d + f2186b).a(obj))[0];
        return ((Integer) new e(obj2.getClass(), e, new Class[0]).a(obj2, new Object[0])).intValue();
    }

    public static int c(Object obj) {
        Object obj2 = ((Object[]) new c(obj.getClass(), f2187c + f2186b).a(obj))[0];
        return ((Integer) new e(obj2.getClass(), e, new Class[0]).a(obj2, new Object[0])).intValue();
    }

    public Object a(Object obj) {
        this.f2188a.setAccessible(true);
        try {
            return this.f2188a.get(obj);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}

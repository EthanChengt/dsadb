package c.c.a.z3;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public Method f2192a;

    public e(Class cls, String str, Class<?>... clsArr) {
        try {
            this.f2192a = cls.getMethod(str, clsArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Object a(Object obj, Object... objArr) {
        try {
            return this.f2192a.invoke(obj, objArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

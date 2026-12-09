package c.b.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, Object> f1260a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Map<Class<?>, Object> f1261a = new HashMap();
    }

    public e(a aVar) {
        this.f1260a = Collections.unmodifiableMap(new HashMap(aVar.f1261a));
    }
}

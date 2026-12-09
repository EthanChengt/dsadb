package b.o;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap<String, p> f1019a = new HashMap<>();

    public final void a() {
        for (p pVar : this.f1019a.values()) {
            Map<String, Object> map = pVar.f1018a;
            if (map != null) {
                synchronized (map) {
                    for (Object obj : pVar.f1018a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                }
            }
            pVar.a();
        }
        this.f1019a.clear();
    }
}

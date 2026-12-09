package c.b.a.m.w.g;

import android.util.Log;
import c.b.a.m.o;
import c.b.a.m.r;
import c.b.a.m.u.w;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class d implements r<c> {
    @Override // c.b.a.m.d
    public boolean a(Object obj, File file, o oVar) {
        try {
            c.b.a.s.a.b(((c) ((w) obj).b()).f1649b.f1651a.f1653a.g().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }

    @Override // c.b.a.m.r
    public c.b.a.m.c b(o oVar) {
        return c.b.a.m.c.SOURCE;
    }
}

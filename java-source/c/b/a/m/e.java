package c.b.a.m;

import java.io.IOException;

/* loaded from: classes.dex */
public final class e extends IOException {
    public e(String str, int i, Throwable th) {
        super(str + ", status code: " + i, th);
    }
}

package c.b.a.m.t;

import android.content.res.AssetManager;
import android.util.Log;
import c.b.a.m.t.d;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* renamed from: b, reason: collision with root package name */
    public final String f1321b;

    /* renamed from: c, reason: collision with root package name */
    public final AssetManager f1322c;
    public T d;

    public b(AssetManager assetManager, String str) {
        this.f1322c = assetManager;
        this.f1321b = str;
    }

    @Override // c.b.a.m.t.d
    public void b() {
        T t = this.d;
        if (t == null) {
            return;
        }
        try {
            d(t);
        } catch (IOException unused) {
        }
    }

    @Override // c.b.a.m.t.d
    public c.b.a.m.a c() {
        return c.b.a.m.a.LOCAL;
    }

    @Override // c.b.a.m.t.d
    public void cancel() {
    }

    public abstract void d(T t);

    @Override // c.b.a.m.t.d
    public void e(c.b.a.f fVar, d.a<? super T> aVar) {
        try {
            T f = f(this.f1322c, this.f1321b);
            this.d = f;
            aVar.f(f);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.d(e);
        }
    }

    public abstract T f(AssetManager assetManager, String str);
}

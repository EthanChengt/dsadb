package c.b.a.m.t;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import c.b.a.m.t.d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* renamed from: b, reason: collision with root package name */
    public final Uri f1334b;

    /* renamed from: c, reason: collision with root package name */
    public final ContentResolver f1335c;
    public T d;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f1335c = contentResolver;
        this.f1334b = uri;
    }

    @Override // c.b.a.m.t.d
    public void b() {
        T t = this.d;
        if (t != null) {
            try {
                d(t);
            } catch (IOException unused) {
            }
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
    public final void e(c.b.a.f fVar, d.a<? super T> aVar) {
        try {
            T f = f(this.f1334b, this.f1335c);
            this.d = f;
            aVar.f(f);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            aVar.d(e);
        }
    }

    public abstract T f(Uri uri, ContentResolver contentResolver);
}

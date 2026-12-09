package b.h.g;

import android.content.Context;
import android.graphics.Typeface;
import b.h.g.e;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class b implements Callable<e.d> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f772b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f773c;
    public final /* synthetic */ String d;

    public b(Context context, a aVar, int i, String str) {
        this.f771a = context;
        this.f772b = aVar;
        this.f773c = i;
        this.d = str;
    }

    @Override // java.util.concurrent.Callable
    public e.d call() {
        e.d b2 = e.b(this.f771a, this.f772b, this.f773c);
        Typeface typeface = b2.f785a;
        if (typeface != null) {
            e.f777a.b(this.d, typeface);
        }
        return b2;
    }
}

package c.d.a.a.u;

import android.graphics.Typeface;
import android.text.TextPaint;

/* loaded from: classes.dex */
public class c extends d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPaint f2414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f2415b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f2416c;

    public c(b bVar, TextPaint textPaint, d dVar) {
        this.f2416c = bVar;
        this.f2414a = textPaint;
        this.f2415b = dVar;
    }

    @Override // c.d.a.a.u.d
    public void a(int i) {
        this.f2415b.a(i);
    }

    @Override // c.d.a.a.u.d
    public void b(Typeface typeface, boolean z) {
        this.f2416c.d(this.f2414a, typeface);
        this.f2415b.b(typeface, z);
    }
}

package c.d.a.a.r;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class m {

    /* renamed from: c, reason: collision with root package name */
    public float f2398c;
    public WeakReference<b> e;
    public c.d.a.a.u.b f;

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f2396a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    public final c.d.a.a.u.d f2397b = new a();
    public boolean d = true;

    public class a extends c.d.a.a.u.d {
        public a() {
        }

        @Override // c.d.a.a.u.d
        public void a(int i) {
            m mVar = m.this;
            mVar.d = true;
            b bVar = mVar.e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // c.d.a.a.u.d
        public void b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            m mVar = m.this;
            mVar.d = true;
            b bVar = mVar.e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public m(b bVar) {
        this.e = new WeakReference<>(null);
        this.e = new WeakReference<>(bVar);
    }

    public float a(String str) {
        if (!this.d) {
            return this.f2398c;
        }
        float measureText = str == null ? 0.0f : this.f2396a.measureText((CharSequence) str, 0, str.length());
        this.f2398c = measureText;
        this.d = false;
        return measureText;
    }

    public void b(c.d.a.a.u.b bVar, Context context) {
        if (this.f != bVar) {
            this.f = bVar;
            if (bVar != null) {
                TextPaint textPaint = this.f2396a;
                c.d.a.a.u.d dVar = this.f2397b;
                bVar.a();
                bVar.d(textPaint, bVar.l);
                bVar.b(context, new c.d.a.a.u.c(bVar, textPaint, dVar));
                b bVar2 = this.e.get();
                if (bVar2 != null) {
                    this.f2396a.drawableState = bVar2.getState();
                }
                bVar.c(context, this.f2396a, this.f2397b);
                this.d = true;
            }
            b bVar3 = this.e.get();
            if (bVar3 != null) {
                bVar3.a();
                bVar3.onStateChange(bVar3.getState());
            }
        }
    }
}

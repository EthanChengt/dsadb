package b.d.c;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import b.d.c.g;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: b.d.c.a$a, reason: collision with other inner class name */
    public class C0020a implements g.a {
        public C0020a(a aVar) {
        }

        @Override // b.d.c.g.a
        public void a(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // b.d.c.e
    public void n() {
        g.r = new C0020a(this);
    }
}
